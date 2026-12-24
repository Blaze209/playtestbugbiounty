package L7;

import L7.a.d;
import M7.C0852b;
import M7.C0860j;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.AbstractC2017d;
import com.google.android.gms.common.api.internal.AbstractC2037t;
import com.google.android.gms.common.api.internal.C2011a;
import com.google.android.gms.common.api.internal.C2013b;
import com.google.android.gms.common.api.internal.C2023g;
import com.google.android.gms.common.api.internal.C2028j;
import com.google.android.gms.common.api.internal.C2029k;
import com.google.android.gms.common.api.internal.C2033o;
import com.google.android.gms.common.api.internal.C2043z;
import com.google.android.gms.common.api.internal.N;
import com.google.android.gms.common.api.internal.ServiceConnectionC2030l;
import com.google.android.gms.common.api.internal.T;
import com.google.android.gms.common.api.internal.zact;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f<O extends L7.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L7.a f5613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L7.a.d f5614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2013b f5615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f5616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f5618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.r f5619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final C2023g f5620j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f5621c = new C0078a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.gms.common.api.internal.r f5622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f5623b;

        /* JADX INFO: renamed from: L7.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public static class C0078a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private com.google.android.gms.common.api.internal.r f5624a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f5625b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f5624a == null) {
                    this.f5624a = new C2011a();
                }
                if (this.f5625b == null) {
                    this.f5625b = Looper.getMainLooper();
                }
                return new a(this.f5624a, this.f5625b);
            }

            public C0078a b(Looper looper) {
                C0860j.m(looper, "Looper must not be null.");
                this.f5625b = looper;
                return this;
            }

            public C0078a c(com.google.android.gms.common.api.internal.r rVar) {
                C0860j.m(rVar, "StatusExceptionMapper must not be null.");
                this.f5624a = rVar;
                return this;
            }
        }

        private a(com.google.android.gms.common.api.internal.r rVar, Account account, Looper looper) {
            this.f5622a = rVar;
            this.f5623b = looper;
        }
    }

    public f(Activity activity, L7.a<O> aVar, O o10, a aVar2) {
        this(activity, activity, aVar, o10, aVar2);
    }

    private final AbstractC3022l A(int i10, AbstractC2037t abstractC2037t) {
        C3023m c3023m = new C3023m();
        this.f5620j.D(this, i10, abstractC2037t, c3023m, this.f5619i);
        return c3023m.a();
    }

    private final AbstractC2017d z(int i10, AbstractC2017d abstractC2017d) {
        abstractC2017d.k();
        this.f5620j.C(this, i10, abstractC2017d);
        return abstractC2017d;
    }

    public g i() {
        return this.f5618h;
    }

    protected C0852b.a j() {
        Account accountG;
        GoogleSignInAccount googleSignInAccountC;
        GoogleSignInAccount googleSignInAccountC2;
        C0852b.a aVar = new C0852b.a();
        L7.a.d dVar = this.f5614d;
        if (!(dVar instanceof L7.a.d.b) || (googleSignInAccountC2 = ((L7.a.d.b) dVar).c()) == null) {
            L7.a.d dVar2 = this.f5614d;
            accountG = dVar2 instanceof L7.a.d.InterfaceC0077a ? ((L7.a.d.InterfaceC0077a) dVar2).g() : null;
        } else {
            accountG = googleSignInAccountC2.g();
        }
        aVar.d(accountG);
        L7.a.d dVar3 = this.f5614d;
        Set<Scope> setEmptySet = (!(dVar3 instanceof L7.a.d.b) || (googleSignInAccountC = ((L7.a.d.b) dVar3).c()) == null) ? Collections.emptySet() : googleSignInAccountC.y();
        aVar.c(setEmptySet);
        aVar.e(this.f5611a.getClass().getName());
        aVar.b(this.f5611a.getPackageName());
        return aVar;
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends L7.a.b> AbstractC3022l<TResult> k(AbstractC2037t<A, TResult> abstractC2037t) {
        return A(2, abstractC2037t);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends L7.a.b> AbstractC3022l<TResult> l(AbstractC2037t<A, TResult> abstractC2037t) {
        return A(0, abstractC2037t);
    }

    @ResultIgnorabilityUnspecified
    public <A extends L7.a.b> AbstractC3022l<Void> m(C2033o<A, ?> c2033o) {
        C0860j.l(c2033o);
        C0860j.m(c2033o.f26649a.b(), "Listener has already been released.");
        C0860j.m(c2033o.f26650b.a(), "Listener has already been released.");
        return this.f5620j.w(this, c2033o.f26649a, c2033o.f26650b, c2033o.f26651c);
    }

    @ResultIgnorabilityUnspecified
    public AbstractC3022l<Boolean> n(C2028j.a<?> aVar, int i10) {
        C0860j.m(aVar, "Listener key cannot be null.");
        return this.f5620j.x(this, aVar, i10);
    }

    public <A extends L7.a.b, T extends AbstractC2017d<? extends m, A>> T o(T t10) {
        z(1, t10);
        return t10;
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends L7.a.b> AbstractC3022l<TResult> p(AbstractC2037t<A, TResult> abstractC2037t) {
        return A(1, abstractC2037t);
    }

    protected String q(Context context) {
        return null;
    }

    public final C2013b<O> r() {
        return this.f5615e;
    }

    public Context s() {
        return this.f5611a;
    }

    protected String t() {
        return this.f5612b;
    }

    public Looper u() {
        return this.f5616f;
    }

    public <L> C2028j<L> v(L l10, String str) {
        return C2029k.a(l10, this.f5616f, str);
    }

    public final int w() {
        return this.f5617g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final L7.a.f x(Looper looper, N n10) {
        C0852b c0852bA = j().a();
        L7.a.f fVarA = ((L7.a.AbstractC0076a) C0860j.l(this.f5613c.a())).a(this.f5611a, looper, c0852bA, this.f5614d, n10, n10);
        String strT = t();
        if (strT != null && (fVarA instanceof com.google.android.gms.common.internal.a)) {
            ((com.google.android.gms.common.internal.a) fVarA).O(strT);
        }
        if (strT != null && (fVarA instanceof ServiceConnectionC2030l)) {
            ((ServiceConnectionC2030l) fVarA).e(strT);
        }
        return fVarA;
    }

    public final zact y(Context context, Handler handler) {
        return new zact(context, handler, j().a());
    }

    @Deprecated
    public f(Activity activity, L7.a<O> aVar, O o10, com.google.android.gms.common.api.internal.r rVar) {
        a.C0078a c0078a = new a.C0078a();
        c0078a.c(rVar);
        c0078a.b(activity.getMainLooper());
        this(activity, (L7.a) aVar, (L7.a.d) o10, c0078a.a());
    }

    private f(Context context, Activity activity, L7.a aVar, L7.a.d dVar, a aVar2) {
        String strQ;
        C0860j.m(context, "Null context is not permitted.");
        C0860j.m(aVar, "Api must not be null.");
        C0860j.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) C0860j.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f5611a = context2;
        if (Build.VERSION.SDK_INT >= 30) {
            strQ = context.getAttributionTag();
        } else {
            strQ = q(context);
        }
        this.f5612b = strQ;
        this.f5613c = aVar;
        this.f5614d = dVar;
        this.f5616f = aVar2.f5623b;
        C2013b c2013bA = C2013b.a(aVar, dVar, strQ);
        this.f5615e = c2013bA;
        this.f5618h = new T(this);
        C2023g c2023gU = C2023g.u(context2);
        this.f5620j = c2023gU;
        this.f5617g = c2023gU.l();
        this.f5619i = aVar2.f5622a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C2043z.u(activity, c2023gU, c2013bA);
        }
        c2023gU.H(this);
    }

    public f(Context context, L7.a<O> aVar, O o10, a aVar2) {
        this(context, null, aVar, o10, aVar2);
    }
}
