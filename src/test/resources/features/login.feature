# language: es
Característica: Login del portal Automation Exercise
  Como usuario registrado
  Quiero poder iniciar sesión
  Para acceder a funcionalidades privadas de mi cuenta

  Antecedentes: :
    Dado que el usuario navega a la página de login

  @Login_exitoso @Happy_path @prueba
  Esquema del escenario:Login exitoso con credenciales correctas
    Cuando ingreso el "<Correo>" y el "<password>"
    Y hace clic en el boton "<login>"
    Entonces visualizo el texto "<sMensaje>"
    Ejemplos:
      | Id | Correo              | password | sMensaje            |
      | 01 | axel@gmail.com      | 111111   | Logged in as axel   |
      | 01 | castro123@gmail.com | 111111   | Logged in as castro |

  @login_usuario_incorrecto @Unhappy_path @prueba
  Esquema del escenario:Login fallido con usuario incorrecto
    Cuando ingreso el "<Correo>" y el "<password>"
    Y hace clic en el boton "<login>"
    Entonces visualizo el texto "<sMensaje>"
    Ejemplos:
      | Id | Correo              | password | sMensaje                             |
      | 01 | axel000@gmail.com   | 111111   | Your email or password is incorrect! |
      | 02 | castro000@gmail.com | 111111   | Your email or password is incorrect! |

  @login_password_incorrecta @Unhappy_path @prueba
  Esquema del escenario:Login fallido con contraseña incorrecta
    Cuando ingreso el "<Correo>" y el "<password>"
    Y hace clic en el boton "<login>"
    Entonces visualizo el texto "<sMensaje>"
    Ejemplos:
      | Id | Correo              | password | sMensaje                             |
      | 01 | axel@gmail.com      | 2114a311 | Your email or password is incorrect! |
      | 02 | castro123@gmail.com | 1171es81 | Your email or password is incorrect! |

  @login_campos_vacios @Unhappy_path @prueba
  Esquema del escenario: Login con campos vacíos
    Cuando ingreso el "<Correo>" y el "<password>"
    Y hace clic en el boton "<login>"
    Entonces visualizo el mensaje "Completa este campo" en el "<campo>"
    Ejemplos:
      | Id | Correo | password | campo          |
      | 01 |        |          | login-email    |
      | 02 |        |          | login-password |

  @login_solo_usuario @prueba
  Esquema del escenario: Login con el correo vacio
    Cuando ingreso el "<Correo>" y el "<password>"
    Y hace clic en el boton "<login>"
    Entonces visualizo el mensaje "Completa este campo" en el "<campo>"
    Ejemplos:
      | Id | Correo | password | campo       |
      | 01 |        | 111111   | login-email |

  @login_solo_password @prueba
  Esquema del escenario: Login con la contraseña vacio
    Cuando ingreso el "<Correo>" y el "<password>"
    Y hace clic en el boton "<login>"
    Entonces visualizo el mensaje "Completa este campo" en el "<campo>"
    Ejemplos:
      | Id | Correo         | password | campo          |
      | 01 | axel@gmail.com |          | login-password |

