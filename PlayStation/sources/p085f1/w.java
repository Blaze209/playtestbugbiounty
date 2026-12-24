package p085f1;

import S8.b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: HttpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public class w extends l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o f32474u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f32475v;

    public w(o oVar, int i10, int i11) {
        super(b(i10, i11));
        this.f32474u = oVar;
        this.f32475v = i11;
    }

    private static int b(int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            return 2001;
        }
        return i10;
    }

    public static w c(IOException iOException, o oVar, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !b.e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new u(iOException, oVar) : new w(iOException, oVar, i11, i10);
    }

    public w(String str, o oVar, int i10, int i11) {
        super(str, b(i10, i11));
        this.f32474u = oVar;
        this.f32475v = i11;
    }

    public w(IOException iOException, o oVar, int i10, int i11) {
        super(iOException, b(i10, i11));
        this.f32474u = oVar;
        this.f32475v = i11;
    }

    public w(String str, IOException iOException, o oVar, int i10, int i11) {
        super(str, iOException, b(i10, i11));
        this.f32474u = oVar;
        this.f32475v = i11;
    }
}
