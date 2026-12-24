package Ee;

import De.g;
import android.util.Log;
import java.util.logging.Level;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2106a;

    public c(String str) {
        this.f2106a = str;
    }

    private int c(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // De.g
    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(c(level), this.f2106a, str);
        }
    }

    @Override // De.g
    public void b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(c(level), this.f2106a, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
