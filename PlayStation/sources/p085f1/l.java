package p085f1;

import java.io.IOException;

/* JADX INFO: compiled from: DataSourceException.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f32401q;

    public l(int i10) {
        this.f32401q = i10;
    }

    public static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof l) && ((l) cause).f32401q == 2008) {
                return true;
            }
        }
        return false;
    }

    public l(Throwable th, int i10) {
        super(th);
        this.f32401q = i10;
    }

    public l(String str, int i10) {
        super(str);
        this.f32401q = i10;
    }

    public l(String str, Throwable th, int i10) {
        super(str, th);
        this.f32401q = i10;
    }
}
