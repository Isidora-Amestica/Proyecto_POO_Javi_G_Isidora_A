package cl.rutapet.rutapet.model;

public class TrasladoAereo extends Traslado {
    private int horasVuelo;
    private String tamanoJaula;

    public TrasladoAereo() {
    }

    public TrasladoAereo(String codigo, String rutCliente, String nombreMascota, String especie, double pesoKg, String ciudadDestino, String estado, int horasVuelo, String tamanoJaula) {
        super(codigo, rutCliente, nombreMascota, especie, pesoKg, ciudadDestino, estado);
        this.horasVuelo = horasVuelo;
        this.tamanoJaula = tamanoJaula;
        setCostoTotal(calcularCosto());
    }

    @Override
    public int calcularCosto() {
        int base = 40000;
        int porHora = horasVuelo * 25000;
        int extraJaula = "Grande".equalsIgnoreCase(tamanoJaula) ? 15000 : ("Mediana".equalsIgnoreCase(tamanoJaula) ? 10000 : 5000);
        return base + porHora + extraJaula;
    }

    @Override
    public String getTipoTraslado() {
        return "AEREO";
    }

    @Override
    public String getDetalleEspecifico() {
        return horasVuelo + " hrs (Jaula " + tamanoJaula + ")";
    }

    public int getHorasVuelo() {
        return horasVuelo;
    }

    public void setHorasVuelo(int horasVuelo) {
        this.horasVuelo = horasVuelo;
    }

    public String getTamanoJaula() {
        return tamanoJaula;
    }

    public void setTamanoJaula(String tamanoJaula) {
        this.tamanoJaula = tamanoJaula;
    }
}