package ru.example.gametimeapp.comon.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Слушает разовые события из ViewModel и запускает нужное действие на экране
 * Дата создания: 10.12.2026
 *
 * @param flow поток event
 * @param key1 первй ключ
 * @param key2 второй ключ
 * @param onEvent действие при появлении нового event
 */

@Composable
fun <T> ObserveAsEvents(
    flow: Flow<T>,
    key1: Any? = null,
    key2: Any? = null,
    onEvent: (T) -> Unit
) {
    //проверяем активен ли экран
    val lifecycleOwner = LocalLifecycleOwner.current
    //запуск корутины для прослушивании событий если хотябы один ключ измениться корутина перезапустится
    LaunchedEffect(lifecycleOwner.lifecycle, key1, key2, flow) {
        //следит за состоянием экрана
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            // выполняется обработку на главном потоке Android
            withContext(Dispatchers.Main.immediate){
                //получает событие из flow каждое полученное значение передается в onEvent
                flow.collect(onEvent)
            }
        }
    }
}