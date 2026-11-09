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


## Progress

### Done
**Setup**
- [x] Spring Boot, JPA/Hibernate, H2, Lombok, Validation (Maven)
- [x] H2 pinned to `2.3.232` (2.4.240 breaks the enum check constraints)

**Entities**
- [x] `Monster` (name, description, rank) + `MonsterRepository` + repository tests

**Rich types**
- [x] `MonsterName` + converter + tests
- [x] `MonsterDescription` + converter + tests

**Enums** (stored as a single character via `@Converter(autoApply = true)`, no `@Enumerated`)
- [x] `RankEnum` (F, E, D, C, B, A, S) + converter + tests, used in `Monster`
- [x] `HunterClassEnum` (DPS=D, TANK=T, SUPPORT=S) + converter + tests
- [x] `HunterStatusEnum` (ACTIVE=A, INJURED=I, RETIRED=R, DECEASED=D) + converter + tests
- [x] `DepartmentEnum` (REGISTRATION=R, GATE_SURVEILLANCE=G, RAID_COORDINATION=C) + converter + tests
- [x] `RaidStatusEnum` (PLANNED=P, IN_PROGRESS=I, COMPLETED=C, FAILED=F) + converter + tests
- [x] `DataQualityException` with factory method `forUnknownEnumValue`

### Backlog
**Entities**
- [ ] `Hunter` entity + repository + tests
- [ ] `Raid` entity + repository + tests

**Enums**
- [ ] Use `HunterClassEnum` in an entity
- [ ] Use `HunterStatusEnum` in an entity
- [ ] Use `DepartmentEnum` in an entity
- [ ] Use `RaidStatusEnum` in an entity
- [ ] Converter tests: cover all values + null + unknown value (`DataQualityException`)

**Cleanup**
- [ ] `Monster`: rename `Id` to `id`
- [ ] Rename `MAX_LENGHT` to `MAX_LENGTH`
- [ ] Rename package `persistance` to `persistence`
- [ ] Remove unused imports (Ctrl+Alt+O)
- [ ] Rename test methods `can_converter_to_...` to `can_convert_to_...`
