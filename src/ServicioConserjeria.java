public class ServicioConserjeria implements ObservadorHumo {
    public void alDetectarHumo(String ubicacion) {
        System.out.println("[CONSERJERÍA] Aviso de evacuación y revisión en: " + ubicacion);
    }
}