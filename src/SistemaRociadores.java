public class SistemaRociadores implements ObservadorHumo {
    public void alDetectarHumo(String ubicacion) {
        System.out.println("[ROCIADORES] Rociadores encendidos en: " + ubicacion);
    }
}