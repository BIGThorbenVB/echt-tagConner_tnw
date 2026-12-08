# Echt Tag (Fabric, Minecraft 1.21.11, Java 21)

Zeigt ein grünes [ECHT] hinter dem Namen von genau `Conner_tnw`
(Namensschild, TAB-Liste, Chat). Reine Client-Mod, keine Befehle, keine Fabric API nötig.

## Bauen
Mit JDK 21 und installiertem Gradle 9.2.1 im Projektordner:

    gradle build

Die Mod liegt danach unter `build/libs/echt-tag-1.0.0.jar` (nicht die `-sources`-Datei).

Ohne eigene Installation: Projekt (inklusive `.github`-Ordner) in ein GitHub-Repository
laden. Unter "Actions" wird die .jar gebaut und als Download "echt-tag" angeboten.

## Installieren
Fabric Loader für 1.21.11 installieren, die .jar in `.minecraft/mods` legen.
