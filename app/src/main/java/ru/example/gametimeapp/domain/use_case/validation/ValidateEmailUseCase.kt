package ru.example.gametimeapp.domain.use_case.validation

/**
 *
 * Дата создания: 15.12.2026
 *  Use Case для проверки почты на сходимость по шаблону emailRegex
 */
class ValidateEmailUseCase {
    private val emailRegex =  Regex("^[a-z0-9]+@[a-z0-9]+\\.[a-z]+$")

    operator fun invoke(email: String): Boolean{
        return emailRegex.matches(email)
    }
}