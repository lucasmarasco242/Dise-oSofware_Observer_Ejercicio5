public class CentralAlarmas implements ObservadorHumo {
    public void alDetectarHumo(String ubicacion) {
        System.out.println("[CENTRAL DE ALARMAS] Emergencia activada en: " + ubicacion);
    }
}