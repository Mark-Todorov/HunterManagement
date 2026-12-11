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
## How to implement … (workflow cheat sheet)

General rules for everything below:
- Test folders mirror the main folders (same package).
- Use a column name that is not an SQL keyword (e.g. `skill_rank`, not `rank`).
- After every new type/field: run **all** tests and read the generated `create table …` (set `showSql = true` once).
- Create new classes as **new files**. Shift+F6 *renames* everywhere, it does not copy.

### 1. Enum (stored as one character)
| Step | What | Example |
|---|---|---|
| 1 | Enum in `domain/enums/` | `RankEnum.java`, `SkillCategoryEnum.java` |
| 2 | Converter in `persistence/converters/`: `@Converter(autoApply = true)`, `AttributeConverter<XEnum, Character>`, switch with `case null -> null`, lowercase accepted, `default -> throw DataQualityException.forUnknownEnumValue(...)` | `RankEnumConverter.java`, `SkillCategoryEnumConverter.java` |
| 3 | Converter test in `test/.../persistence/converters/` | `RankEnumConverterTest.java`, `SkillCategoryEnumConverterTest.java` |
| 4 | Field in the entity: `@NotNull` + `@Column(name = "...", nullable = false)`, **no `@Enumerated`** | `Skill.java` (`category`, `rank`), `Monster.java` (`rank`) |
| 5 | Add the value to every builder in the repository test + a `cannot_save_with_null_...` test | `SkillRepositoryTest.java` |
| ✔ | Log shows `char(1) ... check (... in ('A','B',...))` | |

Never use ORDINAL (reordering breaks data) or STRING (wastes space).

### 2. Rich type (one value with rules)
| Step | What | Example |
|---|---|---|
| 1 | Record in `domain/richtypes/<common or entity>/`: `record X(String value) implements SingleValue<String>`, `MAX_LENGTH` constant, `value = ensureWithinMaxLength(value, MAX_LENGTH);` | `Name.java`, `Description.java`, `FirstName.java` |
| 2 | Rich-type test: valid, null, blank, too long (`MAX_LENGTH + 1`) | `NameTest.java`, `DescriptionTest.java`, `FirstNameTest.java` |
| 3 | Converter (one-liner): `@Converter(autoApply = true)`, `extends AbstractSingleValueConverter<X, String>`, `super(X::new)`. **Exactly one converter per type.** No converter test needed (covered by `AbstractSingleValueConverterTest.java`) | `NameConverter.java`, `DescriptionConverter.java` |
| 4 | Field in the entity: `@Column(name = "...", length = X.MAX_LENGTH)`, plus `@NotNull` + `nullable = false` if required. **Never forget `length`**, or you get `varchar(255)` | `Skill.java` (`name`, `description`) |
| 5 | Repository test: add to builders + `cannot_save_with_null_...` (required) or `can_save_with_null_...` (optional) | `SkillRepositoryTest.java` |

Checks live in `foundation/Ensurer.java`. If you need a new kind of check (e.g. a number range), add it there once and test it.
Reuse a rich type if the rules are identical (e.g. `Name` for Monster and Skill). Create separate ones if the meaning differs (e.g. `FirstName` / `LastName`, so they can't be mixed up).

### 3. Entity
| Step | What | Example |
|---|---|---|
| 1 | Class in `domain/`: `@NoArgsConstructor @AllArgsConstructor @Builder @Setter @Getter`, `@Entity`, `@Table(name = "plural_name")`, `@Id @GeneratedValue private Long id;` | `Skill.java`, `Monster.java` |
| 2 | Add attributes using sections 1, 2 and 4 | `Skill.java` |
| 3 | Repository in `persistence/`: `@Repository interface XRepository extends JpaRepository<X, Long>` | `SkillRepository.java` |
| 4 | Finder methods use the **exact field name**: `findAllBy<FieldName>Like(...)`. A wrong name makes Spring fail at startup and turns **all** repository tests red | `SkillRepository.java`, `PersonRepository.java` (`findAllByFirstNameLike`) |
| 5 | Repository test in `test/.../persistence/` with `@DataJpaTest(showSql = false)`: `canSaveAndReRead` (use `saveAndFlush`), one `cannot_save_with_null_...` per required field, one `can_save_with_null_...` per optional field, one test per finder | `SkillRepositoryTest.java` |
| 6 | Update the UML + the Progress section in this README | `HunterManagment.puml` |

### 4. Value object (several values that belong together, no ID)
*First example: `GeoLocation` (`domain/valueobjects/GeoLocation.java`), will be used by `Dungeon`.*

**a) A single value object, embedded in the entity's table**
| Step | What |
|---|---|
| 1 | Rich types for its parts (section 2), each with converter + test (e.g. `Street`, `ZipCode`, `City`, `Country` in `domain/richtypes/address/`) |
| 2 | Record in `domain/valueobjects/` with `@Embeddable`. Put `@Column(name = "...", length = X.MAX_LENGTH)` on each component. Constructor: `ensureNotNull(...)` for every required part |
| 3 | If the value object itself is optional in the entity, **don't** put `nullable = false` on its columns (the constructor guarantees completeness instead) |
| 4 | Value-object test in `test/.../domain/valueobjects/`: valid construction + a null part fails |
| 5 | Field in the entity: `private Address address;` (`@NotNull` only if required) |
| 6 | Repository test: add to the builder + `can_save_without_...` or `cannot_save_with_null_...` |
| ✔ | Log shows the parts as extra columns of the entity's table |

