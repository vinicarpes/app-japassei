package br.com.vinicarpes.home.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.vinicarpes.home.components.NextExamComponent

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeState,
) {
    Column(modifier = modifier) {
        NextExamComponent(examInfo = state.examInfo)
    }
}
