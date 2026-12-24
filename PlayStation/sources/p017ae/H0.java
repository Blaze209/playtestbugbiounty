package p017ae;

import kotlin.Metadata;
import p082ee.C2168k;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lae/H0;", "Lae/J;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "L1", "(ILjava/lang/String;)Lae/J;", "O1", "N1", "()Lae/H0;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class H0 extends J {
    @Override // p017ae.J
    public J L1(int parallelism, String name) {
        C2168k.a(parallelism);
        return C2168k.b(this, name);
    }

    public abstract H0 N1();

    protected final String O1() {
        H0 h0N1;
        H0 h0C = C1300c0.c();
        if (this == h0C) {
            return "Dispatchers.Main";
        }
        try {
            h0N1 = h0C.N1();
        } catch (UnsupportedOperationException unused) {
            h0N1 = null;
        }
        if (this == h0N1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // p017ae.J
    public String toString() {
        String strO1 = O1();
        if (strO1 != null) {
            return strO1;
        }
        return Q.a(this) + '@' + Q.b(this);
    }
}
