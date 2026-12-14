package cl.rutapet.rutapet.model;

public class TrasladoTerrestre extends Traslado {
    private int distanciaKm;
    private String tipoVehiculo;

    public TrasladoTerrestre() {
    }

    public TrasladoTerrestre(String codigo, String rutCliente, String nombreMascota, String especie, double pesoKg, String ciudadDestino, String estado, int distanciaKm, String tipoVehiculo) {
        super(codigo, rutCliente, nombreMascota, especie, pesoKg, ciudadDestino, estado);
        this.distanciaKm = distanciaKm;
        this.tipoVehiculo = tipoVehiculo;
        setCostoTotal(calcularCosto());
    }

    @Override
    public int calcularCosto() {
        int base = 15000;
        int porKm = distanciaKm * 500;
        int extraVehiculo = "Van climatizada".equalsIgnoreCase(tipoVehiculo) ? 10000 : 0;
        int extraPeso = getPesoKg() > 20 ? 5000 : 0;
        return base + porKm + extraVehiculo + extraPeso;
    }

    @Override
    public String getTipoTraslado() {
        return "TERRESTRE";
    }

    @Override
    public String getDetalleEspecifico() {
        return distanciaKm + " km (" + tipoVehiculo + ")";
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }
}
