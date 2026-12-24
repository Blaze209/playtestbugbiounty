package androidx.core.os;

/* JADX INFO: compiled from: OperationCanceledException.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends RuntimeException {
    public k() {
        this(null);
    }

    public k(String str) {
        super(p340w0.b.e(str, "The operation has been canceled."));
    }
}
