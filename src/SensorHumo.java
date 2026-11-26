public class SensorHumo {
    private String ubicacion;
    private ObservadorHumo[] observadores = new ObservadorHumo[10];
    private int cantidad = 0;

    public SensorHumo(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void suscribir(ObservadorHumo observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public void desuscribir(ObservadorHumo observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void detectarHumo() {
        System.out.println("Humo detectado en: " + ubicacion);
        notificar();
    }

    private void notificar() {
        for (int i = 0; i < cantidad; i++) {
            observadores[i].alDetectarHumo(ubicacion);
        }
    }
}