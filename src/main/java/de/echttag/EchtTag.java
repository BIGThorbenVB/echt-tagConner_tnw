package de.echttag;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Baut die Anzeige mit dem grünen [ECHT]. */
public final class EchtTag {
    private EchtTag() {}

    private static Component marker() {
        return Component.literal(" " + NameMatcher.TAG).withStyle(ChatFormatting.GREEN);
    }

    /** Für Namensschild und TAB-Liste: Markierung hinten anhängen. */
    public static Component append(Component name) {
        return Component.empty().append(name).append(marker());
    }

    /** Für den Chat: Markierung direkt hinter dem Namen einfügen. */
    public static Component insertInChat(Component message) {
        // Text in Abschnitte mit jeweils eigenem Stil zerlegen
        List<Style> styles = new ArrayList<>();
        List<String> parts = new ArrayList<>();
        StringBuilder full = new StringBuilder();
        message.visit((style, text) -> {
            styles.add(style);
            parts.add(text);
            full.append(text);
            return Optional.empty();
        }, Style.EMPTY);

        List<Integer> ends = NameMatcher.findNameEnds(full.toString());
        if (ends.isEmpty()) {
            return message; // Nachricht bleibt unverändert
        }

        // Neu zusammensetzen; Farben, Klick- und Hover-Effekte bleiben erhalten
        MutableComponent result = Component.empty();
        int offset = 0;
        int next = 0;
        for (int i = 0; i < parts.size(); i++) {
            String part = parts.get(i);
            int done = 0;
            while (next < ends.size() && ends.get(next) <= offset + part.length()) {
                int cut = ends.get(next) - offset;
                result.append(Component.literal(part.substring(done, cut)).setStyle(styles.get(i)));
                result.append(marker());
                done = cut;
                next++;
            }
            if (done < part.length()) {
                result.append(Component.literal(part.substring(done)).setStyle(styles.get(i)));
            }
            offset += part.length();
        }
        return result;
    }
}
