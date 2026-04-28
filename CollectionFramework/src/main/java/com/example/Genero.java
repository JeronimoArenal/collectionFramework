package com.example;

public enum Genero {
	FEMENINO (1),
	MASCULINO (2),
	OTRO (3);
	
    private final int orden;

    private Genero(int orden) {
        this.orden = orden;
    }

    public int getOrden() {
        return orden;
    }

}
