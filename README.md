# Proyecto Semestral: Final Reality Tactics

## Estructura general

El código en `src/main/scala/` está separado siguiendo **MVC** (evaluando el comportamiento mediante tests con MUnit en
`src/test/scala/`):

- **`controller` y `controller.state`:** contienen `GameController` y los estados de la partida (`PlayingState` y
  `GameOverState`). El modelo no conoce al controlador.
- **`turnscheduler`:** maneja las barras de acción y el orden de los turnos según el peso de cada unidad y su arma.
- **`model.entities`, `model.items`, `model.actions` y `model.map`:** contienen las unidades (personajes, enemigos y
  `Player`), las armas y pociones, las acciones del juego y los paneles del tablero.
- **`model.observer`:** define `Subject`, `Observer` y `BaseSubject` para las notificaciones del juego.
- **`model.factories.items` y `model.factories.entities`:** agrupan las fábricas de armas, pociones, personajes y
  enemigos.
- **`model.exceptions`:** contiene las excepciones propias del dominio en archivos separados.

## Correcciones respecto a la Entrega 2

Antes de implementar lo pedido para la Entrega 3, se corrigieron las observaciones pendientes de la entrega anterior:

- **Diseño y Double Dispatch:** Se corrigió la forma de identificar los tipos de armas y ejecutar sus acciones. Se
  dejaron de utilizar métodos como isSword o isBow para decidir el comportamiento de cada objeto. En su lugar, se
  incorporó Double Dispatch, haciendo que las armas y pociones participen como Target. También se ajustó el uso de
  traits y clases abstractas para mejorar la separación entre contratos e implementación.
- **Mecánicas pendientes:** Se completaron los efectos de las pociones y los hechizos, junto con el gasto de maná y las
  restricciones entre magia blanca y oscura. También se agregó la opción de desequipar armas.
- **Orden y validaciones:** Se corrigieron problemas relacionados con las acciones de unidades derrotadas y se hicieron
  ajustes en la organización de paquetes, nombres y archivos del proyecto.

## Entrega 3: Fin de juego y Fábricas

### Finalización de la partida (Observer y State)

Para detectar el fin de la partida sin acoplar el modelo al controlador se usó el patrón **Observer**: cada unidad avisa
cuando su vida llega a `0`, `Player` observa a sus unidades y notifica cuando todo su equipo cae derrotado, y
`GameController` observa a ambos jugadores.

Al recibir esa notificación, el controlador cambia su estado interno (**Patrón State**) desde `PlayingState` a
`GameOverState`, entregando el mensaje de derrota correspondiente e impidiendo seguir avanzando turnos o ejecutando
acciones hasta reiniciar la partida.

### Creación de entidades e inicio aleatorio (Factory Method)

Se implementaron fábricas separadas para desacoplar la creación de objetos:

- **Fábricas de armas y pociones:** Crean cada tipo de ítem. Sus **clientes** son las fábricas de personajes, las cuales
  al crear un personaje le equipan un arma válida para su clase (en el caso de los magos, varitas o bastones para que
  puedan usar magia desde el inicio) y agregan pociones a su inventario.
- **Fábricas de personajes y enemigos:** Generan unidades con nombres y estadísticas dentro de rangos acordes a cada
  rol. Su **cliente** es `GameController`, que al inicializar una partida crea el tablero, arma ambos equipos al azar y
  registra las unidades en el `TurnScheduler` y en los observadores.

Para manejar el azar se pasa una instancia de `scala.util.Random` a las fábricas, lo que permite generar partidas
distintas normalmente y usar semillas fijas en los tests para probar resultados concretos.

## Uso de herramientas de IA

Siguiendo los lineamientos de uso responsable del curso, se utilizaron herramientas de IA como apoyo durante el
desarrollo en los siguientes puntos:

- **Consultas de diseño y errores:** Para comparar alternativas al corregir observaciones de la entrega anterior (como
  separar contratos en `traits` o plantear el flujo de Double Dispatch) y para entender errores puntuales de compilación
  y tipos en Scala.
- **Ideas iniciales en fábricas:** Para proponer listas preliminares de nombres temáticos y rangos base de estadísticas
  para las unidades y armas, que luego se ajustaron según el balance de turnos del juego.
- **Orden visual y formato antes de los commits:** A medida que se iban agregando métodos nuevos los archivos iban
  quedando desordenados, por lo que antes de cerrar avances se utilizó apoyo de IA (junto con el autoformateo de
  IntelliJ IDEA) para ordenar la disposición de los métodos, mantener un espaciado consistente y limpiar la presentación
  del código sin alterar las decisiones de diseño.
- **Documentación y redacción en inglés:** Para apoyar y revisar la redacción en inglés tanto de los comentarios
  Scaladoc como de las descripciones de los casos de prueba (`test(...)`), manteniendo un estilo consistente en todo el
  proyecto y verificando que no quedaran métodos públicos sin documentar.