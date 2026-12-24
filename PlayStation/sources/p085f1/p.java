package p085f1;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: DefaultDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<H> f32430b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2176g f32431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC2176g f32432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC2176g f32433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC2176g f32434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC2176g f32435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC2176g f32436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InterfaceC2176g f32437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC2176g f32438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC2176g f32439k;

    /* JADX INFO: compiled from: DefaultDataSource.java */
    public static final class a implements InterfaceC2176g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f32440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2176g.a f32441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private H f32442c;

        public a(Context context) {
            this(context, new q.b());
        }

        @Override // p085f1.InterfaceC2176g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p a() {
            p pVar = new p(this.f32440a, this.f32441b.a());
            H h10 = this.f32442c;
            if (h10 != null) {
                pVar.k(h10);
            }
            return pVar;
        }

        public a(Context context, InterfaceC2176g.a aVar) {
            this.f32440a = context.getApplicationContext();
            this.f32441b = aVar;
        }
    }

    public p(Context context, InterfaceC2176g interfaceC2176g) {
        this.f32429a = context.getApplicationContext();
        this.f32431c = (InterfaceC2176g) C1774a.f(interfaceC2176g);
    }

    private void o(InterfaceC2176g interfaceC2176g) {
        for (int i10 = 0; i10 < this.f32430b.size(); i10++) {
            interfaceC2176g.k(this.f32430b.get(i10));
        }
    }

    private InterfaceC2176g p() {
        if (this.f32433e == null) {
            C2170a c2170a = new C2170a(this.f32429a);
            this.f32433e = c2170a;
            o(c2170a);
        }
        return this.f32433e;
    }

    private InterfaceC2176g q() {
        if (this.f32434f == null) {
            C2173d c2173d = new C2173d(this.f32429a);
            this.f32434f = c2173d;
            o(c2173d);
        }
        return this.f32434f;
    }

    private InterfaceC2176g r() {
        if (this.f32437i == null) {
            C2174e c2174e = new C2174e();
            this.f32437i = c2174e;
            o(c2174e);
        }
        return this.f32437i;
    }

    private InterfaceC2176g s() {
        if (this.f32432d == null) {
            t tVar = new t();
            this.f32432d = tVar;
            o(tVar);
        }
        return this.f32432d;
    }

    private InterfaceC2176g t() {
        if (this.f32438j == null) {
            E e10 = new E(this.f32429a);
            this.f32438j = e10;
            o(e10);
        }
        return this.f32438j;
    }

    private InterfaceC2176g u() {
        if (this.f32435g == null) {
            try {
                InterfaceC2176g interfaceC2176g = (InterfaceC2176g) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f32435g = interfaceC2176g;
                o(interfaceC2176g);
            } catch (ClassNotFoundException unused) {
                r.i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f32435g == null) {
                this.f32435g = this.f32431c;
            }
        }
        return this.f32435g;
    }

    private InterfaceC2176g v() {
        if (this.f32436h == null) {
            I i10 = new I();
            this.f32436h = i10;
            o(i10);
        }
        return this.f32436h;
    }

    private void w(InterfaceC2176g interfaceC2176g, H h10) {
        if (interfaceC2176g != null) {
            interfaceC2176g.k(h10);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) {
        C1774a.h(this.f32439k == null);
        String scheme = oVar.f32408a.getScheme();
        if (S.S0(oVar.f32408a)) {
            String path = oVar.f32408a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f32439k = s();
            } else {
                this.f32439k = p();
            }
        } else if ("asset".equals(scheme)) {
            this.f32439k = p();
        } else if ("content".equals(scheme)) {
            this.f32439k = q();
        } else if ("rtmp".equals(scheme)) {
            this.f32439k = u();
        } else if ("udp".equals(scheme)) {
            this.f32439k = v();
        } else if ("data".equals(scheme)) {
            this.f32439k = r();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f32439k = t();
        } else {
            this.f32439k = this.f32431c;
        }
        return this.f32439k.a(oVar);
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        InterfaceC2176g interfaceC2176g = this.f32439k;
        if (interfaceC2176g != null) {
            try {
                interfaceC2176g.close();
            } finally {
                this.f32439k = null;
            }
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        InterfaceC2176g interfaceC2176g = this.f32439k;
        return interfaceC2176g == null ? Collections.emptyMap() : interfaceC2176g.h();
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
        C1774a.f(h10);
        this.f32431c.k(h10);
        this.f32430b.add(h10);
        w(this.f32432d, h10);
        w(this.f32433e, h10);
        w(this.f32434f, h10);
        w(this.f32435g, h10);
        w(this.f32436h, h10);
        w(this.f32437i, h10);
        w(this.f32438j, h10);
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        InterfaceC2176g interfaceC2176g = this.f32439k;
        if (interfaceC2176g == null) {
            return null;
        }
        return interfaceC2176g.m();
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        return ((InterfaceC2176g) C1774a.f(this.f32439k)).read(bArr, i10, i11);
    }
}
