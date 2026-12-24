package p396zb;

import android.content.Intent;
import java.util.HashMap;

/* JADX INFO: compiled from: SsoServiceIntentCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, Intent> f50770a = new HashMap<>();

    public static Intent a(String str) {
        return f50770a.get(str);
    }

    static void b(String str, Intent intent) {
        f50770a.put(str, intent);
    }
}
