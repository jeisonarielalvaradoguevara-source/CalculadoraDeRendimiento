
package com.mycompany.calculadoraderendimiento;


public final class Viaje {
   
    private double distancia;     
    private double rendimiento;   
    private double precioLitro;
    private double porcentaje;   

    public Viaje(double distancia, double rendimiento, double precioLitro, double porcentaje) {
        setDistancia(distancia);
        setRendimiento(rendimiento);
        setPrecioLitro(precioLitro);
        setPorcentaje(porcentaje);
    }

    private boolean invalido(double v) {
        return Double.isNaN(v) || Double.isInfinite(v);
    }

    public double getDistancia() { return distancia; }

    public void setDistancia(double distancia) {
        if (invalido(distancia) || distancia <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor que cero.");
        }
        this.distancia = distancia;
    }

    public double getRendimiento() { return rendimiento; }

    public void setRendimiento(double rendimiento) {
        if (invalido(rendimiento) || rendimiento <= 0) {
            throw new IllegalArgumentException("El rendimiento debe ser mayor que cero.");
        }
        this.rendimiento = rendimiento;
    }

    public double getPrecioLitro() { return precioLitro; }

    public void setPrecioLitro(double precioLitro) {
        if (invalido(precioLitro) || precioLitro <= 0) {
            throw new IllegalArgumentException("El precio por litro debe ser mayor que cero.");
        }
        this.precioLitro = precioLitro;
    }

    public double getPorcentaje() { return porcentaje; }

    public void setPorcentaje(double porcentaje) {
        if (invalido(porcentaje) || porcentaje < 0) {
            throw new IllegalArgumentException("El porcentaje de ganancia no puede ser negativo.");
        }
        this.porcentaje = porcentaje;
    }

    public double calcularLitros() {
        return distancia / rendimiento;
    }

    public double calcularCosto() {
        return calcularLitros() * precioLitro;
    }

    public double calcularGanancia() {
        return calcularCosto() * porcentaje / 100.0;
    }

    public double calcularTotalEnvio() {
        return calcularCosto() + calcularGanancia();
    } 
}
