@anulacion
Feature: Anulación de envíos

  Scenario: Anulación exitosa
    Given que Ana ingresó a CiberEnvíos
    When registra un envío con los siguientes datos
      | destino      | Cusco               |
      | peso         | 2.3                 |
      | servicio     | Exprés              |
      | destinatario | Pedro Salas         |
      | dni          | 45678912            |
      | celular      | 987654321           |
      | entrega      | Entrega a domicilio |
      | direccion    | Av. El Sol 315      |
      | cupon        | ENVIO10             |
      | pago         | Yape                |
    And rastrea el envío con el código recibido
    Then el envío debería estar "Registrado"
    When anula el envío aceptando el diálogo
    Then el envío debería estar "Anulado"

  Scenario Outline: Envíos que no se pueden anular
    Given que Ana ingresó a CiberEnvíos
    When rastrea el envío con el código "<codigo>"
    And intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el envío debería estar "<estado>"

    Examples:
      | codigo     | mensaje                                  | estado     |
      | ENV-204518 | Solo se puede anular un envío registrado | En camino  |
      | ENV-198342 | Solo se puede anular un envío registrado | Entregado  |
      | ENV-201877 | El envío ya está anulado                 | Anulado    |
