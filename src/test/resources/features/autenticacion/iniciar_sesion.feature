#language:es
Característica: Ingreso a la plataforma
Yo como usuario registrado
Quiero poder iniciar sesion
Para ingresar al dashboard

@login @login_exitoso
Escenario: Inicio de sesión exitoso
Dado el usuario se encuentra en la página de autenticación
Cuando  inicia sesión con credenciales válidas
Entonces visualiza el home

  @login @login_fallido
Escenario: Inicio de sesión fallido
Dado el usuario se encuentra en la página de autenticación
Cuando  inicia sesión con clave incorrecta
Entonces no se le debe permitir el acceso
Y debe ver el mensaje de error "Epic sadface: Username and password do not match any user in this service"
