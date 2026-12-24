package U;

import android.net.Uri;

/* JADX INFO: renamed from: U.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputResults.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1127v {
    static AbstractC1127v b(Uri uri) {
        p340w0.f.h(uri, "OutputUri cannot be null.");
        return new C1110h(uri);
    }

    public abstract Uri a();
}
