package de.echttag;

import java.util.ArrayList;
import java.util.List;

/** Reine Textlogik ohne Minecraft-Abhängigkeiten. */
public final class NameMatcher {
    public static final String NAME = "Conner_tnw";
    public static final String TAG = "[ECHT]";

    private NameMatcher() {}

    /** Exakter Vergleich, Groß-/Kleinschreibung zählt. */
    public static boolean isTarget(String playerName) {
        return NAME.equals(playerName);
    }

    /**
     * Liefert die Positionen (Index direkt hinter dem Namen), an denen der Name
     * als eigenständiges Wort vorkommt. Farbcodes (§x) werden ignoriert.
     */
    public static List<Integer> findNameEnds(String text) {
        StringBuilder visible = new StringBuilder();
        List<Integer> originalIndex = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '§') {
                i++; // Farbcode-Zeichen überspringen
                continue;
            }
            visible.append(text.charAt(i));
            originalIndex.add(i);
        }

        List<Integer> ends = new ArrayList<>();
        int from = 0;
        int start;
        while ((start = visible.indexOf(NAME, from)) >= 0) {
            int end = start + NAME.length();
            from = end;
            boolean freeBefore = start == 0 || !isNameChar(visible.charAt(start - 1));
            boolean freeAfter = end == visible.length() || !isNameChar(visible.charAt(end));
            boolean alreadyTagged = visible.substring(end).startsWith(" " + TAG);
            if (freeBefore && freeAfter && !alreadyTagged) {
                ends.add(originalIndex.get(end - 1) + 1);
            }
        }
        return ends;
    }

    /** Zeichen, die in Minecraft-Namen erlaubt sind. */
    private static boolean isNameChar(char c) {
        return c == '_' || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }
}
