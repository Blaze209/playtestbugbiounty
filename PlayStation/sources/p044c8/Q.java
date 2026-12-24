package p044c8;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Q implements Comparator {
    protected Q() {
    }

    public Q a() {
        return new W(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
