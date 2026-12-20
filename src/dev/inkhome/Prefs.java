package dev.inkhome;

import android.content.Context;
import android.content.SharedPreferences;

/** What the owner chose on the personalize screen. */
final class Prefs {

    private final SharedPreferences store;

    Prefs(Context context) {
        store = context.getSharedPreferences("inkhome", Context.MODE_PRIVATE);
    }

    String name() {
        return store.getString("name", "");
    }

    String title() {
        return store.getString("title", "");
    }

    Glyph.Kind mark() {
        try {
            return Glyph.Kind.valueOf(store.getString("mark", Glyph.Kind.PROMPT.name()));
        } catch (IllegalArgumentException e) {
            // a mark that an older or newer version knew about
            return Glyph.Kind.PROMPT;
        }
    }

    AppLayout appLayout() {
        return new AppLayout(store.getString("pinned_apps", ""), store.getString("hidden_apps", ""));
    }

    void saveAppLayout(AppLayout layout) {
        store.edit()
                .putString("pinned_apps", layout.encodePinned())
                .putString("hidden_apps", layout.encodeHidden())
                .apply();
    }

    boolean useKOReader() {
        return store.getBoolean("library_koreader", false);
    }

    void setUseKOReader(boolean enabled) {
        store.edit().putBoolean("library_koreader", enabled).apply();
    }

    void save(String name, String title, Glyph.Kind mark) {
        store.edit()
                .putString("name", name.trim())
                .putString("title", title.trim())
                .putString("mark", mark.name())
                .apply();
    }
}
