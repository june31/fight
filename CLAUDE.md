# CLAUDE.md

Java framework for competitive programming (CodinGame, Isograd, CodeChef, Advent of Code). See README.md.
The owner writes in French: answer in French.

## Projects (Eclipse projects, no build at the root)
- **Aggro**: aggregator. Turns a main class (`CGS_Foo.java`...) plus its siblings and the Tools classes it
  needs into one source file (clipboard + `Aggro/out/`). Maven project, JavaParser 3.25.7, Java 17.
- **Tools**: the competitive API (`tools.*`, ~510 classes). Plain Eclipse project, uses Java 22+ syntax (`_`).
- **Tools_Test**: examples using Tools (`tooltests.*`), each a `main` with its input `Foo.txt` and
  expected output `Foo.out`. Also the non-regression suite of Aggro and Tools. `tooltests/aggro/` holds
  Aggro-specific cases.
- Vendredi, _Archive, CodeChef, Codeforces, IsoContest: personal solutions, rarely to be modified.

## Commands (from `Aggro/`)
- `./aggro.sh path/to/CGS_Foo.java`: aggregate (what F12 does). Compiles Aggro with javac when needed (no Maven).
- `./aggro.sh --check [filter]`: non-regression check on Tools_Test. **Run it after any change in Aggro or Tools.**
  A missing `.out` file is created from the original program output: check it before committing it.
- Running a Tools_Test example directly: its `Scan` reads `src/<package>/<Class>.txt` relative to the
  working directory, so run it from `Tools_Test/`.

## Rules for Tools code (imposed by Aggro)
- Main class names contain `_` and start with a platform prefix (`CGS_`, `CGP_`, `ISO_`, `CC_`, or `_` for Default).
  Classes with `_` are never aggregated as dependencies, and cannot be imported.
- Dependencies are found from `import` statements and same-package references: no `import static`, no
  project star imports (`import tools.x.*`).
- No `main` in Tools: examples and tests go to Tools_Test (with `.txt` and `.out` files).
- Everything ends up in one file: simple class names must be unique across Tools.
- Keep dependencies minimal: each import pulls the whole class (and its imports) into the target file.
  E.g. `Scan` knows only Java types; `ScanL` adds `L`; conversions live in separate classes (`MapLs`).
- Only `java.*`, `javax.*` and `com.google.gson` imports are kept as imports in the target file.

## Collection naming (Tools)
- Letters: `i` Integer, `l` Long, `d` Double, `s` String, `c` char, `b` boolean, `p` Pos, `n` Node, `o` generic.
- Lists: `L` (int), `Ll`, `Ld`, `Ls`, `Lc`, `Lb`, `Lp`, `Ln`, `Lo<T>`; pair lists `L` + 2 letters (`Lis` = list of `IS`).
- Sets: `Si`, `Sl`, `Sd`, `Ss`, `Sp`, `Sn`, `Sii`... Maps: `M` + key + value (`Msi` = String -> Integer);
  a value `l?` is a list (`Mili` = Integer -> L), `s?` a set (`Mssi` = String -> Si).
  The matrix is complete: keys `c d i l n o p s`, values `b c d i l n o p s`, `l` + the same, `s` + the same except `b`.
  Each 2-letter tuple of `tools.tuple` has its list (`Lis`) and its set (`Sis`, sorted by field order).
- Nested: `LL?` list of lists (`LLp` = list of `Lp`); in `tools.collections.nested`, `LS?` list of sets,
  `SL?` set of lists, `SS?` set of sets (`SSi` = set of `Si`). `SL?`/`SS?` are hash-based: never modify an
  element in place. Do not confuse with pairs: `Lsi` = list of `SI`, `LSi` = list of `Si`.
- Sets and maps are sorted (`TreeSet`/`TreeMap`), except those on `Node` (`Sn`, `Mni`, `Mnn`), in insertion order.
- Sibling classes share the same methods (g, first, last, mapped, filtered, foreach, subbed, join, copy, distinct,
  sortedUp/Down...; getOrZero/add/inc/max/min for numeric maps; getOrEmpty/getOrSetEmpty for multimaps).
  When adding a method to one class, add it to its siblings. Varargs adders are named `addAll`, never `add`.

## Conventions
- All files are UTF-8 (sources and resources).
- Aggro code and messages are in English; some Tools comments are in French.
- Aggro must stay Java 17 compatible (`--release 17`); Tools and Tools_Test need a recent JDK (22+).
