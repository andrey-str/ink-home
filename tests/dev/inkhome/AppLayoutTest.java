package dev.inkhome;

import java.util.List;
import java.util.Set;

public final class AppLayoutTest {
    private static int checks;
    private static void check(boolean condition, String message) {
        checks++;
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        AppLayout x = new AppLayout("", "");
        check(x.pinned().isEmpty() && x.hidden().isEmpty(), "defaults");
        x.pin("A"); x.pin("B"); x.pin("C"); x.pin("B");
        check(x.pinned().equals(List.of("A","B","C")), "pin order / no duplicates");
        check(x.move("B", -1, List.of("A","B","C")), "move earlier");
        check(x.pinned().equals(List.of("B","A","C")), "earlier order");
        check(!x.move("B", -1, List.of("B","A","C")), "first cannot move earlier");
        check(x.move("B", 1, List.of("B","A","C")), "move later");
        check(x.pinned().equals(List.of("A","B","C")), "later order");
        check(!x.move("C", 1, List.of("A","B","C")), "last cannot move later");
        check(!x.move("B", 0, List.of("A","B","C")), "invalid direction");
        check(!x.move("missing", 1, List.of("A","B","C")), "missing pin");
        x.hide("B");
        check(x.pinned().equals(List.of("A","C")) && x.isHidden("B"), "hide unpins");
        x.hide("D");
        AppLayout y = new AppLayout(x.encodePinned(), x.encodeHidden());
        check(y.pinned().equals(List.of("A","C")), "serialized pin order");
        check(y.hidden().equals(Set.of("B","D")), "serialized hidden set");
        y.restore("B");
        check(!y.isHidden("B") && !y.isPinned("B"), "restore to regular list");
        y.restoreAll();
        check(y.hidden().isEmpty(), "restore all");
        y.unpin("A");
        check(!y.isPinned("A") && !y.isHidden("A"), "unpin stays visible");
        y.hide("C"); y.pin("C");
        check(y.isPinned("C") && !y.isHidden("C"), "pin restores");
        AppLayout stale = new AppLayout("A\nabsent\nB\nA", "C\nC");
        check(stale.pinned().equals(List.of("A","absent","B")), "deduplicate persisted pins");
        check(stale.move("B", -1, List.of("A","B")), "skip absent app during reorder");
        check(stale.pinned().equals(List.of("B","absent","A")), "absent pin retained");
        AppLayout overlap = new AppLayout("A\nB", "B");
        check(overlap.pinned().equals(List.of("A")) && overlap.isHidden("B"), "hidden wins on load");
        AppLayout catalog = new AppLayout("A\nmissing\nB", "H");
        check(catalog.pinned().equals(List.of("A","missing","B")), "pin remains despite missing discovery");
        check(catalog.catalog(List.of("A","B","C","H","missing"), false).equals(List.of("A","B","C","missing")), "all apps includes pinned and excludes hidden");
        check(catalog.catalog(List.of("A","B","C","H","missing"), true).equals(List.of("C")), "home other apps excludes pinned and hidden");
        check(catalog.move("missing", -1), "missing pin can be reordered");
        check(catalog.pinned().equals(List.of("missing","A","B")), "unavailable pin order preserved");
        catalog.hide("missing");
        check(!catalog.isPinned("missing") && catalog.isHidden("missing"), "hidden unavailable pin removed explicitly");
        AppLayout nullState = new AppLayout(null, null);
        check(nullState.pinned().isEmpty() && nullState.hidden().isEmpty(), "null storage");
        System.out.println("PASS: " + checks + " AppLayout checks");
    }
}
