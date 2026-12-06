package dev.rzclient;

public enum Modulo {
    FPS("FPS"),
    CPS("CPS"),
    TECLAS("Teclas (WASD)"),
    COORDENADAS("Coordenadas"),
    PING("Ping"),
    SPRINT("Sprint automático");

    public final String nombre;
    public boolean activo = true;

    Modulo(String nombre) { this.nombre = nombre; }
}
