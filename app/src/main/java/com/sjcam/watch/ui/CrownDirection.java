package com.sjcam.watch.ui;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Scroll direction for the crown, in one place and adjustable at runtime.
 *
 * Default is -1, measured on the OPPO Watch X3 mini (OWW263): rotating the crown
 * clockwise (positive AXIS_VSCROLL) must move the list DOWN toward newer items.
 * The first +1 guess made every scroll run the opposite way on this watch.
 *
 * The value is persisted and can be flipped with a long press on the history
 * status line, so a different ColorOS build is a two-second fix on the device.
 */
public final class CrownDirection {

    private static final String PREFS = "sjcam_crown_v2"; // v2: OPPO default -1
    private static final String KEY_SIGN = "sign";

    private CrownDirection() {
    }

    public static int sign(Context c) {
        // -1 is the OPPO Watch default; a stored 0 (old default) is normalised.
        int v = prefs(c).getInt(KEY_SIGN, -1);
        return v >= 0 ? 1 : -1;
    }

    /** @return the new sign. */
    public static int toggle(Context c) {
        int next = -sign(c);
        prefs(c).edit().putInt(KEY_SIGN, next).apply();
        return next;
    }

    private static SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
