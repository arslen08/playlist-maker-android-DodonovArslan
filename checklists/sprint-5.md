# Чек-лист самопроверки – Архитектура приложения (Clean Architecture)

## Структура проекта

- [ ] Проект разделён на пакеты: `data`, `domain`, `ui`, `creator`
- [ ] `MainActivity` перенесена в пакет `ui/activity` (или `ui/main`)
- [ ] В `AndroidManifest.xml` указан верный путь к `MainActivity`

## Слой Data

- [ ] Создан базовый класс `BaseResponse` с полем `resultCode`
- [ ] Создан `TrackDto` с полями `trackName`, `artistName`, `trackTimeMillis`
- [ ] Создан `TracksSearchRequest` с полем `expression`
- [ ] Создан `TracksSearchResponse`, наследующий `BaseResponse`, с полем `results`
- [ ] Создан `RetrofitNetworkClient`, реализующий `NetworkClient`
- [ ] `RetrofitNetworkClient.doRequest()` возвращает `TracksSearchResponse` с `resultCode = 200`
- [ ] Создана `Track` (domain-модель) с полями `trackName`, `artistName`, `trackTime`
- [ ] Создан `TracksRepositoryImpl`, реализующий `TracksRepository`
- [ ] В `TracksRepositoryImpl.searchTracks()` происходит конвертация `TrackDto` → `Track`
- [ ] Время трека форматируется из миллисекунд в формат `mm:ss`

## Слой Domain

- [ ] Создан интерфейс `NetworkClient` с методом `doRequest(dto: Any): BaseResponse`
- [ ] Создан интерфейс `TracksRepository` с методом `suspend fun searchTracks(expression: String): List<Track>`
- [ ] Репозиторий используется напрямую во ViewModel (без лишнего Interactor)

## Слой Creator (DI)

- [ ] Создан класс `Storage` со списком треков (эмуляция сервера)
- [ ] В `Storage` реализован метод `search(request: String): List<TrackDto>` с фильтрацией по названию трека
- [ ] Фильтрация работает с учётом регистра (через `lowercase()`)
- [ ] Создан объект `Creator` (или классы DI) для инициализации зависимостей
- [ ] `Creator` предоставляет экземпляр `TracksRepository` через `getTracksRepository()`

## Общие принципы

- [ ] Соблюдён принцип YAGNI (нет лишних классов/интерфейсов)
- [ ] Классы слоя Data не зависят от слоя Domain и UI
- [ ] Классы слоя Domain не зависят от слоя Data и UI
- [ ] Для эмуляции задержки ответа сервера используется `delay(1000)`

## Дополнительно (для самопроверки)

- [ ] Все импорты в классах корректны и не содержат ошибок
- [ ] Проект компилируется без ошибок после изменений
- [ ] Поиск по тестовым запросам (например, "Кино", "Ария") возвращает корректные результаты

---