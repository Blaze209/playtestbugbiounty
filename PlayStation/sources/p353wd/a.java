package p353wd;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f48257q = 0;

    w c() {
        return new w(this);
    }

    public void j(OutputStream outputStream) throws IOException {
        int iE = e();
        f fVarJ = f.J(outputStream, f.u(f.v(iE) + iE));
        fVarJ.o0(iE);
        g(fVarJ);
        fVarJ.I();
    }

    /* JADX INFO: renamed from: wd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0571a<BuilderType extends AbstractC0571a> implements q.a {
        protected static w k(q qVar) {
            return new w(qVar);
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: j */
        public abstract BuilderType t(e eVar, g gVar);

        /* JADX INFO: renamed from: wd.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageLite.java */
        static final class C0572a extends FilterInputStream {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f48258q;

            C0572a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f48258q = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f48258q);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f48258q <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f48258q--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f48258q));
                if (jSkip >= 0) {
                    this.f48258q = (int) (((long) this.f48258q) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f48258q;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f48258q -= i13;
                }
                return i13;
            }
        }
    }
}
