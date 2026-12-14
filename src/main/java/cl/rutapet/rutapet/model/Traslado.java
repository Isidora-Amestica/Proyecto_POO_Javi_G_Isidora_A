package cl.rutapet.rutapet.model;

public abstract class Traslado {
    private String codigo;
    private String rutCliente;
    private String nombreCliente;
    private String nombreMascota;
    private String especie;
    private double pesoKg;
    private String ciudadDestino;
    private String estado;
    private int costoTotal;

    public Traslado() {
    }

    public Traslado(String codigo, String rutCliente, String nombreMascota, String especie, double pesoKg, String ciudadDestino, String estado) {
        this.codigo = codigo;
        this.rutCliente = rutCliente;
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoKg = pesoKg;
        this.ciudadDestino = ciudadDestino;
        this.estado = estado;
    }

    public abstract int calcularCosto();

    public abstract String getTipoTraslado();

    public abstract String getDetalleEspecifico();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(int costoTotal) {
        this.costoTotal = costoTotal;
    }
}