# Чек-лист самопроверки – FloatingActionButton + ModalBottomSheet

## FloatingActionButton

- [ ] Создана compose-функция `FloatButtonExample`, принимающая `modifier: Modifier` и `callback: () -> Unit`
- [ ] Внутри функции используется `Box` с `modifier.fillMaxSize()`
- [ ] `FloatingActionButton` размещён внутри `Box`
- [ ] Для позиционирования кнопки использован `Modifier.align(Alignment.BottomEnd)` и `Modifier.padding(32.dp)`
- [ ] Кнопке заданы параметры:
    - [ ] `containerColor = Color.Gray` (или любой другой цвет)
    - [ ] `contentColor = Color.White`
    - [ ] `shape = CircleShape`
- [ ] Внутри кнопки размещена иконка `Icons.Filled.Add`
- [ ] `onClick` кнопки вызывает переданный `callback`
- [ ] Создана `@Preview`-функция для визуализации кнопки

## ModalBottomSheet

- [ ] Создана compose-функция `BottomSheetExample`, помеченная `@OptIn(ExperimentalMaterial3Api::class)`
- [ ] Функция принимает параметры:
    - [ ] `modifier: Modifier`
    - [ ] `isShowPanel: Boolean`
    - [ ] `onDismissRequest: () -> Unit`
    - [ ] `content: String` (или другой контент)
- [ ] Создано состояние `val sheetState = rememberModalBottomSheetState()`
- [ ] Панель отображается условно: `if (isShowPanel) { ModalBottomSheet(...) }`
- [ ] В параметры `ModalBottomSheet` переданы:
    - [ ] `onDismissRequest = onDismissRequest`
    - [ ] `sheetState = sheetState`
- [ ] Внутри панели есть `Column` с:
    - [ ] `Text` с переданным содержимым
    - [ ] `Icon` (например, `Icons.Default.Home`) с размером 32.dp
- [ ] Создана `@Preview`-функция для визуализации панели (с `isShowPanel = true`)

## Объединение кнопки и панели

- [ ] В `MainActivity` создан стейт `var showBottomSheet by remember { mutableStateOf(false) }`
- [ ] На экране размещена `FloatButtonExample`
- [ ] В `callback` кнопки установлено `showBottomSheet = true`
- [ ] На экране размещена `BottomSheetExample`
- [ ] В `onDismissRequest` панели установлено `showBottomSheet = false`
- [ ] Панели передан параметр `isShowPanel = showBottomSheet`

## Дополнительные проверки

- [ ] Приложение компилируется без ошибок
- [ ] При нажатии на `FloatingActionButton` появляется `ModalBottomSheet`
- [ ] При нажатии на область за пределами панели или свайпе вниз панель закрывается
- [ ] Панель можно открывать повторно после закрытия
- [ ] Код оформлен аккуратно, есть импорты всех необходимых компонентов

## Необходимые импорты

- [ ] `androidx.compose.material3.FloatingActionButton`
- [ ] `androidx.compose.material3.ModalBottomSheet`
- [ ] `androidx.compose.material3.rememberModalBottomSheetState`
- [ ] `androidx.compose.material3.ExperimentalMaterial3Api`
- [ ] `androidx.compose.foundation.layout.Box`
- [ ] `androidx.compose.foundation.layout.fillMaxSize`
- [ ] `androidx.compose.ui.Alignment`
- [ ] `androidx.compose.ui.Modifier`
- [ ] `androidx.compose.ui.unit.dp`
- [ ] `androidx.compose.material.icons.Icons`
- [ ] `androidx.compose.material.icons.filled.Add`
- [ ] `androidx.compose.material.icons.filled.Home`

---