package ru.example.gametimeapp.domain.use_case.validation

/**
 *
 * Дата создания: 15.12.2026
 * Use case для проверки на сходимость пароля
 */
class ValidateConfirmPasswordUseCase {
    operator fun invoke(password: String, confirmPassword: String): Boolean{
        return password == confirmPassword
    }
}