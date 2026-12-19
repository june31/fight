package tools.solver;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.IntToLongFunction;

/**
 * Outils d'algèbre linéaire et de recherche de polynômes.
 *
 * <p>Les méthodes en {@code double} conviennent aux petits systèmes bien posés.
 * Pour extrapoler une suite d'entiers (cas typique de l'Advent of Code), préférer
 * {@link #findExactPolynomial(IntToLongFunction, int)} ou {@link #extrapolate},
 * qui travaillent en arithmétique entière exacte.
 *
 * <p>Aucune méthode ne modifie les tableaux reçus en argument.
 */
public final class Solver {

    /** Seuil de pivot nul, appliqué après mise à l'échelle des colonnes (coefficients ≤ 1). */
    private static final double PIVOT_EPS = 1e-12;
    /** Tolérance relative de cohérence des équations surnuméraires. */
    private static final double CONSISTENCY_EPS = 1e-9;
    private static final int DEFAULT_MAX_DEGREE = 5;
    private static final int DEFAULT_CHECKS = 3;

    private Solver() {}

    // =====================================================================
    // Systèmes linéaires
    // =====================================================================

    /**
     * Résout A·x = b pour A carrée, par élimination de Gauss avec pivot partiel.
     *
     * @throws ArithmeticException si A est (numériquement) singulière
     */
    public static double[] linearSolve(double[][] a, double[] b) {
        requireShape(a, b, true);
        return solve(a, b);
    }

    /**
     * Résout un système ayant au moins autant d'équations que d'inconnues, dont certaines
     * peuvent être redondantes. Les équations surnuméraires sont vérifiées : un système
     * incohérent est rejeté (ce n'est pas une méthode des moindres carrés).
     *
     * @throws ArithmeticException si la solution n'est pas unique ou si le système est incohérent
     */
    public static double[] reduceAndSolve(double[][] a, double[] b) {
        requireShape(a, b, false);
        return solve(a, b);
    }

    /**
     * Inverse une matrice carrée par Gauss-Jordan avec pivot partiel.
     * Pour résoudre un système, {@link #linearSolve} est plus rapide et plus précis.
     *
     * @throws ArithmeticException si la matrice est (numériquement) singulière
     */
    public static double[][] invert(double[][] a) {
        requireShape(a, null, true);
        int n = a.length;
        double[] scale = columnScales(a);

        double[][] m = new double[n][2 * n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) m[i][j] = a[i][j] / scale[j];
            m[i][n + i] = 1;
        }

        for (int col = 0; col < n; col++) {
            pivot(m, col);
            double p = m[col][col];
            for (int j = 0; j < 2 * n; j++) m[col][j] /= p;
            for (int i = 0; i < n; i++) {
                double f = m[i][col];
                if (i == col || f == 0) continue;
                for (int j = 0; j < 2 * n; j++) m[i][j] -= f * m[col][j];
            }
        }

