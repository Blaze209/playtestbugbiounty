package p141ib;

import Pb.f;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import p079eb.g;
import p261qb.e;

/* JADX INFO: compiled from: BaseAccountManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements p141ib.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ boolean f37065k = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f37067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p201mb.b f37068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p261qb.d f37069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p246pb.d f37070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f37071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f37072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f37073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f37074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f37075j = null;

    /* JADX INFO: compiled from: BaseAccountManagerDelegate.java */
    class a implements g.d {
        a() {
        }

        @Override // ib.g.d
        public void a() {
            d.this.I().e();
            d.this.G().b(p171kb.a.Invalidated, null);
            d.this.b();
        }

        @Override // ib.g.d
        public boolean b() {
            return !d.this.K();
        }
    }

    /* JADX INFO: compiled from: BaseAccountManagerDelegate.java */
    class b extends e<Void> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37077c;

        b(String str) {
            this.f37077c = str;
        }

        @Override // p261qb.e
        protected void m(p201mb.b bVar) {
            int i10 = c.f37079a[bVar.a().ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException(bVar.a().name());
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Void d(p201mb.b bVar, Void r10) {
            bVar.b(p171kb.a.SignedOut, null);
            return r10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Void c(p201mb.b bVar, Exception exc) throws Exception {
            bVar.b(p171kb.a.SignedOut, null);
            throw exc;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p261qb.e
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Void i(p201mb.b bVar) {
            d.this.I().i(this.f37077c);
            d.this.y(null);
            return null;
        }
    }

    /* JADX INFO: compiled from: BaseAccountManagerDelegate.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37079a;

        static {
            int[] iArr = new int[p171kb.a.values().length];
            f37079a = iArr;
            try {
                iArr[p171kb.a.Disposed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37079a[p171kb.a.Invalidated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public d(Context context, List<e> list, int i10, i iVar) {
        if (!f37065k && context == null) {
            throw new AssertionError();
        }
        Context applicationContext = context.getApplicationContext();
        this.f37066a = applicationContext;
        e eVar = list.get(i10);
        this.f37072g = eVar;
        this.f37067b = new Handler(applicationContext.getMainLooper());
        this.f37070e = new p246pb.d(context, eVar.k());
        this.f37071f = Eb.a.b(D()).a();
        p201mb.b bVar = new p201mb.b(p171kb.a.SignedOut, iVar);
        this.f37068c = bVar;
        this.f37069d = new p261qb.d(bVar);
        this.f37074i = new f(context);
        Ob.d.d(context);
        g gVar = new g(context, list, i10, new a());
        this.f37073h = gVar;
        gVar.n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Map<String, String> H() {
        return p126hb.b.c().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K() {
        int i10 = c.f37079a[this.f37068c.a().ordinal()];
        return i10 == 1 || i10 == 2;
    }

    public boolean A() {
        return Db.d.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String B() {
        return this.f37075j;
    }

    protected p141ib.c C() {
        return this.f37072g.e();
    }

    protected Context D() {
        return this.f37066a;
    }

    protected p171kb.a E() {
        return this.f37068c.a();
    }

    protected e F() {
        return this.f37072g;
    }

    protected p201mb.b G() {
        return this.f37068c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public p246pb.d I() {
        return this.f37070e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f J() {
        return this.f37074i;
    }

    protected void L() {
        if (K()) {
            throw new g();
        }
    }

    @Override // p141ib.a
    public Integer a() {
        return null;
    }

    @Override // p141ib.a
    public void b() {
        p171kb.a aVar = p171kb.a.Disposed;
        if (aVar.equals(E())) {
            return;
        }
        this.f37068c.b(aVar, null);
        this.f37073h.o();
        w(true);
    }

    @Override // p141ib.a
    public boolean c(String str) {
        try {
            L();
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            p291sb.d dVarA = p291sb.d.a();
            String strC = dVarA.c();
            if (!dVarA.e(str)) {
                return false;
            }
            String strC2 = dVarA.c();
            if (strC.equals(strC2)) {
                return true;
            }
            t(new b(strC2));
            return true;
        } catch (g unused) {
            return false;
        }
    }

    @Override // p141ib.a
    public String f() {
        return p291sb.d.a().c();
    }

    @Override // p141ib.a
    public String i() {
        return s(null);
    }

    @Override // p141ib.a
    public boolean p(boolean z10, boolean z11) {
        Db.d.d(z10);
        Db.d.c(z11);
        return true;
    }

    protected Handler r(Handler handler) {
        return handler != null ? handler : this.f37067b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String s(Bundle bundle) {
        return bundle != null ? bundle.getString("DRm", this.f37071f) : this.f37071f;
    }

    protected <V> p261qb.c<V> t(e<V> eVar) {
        return this.f37069d.b(eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void u(String str, String str2, String str3, String str4, String str5, String str6) {
        y(str);
        I().j(str2, str, str3, str4, str5, str6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(p201mb.b bVar) {
        y(null);
        I().e();
        J().d(f());
        bVar.b(p171kb.a.SignedOut, null);
    }

    protected void w(boolean z10) {
        this.f37069d.c(z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void y(String str) {
        this.f37075j = str;
    }

    public boolean z() {
        return Db.d.a();
    }
}
