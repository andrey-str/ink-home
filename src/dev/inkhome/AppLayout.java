package dev.inkhome;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Ordered pinned components and hidden components; no Android dependencies. */
final class AppLayout {
    private final List<String> pinned;
    private final Set<String> hidden;

    AppLayout(String pinned, String hidden) {
        this.pinned = new ArrayList<>(decode(pinned));
        this.hidden = decode(hidden);
        this.pinned.removeAll(this.hidden);
    }

    private static Set<String> decode(String value) {
        Set<String> result = new LinkedHashSet<>();
        if (value != null) {
            for (String entry : value.split("\n")) {
                if (!entry.isEmpty()) result.add(entry);
            }
        }
        return result;
    }

    List<String> pinned() { return Collections.unmodifiableList(pinned); }
    Set<String> hidden() { return Collections.unmodifiableSet(hidden); }
    boolean isPinned(String id) { return pinned.contains(id); }
    boolean isHidden(String id) { return hidden.contains(id); }

    void pin(String id) {
        hidden.remove(id);
        if (!pinned.contains(id)) pinned.add(id);
    }

    void unpin(String id) { pinned.remove(id); }

    void hide(String id) {
        pinned.remove(id);
        hidden.add(id);
    }

    void restore(String id) { hidden.remove(id); }
    void restoreAll() { hidden.clear(); }

    /** Reorder among currently visible pinned components, skipping absent ones. */
    boolean move(String id, int direction, List<String> visible) {
        if (direction != -1 && direction != 1) return false;
        int index = visible.indexOf(id);
        int target = index + direction;
        if (index < 0 || target < 0 || target >= visible.size()) return false;
        int from = pinned.indexOf(id);
        int to = pinned.indexOf(visible.get(target));
        if (from < 0 || to < 0) return false;
        Collections.swap(pinned, from, to);
        return true;
    }

    String encodePinned() { return String.join("\n", pinned); }
    String encodeHidden() { return String.join("\n", hidden); }
}
