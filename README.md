# iths-word-counter
Chips och cola
Base projects for a workshop on Scrum and backlog prioritization. The code is intentionally naive so teams can improve it through the backlog items.

Folders:
- `java/`
- `javascript/`
- `python/`
- `csharp/`

Files:
- README.md

Current behavior (all languages):
- Reads text from CLI args or stdin.
- Splits words using a single space.
- Counts total words and unique words (case-sensitive, punctuation preserved).

Known gaps (to match backlog work):
- Case-insensitive comparisons are not implemented.
- Punctuation is not removed.
- Multiple spaces and empty input are not handled correctly.
- Sorting and frequency per word are not implemented.
- Tests and error handling are not implemented.

## Backlog items (English)

- Ignore case (uppercase/lowercase)
- Ignore punctuation
- Sort words alphabetically
- Show frequency per word
- Handle empty input
- Handle multiple spaces
- Add unit tests
- Add error handling
- Trim leading/trailing whitespace before processing
- Skip empty tokens when counting
- Print a blank line between input handling and output
- Add a sample input/output section to each language README
- Rename variables for clarity (text -> inputText, words -> tokens)
- Add a CLI example using stdin in each README


## Definition of Done (DoD)

- Program runs from CLI and accepts stdin or args.
- Produces correct output for the agreed rules (case handling, punctuation, whitespace).
- Handles empty input without crashing.
- No obvious errors or stack traces on invalid input.
- Unit test skeleton exists and tests for core behavior are implemented.
- All tests pass locally.
- Code is readable and consistent (naming, formatting).
- Each backlog item is delivered as its own commit.

## Branching and commits (workshop flow)

Create a team branch and commit each backlog item separately.

Create a branch:
```bash
git checkout -b team/<teamname>
```

Commit each backlog item:
```bash
git status
git add .
git commit -m "Backlog: <item>"
```

Push the branch:
```bash
git push -u origin team/<teamname>
```

## Run examples

Java:
```bash
cd java
javac -d out src/Main.java
java -cp out Main "Hello world hello"
# or
echo "Hello   world" | java -cp out Main
```

JavaScript:
```bash
cd javascript
node index.js "Hello world hello"
# or
echo "Hello   world" | node index.js
```

Python:
```bash
cd python
python3 main.py "Hello world hello"
# or
echo "Hello   world" | python3 main.py
```

C#:
```bash
cd csharp
dotnet run -- "Hello world hello"
# or
echo "Hello   world" | dotnet run
```


## Running tests

Java:
```bash
cd java
javac -d out src/Main.java tests/MainTest.java
java -ea -cp out MainTest
```

JavaScript:
```bash
cd javascript
node --test
```

Python:
```bash
cd python
python3 -m unittest discover -s tests
```

C#:
```bash
cd csharp
dotnet run --project tests
```
