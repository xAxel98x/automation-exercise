# language: es

Característica: Compra de un producto en el portal Automation Exercise
  Como usuario del portal
  Quiero poder comprar un producto
  Para completar exitosamente una orden de compra

  Antecedentes:
    Dado que el usuario navega a la página de login
    Cuando ingreso el "axel20@gmail.com" y el "@Axel20"
    Y hace clic en el boton "<login>"
    Entonces visualizo el texto "Logged in as Castro"

  @prueba
  Escenario: Compra exitosa de un producto igual a 500
    Dado que el usuario seleciona la opción "Products"
    Cuando selecciona un producto
    Y agrego al carrito de compras el producto
    Entonces accede al carrito de compras

