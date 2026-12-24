package p116h1;

import S8.o;
import Z0.F;
import android.net.Uri;
import com.google.common.util.concurrent.x;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import ke.B;
import ke.C;
import ke.C2911d;
import ke.D;
import ke.E;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.u;
import p037c1.C1774a;
import p037c1.S;
import p085f1.A;
import p085f1.AbstractC2171b;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.l;
import p085f1.v;
import p085f1.w;
import p085f1.y;
import p085f1.z;

/* JADX INFO: compiled from: OkHttpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC2171b implements InterfaceC2176g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2912e.a f35408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z f35409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f35410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2911d f35411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z f35412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o<String> f35413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p085f1.o f35414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private D f35415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private InputStream f35416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f35419p;

    /* JADX INFO: renamed from: h1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OkHttpDataSource.java */
    class C0409a implements InterfaceC2913f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x f35420q;

        C0409a(x xVar) {
            this.f35420q = xVar;
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e interfaceC2912e, D d10) {
            this.f35420q.E(d10);
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
            this.f35420q.F(iOException);
        }
    }

    /* JADX INFO: compiled from: OkHttpDataSource.java */
    public static final class b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f35422a = new z();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2912e.a f35423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f35424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private H f35425d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C2911d f35426e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private o<String> f35427f;

        public b(InterfaceC2912e.a aVar) {
            this.f35423b = aVar;
        }

        @Override // p085f1.InterfaceC2176g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a() {
            a aVar = new a(this.f35423b, this.f35424c, this.f35426e, this.f35422a, this.f35427f, null);
            H h10 = this.f35425d;
            if (h10 != null) {
                aVar.k(h10);
            }
            return aVar;
        }

        public final b c(Map<String, String> map) {
            this.f35422a.a(map);
            return this;
        }

        public b d(H h10) {
            this.f35425d = h10;
            return this;
        }

        public b e(String str) {
            this.f35424c = str;
            return this;
        }
    }

    static {
        F.a("media3.datasource.okhttp");
    }

    /* synthetic */ a(InterfaceC2912e.a aVar, String str, C2911d c2911d, z zVar, o oVar, C0409a c0409a) {
        this(aVar, str, c2911d, zVar, oVar);
    }

    private void s() {
        D d10 = this.f35415l;
        if (d10 != null) {
            ((E) C1774a.f(d10.getBody())).close();
            this.f35415l = null;
        }
        this.f35416m = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private D t(InterfaceC2912e interfaceC2912e) throws IOException {
        x xVarI = x.I();
        interfaceC2912e.D(new C0409a(xVarI));
        try {
            return (D) xVarI.get();
        } catch (InterruptedException unused) {
            interfaceC2912e.cancel();
            throw new InterruptedIOException();
        } catch (ExecutionException e10) {
            throw new IOException(e10);
        }
    }

    private B u(p085f1.o oVar) throws w {
        long j10 = oVar.f32414g;
        long j11 = oVar.f32415h;
        u uVarL = u.l(oVar.f32408a.toString());
        if (uVarL == null) {
            throw new w("Malformed URL", oVar, 1004, 1);
        }
        B.a aVarN = new B.a().n(uVarL);
        C2911d c2911d = this.f35411h;
        if (c2911d != null) {
            aVarN.c(c2911d);
        }
        HashMap map = new HashMap();
        z zVar = this.f35412i;
        if (zVar != null) {
            map.putAll(zVar.b());
        }
        map.putAll(this.f35409f.b());
        map.putAll(oVar.f32412e);
        for (Map.Entry entry : map.entrySet()) {
            aVarN.e((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = A.a(j10, j11);
        if (strA != null) {
            aVarN.a("Range", strA);
        }
        String str = this.f35410g;
        if (str != null) {
            aVarN.a("User-Agent", str);
        }
        if (!oVar.d(1)) {
            aVarN.a("Accept-Encoding", "identity");
        }
        byte[] bArr = oVar.f32411d;
        aVarN.g(oVar.b(), bArr != null ? C.f(bArr) : oVar.f32410c == 2 ? C.f(S.f22452f) : null);
        return aVarN.b();
    }

    private int v(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f35418o;
        if (j10 != -1) {
            long j11 = j10 - this.f35419p;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) S.l(this.f35416m)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f35419p += (long) i12;
        o(i12);
        return i12;
    }

    private void w(long j10, p085f1.o oVar) throws w {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            try {
                int i10 = ((InputStream) S.l(this.f35416m)).read(bArr, 0, (int) Math.min(j10, 4096));
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i10 == -1) {
                    throw new w(oVar, 2008, 1);
                }
                j10 -= (long) i10;
                o(i10);
            } catch (IOException e10) {
                if (!(e10 instanceof w)) {
                    throw new w(oVar, 2000, 1);
                }
                throw ((w) e10);
            }
        }
    }

    @Override // p085f1.InterfaceC2176g
    public long a(p085f1.o oVar) throws w {
        byte[] bArrB;
        this.f35414k = oVar;
        long j10 = 0;
        this.f35419p = 0L;
        this.f35418o = 0L;
        q(oVar);
        try {
            D dT = t(this.f35408e.a(u(oVar)));
            this.f35415l = dT;
            E e10 = (E) C1774a.f(dT.getBody());
            this.f35416m = e10.b();
            int code = dT.getCode();
            if (!dT.h1()) {
                if (code == 416) {
                    if (oVar.f32414g == A.c(dT.getHeaders().b("Content-Range"))) {
                        this.f35417n = true;
                        r(oVar);
                        long j11 = oVar.f32415h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                try {
                    bArrB = U8.a.b((InputStream) C1774a.f(this.f35416m));
                } catch (IOException unused) {
                    bArrB = S.f22452f;
                }
                byte[] bArr = bArrB;
                Map<String, List<String>> mapP = dT.getHeaders().p();
                s();
                throw new y(code, dT.getMessage(), code == 416 ? new l(2008) : null, mapP, oVar, bArr);
            }
            ke.x f38232u = e10.getF38232u();
            String mediaType = f38232u != null ? f38232u.getMediaType() : "";
            o<String> oVar2 = this.f35413j;
            if (oVar2 != null && !oVar2.apply(mediaType)) {
                s();
                throw new p085f1.x(mediaType, oVar);
            }
            if (code == 200) {
                long j12 = oVar.f32414g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            long j13 = oVar.f32415h;
            if (j13 != -1) {
                this.f35418o = j13;
            } else {
                long contentLength = e10.getContentLength();
                this.f35418o = contentLength != -1 ? contentLength - j10 : -1L;
            }
            this.f35417n = true;
            r(oVar);
            try {
                w(j10, oVar);
                return this.f35418o;
            } catch (w e11) {
                s();
                throw e11;
            }
        } catch (IOException e12) {
            throw w.c(e12, oVar, 1);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        if (this.f35417n) {
            this.f35417n = false;
            p();
            s();
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        D d10 = this.f35415l;
        return d10 == null ? Collections.emptyMap() : d10.getHeaders().p();
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        D d10 = this.f35415l;
        if (d10 == null) {
            return null;
        }
        return Uri.parse(d10.getRequest().getUrl().getUrl());
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws w {
        try {
            return v(bArr, i10, i11);
        } catch (IOException e10) {
            throw w.c(e10, (p085f1.o) S.l(this.f35414k), 2);
        }
    }

    private a(InterfaceC2912e.a aVar, String str, C2911d c2911d, z zVar, o<String> oVar) {
        super(true);
        this.f35408e = (InterfaceC2912e.a) C1774a.f(aVar);
        this.f35410g = str;
        this.f35411h = c2911d;
        this.f35412i = zVar;
        this.f35413j = oVar;
        this.f35409f = new z();
    }
}
