#language:es
Característica: Ciclo de vida de una reserva en Restful Booker
  Como equipo de QA
  Quiero validar el ciclo completo de una reserva en Restful Booker
  Para verificar la integridad de datos, tiempos de respuesta, manejo de errores y limpieza

  @api @restful_booker @ciclo_reserva
  Escenario: Validar ciclo completo de creación, consulta, actualización y eliminación de reserva
    Cuando crea una reserva en Restful Booker
    Entonces el código de estado de la API debe ser 200
    Y la estructura de creación de reserva debe ser válida
    Y los campos obligatorios de la reserva deben estar presentes
    Y los datos recibidos deben coincidir con los enviados
    Y los headers de la API deben contener "application/json"
    Y el tiempo de respuesta de la API debe estar dentro del umbral configurado
    Cuando consulta la reserva creada por su bookingid
    Entonces el código de estado de la API debe ser 200
    Y los datos recibidos deben coincidir con los enviados
    Cuando actualiza la reserva creada
    Entonces el código de estado de la API debe ser 200
    Y los datos recibidos deben coincidir con los datos actualizados
    Cuando consulta la reserva creada por su bookingid
    Entonces el código de estado de la API debe ser 200
    Y los datos recibidos deben coincidir con los datos actualizados
    Cuando elimina la reserva creada
    Entonces el código de estado de la API debe ser 201
    Cuando consulta la reserva creada por su bookingid
    Entonces el código de estado de la API debe ser 404

  @api @restful_booker @manejo_errores
  Escenario: Validar manejo de error al consultar una reserva inexistente
    Cuando consulta una reserva inexistente con id 999999999
    Entonces el código de estado de la API debe ser 404