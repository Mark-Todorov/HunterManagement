# HunterManagement
Pos-Project by Rupayan Saha and Mark Todorov
## Requirements
- **JDK 25**
- **IntelliJ IDEA** (with the Lombok plugin enabled – probably bundled by default)
- We use IntelliJ's bundled Maven(3)

## Clone Project
```bash
git clone https://github.com/Mark-Todorov/HunterManagement.git
```
Or in IntelliJ: **File → New → Project from Version Control…** and paste the repository URL.

## Open and set up in IntelliJ
1. **File → Open…** → select the `HunterManagement` folder (the one containing `pom.xml`) → *Open as Project*.
2. If asked, click **Trust Project** and **Load Maven Project**.
3. **File → Project Structure → Project**
    - SDK: **25**
    - Language level: same as `<java.version>` in `pom.xml`
4. **Settings → Build, Execution, Deployment → Build Tools → Maven**
    - Maven home path: **Bundled (Maven 3)**
      (the wrapper's newer Maven version can crash IntelliJ's Maven import)
5. **Settings → Plugins** → make sure **Lombok** is enabled.
6. Open the **Maven** tool window → **Reload All Maven Projects**.

## Run the tests
- right-click `src/test/java` → **Run 'All Tests'**

All tests should be green. The console shows the generated SQL (`create table …`) – configured in `src/main/resources/application.yaml`.

## Project structure
```
src/main/java/at/rupymark/huntermanagement/
├── domain/        entities, rich types, enums
└── persistence/   repositories, converters
src/test/java/...  tests (same package structure)
```

## Commands that you should know
```bash
git pull          # EVERYTIME before you start working, please
git add .         # We shouldnt do it but yeah: "If you use git add ., I will find you"-Unger
git commit -m "Short description "
git push          #THINK twice before pushing, make sure everything is nice and correct
```