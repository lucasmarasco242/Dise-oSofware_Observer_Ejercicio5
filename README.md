Ejercicio 5 - Monitor de Sensores de Humos en Edificio Inteligente

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer para que distintos sensores de humo en un edificio alerten a sistemas de respuesta (Central de Alarmas, Sistema de Rociadores y Servicio de Conserjería) al detectar humo.
El programa cuenta con:
- Una interfaz ObservadorHumo con el método alDetectarHumo(String ubicacion).
- Tres clases observadoras (CentralAlarmas, SistemaRociadores y ServicioConserjeria) que reaccionan ante la emergencia en la ubicación recibida.
- Una clase SensorHumo que mantiene sus observadores y notifica cuando detecta humo en su ubicación.

Luego, dentro del método main, se crean dos sensores en distintas plantas, se suscriben los sistemas correspondientes y se simula la detección de humo en ambos.

Lógica utilizada

La lógica del programa consiste en:
- Definir una interfaz común ObservadorHumo para desacoplar los sensores de los dispositivos de respuesta.
- Permitir que cada SensorHumo gestione sus propios observadores y notifique su ubicación al detectar humo.
- Facilitar la incorporación de nuevos observadores sin modificar SensorHumo.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
Humo detectado en: Piso 1 - Cocina
[CENTRAL DE ALARMAS] Emergencia activada en: Piso 1 - Cocina
[ROCIADORES] Rociadores encendidos en: Piso 1 - Cocina
[CONSERJERÍA] Aviso de evacuación y revisión en: Piso 1 - Cocina
Humo detectado en: Piso 2 - Oficina
[CENTRAL DE ALARMAS] Emergencia activada en: Piso 2 - Oficina
[CONSERJERÍA] Aviso de evacuación y revisión en: Piso 2 - Oficina

Captura de pantalla

<img width="560" height="300" alt="image" src="https://github.com/user-attachments/assets/5c6adeb1-fa9f-40cc-aa85-34e281d37068" />
