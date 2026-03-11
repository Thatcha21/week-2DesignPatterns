package com.example.week_2designpatterns

class LoginController(
    private val model: LoginModel,
    private val view: LoginView
) {

    fun onLoginButtonClicked(username: String, password: String) {

        if (model.validateCredentials(username, password)) {
            view.showSuccessMessage()
        } else {
            view.showErrorMessage()
        }
    }
}
