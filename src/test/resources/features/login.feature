Feature: Login en SauceDemo

  @login1
  Scenario Outline: Successful login
    Given que el usuario está en la página de login
    When ingresa credenciales "<username>" y "<password>"
    Then valida que se muestra el dashboard con título "<title>"

    Examples:
      | username      | password     | title    |
      | standard_user | secret_sauce | Products |
