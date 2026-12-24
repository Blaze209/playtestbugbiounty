package p164k4;

import X3.c;
import X3.i;
import X3.l;
import Z3.v;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import p284s4.a;

/* JADX INFO: compiled from: GifDrawableEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements l<c> {
    @Override // X3.l
    public c a(i iVar) {
        return c.SOURCE;
    }

    @Override // X3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(v<c> vVar, File file, i iVar) throws Throwable {
        try {
            a.e(vVar.get().c(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            }
            return false;
        }
    }
}
