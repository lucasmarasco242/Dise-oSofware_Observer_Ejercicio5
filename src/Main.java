public class Main {
    public static void main(String[] args) {
        SensorHumo sensorPiso1 = new SensorHumo("Piso 1 - Cocina");
        SensorHumo sensorPiso2 = new SensorHumo("Piso 2 - Oficina");

        ObservadorHumo centralAlarmas = new CentralAlarmas();
        ObservadorHumo rociadores = new SistemaRociadores();
        ObservadorHumo conserjeria = new ServicioConserjeria();

        sensorPiso1.suscribir(centralAlarmas);
        sensorPiso1.suscribir(rociadores);
        sensorPiso1.suscribir(conserjeria);

        sensorPiso2.suscribir(centralAlarmas);
        sensorPiso2.suscribir(conserjeria);

        sensorPiso1.detectarHumo();
        sensorPiso2.detectarHumo();
    }
}