package p063db;

/* JADX INFO: compiled from: PushConnectionListener.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d {
    boolean a(int i10, Throwable th);

    void c(Throwable th);

    void onConnected();

    void onConnectionFailed(Throwable th);

    default void b(int i10, String str, int i11) {
    }

    default void d(int i10, String str, int i11) {
    }
}
