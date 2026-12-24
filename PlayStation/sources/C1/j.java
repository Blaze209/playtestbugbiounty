package C1;

import Z0.J;
import java.io.FileNotFoundException;
import java.io.IOException;
import p085f1.u;
import p085f1.y;

/* JADX INFO: compiled from: DefaultLoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1213a;

    public j() {
        this(-1);
    }

    @Override // C1.k
    public long a(k.c cVar) {
        IOException iOException = cVar.f1222c;
        if ((iOException instanceof J) || (iOException instanceof FileNotFoundException) || (iOException instanceof u) || (iOException instanceof l.h) || p085f1.l.a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f1223d - 1) * 1000, 5000);
    }

    @Override // C1.k
    public k.b b(k.a aVar, k.c cVar) {
        if (!e(cVar.f1222c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new k.b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new k.b(2, 60000L);
        }
        return null;
    }

    @Override // C1.k
    public int d(int i10) {
        int i11 = this.f1213a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }

    protected boolean e(IOException iOException) {
        if (!(iOException instanceof y)) {
            return false;
        }
        int i10 = ((y) iOException).f32477w;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    public j(int i10) {
        this.f1213a = i10;
    }
}
