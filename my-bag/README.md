# Моя сумка

Приложение для управления списком покупок.

# Документация

1. [Основные функции](docs/analysis/base-functions.md)
2. [Целевая аудитория](docs/analysis/target-audience.md)
3. [Границы MVP](docs/analysis/mvp-scope.md)
4. [Основные сущности](docs/analysis/entities.md)
5. [Эскиз интерфейса](docs/analysis/interface.md)
6. [Эскиз архитектуры](docs/architecture/architecture.md)

# Сборка и запуск

## Локальная сборка

Сборка всего проекта (все вложенные сборки composite-проекта):

```
gradlew.bat buildAll
```

Сборка исполняемого дистрибутива приложения my-bag:app (создаёт `my-bag/app/build/install/app/`):

```
gradlew.bat :my-bag:app:installDist
```

Локальный запуск приложения:

```
my-bag\app\build\install\app\bin\app.bat
```

## Docker (prebuilt)

Образ упаковывает **готовый локальный дистрибутив**, поэтому перед сборкой образа обязателен шаг локальной сборки:

```
gradlew.bat :my-bag:app:installDist
docker build -t edu-kotlin-pro -f deploy/Dockerfile .
docker run --rm edu-kotlin-pro
```

Через docker compose (`deploy/docker-compose.yml`, сервис `app`).
Есть возможность подставить адрес корпоративного реестра образов, берётся из `local.properties` (ключ `DOCKER_REGISTRY`),
пример DOCKER_REGISTRY=docker-proxy.xxx.ru

```
gradlew.bat :my-bag:app:installDist
docker compose --env-file local.properties -f deploy/docker-compose.yml build
docker compose --env-file local.properties -f deploy/docker-compose.yml run --rm app
```

Ожидаемый вывод:

```
Hello, Kotlin, it’s 2026-12-01T19:02:36.677081872 now!
```

Dockerfile упаковывает prebuilt-дистрибутив из `my-bag/app/build/install/app/`.