**b) A list of value objects pointing to another entity** (e.g. `HunterSkill` → `Skill`)
| Step | What |
|---|---|
| 1 | `@Embeddable` record. The entity reference gets `@ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, optional = false)` + `@JoinColumn(foreignKey = @ForeignKey(name = "FK_<table>_2_<other>"))` + `@NotNull`. **Never `CascadeType.ALL`** (it includes delete) |
| 2 | Field in the owning entity: `@Builder.Default` + `@ElementCollection` + `@CollectionTable(name = "...", foreignKey = @ForeignKey(name = "FK_..."))` + `@OrderColumn(name = "position")` (if ordered) + `List<@Valid X> xs = new ArrayList<>(n)`. **Without `@Builder.Default` the builder sets the list to null** |
| 3 | Convenience methods `addX(...)` that return `this` |
| 4 | Repository test: save with elements, re-read, check the log for the separate table, **named** foreign keys (unnamed ones cost points!) and `NOT NULL` on the reference |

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
- [x] `Money` (BigDecimal, must be positive) + converter + tests, new check `ensurePositive` in `Ensurer` + tests
- [x] `Longitude` [-180, 180] and `Latitude` [-90, 90] + converters + tests, new check `ensureWithinRange` in `Ensurer` + tests

**Enums** (stored as a single character via `@Converter(autoApply = true)`, no `@Enumerated`)
- [x] `RankEnum` (F, E, D, C, B, A, S) + converter + tests, used in `Monster`
- [x] `HunterClassEnum` (DPS=D, TANK=T, SUPPORT=S) + converter + tests
- [x] `HunterStatusEnum` (ACTIVE=A, INJURED=I, RETIRED=R, DECEASED=D) + converter + tests
- [x] `DepartmentEnum` (REGISTRATION=R, GATE_SURVEILLANCE=G, RAID_COORDINATION=C) + converter + tests
- [x] `RaidStatusEnum` (PLANNED=P, IN_PROGRESS=I, COMPLETED=C, FAILED=F) + converter + tests
- [x] `ItemCategoryEnum` (WEAPON=W, ARMOR=A, CONSUMABLE=C, MAGIC_STONE=M) + converter + tests
- [x] `ItemConditionEnum` (NEW=N, USED=U, DAMAGED=D, BROKEN=B) + converter + tests
- [x] `SkillMasteryEnum` (NOVICE=N, ADVANCED=A, EXPERT=E, MASTER=M) + converter + tests
- [x] `GateTypeEnum` (NORMAL=N, RED_GATE=R, DOUBLE_DUNGEON=D, MAZE=M) + converter + tests
- [x] `DungeonStatusEnum` (OPEN=O, CLOSED=C, CLEARED=L, BREAK=B) + converter + tests (CLEARED=L because C is already CLOSED)
- [x] `DataQualityException` with factory method `forUnknownEnumValue`
- [x] Converter tests cover all values (upper + lowercase) + null + unknown value (`DataQualityException`)

**Value objects**
- [x] `GeoLocation` (longitude, latitude) as `@Embeddable` record + tests

### Backlog
**Entities**
- [ ] `Hunter` entity + repository + tests
- [ ] `Raid` entity + repository + tests
- [ ] `Dungeon` entity + repository + tests (use `GeoLocation`, `GateTypeEnum`, `DungeonStatusEnum`)

**Enums**
- [ ] Use `HunterClassEnum` in an entity
- [ ] Use `HunterStatusEnum` in an entity
- [ ] Use `DepartmentEnum` in an entity
- [ ] Use `RaidStatusEnum` in an entity
