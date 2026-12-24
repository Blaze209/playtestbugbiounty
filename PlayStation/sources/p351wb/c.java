package p351wb;

import Ab.b;
import Bb.a;
import Kb.f;
import Lb.k;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.sony.snei.np.android.sso.share.service.SsoServiceResponse;
import java.util.List;
import p381yb.d;
import p381yb.h;
import p396zb.g;
import p396zb.i;

/* JADX INFO: compiled from: SsoServiceDelegateApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends b<Bundle, b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SsoServiceResponse f48238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f48239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f48240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f48241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f48242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f48243g;

    public c(Context context, Bundle bundle, a aVar) {
        this(context, bundle, false, aVar, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Bundle c(b bVar, Bundle bundle) {
        return bundle == null ? i.e(u(), -1895825153).d() : bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Bundle b(b bVar, Exception exc) {
        if (exc instanceof f) {
            String strA = ((f) exc).a();
            if (!TextUtils.isEmpty(strA)) {
                this.f48239c.putString("Dsn", strA);
            }
        }
        return i.k(u(), exc).d();
    }

    protected g n(String str, Uri uri, Uri uri2) {
        return i.l(this.f48239c, str, uri, uri2);
    }

    public void o(Bundle bundle) {
        if (this.f48238b != null) {
            v(bundle);
            this.f48238b.a(this.f48239c, bundle);
        }
    }

    protected void p(Bundle bundle, Uri uri, Uri uri2) {
        bundle.putParcelable("intent", i.l(this.f48239c, this.f48240d.getPackageName(), uri, uri2).p());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void k(b bVar) {
        a aVar = this.f48242f;
        if (aVar != null) {
            aVar.v();
        }
        super.k(bVar);
    }

    @Override // Ab.b
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void e(b bVar, Bundle bundle, Exception exc) {
        super.e(bVar, bundle, exc);
        o(bundle);
        a aVar = this.f48242f;
        if (aVar != null) {
            aVar.u(bundle);
            this.f48242f.s(bundle);
        }
    }

    protected String s(Bundle bundle) {
        return bundle.getString("androidPackageName");
    }

    protected a t() {
        return this.f48243g;
    }

    protected Context u() {
        return this.f48240d;
    }

    protected void v(Bundle bundle) {
        d dVar;
        if (Db.c.f(bundle.getInt("9qz")).e() && this.f48241e && (dVar = (d) h.c(1, this.f48239c)) != null) {
            String string = this.f48239c.getString("8Fz", "");
            Jb.b bVarL = dVar.l();
            Lb.d dVarM = dVar.m();
            try {
                p(bundle, string == "create" ? k.p(dVar.b(), "code", bVarL, dVarM) : k.o(dVar.b(), "code", bVarL, dVarM), bVarL.c());
            } catch (Kb.d e10) {
                bundle.clear();
                bundle.putAll(i.e(u(), e10.b()).d());
            }
        }
    }

    protected void w(Bundle bundle) throws Kb.d {
        if (bundle == null) {
            throw new Kb.d(-2146303998);
        }
        String string = bundle.getString("androidPackageName");
        if (TextUtils.isEmpty(string)) {
            throw new Kb.d(-2146303998);
        }
        String string2 = bundle.getString("nzD");
        if (TextUtils.isEmpty(string2)) {
            throw new Kb.d(-2146303998);
        }
        com.sony.snei.np.android.sso.service.b bVarA = com.sony.snei.np.android.sso.service.d.a();
        List<String> listC = bVarA != null ? bVarA.c() : null;
        if ((listC == null || !listC.contains(string)) && !string2.matches(String.format("^%s\\.scecompcall://.+$", string))) {
            throw new Kb.d(-2146303997);
        }
    }

    public c(Context context, Bundle bundle, boolean z10, a aVar) {
        this(context, bundle, z10, aVar, false);
    }

    public c(Context context, Bundle bundle, boolean z10, a aVar, boolean z11) {
        this.f48240d = context;
        Bundle bundle2 = new Bundle(bundle);
        this.f48239c = bundle2;
        this.f48238b = (SsoServiceResponse) bundle2.getParcelable("TnA");
        this.f48241e = z10;
        this.f48242f = aVar;
        this.f48243g = new a(bundle, z11);
    }
}
