public class EstacionMeteorologica extends Dispositivo implements IMedible, IRegistrable {
    private final int numSensores;

    public EstacionMeteorologica(String id, String nombre, double consumoElectricoWatts, int numSensores) {
        super(id, nombre, consumoElectricoWatts);
        this.numSensores = numSensores;
    }

    @Override
    public String medir() {
        return "Reportando Temperatura: 25.5°C, Humedad: 70%";
    }

    @Override
    public String registrarDatos() {
        return "Estación " + getNombre() + ": Registrando datos climáticos históricos.";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: EstacionMeteorologica | Sensores: %d", numSensores);
    }
    
    @Override
    public String toString(boolean detallado) {
        if (!detallado) {
            return this.toString();
        }
        return super.toString(detallado) + String.format("Número de Sensores: %d\n", numSensores);
    }
}