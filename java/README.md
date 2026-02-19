# Java base

Files:
- `src/Main.java`

How to run:
```bash
javac -d out src/Main.java
java -cp out Main "Hello world hello"
# or
 echo "Hello   world" | java -cp out Main
```

Notes:
- The implementation is intentionally naive. See TODOs in `src/Main.java`.

Tests:
```bash
javac -d out src/Main.java tests/MainTest.java
java -ea -cp out MainTest
```
