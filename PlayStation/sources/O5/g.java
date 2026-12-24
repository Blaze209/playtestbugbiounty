package O5;

/* JADX INFO: compiled from: DefaultCloseableImage.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends a {
    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        M4.a.L("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
