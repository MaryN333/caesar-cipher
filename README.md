# Caesar Cipher — Console Application

This is a Java console application that implements the classic **Caesar Cipher**.
The program supports interactive mode and command-line arguments.

## Features

- **Encode** text using Caesar cipher
- **Decode** text back
- **Bruteforce** mode, which tries all keys and selects the most natural result
- **Analyze** mode (planned, placeholder implemented)
- Works with input/output files in the [`/text`](text/) directory


---

## Project Structure
```markdown
src/
└─ main/
├─ java/
│   └─ cz/wz/marysidy/caesar/
│        ├─ console/ (ConsoleRunner, Mode, Question)
│        ├─ app/ (Application)
│        ├─ controller/ (MainController, ActionsController)
│        ├─ model/ (Result, ResultCode)
│        ├─ repository/ (FileRepository)
│        ├─ service/ (encode/decode/bruteforce/analyze)
│        ├─ util/ (Alphabet)
│        └─ exception/ (CaesarException)
└─ resources/
text/
└─ (input/output files)
pom.xml
```
---
## Clickable links:

### Console / CLI
- [ConsoleRunner](src/main/java/cz/wz/marysidy/caesar/console/ConsoleRunner.java)
- [Mode](src/main/java/cz/wz/marysidy/caesar/console/Mode.java)
- [Question](src/main/java/cz/wz/marysidy/caesar/console/Question.java)

### Application layer
- [Application](src/main/java/cz/wz/marysidy/caesar/app/Application.java)

### Controllers
- [MainController](src/main/java/cz/wz/marysidy/caesar/controller/MainController.java)
- [ActionsController](src/main/java/cz/wz/marysidy/caesar/controller/ActionsController.java)

### Repository
- [FileRepository](src/main/java/cz/wz/marysidy/caesar/repository/FileRepository.java)

### Services
- [EncoderService](src/main/java/cz/wz/marysidy/caesar/service/EncoderService.java)
- [DecoderService](src/main/java/cz/wz/marysidy/caesar/service/DecoderService.java)
- [BruteForceService](src/main/java/cz/wz/marysidy/caesar/service/BruteForceService.java)
- [AnalyzeService](src/main/java/cz/wz/marysidy/caesar/service/AnalyzeService.java)

### Utilities / Models
- [Alphabet](src/main/java/cz/wz/marysidy/caesar/util/Alphabet.java)
- [Result](src/main/java/cz/wz/marysidy/caesar/model/Result.java)
- [ResultCode](src/main/java/cz/wz/marysidy/caesar/model/ResultCode.java)

### Exceptions
- [CaesarException](src/main/java/cz/wz/marysidy/caesar/exception/CaesarException.java)
---
## Running the Application

### ▶ Run from IDE (IntelliJ IDEA)
Start the class:
```markdown
cz.wz.marysidy.caesar.console.ConsoleRunner
```

If no arguments are provided, the application switches to **interactive mode**.

---

## Interactive Mode

Example:

Please select mode:
1. Encode
2. Decode
3. Brute force
4. Analyze (under construction)

Then the program asks for parameters (source file, destination file, key).

---

## Command-Line Usage

You can run the program via Maven without building JAR:

```bash
mvn -q exec:java -Dexec.mainClass="cz.wz.marysidy.caesar.console.ConsoleRunner"
```

Or pass arguments directly:
```markdown
encode <source> <destination> <key>
decode <source> <destination> <key>
bruteforce <source> <destination>
analyze <source> <dictionary> <destination>
```
Examples

Encode:
```markdown
decode encoded.txt decoded.txt 3
```

Decode:
```markdown
decode encoded.txt decoded.txt 3
```
Bruteforce:
```markdown
bruteforce encoded.txt result.txt
```

---

## Modes Description
🔐 Encode

Encrypts text using Caesar cipher.
Spaces are replaced with pseudo-space characters to increase difficulty.

🔓 Decode

Restores original text using the given key.

🔍 Bruteforce

Tries all keys and selects the result that:

- contains more spaces

- contains common words

- looks more natural overall


  📊 Analyze

  Placeholder mode. Planned for dictionary-based text analysis.

---
## Text Files Directory

All relative paths are resolved inside:
```markdown
project_root/text/
```
If you pass just a filename (e.g., input.txt), the app automatically looks inside /text.

Absolute paths are also supported.

---
## Requirements
-  Java 17 or higher
- Maven 3+
---
## Project Status
- Encode — ✔ completed

- Decode — ✔ completed

- Bruteforce — ✔ completed

- Analyze — 🚧 placeholder

- Safe temp-file processing — ✔ implemented
