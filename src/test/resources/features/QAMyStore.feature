#language: es

Característica: Product-Store
  @testtienda1
  Escenario: Validacion del precio de un producto
    Dado que estoy en la pagina de la tienda
    Y me logueo con mi usuario "Kalizart3011@gmail.com" y clave "gatito lindo"
    Cuando navego a la categoria "CLOTHES" y subcategoria "MEN"
    Y agrego "1" unidades del primer producto al carrito
    Entonces valido en el popup de la confirmacion del productos agregado
    Y esperar y cerrar


