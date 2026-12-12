package io.github.order52.tinykit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Set;
import org.junit.Test;

public class SpecialAccessTest {
    @Test
    public void readsAppsWithAccessAllowedForThePackageOrTheWholeApp() {
        String out = "#com.a\nMANAGE_EXTERNAL_STORAGE: allow; time=+3d ago\n"
                + "#com.b\nUid mode: MANAGE_EXTERNAL_STORAGE: allow\n"
                + "#com.c\nMANAGE_EXTERNAL_STORAGE: default\n"
                + "#com.d\nNo operations.\n"
                + "#com.e\nMANAGE_EXTERNAL_STORAGE: ignore\n";
        Set<String> found = SpecialAccessScreen.allowing(out, "MANAGE_EXTERNAL_STORAGE");
        assertEquals(2, found.size());
        assertTrue(found.contains("com.a") && found.contains("com.b"));
    }

    @Test
    public void changesTheWholeAppOnlyWhereAndroidKeepsItThatWay() {
        assertTrue(SpecialAccessScreen.change("com.a", "WRITE_SETTINGS", true).contains("appops set --uid"));
        assertEquals("appops set 'com.a' SYSTEM_ALERT_WINDOW default",
                SpecialAccessScreen.change("com.a", "SYSTEM_ALERT_WINDOW", false));
    }
}
