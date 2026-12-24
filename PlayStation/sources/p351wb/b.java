package p351wb;

import Lb.k;
import Ob.o;
import Ob.q;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: SsoServiceDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f48208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pb.f f48210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ab.a<b> f48211d = new Ab.a<>(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p366xb.a f48212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f48213f;

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class c extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lb.d f48218h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f48219i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, Bundle bundle, boolean z10, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, z10, aVar);
            this.f48219i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p351wb.c, Ab.b
        /* JADX INFO: renamed from: l */
        public Bundle c(b bVar, Bundle bundle) {
            if (!TextUtils.isEmpty(this.f48218h.h())) {
                bundle.putString("Dsn", this.f48218h.h());
            }
            return super.c(bVar, bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48219i);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strB = fVar.b();
            Jb.b bVarL = fVar.l();
            if (!bVarL.g()) {
                throw new Kb.d(-2146303998);
            }
            Lb.d dVarM = fVar.m();
            this.f48218h = dVarM;
            dVarM.p(b.n());
            if (TextUtils.isEmpty(this.f48218h.j())) {
                throw new Kb.d(-2146303998);
            }
            Uri uriA = k.A(strB);
            String strA = b.this.s().a(uriA);
            SSLSocketFactory sSLSocketFactoryL = b.l(strB);
            if (TextUtils.isEmpty(strA)) {
                throw new Kb.d(-2146435071);
            }
            String strF = k.F(strB, bVarL, this.f48218h, strA, sSLSocketFactoryL);
            if (strF != null) {
                return b.k(strF, strA, uriA, t());
            }
            return n(b.this.p(), k.n(strB, "code", bVarL, this.f48218h), bVarL.c()).d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) throws Kb.d {
            w(this.f48219i);
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class d extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lb.d f48221h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f48222i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, Bundle bundle, boolean z10, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, z10, aVar);
            this.f48222i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p351wb.c, Ab.b
        /* JADX INFO: renamed from: l */
        public Bundle c(b bVar, Bundle bundle) {
            if (!TextUtils.isEmpty(this.f48221h.h())) {
                bundle.putString("Dsn", this.f48221h.h());
            }
            return super.c(bVar, bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.h, Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48222i);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strB = fVar.b();
            Jb.b bVarL = fVar.l();
            if (!bVarL.f()) {
                throw new Kb.d(-2146303998);
            }
            Lb.d dVarM = fVar.m();
            this.f48221h = dVarM;
            dVarM.p(b.n());
            if (TextUtils.isEmpty(this.f48221h.j())) {
                throw new Kb.d(-2146303998);
            }
            if (fVar.s()) {
                return n(b.this.p(), k.n(strB, "code", bVarL, this.f48221h), bVarL.c()).d();
            }
            SSLSocketFactory sSLSocketFactoryL = b.l(strB);
            String strP = b.this.r().a().equals(fVar.i()) ? fVar.p() : null;
            if (TextUtils.isEmpty(strP)) {
                throw new Kb.d(-2146435070);
            }
            Jb.h hVarJ = k.J(strB, bVarL, this.f48221h, strP, sSLSocketFactoryL);
            Lb.c cVarQ = k.q(strB, hVarJ);
            b.this.r().d(s(this.f48222i));
            b.this.r().c(fVar.h(), cVarQ.f5642a);
            Uri uriA = k.A(strB);
            return b.i(hVarJ, cVarQ, b.this.s().a(uriA), uriA, t());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) throws Kb.d {
            w(this.f48222i);
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class e extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lb.d f48224h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f48225i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, Bundle bundle, boolean z10, Bb.a aVar, boolean z11, Bundle bundle2) {
            super(context, bundle, z10, aVar, z11);
            this.f48225i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p351wb.c, Ab.b
        /* JADX INFO: renamed from: l */
        public Bundle c(b bVar, Bundle bundle) {
            if (!TextUtils.isEmpty(this.f48224h.h())) {
                bundle.putString("Dsn", this.f48224h.h());
            }
            if (bundle.getBoolean("ROT", false)) {
                q.e(bundle.getBundle("XA2"), b.this.s());
            }
            return super.c(bVar, bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.h, Kb.d {
            String strY;
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48225i);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strB = fVar.b();
            Jb.b bVarL = fVar.l();
            if (!bVarL.f()) {
                throw new Kb.d(-2146303998);
            }
            Lb.d dVarM = fVar.m();
            this.f48224h = dVarM;
            dVarM.p(b.n());
            if (TextUtils.isEmpty(this.f48224h.j())) {
                throw new Kb.d(-2146303998);
            }
            Uri uriA = k.A(strB);
            String strA = b.this.s().a(uriA);
            String strZ = k.z(strA);
            if (TextUtils.isEmpty(strZ)) {
                throw new Kb.d(-2146435071);
            }
            if (b.this.f48213f) {
                strY = k.y(strA);
                o.o("SsoServiceDelegate", "DARS cookie unavailable for SSO grant, sending NPSSO only", new Object[0]);
            } else {
                strY = null;
            }
            String str = strY;
            Jb.h hVarI = k.I(strB, bVarL, this.f48224h, strZ, str, b.l(strB));
            Lb.c cVarQ = k.q(strB, hVarI);
            b.this.r().d(s(this.f48225i));
            b.this.r().c(fVar.h(), cVarQ.f5642a);
            return b.i(hVarI, cVarQ, strA, uriA, t());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) throws Kb.d {
            w(this.f48225i);
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class g extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lb.d f48228h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f48229i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context, Bundle bundle, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, aVar);
            this.f48229i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p351wb.c, Ab.b
        /* JADX INFO: renamed from: l */
        public Bundle c(b bVar, Bundle bundle) {
            if (!TextUtils.isEmpty(this.f48228h.h())) {
                bundle.putString("Dsn", this.f48228h.h());
            }
            return super.c(bVar, bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.h, Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48229i);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strB = fVar.b();
            Jb.b bVarL = fVar.l();
            if (!bVarL.f()) {
                throw new Kb.d(-2146303998);
            }
            Lb.d dVarM = fVar.m();
            this.f48228h = dVarM;
            dVarM.p(b.n());
            if (TextUtils.isEmpty(this.f48228h.j())) {
                throw new Kb.d(-2146303998);
            }
            Jb.h hVarH = k.H(strB, bVarL, this.f48228h, fVar.o(), b.l(strB));
            Lb.c cVarQ = k.q(strB, hVarH);
            b.this.r().d(s(this.f48229i));
            b.this.r().c(fVar.h(), cVarQ.f5642a);
            Uri uriA = k.A(strB);
            return b.i(hVarH, cVarQ, b.this.s().a(uriA), uriA, t());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) throws Kb.d {
            w(this.f48229i);
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class h extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lb.d f48231h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f48232i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, Bundle bundle, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, aVar);
            this.f48232i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p351wb.c, Ab.b
        /* JADX INFO: renamed from: l */
        public Bundle c(b bVar, Bundle bundle) {
            if (!TextUtils.isEmpty(this.f48231h.h())) {
                bundle.putString("Dsn", this.f48231h.h());
            }
            return super.c(bVar, bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48232i);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strB = fVar.b();
            Jb.b bVarL = fVar.l();
            Uri uriW = k.w(strB);
            boolean z10 = this.f48232i.getBoolean("yxT");
            Lb.d dVarM = fVar.m();
            this.f48231h = dVarM;
            dVarM.p(b.n());
            String strA = b.this.s().a(uriW);
            SSLSocketFactory sSLSocketFactoryL = b.l(strB);
            Bundle bundle = new Bundle();
            try {
                if (k.K(strB, bVarL, strA, this.f48231h, sSLSocketFactoryL)) {
                    b.this.r().b(fVar.h());
                    b.this.s().d(strB);
                    bundle.putBoolean("booleanResult", true);
                } else {
                    bundle.putBoolean("booleanResult", false);
                }
                return bundle;
            } finally {
                if (z10 && !bundle.getBoolean("booleanResult")) {
                    b.this.r().b(fVar.h());
                    b.this.s().d(strB);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) throws Kb.d {
            w(this.f48232i);
        }
    }

    public b(Context context, boolean z10) {
        this.f48208a = context;
        this.f48209b = context.getPackageName();
        this.f48212e = new p366xb.a(context);
        this.f48210c = new Pb.f(context);
        this.f48213f = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle i(Jb.h hVar, Lb.c cVar, String str, Uri uri, p351wb.a aVar) {
        return p396zb.i.b(hVar, cVar, aVar.a() ? q.h(uri, str, hVar.f4477f, hVar.f4482k, hVar.f4483l) : null).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle k(String str, String str2, Uri uri, p351wb.a aVar) {
        return p396zb.i.a(str, aVar.a() ? q.h(uri, str2, null, null, null) : null).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SSLSocketFactory l(String str) {
        return p336vb.b.c().d(k.A(str).getHost());
    }

    private Bundle m(Bundle bundle) {
        o.o("SsoServiceDelegate", "onGetAccountDigest", new Object[0]);
        return c(new f(h(), bundle, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> n() {
        return p336vb.b.c().b();
    }

    private Bundle o(Bundle bundle) {
        o.o("SsoServiceDelegate", "onGetStoredSsoToken", new Object[0]);
        return c(new i(h(), bundle, null, bundle));
    }

    private Bundle q(Bundle bundle) {
        o.o("SsoServiceDelegate", "onRemoveStoredSsoToken", new Object[0]);
        return c(new a(h(), bundle, null, bundle));
    }

    private Bundle t(Bundle bundle) {
        o.o("SsoServiceDelegate", "getTokenByAuthCode", new Object[0]);
        Bb.a aVarW = Bb.a.w(h(), bundle);
        aVarW.h();
        return c(new g(h(), bundle, aVarW, bundle));
    }

    private Bundle u(Bundle bundle) {
        Bb.a aVarW = Bb.a.w(h(), bundle);
        aVarW.i();
        return c(new d(h(), bundle, true, aVarW, bundle));
    }

    private Bundle v(Bundle bundle) {
        Bb.a aVarW = Bb.a.w(h(), bundle);
        if (this.f48213f) {
            aVarW.k();
        } else {
            aVarW.j();
        }
        return c(new e(h(), bundle, true, aVarW, this.f48213f, bundle));
    }

    private Bundle w(Bundle bundle) {
        Bb.a aVarW = Bb.a.w(h(), bundle);
        aVarW.l();
        return c(new c(h(), bundle, true, aVarW, bundle));
    }

    private Bundle x(Bundle bundle) {
        Bb.a aVarW = Bb.a.w(h(), bundle);
        aVarW.v();
        return c(new C0569b(h(), bundle, true, aVarW, bundle));
    }

    private Bundle y(Bundle bundle) {
        o.o("SsoServiceDelegate", "onSetStoredSsoToken", new Object[0]);
        return c(new j(h(), bundle, null, bundle));
    }

    private Bundle z(Bundle bundle) {
        o.o("SsoServiceDelegate", "doSignOut", new Object[0]);
        Bb.a aVarW = Bb.a.w(h(), bundle);
        aVarW.n();
        return c(new h(h(), bundle, aVarW, bundle));
    }

    protected Bundle c(p351wb.c cVar) {
        int iA = this.f48211d.a(cVar);
        Bundle bundle = new Bundle();
        bundle.putInt("M8j", iA);
        return bundle;
    }

    public boolean f(Bundle bundle) {
        bundle.setClassLoader(getClass().getClassLoader());
        int i10 = bundle.getInt("M8j", 0);
        if (i10 != 0) {
            return this.f48211d.c(i10, true);
        }
        return false;
    }

    protected Context h() {
        return this.f48208a;
    }

    public Bundle j(Bundle bundle) {
        switch (bundle.getInt("kxl", 0)) {
            case 1:
                return u(bundle);
            case 2:
            default:
                return null;
            case 3:
                return t(bundle);
            case 4:
                return m(bundle);
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return z(bundle);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return v(bundle);
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return o(bundle);
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return q(bundle);
            case 9:
                return w(bundle);
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return x(bundle);
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return y(bundle);
        }
    }

    protected String p() {
        return this.f48209b;
    }

    protected p366xb.a r() {
        return this.f48212e;
    }

    protected Pb.f s() {
        return this.f48210c;
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class a extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f48214h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Bundle bundle, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, aVar);
            this.f48214h = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48214h);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            k.E(b.this.s(), k.A(fVar.b()));
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", true);
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) {
        }
    }

    /* JADX INFO: renamed from: wb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class C0569b extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f48216h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0569b(Context context, Bundle bundle, boolean z10, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, z10, aVar);
            this.f48216h = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p351wb.c, Ab.b
        /* JADX INFO: renamed from: l */
        public Bundle c(b bVar, Bundle bundle) {
            return super.c(bVar, bundle);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48216h);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strB = fVar.b();
            String string = this.f48216h.getString("5Kv");
            String strZ = k.z(string);
            String strY = k.y(string);
            Jb.h hVarG = k.G(strB, strZ, b.l(strB));
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", true);
            bundle.putString("cSf", strZ);
            bundle.putString("bRt", strY);
            bundle.putLong("l3g", hVarG.f4483l.longValue());
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) {
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class f extends p351wb.c {
        f(Context context, Bundle bundle, Bb.a aVar) {
            super(context, bundle, aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) {
            return p396zb.i.d(b.this.r().a()).d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) {
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class i extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f48234h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Context context, Bundle bundle, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, aVar);
            this.f48234h = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48234h);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            String strA = b.this.s().a(k.A(fVar.b()));
            return p396zb.i.m(k.z(strA), k.y(strA)).d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) {
        }
    }

    /* JADX INFO: compiled from: SsoServiceDelegate.java */
    class j extends p351wb.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f48236h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Context context, Bundle bundle, Bb.a aVar, Bundle bundle2) {
            super(context, bundle, aVar);
            this.f48236h = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Bundle g(b bVar) throws Kb.d {
            p381yb.f fVar = (p381yb.f) p381yb.h.c(1, this.f48236h);
            if (fVar == null) {
                throw new Kb.d(-2146303999);
            }
            Uri uriA = k.A(fVar.b());
            String string = this.f48236h.getString("5Kv");
            if (TextUtils.isEmpty(k.z(string))) {
                throw new Kb.d(-2146303998);
            }
            String strU = k.u(string, "npsso");
            if (!TextUtils.isEmpty(strU)) {
                b.this.s().e(uriA, strU.trim());
            }
            String strU2 = k.u(string, "dars");
            if (!TextUtils.isEmpty(strU2)) {
                b.this.s().e(uriA, strU2.trim());
            }
            b.this.s().h();
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", true);
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Ab.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void j(b bVar) {
        }
    }
}
