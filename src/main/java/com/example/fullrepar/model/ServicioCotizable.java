package com.example.fullrepar.model;

import java.util.Arrays;

public enum ServicioCotizable {
    LAVADO("lavado", "Servicio Técnico Lavadoras y Secadoras"),
    REFRIGERACION("refrigeracion", "Refrigeradores y Sistemas No Frost"),
    COCINA_GAS("cocina-gas", "Hornos y Calefont"),
    ELECTRONICA("electronica", "Reparación de Placas Electrónicas");

    private final String codigo;
    private final String nombre;

    ServicioCotizable(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public static ServicioCotizable desdeCodigo(String codigo) {
        return Arrays.stream(values())
                .filter(servicio -> servicio.codigo.equals(codigo))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Servicio no reconocido: " + codigo));
    }
}
