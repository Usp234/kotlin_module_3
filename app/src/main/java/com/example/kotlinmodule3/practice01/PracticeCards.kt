package com.example.kotlinmodule3.practice01

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.kotlinmodule3.R

private data class PracticeCard(
    val title: String,
    val description: String,
    @field:DrawableRes val image: Int,
)

private val practiceCards = listOf(
    PracticeCard("Списки", "LazyColumn отображает карточки при прокрутке.", R.drawable.practice_list),
    PracticeCard("Тема Material 3", "Цвета, шрифт и скругления заданы в теме.", R.drawable.practice_theme),
    PracticeCard("Жизненный цикл", "События Activity видны в Logcat.", R.drawable.practice_lifecycle),
    PracticeCard("Состояние", "ViewModel сохраняет счётчик при повороте.", R.drawable.practice_state),
    PracticeCard("Навигация", "NavHost связывает экраны приложения.", R.drawable.practice_nav),
    PracticeCard("Адаптивная вёрстка", "Макет зависит от ширины окна.", R.drawable.practice_window),
    PracticeCard("Список задач", "Три задачи загружаются из локального JSON.", R.drawable.practice_todo),
    PracticeCard("Тестирование", "JUnit и Compose UI проверяют сценарии модуля.", R.drawable.practice_tests),
)

// Элементы добавляются в LazyColumn главного экрана в обеих компоновках.
internal fun LazyListScope.practiceCardItems() {
    items(practiceCards, key = { it.image }) { card ->
        PracticeCardItem(card)
    }
}

@Composable
private fun PracticeCardItem(card: PracticeCard) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(card.image),
                contentDescription = null,
                modifier = Modifier.size(58.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(card.title, style = MaterialTheme.typography.titleMedium)
                Text(card.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
