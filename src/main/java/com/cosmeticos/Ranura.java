package com.cosmeticos;

public enum Ranura {
    CABEZA("Cabeza"), CARA("Cara"), CUELLO("Cuello"), ESPALDA("Espalda"), CINTURA("Cintura"), COMPA("Compañero");

    public final String nombre;

    Ranura(String nombre) {
        this.nombre = nombre;
    }
}
