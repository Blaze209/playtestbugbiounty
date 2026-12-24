package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import p007a4.b;
import p284s4.d;
import p284s4.h;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class z implements k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f33897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f33898b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements n.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f33899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f33900b;

        a(x xVar, d dVar) {
            this.f33899a = xVar;
            this.f33900b = dVar;
        }

        @Override // g4.n.b
        public void a(p007a4.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionB = this.f33900b.b();
            if (iOExceptionB != null) {
                if (bitmap == null) {
                    throw iOExceptionB;
                }
                dVar.c(bitmap);
                throw iOExceptionB;
            }
        }

        @Override // g4.n.b
        public void b() {
            this.f33899a.c();
        }
    }

    public z(n nVar, b bVar) {
        this.f33897a = nVar;
        this.f33898b = bVar;
    }

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<Bitmap> a(InputStream inputStream, int i10, int i11, i iVar) {
        boolean z10;
        x xVar;
        if (inputStream instanceof x) {
            xVar = (x) inputStream;
            z10 = false;
        } else {
            z10 = true;
            xVar = new x(inputStream, this.f33898b);
        }
        d dVarC = d.c(xVar);
        try {
            return this.f33897a.g(new h(dVarC), i10, i11, iVar, new a(xVar, dVarC));
        } finally {
            dVarC.p();
            if (z10) {
                xVar.p();
            }
        }
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, i iVar) {
        return this.f33897a.p(inputStream);
    }
}