        // A = Â·D avec D = diag(scale), donc A⁻¹ = D⁻¹·Â⁻¹
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) inv[i][j] = m[i][n + j] / scale[i];
        return inv;
    }

    /** Élimination de Gauss sur un système l×c (l ≥ c), vérification de cohérence, puis remontée. */
    private static double[] solve(double[][] a, double[] b) {
        int l = a.length, c = a[0].length;
        double[] scale = columnScales(a);

        double[][] m = new double[l][c + 1];
        double bMax = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) m[i][j] = a[i][j] / scale[j];
            m[i][c] = b[i];
            bMax = Math.max(bMax, Math.abs(b[i]));
        }

        // Descente : chaque colonne doit trouver un pivot, sinon une inconnue est libre.
        for (int col = 0; col < c; col++) {
            pivot(m, col);
            for (int i = col + 1; i < l; i++) {
                double f = m[i][col] / m[col][col];
                if (f == 0) continue;
                for (int j = col; j <= c; j++) m[i][j] -= f * m[col][j];
            }
        }

        // Au-delà de la ligne c, les coefficients sont nuls : le second membre doit l'être aussi.
        double tol = CONSISTENCY_EPS * Math.max(1, bMax);
        for (int i = c; i < l; i++)
            if (Math.abs(m[i][c]) > tol)
                throw new ArithmeticException("Système incohérent : une équation contredit les autres");

        // Remontée sur le bloc triangulaire supérieur c×c
        double[] x = new double[c];
        for (int i = c - 1; i >= 0; i--) {
            double s = m[i][c];
            for (int j = i + 1; j < c; j++) s -= m[i][j] * x[j];
            x[i] = s / m[i][i];
        }
        // Â·y = b avec y = D·x, donc x = D⁻¹·y
        for (int j = 0; j < c; j++) x[j] /= scale[j];
        return x;
    }

    /** Place en ligne {@code col} la ligne (≥ col) de plus grand |m[i][col]|. */
    private static void pivot(double[][] m, int col) {
        int best = col;
        for (int i = col + 1; i < m.length; i++)
            if (Math.abs(m[i][col]) > Math.abs(m[best][col])) best = i;
        if (Math.abs(m[best][col]) < PIVOT_EPS)
            throw new ArithmeticException("Matrice singulière : pas de pivot pour la colonne " + col);
        double[] t = m[col];
        m[col] = m[best];
        m[best] = t;
    }

    /**
     * Plus grande valeur absolue de chaque colonne. Diviser chaque colonne par ce facteur
     * rend le test de pivot indépendant de l'échelle (indispensable pour une matrice de
     * Vandermonde, où x⁵ et 1 cohabitent).
     */
    private static double[] columnScales(double[][] a) {
        return columnScales(a, true);
    }

    /** Si {@code strict} est faux, une colonne nulle reçoit le facteur 1 au lieu de lever une exception. */
    private static double[] columnScales(double[][] a, boolean strict) {
        int c = a[0].length;
        double[] s = new double[c];
        for (double[] row : a)
            for (int j = 0; j < c; j++) s[j] = Math.max(s[j], Math.abs(row[j]));
        for (int j = 0; j < c; j++) {
            if (s[j] != 0) continue;
            if (strict) throw new ArithmeticException("Matrice singulière : colonne " + j + " nulle");
            s[j] = 1;
        }
        return s;
    }

    // =====================================================================
    // Systèmes partiellement solubles
    // =====================================================================

    /**
     * Analyse un système quelconque (l équations, c inconnues, sans contrainte de taille)
     * par réduction échelonnée complète (forme RREF), sans jamais lever d'exception
     * pour un système singulier ou incohérent.
     *
     * <ul>
     *   <li>Une inconnue est <em>déterminée</em> si sa valeur est la même dans toutes
     *       les solutions, même quand d'autres inconnues restent libres.</li>
     *   <li>Les inconnues <em>libres</em> paramètrent l'ensemble des solutions :
     *       x = particular + Σ tₖ·nullSpace[k], où tₖ est la valeur choisie pour
     *       la k-ième inconnue libre (voir {@link PartialSolution#solutionFor}).</li>
     *   <li>Si le système est incohérent, {@code conflicting} liste des équations
     *       (indices d'origine) qui contredisent les autres. Le reste de l'analyse
     *       porte alors sur les équations conservées. Le choix des équations écartées
     *       n'est pas unique : avec x = 1, x = 2, l'une ou l'autre peut être désignée.</li>
     * </ul>
     */
    public static PartialSolution analyze(double[][] a, double[] b) {
        requireShape(a, b);
        int l = a.length, c = a[0].length;
        double[] scale = columnScales(a, false);

        double[][] m = new double[l][c + 1];
        int[] eq = new int[l]; // indice d'origine de chaque ligne, suivi à travers les échanges
        double bMax = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) m[i][j] = a[i][j] / scale[j];
            m[i][c] = b[i];
            eq[i] = i;
            bMax = Math.max(bMax, Math.abs(b[i]));
        }

        // Réduction de Gauss-Jordan ; une colonne sans pivot correspond à une inconnue libre.
        int[] pivotCol = new int[Math.min(l, c)];
        boolean[] isPivot = new boolean[c];
        int r = 0;
        for (int col = 0; col < c && r < l; col++) {
            int best = r;
            for (int i = r + 1; i < l; i++)
                if (Math.abs(m[i][col]) > Math.abs(m[best][col])) best = i;
            if (Math.abs(m[best][col]) < PIVOT_EPS) continue;

            double[] t = m[r]; m[r] = m[best]; m[best] = t;
            int te = eq[r]; eq[r] = eq[best]; eq[best] = te;

            double p = m[r][col];
            for (int j = col; j <= c; j++) m[r][j] /= p;
            for (int i = 0; i < l; i++) {
                double f = m[i][col];
                if (i == r || f == 0) continue;
                for (int j = col; j <= c; j++) m[i][j] -= f * m[r][j];
            }
            pivotCol[r] = col;
            isPivot[col] = true;
            r++;
        }

        // Lignes sans pivot : 0 = second membre, qui doit être nul.
        double tol = CONSISTENCY_EPS * Math.max(1, bMax);
        List<Integer> conflicts = new ArrayList<>();
        for (int i = r; i < l; i++)
            if (Math.abs(m[i][c]) > tol) conflicts.add(eq[i]);

        // Solution particulière : inconnues libres à 0.
        double[] x = new double[c];
        for (int i = 0; i < r; i++) x[pivotCol[i]] = m[i][c] / scale[pivotCol[i]];

        // Une inconnue pivot est déterminée si sa ligne ne dépend d'aucune inconnue libre.
        boolean[] determined = new boolean[c];
        for (int i = 0; i < r; i++) {
            boolean dependsOnFree = false;
            for (int j = pivotCol[i] + 1; j < c && !dependsOnFree; j++)
                dependsOnFree = !isPivot[j] && Math.abs(m[i][j]) >= PIVOT_EPS;
            determined[pivotCol[i]] = !dependsOnFree;
        }

        // Base du noyau : un vecteur par inconnue libre f, normalisé pour que v[f] = 1.
        int[] free = new int[c - r];
        double[][] nullSpace = new double[c - r][];
        int k = 0;
        for (int f = 0; f < c; f++) {
            if (isPivot[f]) continue;
            double[] v = new double[c];
            v[f] = 1;
            for (int i = 0; i < r; i++) {
                double coef = Math.abs(m[i][f]) < PIVOT_EPS ? 0 : m[i][f];
                v[pivotCol[i]] = -coef / scale[pivotCol[i]] * scale[f];
            }
            free[k] = f;
            nullSpace[k++] = v;
        }

        return new PartialSolution(r, x, determined, free, nullSpace,
                conflicts.stream().mapToInt(Integer::intValue).sorted().toArray());
    }

    /**
     * Résultat de {@link #analyze}. Les tableaux exposés sont ceux de l'analyse : ne pas les modifier.
     *
     * @param rank          rang du système (nombre d'équations indépendantes conservées)
     * @param particular    une solution, avec toutes les inconnues libres à 0
     * @param determined    {@code determined[j]} vrai si x_j a la même valeur dans toutes les solutions
     * @param freeVariables indices des inconnues libres
     * @param nullSpace     {@code nullSpace[k]} : direction associée à {@code freeVariables[k]}
     * @param conflicting   indices d'origine des équations écartées car contradictoires (vide si cohérent)
     */
    public record PartialSolution(int rank, double[] particular, boolean[] determined,
                                  int[] freeVariables, double[][] nullSpace, int[] conflicting) {

        public boolean isConsistent() {
            return conflicting.length == 0;
        }

        public boolean isUnique() {
            return isConsistent() && freeVariables.length == 0;
        }

        /** Valeur de x_j si elle est déterminée, vide sinon. */
        public OptionalDouble value(int j) {
            return determined[j] ? OptionalDouble.of(particular[j]) : OptionalDouble.empty();
        }

        /** Solution obtenue en fixant les inconnues libres (dans l'ordre de {@code freeVariables}). */
        public double[] solutionFor(double... freeValues) {
            if (freeValues.length != freeVariables.length)
                throw new IllegalArgumentException(freeVariables.length + " inconnue(s) libre(s) attendue(s)");
            double[] x = particular.clone();
            for (int k = 0; k < freeValues.length; k++)
                for (int j = 0; j < x.length; j++) x[j] += freeValues[k] * nullSpace[k][j];
            return x;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("PartialSolution[rang=").append(rank);
            for (int j = 0; j < particular.length; j++)
                sb.append(", x").append(j).append(determined[j] ? "=" + particular[j] : " libre/indéterminée");
            if (!isConsistent()) sb.append(", équations en conflit=").append(Arrays.toString(conflicting));
            return sb.append(']').toString();
        }
    }

    private static void requireShape(double[][] a, double[] b) {
        if (a.length == 0 || a[0].length == 0) throw new IllegalArgumentException("Matrice vide");
        int c = a[0].length;
        for (double[] row : a)
            if (row.length != c) throw new IllegalArgumentException("Lignes de longueurs différentes");
        if (b != null && b.length != a.length)
            throw new IllegalArgumentException(b.length + " valeurs pour " + a.length + " équations");
    }

    private static void requireShape(double[][] a, double[] b, boolean square) {
        requireShape(a, b);
        int c = a[0].length;
        if (square && a.length != c)
            throw new IllegalArgumentException("Matrice non carrée : " + a.length + "×" + c);
        if (!square && a.length < c)
            throw new IllegalArgumentException("Moins d'équations (" + a.length + ") que d'inconnues (" + c + ")");
    }

    // =====================================================================
    // Polynômes en double (compatibilité avec l'ancienne API)
    // =====================================================================

    public static double[] findPolynomial(IntToLongFunction f) {
        return findPolynomial(f, 1);
    }

    /**
     * Cherche le polynôme de plus petit degré (≤ 5) qui coïncide avec f aux points
     * step, 2·step, … Les coefficients sont rangés par puissance décroissante.
     * f est évaluée 9 fois, dans l'ordre croissant des indices.
     *
     * @return les coefficients, ou {@code null} si aucun polynôme de degré ≤ 5 ne convient
     */
    public static double[] findPolynomial(IntToLongFunction f, int step) {
        long[] samples = sample(f, step, DEFAULT_MAX_DEGREE + 1 + DEFAULT_CHECKS);
        for (int n = 1; n <= DEFAULT_MAX_DEGREE + 1; n++) {
            double[][] coefs = new double[n][n];
            double[] vals = new double[n];
            for (int i = 0; i < n; i++) {
                double x = (double) step * (i + 1);
                for (int j = 0; j < n; j++) coefs[i][j] = Math.pow(x, n - 1 - j);
                vals[i] = samples[i];
            }
            double[] p = linearSolve(coefs, vals);
            if (matchesFrom(p, samples, step, n)) return p;
        }
        return null;
    }

    /**
     * Évalue un polynôme (coefficients par puissance décroissante) par Horner,
     * puis arrondit à l'entier le plus proche. Fiable tant que les valeurs restent
     * sous 2⁵³ environ ; au-delà, utiliser {@link ExactPolynomial}.
     */
    public static long getPolynomialValue(double[] p, long x) {
        double r = 0;
        for (double c : p) r = r * x + c;
        return Math.round(r);
    }

    /** Vérifie le polynôme sur tous les échantillons qui n'ont pas servi à l'ajustement. */
    private static boolean matchesFrom(double[] p, long[] samples, int step, int from) {
        for (int i = from; i < samples.length; i++)
            if (getPolynomialValue(p, (long) step * (i + 1)) != samples[i]) return false;
        return true;
    }

    // =====================================================================
    // Polynômes exacts (différences finies de Newton)
    // =====================================================================

    public static Optional<ExactPolynomial> findExactPolynomial(IntToLongFunction f) {
        return findExactPolynomial(f, 1);
    }

    public static Optional<ExactPolynomial> findExactPolynomial(IntToLongFunction f, int step) {
        return findExactPolynomial(f, step, DEFAULT_MAX_DEGREE, DEFAULT_CHECKS);
    }

    /**
     * Cherche le polynôme de plus petit degré qui coïncide avec f aux points
     * step, 2·step, …, en calculant la table des différences finies en entiers.
     * Le degré d est retenu quand la (d+1)-ième différence est nulle sur au moins
     * {@code checks} points. f est évaluée {@code maxDegree + 1 + checks} fois,
     * dans l'ordre croissant des indices.
     *
     * @throws ArithmeticException si une différence dépasse la capacité d'un long
     */
    public static Optional<ExactPolynomial> findExactPolynomial(IntToLongFunction f, int step,
                                                                int maxDegree, int checks) {
        if (maxDegree < 0) throw new IllegalArgumentException("maxDegree doit être ≥ 0");
        if (checks < 1) throw new IllegalArgumentException("checks doit être ≥ 1");

        long[] row = sample(f, step, maxDegree + 1 + checks);
        long[] leading = new long[maxDegree + 1];

        for (int d = 0; d <= maxDegree; d++) {
            leading[d] = row[0];
            long[] next = new long[row.length - 1];
            boolean allZero = true;
            for (int i = 0; i < next.length; i++) {
                next[i] = Math.subtractExact(row[i + 1], row[i]);
                if (next[i] != 0) allZero = false;
            }
            if (allZero) return Optional.of(new ExactPolynomial(step, step, Arrays.copyOf(leading, d + 1)));
            row = next;
        }
        return Optional.empty();
    }

    /**
     * Raccourci : trouve le polynôme exact de f (échantillonné tous les {@code step})
     * et l'évalue en {@code target}.
     *
     * @throws IllegalStateException si f n'est pas polynomiale de degré ≤ 5 sur ces points
     */
    public static long extrapolate(IntToLongFunction f, int step, long target) {
        return findExactPolynomial(f, step)
                .orElseThrow(() -> new IllegalStateException("Aucun polynôme de degré ≤ " + DEFAULT_MAX_DEGREE))
                .valueAt(target);
    }

    private static long[] sample(IntToLongFunction f, int step, int count) {
        if (step == 0) throw new IllegalArgumentException("step doit être non nul");
        long[] v = new long[count];
        for (int i = 0; i < count; i++) v[i] = f.applyAsLong(Math.multiplyExact(step, i + 1));
        return v;
    }

    /**
     * Polynôme sous forme de Newton : P(x0 + k·step) = Σⱼ C(k, j)·Δʲ,
     * où Δʲ est la j-ième différence finie en x0. Évaluation exacte en entiers,
     * y compris pour k négatif (extrapolation avant x0).
     */
    public record ExactPolynomial(long x0, long step, long[] differences) {

        public ExactPolynomial {
            if (step == 0) throw new IllegalArgumentException("step doit être non nul");
            if (differences.length == 0) throw new IllegalArgumentException("Aucune différence");
            differences = differences.clone();
        }

        @Override
        public long[] differences() {
            return differences.clone();
        }

        public int degree() {
            return differences.length - 1;
        }

        /**
         * Valeur en x, qui doit être de la forme x0 + k·step avec k entier.
         *
         * @throws ArithmeticException si le résultat dépasse la capacité d'un long
         */
        public long valueAt(long x) {
            long offset = Math.subtractExact(x, x0);
            if (offset % step != 0)
                throw new IllegalArgumentException(x + " n'est pas de la forme " + x0 + " + k·" + step);
            BigInteger k = BigInteger.valueOf(offset / step);
            BigInteger binom = BigInteger.ONE; // C(k, 0)
            BigInteger sum = BigInteger.valueOf(differences[0]);
            for (int j = 1; j < differences.length; j++) {
                // C(k, j) = C(k, j-1)·(k-j+1)/j : la division est toujours exacte
                binom = binom.multiply(k.subtract(BigInteger.valueOf(j - 1))).divide(BigInteger.valueOf(j));
                sum = sum.add(binom.multiply(BigInteger.valueOf(differences[j])));
            }
            return sum.longValueExact();
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof ExactPolynomial p
                    && x0 == p.x0 && step == p.step && Arrays.equals(differences, p.differences);
        }

        @Override
        public int hashCode() {
            return 31 * (31 * Long.hashCode(x0) + Long.hashCode(step)) + Arrays.hashCode(differences);
        }

        @Override
        public String toString() {
            return "ExactPolynomial[x0=" + x0 + ", step=" + step
                    + ", degree=" + degree() + ", differences=" + Arrays.toString(differences) + "]";
        }
    }
}