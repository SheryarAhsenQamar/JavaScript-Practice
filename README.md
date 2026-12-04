<<<<<<< HEAD
# Java Practice - VS Code Ready

This folder contains the Java source files extracted from the supplied NetBeans projects.

## What was changed
- Numbered the 76 standalone Java source files as `prog1.java` through `prog76.java`.
- Removed NetBeans/Maven `package` declarations so the files can be compiled individually from this folder.
- Renamed each top-level class to match its filename (`prog1`, `prog2`, etc.).
- Corrected only the syntax issues that prevented compilation:
  - `prog53.java`: corrected the malformed `111num1` expression to `num1`.
  - `prog61.java`: removed two extra closing braces after the class.
  - `prog74.java`: removed stray `4` and `5` characters after the final class brace.
  - Corrected malformed `java .util.Scanner` import spacing where present.
- Preserved the generated JUnit `AppTest.java` separately in `Original_Support`. It is not a standalone practice program and requires the JUnit dependency.

## Open in VS Code
1. Extract this ZIP file.
2. Open the `Java_Practice_VSCode` folder in VS Code (`File > Open Folder`).
3. Install the recommended **Extension Pack for Java** if VS Code asks.
4. Make sure a JDK is installed and available in the terminal (`java -version` and `javac -version`).

## Run one program
Open the VS Code terminal in this folder and run, for example:

```powershell
javac prog1.java
java prog1
```

For another file, replace `prog1` with its number, for example:

```powershell
javac prog25.java
java prog25
```

Each numbered file is an independent program/source file. Compile and run one at a time.

## Source mapping
See `PROGRAM_MAPPING.csv` to find the original NetBeans project and Java filename for each numbered file.

## Important
The original uploaded archive has not been modified. These are converted copies. Keep the original archive as a backup.
=======
# JavaScript-Practice
JavaScript practice programs, personal coursework, exercises, and coding experiments from beginner to advanced level.
>>>>>>> 7729749276069e0a781604d68d54c682577d798d
