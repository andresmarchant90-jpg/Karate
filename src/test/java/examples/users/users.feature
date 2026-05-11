Feature: Pruebas sobre JSONPlaceholder API con Data Separada

  Background:
    * url 'https://jsonplaceholder.typicode.com'
    * def data = read('expectations.json')
    * def externalPost = read('user-data.json')

  Scenario: Consultar un post existente
    Given path 'posts', '1'
    When method GET
    Then status 200
    # Usamos el esquema del JSON
    And match response contains data.postSchema

  Scenario: Crear un nuevo recurso (In-line data moved to JSON)
    Given path 'posts'
    # Usamos el objeto definido en el JSON
    And request data.newPostRequest
    When method POST
    Then status 201
    And match response.title == data.newPostRequest.title

  Scenario: Listar posts con filtros
    Given path 'posts'
    And param userId = 1
    When method GET
    Then status 200
    And match response == '#[]'
    # Validamos que cada elemento del array cumpla el esquema
    And match each response == data.postSchema

  Scenario: Crear un post usando datos de un archivo externo completo
    Given path 'posts'
  # IMPORTANTE: Usamos la sub-llave que tiene los datos reales
    And request data.newPostRequest
    When method POST
    Then status 201
    * print 'Respuesta real:', response
  # Comparamos contra la misma sub-llave
    And match response contains { title: '#(data.newPostRequest.title)' }