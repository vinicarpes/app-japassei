package br.com.vinicarpes.home.ui

data class HomeState(
    val examInfo: ExamInfo,
)

data class ExamInfo(
    val date: String,
    val time: String,
    val city: String,
)
