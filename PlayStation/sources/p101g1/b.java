package p101g1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;
import p085f1.InterfaceC2175f;
import p085f1.o;

/* JADX INFO: compiled from: CacheDataSink.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2175f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p101g1.a f33684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f33687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f33688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f33689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f33690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f33692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private q f33693j;

    /* JADX INFO: compiled from: CacheDataSink.java */
    public static final class a extends p101g1.a.C0400a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: renamed from: g1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheDataSink.java */
    public static final class C0401b implements InterfaceC2175f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p101g1.a f33694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f33695b = 5242880;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f33696c = 20480;

        @Override // p085f1.InterfaceC2175f.a
        public InterfaceC2175f a() {
            return new b((p101g1.a) C1774a.f(this.f33694a), this.f33695b, this.f33696c);
        }

        public C0401b b(p101g1.a aVar) {
            this.f33694a = aVar;
            return this;
        }
    }

    public b(p101g1.a aVar, long j10, int i10) {
        C1774a.i(j10 > 0 || j10 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j10 != -1 && j10 < 2097152) {
            r.i("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f33684a = (p101g1.a) C1774a.f(aVar);
        this.f33685b = j10 == -1 ? Long.MAX_VALUE : j10;
        this.f33686c = i10;
    }

    private void b() {
        OutputStream outputStream = this.f33690g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            S.p(this.f33690g);
            this.f33690g = null;
            File file = (File) S.l(this.f33689f);
            this.f33689f = null;
            this.f33684a.h(file, this.f33691h);
        } catch (Throwable th) {
            S.p(this.f33690g);
            this.f33690g = null;
            File file2 = (File) S.l(this.f33689f);
            this.f33689f = null;
            file2.delete();
            throw th;
        }
    }

    private void c(o oVar) {
        long j10 = oVar.f32415h;
        this.f33689f = this.f33684a.a((String) S.l(oVar.f32416i), oVar.f32414g + this.f33692i, j10 != -1 ? Math.min(j10 - this.f33692i, this.f33688e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f33689f);
        if (this.f33686c > 0) {
            q qVar = this.f33693j;
            if (qVar == null) {
                this.f33693j = new q(fileOutputStream, this.f33686c);
            } else {
                qVar.b(fileOutputStream);
            }
            this.f33690g = this.f33693j;
        } else {
            this.f33690g = fileOutputStream;
        }
        this.f33691h = 0L;
    }

    @Override // p085f1.InterfaceC2175f
    public void a(o oVar) throws a {
        C1774a.f(oVar.f32416i);
        if (oVar.f32415h == -1 && oVar.d(2)) {
            this.f33687d = null;
            return;
        }
        this.f33687d = oVar;
        this.f33688e = oVar.d(4) ? this.f33685b : Long.MAX_VALUE;
        this.f33692i = 0L;
        try {
            c(oVar);
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    @Override // p085f1.InterfaceC2175f
    public void close() throws a {
        if (this.f33687d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    @Override // p085f1.InterfaceC2175f
    public void j(byte[] bArr, int i10, int i11) throws a {
        o oVar = this.f33687d;
        if (oVar == null) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f33691h == this.f33688e) {
                    b();
                    c(oVar);
                }
                int iMin = (int) Math.min(i11 - i12, this.f33688e - this.f33691h);
                ((OutputStream) S.l(this.f33690g)).write(bArr, i10 + i12, iMin);
                i12 += iMin;
                long j10 = iMin;
                this.f33691h += j10;
                this.f33692i += j10;
            } catch (IOException e10) {
                throw new a(e10);
            }
        }
    }
}
