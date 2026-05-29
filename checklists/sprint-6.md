# Чек-лист самопроверки – Экран поиска (MVVM + Compose)

## Состояния экрана (SearchState)

- [ ] Создан sealed class `SearchState` с состояниями:
    - [ ] `Initial` – первоначальное состояние
    - [ ] `Searching` – состояние во время выполнения поиска
    - [ ] `Success(foundList: List<Track>)` – состояние при успешном завершении поиска
    - [ ] `Fail(error: String)` – состояние при ошибке

## SearchViewModel

- [ ] `SearchViewModel` наследуется от `ViewModel`
- [ ] В `SearchViewModel` есть `_searchScreenState: MutableStateFlow<SearchState>`
- [ ] `searchScreenState` экспортируется как `StateFlow` (через `asStateFlow()`)
- [ ] Реализована функция `search(whatSearch: String)`:
    - [ ] При запуске обновляет состояние на `Searching`
    - [ ] Вызывает `tracksRepository.searchTracks()`
    - [ ] При успехе обновляет состояние на `Success`
    - [ ] При ошибке (IOException) обновляет состояние на `Fail`
- [ ] В `companion object` реализован метод `getViewModelFactory()`, создающий ViewModel

## Creator (DI)

- [ ] Создан объект `Creator` с функцией `getTracksRepository()`
- [ ] `getTracksRepository()` возвращает `TracksRepositoryImpl(RetrofitNetworkClient(Storage()))`

## SearchScreen (UI)

- [ ] `SearchScreen` принимает параметры `modifier: Modifier` и `viewModel: SearchViewModel`
- [ ] Получение состояния через `val screenState by viewModel.searchScreenState.collectAsState()`
- [ ] Создан стейт для текста поиска: `var text by remember { mutableStateOf("") }`
- [ ] `OutlinedTextField` привязан к `text`
- [ ] В `leadingIcon` добавлена кликабельная иконка поиска (`Icons.Filled.Search`)
- [ ] При нажатии на иконку вызывается `viewModel.search(text)`

## Обработка состояний в UI

- [ ] **Initial**: отображается `Box` с текстом "Введите строку для поиска" по центру экрана
- [ ] **Searching**: отображается `CircularProgressIndicator` по центру экрана
- [ ] **Success**: отображается `LazyColumn` со списком треков
    - [ ] Для каждого трека вызывается `TrackListItem`
    - [ ] Между элементами есть `HorizontalDivider`
- [ ] **Fail**: отображается `Box` с текстом ошибки красным цветом по центру экрана

## TrackListItem

- [ ] Функция принимает параметр `track: Track`
- [ ] Используется `Row` для горизонтального расположения элементов
- [ ] `Image` с иконкой `ic_music` (из `res/drawable`)
- [ ] `Column` с названием трека (`Text`) – жирный шрифт
- [ ] `Column` с именем исполнителя (`Text`) – обычный шрифт
- [ ] `Column` с длительностью трека (`Text`) – `track.trackTime`

## Подключение в MainActivity

- [ ] В `MainActivity` создан `searchViewModel` через `by viewModels<SearchViewModel> { SearchViewModel.getViewModelFactory() }`
- [ ] В `setContent` используется `Scaffold` с `innerPadding`
- [ ] `SearchScreen` вызывается с `modifier = Modifier.padding(innerPadding)` и `viewModel = searchViewModel`

## Общая проверка

- [ ] Приложение компилируется без ошибок
- [ ] При вводе текста и нажатии на иконку поиска выполняется поиск
- [ ] Во время поиска отображается прогресс-индикатор
- [ ] Результаты поиска отображаются в списке
- [ ] При ошибке отображается сообщение об ошибке
- [ ] Иконка `ic_music.png` добавлена в `res/drawable`

---