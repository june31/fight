# "Fight" Java Competitive Programming Framework (Personal Project)

This project is a Java framework designed to assist in solving competitive programming challenges on platforms such as:

- CodinGame
- CodeChef
- IsoContest
- Advent of Code
- ...

## Key Benefits

The framework provides three main benefits:

1. **Comprehensive API** with a variety of easy-to-use and high-performance functions. For example:
   - Use `L` instead of `ArrayList<Integer>`, with numerous additional methods (like `min()`, `max()`, and more).
   - `Scanner` is replaced by faster and more useful classes (`Scan`, `ScanL`, `ScanLs`, etc.).
   - A wealth of mathematical and algorithmic tools.

2. **"Magic" Tool** that integrates your code with any missing API source code and copies it to your clipboard, ready to paste into the challenge platform. Hooray!

3. **Simplified Debugging**.

### Example

When solving [this](https://www.codingame.com/ide/puzzle/magic-count-of-numbers) challenge on the [Codingame](https://www.codingame.com/) platform, the solution I typed in Eclipse was:

```java
public class CGS_Current {
    public static void main(String[] args) {
        long n = Scan.readLong();
        int k = Scan.readInt();
        L l = ScanL.read(k);
        long sum = 0;
        for (int i = 1; i <= k; i++) {
            for (L c : new IntCombinations(l, i)) {
                long prod = c.mulLong();
                sum += n / prod * ((i & 1) * 2 - 1);
            }
        }
        S.o(sum);
    }
}
```
Then I  press a configured key (F12), and a "Solution" class is created in my clipboard. This class contains my code along with the `Scan`, `ScanL`, `IntCombinations`, `S` class sources, and all dependencies. The class is named "Solution" because my class name starts with "CGS," indicating the target mode is "CodinGame Solution".

## Debugging

When running a class (e.g., `Foo.java`) using `Scan`, `ScanLs`, `ScanLn`, etc., it checks for a `Foo.txt` file in the same directory. If the file is missing, it generates it automatically. If present, `Scan` reads input from the file, enabling easy debugging! When Aggro aggregates your code, it switches to `System.in`, but there is an option to always use a file if desired.

## Project Structure

The project includes two main Eclipse sub-projects:

- **Aggro**: The "magic" aggregation tool
- **Tools**: The competitive API
- **Tools_Test**: Examples using Tools, also used as Aggro and Tools non-regression tests

The rest is personal code that may not be widely useful.

## FAQ

**Q: What is the project license?**  
**A:** Apache 2.0.

**Q: How do I configure F12 in Eclipse?**  
**A:** In `Preferences/Keys`, assign F12 to "Run Last Launched External Tool" and create an external tool configuration (`Run/External Tools/External Tools Configurations...`, "Program"):

On Linux or macOS, use the `aggro.sh` launcher, which compiles Aggro when needed (a JDK is required):
- **Location**: `${workspace_loc:/Aggro}/aggro.sh`
- **Working Directory**: `${workspace_loc:/Aggro}`
- **Arguments**: `${selected_resource_loc}`

On Windows, run `mvn package` once in the Aggro project (it copies JavaParser to `target/dependency`), then:
- **Location**: `C:\Program Files\Eclipse Adoptium\jdk-21.0.1.12-hotspot\bin\javaw.exe` (adapt to your JDK)
- **Working Directory**: `${workspace_loc:/Aggro}`
- **Arguments**: `-classpath ${workspace_loc:/Aggro/target/classes};${workspace_loc:/Aggro/target/dependency}\* pro.juin.aggro.Aggro ${selected_resource_loc}`

You can select the main class, its input file (`CGS_Foo.txt`), or any other file: in the latter case, the last aggregated main class is used again.

On Linux, the clipboard is filled with `wl-copy` (Wayland), `xclip` or `xsel` (X11) when available: the Java clipboard may lose its content when Aggro exits.

**Q: Should I use the whole "Fight" repository?**  
**A:** Depends on the sub-project:
   - **Aggro**: Definitely.
   - **Tools**: Customize and build your own tools. You’re encouraged to adapt or cherry-pick ideas from this project.
   - **Others**: Not needed.

**Q: What are the limitations of "Aggro" and "Tools"?**  
**A:** Known limitations include:
   - Static imports (`import static ...`) and project "star imports" (`import tools.collections.*`) are not supported.
   - All classes end up in a single file: two tool classes cannot have the same simple name, even in different packages.
   - A class with an underscore in its name is a main class: it cannot be imported.
   - JavaParser 3.25 is used to analyze the sources: syntax newer than Java 18 may be rejected (except `_` as an unnamed variable, which is accepted).
   - Avoid dependency clutter in your API as Aggro imports recursively. This is why:
     - `Scan` retrieves only Java types; `ScanL` retrieves `L`, `ScanLs` retrieves `Ls`, and so on. If `Scan` could retrieve everything, it would need to import everything.
     - `MapLs` maps `Ls` from/to `L`. If `Ls` had a `mappedToL()` method, it would also have `mappedToLl()`, `mappedToLd()`, etc. It would need to import everything for the same reason.

**Q: Can I use multiple classes in my project?**  
**A:** Yes, all classes in the current class hierarchy are imported except those with an underscore in their name (except the main class). So for instance if you take part in an IsoContest challenge, you can prepare a package with `ISO_1.java`, `ISO_2.java`, `ISO_3.java`...

**Q: Is the codebase stable?**  
**A:** `Aggro` is production-ready. `Tools` is evolving; it may have bugs, missing features, and recent ideas that could change. Treat it as a reference to create your own toolset.

**Q: How can I configure Aggro?**  
**A:** Use the `aggro.properties` file (every key is optional). To support an additional competition site, create a `Platform` subclass in the `plugins` package and add it to the `PLUGINS` list of `Platform`.

**Q: How do I check that a change in Aggro or Tools breaks nothing?**  
**A:** Run `./aggro.sh --check` in the Aggro directory (or run `AggroCheck` from Eclipse, in `Aggro/src/test/java`). For each example of Tools_Test whose name matches a plugin (`CGS_Foo`, `ISO_Bar`...), it checks that:
   - the aggregated source compiles;
   - if an input file `Foo.txt` exists, the aggregated program prints exactly what the original program prints;
   - this output matches the expected output file `Foo.out`. When this file is missing, it is created from the original program output: check it, then commit it.

An optional argument filters the examples by path, e.g. `./aggro.sh --check tooltests/bfs/`.
