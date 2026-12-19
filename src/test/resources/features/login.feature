@login
Feature: Inicio de sesión

  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When ingresa con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver en el inicio el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones del login
    Given que Ana abre CiberEnvíos
    When ingresa con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje "<mensaje>" del campo "<campo>"
    And debería seguir en el login

    Examples:
      | usuario | clave       | campo        | mensaje                     |
      |         | Cibertec123 | usuario      | El usuario es obligatorio   |
      | ana     |             | clave        | La contraseña es obligatoria |
      | ana     | incorrecta  | credenciales | Credenciales inválidas      |
