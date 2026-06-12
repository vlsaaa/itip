# Лабораторная 2 — Gradle

**Пошаговый запуск на занятии:** [ЗАПУСК.md](ЗАПУСК.md)

## Состав проекта

| Часть | Назначение |
|-------|------------|
| `src/main/java` | `org.example.Main` |
| `string-utils/` | Модуль `StringProcessor` (Commons Lang3) |
| `buildSrc/` | Кастомные задачи `PrintInfoTask`, `GenerateBuildInfoTask` |

## Запуск

```bat
cd lab02-gradle
gradlew.bat printInfo
gradlew.bat clean build
gradlew.bat run
gradlew.bat shadowJar
java -jar build\libs\gradle-lab-1.0-SNAPSHOT-all.jar
```
