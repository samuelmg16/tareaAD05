# API REST Tekken

Esta API REST está desarrollada con **Spring Boot** y **MongoDB** y permite gestionar jugadores y sus partidas de Tekken.  
Incluye operaciones CRUD y control de usernames únicos.

---

## Base URL
http://localhost:8080/tekken

---

## Endpoints de jugadores

### Base URL de jugadores
http://localhost:8080/tekken/jugadores

---

## Endpoints

### 1. Obtener todos los jugadores
**GET /tekken/jugadores**

Devuelve la lista de todos los jugadores.  

### 2. Obtener un jugador por ID
**GET /tekken/jugadores/{id}**

Devuelve un jugador específico según su id.

### 3. Crear un nuevo jugador
**POST /tekken/jugadores**

Crea un jugador nuevo (Devuelve 409 Conflict si ya existe el username).

**Ejemplo de Body (JSON):**
```json
{
"username": "SamuelFGC",
"rango": "Tekken God",
"mainCharacter": "Miguel"
}
```

### 4. Actualizar un jugador
**PUT /tekken/jugadores/{id}**

Actualiza el rango y el mainCharacter de un jugador existente.

**Ejemplo de Body (JSON):**
```json
{
"rango": "Tenryu",
"mainCharacter": "Shaheen"
}
```

### 5. Eliminar un jugador
**DELETE /tekken/jugadores/{id}**

Elimina un jugador existente

---

## Endpoints de partidas

### Base URL de partidas

http://localhost:8080/tekken/partidas

---

### 1. Obtener todas las partidas
**GET /tekken/partidas**

Devuelve la lista de todas las partidas.

### 2. Obtener una partida por ID
**GET /tekken/partidas/{id}**

Devuelve una partida específica según su id.

### 3. Crear una nueva partida
**POST /tekken/partidas**

Crea una nueva partida.

**Ejemplo de Body (JSON):**
```json
{
  "jugador1Username": "SamuelFGC",
  "jugador2Username": "KazuyaMain",
  "escenario": "Arena",
  "ganadorUsername": "SamuelFGC"
}
```
Respuestas posibles:

201 Created → partida creada correctamente

400 Bad Request → datos inválidos

404 Not Found → alguno de los jugadores no existe

### 4. Actualizar una partida

**PUT /tekken/partidas/{id}**

Permite actualizar el escenario y el ganador de una partida existente.

**Ejemplo de Body (JSON):**
```json
{
  "escenario": "Coliseo",
  "ganadorUsername": "KazuyaMain"
}
```

Respuestas posibles:

200 OK → partida actualizada correctamente

404 Not Found → partida no existe o ganador no encontrado dentro de la partida

### 5. Eliminar una partida

**DELETE /tekken/partidas/{id}**

Elimina una partida existente.

### 6. Añadir una ronda a una partida

**POST /tekken/partidas/{partidaId}/rondas**

Añade una ronda a una partida existente

**Ejemplo de Body (JSON)**

```json
{
"numeroRonda": 1,
"jugadorGanador": 1
}
```
Respuestas posibles:

201 Created → ronda añadida correctamente

404 Not Found → partida no existe

409 Conflict → numeroRonda ya existente

### 7. Eliminar una ronda de una partida

**DELETE /tekken/partidas/{partidaId}/rondas/{numeroRonda}**

Elimina una ronda concreta de una partida según su número.

### 8. Obtener partidas por jugador
**GET /tekken/partidas/jugador/{jugadorId}**

Devuelve todas las partidas en las que participa un jugador específico

