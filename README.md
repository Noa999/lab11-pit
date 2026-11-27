# Лаб 11 — Mutation testing (PIT)

- Овог нэр: Номунзаяа
- Оюутны код: B232270804
- Хичээл: F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)

## Орчин

```
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)
Apache Maven 3.9.12
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.33.2-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## Эхний хэмжилт (Starter)

| Хэмжүүр | Үр дүн | Файл |
|---|---|---|
| JaCoCo Line coverage | 25/25 (100%) | results/jacoco-start.csv |
| JaCoCo Branch coverage | 38/41 | results/jacoco-start.csv |
| PIT Mutation coverage | Generated 63, Killed 17 (27%) | results/pit-start.txt |
| PIT Test strength | 27% (no coverage 0) | results/pit-start.txt |

![JaCoCo](results/jacoco-start.png)
![PIT](results/pit-start.png)

**Ажиглалт.** Line coverage 100% нь тест бүх мөрийг *ажиллуулсныг* л хэлдэг, үр дүнг *шалгасныг* хэлдэггүй. PIT 63 мутантаас ердөө 17-г нь устгасан (27%), үлдсэн 46 нь амьд, учир нь тестүүд assertNotNull болон "муж дотор байна уу" гэсэн сул шалгалт хийдэг тул код буруу утга буцаасан ч унадаггүй. Хамралт "код ажилласан уу" гэдгийг, mutation score "тест алдааг барьж чадах уу" гэдгийг хэмждэг.

## A. Амьд мутантуудын ангилал (46)

Бүтэн жагсаалт: results/pit-start-survivors.txt

| Мөр | Мутаци (PIT) | Тоо | Ангилал | Үндэслэл | Арга хэмжээ |
|---|---|---|---|---|---|
| 20 | changed conditional boundary (score < 0 → <= 0, score > 100 → >= 100) | 2 | Тест дутуу | 0 ба 100 нь хүчинтэй оноо тул мутант энд exception шидэж зан төлөвийг өөрчилдөг; тест зөвхөн -1, 101-ийг шалгадаг. | B2: letterGrade(0), letterGrade(100) |
| 23 | changed boundary (>= 90 → > 90); replaced return "A" with ""; removed conditional (ORDER_IF, ORDER_ELSE) | 4 | Тест дутуу | assertNotNull нь "" эсвэл буруу үсгийг ялгадаггүй, 90 заагийг тест огт шалгадаггүй. | B1: assertEquals("A", ...); B2: 90 ба 89.99 |
| 24 | ижил (>= 80, "B") | 4 | Тест дутуу | Мөр 23-тай ижил шалтгаан: утга шалгаагүй, 80 зааг шалгаагүй. | B1 + B2: 80 ба 79.99 |
| 25 | ижил (>= 70, "C") | 4 | Тест дутуу | Мөр 23-тай ижил шалтгаан. | B1 + B2: 70 ба 69.99 |
| 26 | ижил (>= 60, "D") | 4 | Тест дутуу | Мөр 23-тай ижил шалтгаан. | B1 + B2: 60 ба 59.99 |
| 27 | replaced return "F" with "" | 1 | Тест дутуу | assertNotNull("") хангагддаг, "F" гэдгийг шалгадаггүй. | B1: assertEquals("F", ...) |
| 36 | Changed switch default to be first case | 1 | Тест дутуу | F дүнд default-ын оронд өөр салаа ажиллахад голч 4.0 болж мужид үлддэг тул сул тест барьдаггүй. | B1: assertEquals(0.0, gpa({40})) |
| 38 | Replaced double addition with subtraction (case "B") | 1 | Тест дутуу | +3 нь -3 болбол голч өөрчлөгдөх ч 0..4 мужид үлддэг. | B1: яг голчийн утга |
| 40 | Replaced double addition with subtraction (case "D") | 1 | Тест дутуу | +1 нь -1 болбол голч өөрчлөгдөх ч мужид үлддэг. | B1: яг голчийн утга |
| 44 | replaced double return with 0.0 | 1 | Тест дутуу | 0.0 нь 0..4 мужид орно, яг утга шалгадаггүй. | B1: assertEquals(3.5, ...) |
| 48 | changed boundary (gpa < 0 → <= 0, credits < 0 → <= 0); removed conditional | 3 | Тест дутуу | gpa=0 ба credits=0 нь хүчинтэй оролт, мутант тэдгээрт exception шиднэ; сөрөг голчтой тест байхгүй. | B2: gpa 0, credits 0, gpa -0.1 |
| 51 | removed conditional EQUAL_IF / EQUAL_ELSE (hasViolation) | 2 | Тест дутуу | Зөрчилтэй/зөрчилгүй үед үр дүн өөр байх ёстой, гэтэл тест 0..100 мужийг л шалгадаг. | B1: зөрчилтэй бол яг 0, зөрчилгүй бол яг 100 |
| 52 | boundary x2 (gpa >= 3.8, credits >= 15); return 100 → 0; removed conditional x4 | 7 | Тест дутуу | 100 гэсэн утга шалгагдаагүй, 3.8 ба 15 заагийн тест байхгүй. | B1: assertEquals(100, ...); B2: 3.8/15 заагууд |
| 53 | ижил (gpa >= 3.4, credits >= 12, return 70) | 7 | Тест дутуу | Мөр 52-той ижил шалтгаан. | B1 + B2: 3.4/12 заагууд |
| 54 | boundary (gpa >= 3.0); return 50 → 0; removed conditional x2 | 4 | Тест дутуу | 50 гэсэн утга шалгагдаагүй, 3.0 заагийн тест байхгүй. | B1 + B2: 3.0 заагууд |

Equivalent мутант олдсонгүй: 46 мутант бүр ямар нэг хүчинтэй оролтод зан төлөвийг өөрчилдөг тул бүгд "Тест дутуу".

## B. Тестүүдийг хүчтэй болгох

| Хэмжилт | Generated | Killed | Mutation score | Test strength | Файл |
|---|---|---|---|---|---|
| Starter | 63 | 17 | 27% | 27% | results/pit-start.txt |
| B1 (яг утгын assertion) | 63 | 45 | 71% | 71% | results/pit-B1.txt |

**B1.** assertNotNull болон "муж дотор байна уу" гэсэн шалгалтуудыг letterGrade, gpa, scholarship-ийн ЯГ утгын assertEquals болгосон (жишээ нь letterGrade(95) нь "A", gpa({95, 85}) нь 3.5, scholarship(3.9, 16, false) нь 100). Үр дүнд 28 мутант нэмж устсан (17 → 45). Үлдсэн 18 амьд мутантын жагсаалт: results/pit-B1-survivors.txt. B2-т зааг утгын тест нэмнэ.

**B2.** Зааг утгын 14 тест нэмсэн: letterGrade-ийн 0, 100, 90/89.99, 80/79.99, 70/69.99, 60/59.99; gpa-гийн бүх үсгэн дүн (A=4, B=3, C=2, D=1, F=0) ба дундаж; scholarship-ийн оролтын хязгаар (gpa 0 ба 4, credits 0, сөрөг gpa), сахилгын зөрчил, мөн 3.8/15, 3.4/12, 3.0 заагууд. `&&` нөхцөл бүрийг тус тусад нь шалгахын тулд нэг нөхцөл нь хангагдаж, нөгөө нь дөнгөж дутаж байгаа оролтыг (жишээ нь 3.9/14, 3.7/15) оруулсан. Үр дүнд үлдсэн 18 мутант бүгд устсан.

### Гурван хэмжилтийн явц

| Хэмжилт | Тест | Generated | Killed | Mutation score | Test strength | Файл |
|---|---|---|---|---|---|---|
| Starter | 6 | 63 | 17 | 27% | 27% | results/pit-start.txt |
| B1 (яг утгын assertion) | 6 | 63 | 45 | 71% | 71% | results/pit-B1.txt |
| B2 (зааг утгын тест) | 20 | 63 | 63 | 100% | 100% | results/pit-B2.txt |

Эцсийн Mutation Coverage 100% (зорилт ≥ 85%), амьд мутант 0 тул equivalent гэж үндэслэх мутант үлдсэнгүй.

## C. Гар мутант

**Өөрчлөлт.** ScholarshipCalculator.scholarship() дотор `gpa >= 3.8` нөхцөлийг `gpa > 3.8` болгож гараар өөрчилсөн.

**Унасан тест.** scholarship_boundary_gpa38_credits15_gives100 (мөр 141)

**Алдааны мөр.** expected: <100> but was: <70>

**Тайлбар.** gpa = 3.8, credits = 15 нь заагийн утга тул 100% тэтгэлэг авах ёстой. Мутант үүнийг 70 болгосон тул B2-ийн зааг тест үүнийг барьж чадсан. Бүтэн гаралт: results/mvn-test-manual-mutant.txt.

**Equivalent мутант.** scholarship() функцийн эхэнд if (false) { return -1; } блок нэмсэн. Нөхцөл үргэлж худал тул энэ блок хэзээ ч ажиллахгүй, тиймээс ямар ч оролтод гаралт өөрчлөгдөхгүй. Тиймээс ямар ч тест энэ өөрчлөлтийг илрүүлж чадахгүй, мутантыг устгах тест барих шаардлагагүй.
