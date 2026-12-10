package com.example.zd5_1_trembach.data

object SpecialtyRepository {
    val specialty = listOf(
        Specialty(
            id = 1,
            title = "Программист",
            description = "Разработка ПО и мобильных приложений.",
            code = "09.02.07",
            duration = "3 года 10 мес.",
            qualification = "Программист",
        ),
        Specialty(
            id = 2,
            title = "Системный администратор",
            description = "Обслуживание рабочих сетей.",
            code = "09.02.06",
            duration = "3 года 10 мес.",
            qualification = "Сисадмин"
        ),
        Specialty(
            id = 3,
            title = "Веб-разработчик",
            description = "Создание сайтов и веб-приложений.",
            code = "09.02.07",
            duration = "3 года 10 мес.",
            qualification = "Веб-разработчик"
        )
    )
}