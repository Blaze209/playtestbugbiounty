package p221o1;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: compiled from: WidevineUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class O {
    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    public static Pair<Long, Long> b(InterfaceC3052m interfaceC3052m) {
        Map<String, String> mapF = interfaceC3052m.f();
        if (mapF == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapF, "LicenseDurationRemaining")), Long.valueOf(a(mapF, "PlaybackDurationRemaining")));
    }
}
