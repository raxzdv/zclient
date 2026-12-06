# RzClient

## 1. Compilar el mod
Opción A (GitHub): sube esta carpeta como raíz de un repositorio. En la pestaña
Actions se compilan las 5 versiones. Descarga los .jar y ponlos en `mods/`.

Opción B (tu PC, con JDK 21 y Gradle 8.11.1):

    gradle -p mod build -Pmc=1.21.1

El .jar queda en `mod/build/libs/`. Cópialo a `mods/`.

## 2. Abrir el launcher
Requiere Windows, Rust, Minecraft: Java Edition y su launcher oficial
(ábrelo una vez y ciérralo).

    cargo run --release

Pulsa "Instalar y abrir" y elige el perfil "RzClient <versión>".

## En el juego
Shift derecho abre el menú de módulos.
