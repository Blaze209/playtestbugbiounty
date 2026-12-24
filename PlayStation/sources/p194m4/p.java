package p194m4;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.i;
import androidx.fragment.app.j;
import androidx.fragment.app.q;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.bumptech.glide.f;
import com.bumptech.glide.l;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p104g4.s;
import p284s4.k;

/* JADX INFO: compiled from: RequestManagerRetriever.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements Handler.Callback {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final b f40208C = new a();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final k f40210B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile l f40211q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Handler f40214w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b f40215x;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Map<FragmentManager, o> f40212u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Map<q, s> f40213v = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p145j0.a<View, i> f40216y = new p145j0.a<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p145j0.a<View, Fragment> f40217z = new p145j0.a<>();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Bundle f40209A = new Bundle();

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    class a implements b {
        a() {
        }

        @Override // m4.p.b
        public l a(c cVar, l lVar, q qVar, Context context) {
            return new l(cVar, lVar, qVar, context);
        }
    }

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    public interface b {
        l a(c cVar, l lVar, q qVar, Context context);
    }

    public p(b bVar, f fVar) {
        this.f40215x = bVar == null ? f40208C : bVar;
        this.f40214w = new Handler(Looper.getMainLooper(), this);
        this.f40210B = b(fVar);
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static k b(f fVar) {
        if (s.f33869h && s.f33868g) {
            return fVar.a(d.C0290d.class) ? new i() : new j();
        }
        return new g();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(26)
    @Deprecated
    private void d(FragmentManager fragmentManager, p145j0.a<View, Fragment> aVar) {
        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                aVar.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager(), aVar);
            }
        }
    }

    private static void e(Collection<i> collection, Map<View, i> map) {
        if (collection == null) {
            return;
        }
        for (i iVar : collection) {
            if (iVar != null && iVar.n0() != null) {
                map.put(iVar.n0(), iVar);
                e(iVar.E().u0(), map);
            }
        }
    }

    @Deprecated
    private Fragment f(View view, Activity activity) {
        this.f40217z.clear();
        d(activity.getFragmentManager(), this.f40217z);
        View viewFindViewById = activity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f40217z.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f40217z.clear();
        return fragment;
    }

    private i g(View view, j jVar) {
        this.f40216y.clear();
        e(jVar.i0().u0(), this.f40216y);
        View viewFindViewById = jVar.findViewById(R.id.content);
        i iVar = null;
        while (!view.equals(viewFindViewById) && (iVar = this.f40216y.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f40216y.clear();
        return iVar;
    }

    @Deprecated
    private l h(Context context, FragmentManager fragmentManager, Fragment fragment, boolean z10) {
        o oVarQ = q(fragmentManager, fragment);
        l lVarE = oVarQ.e();
        if (lVarE == null) {
            lVarE = this.f40215x.a(c.e(context), oVarQ.c(), oVarQ.f(), context);
            if (z10) {
                lVarE.onStart();
            }
            oVarQ.k(lVarE);
        }
        return lVarE;
    }

    private l o(Context context) {
        if (this.f40211q == null) {
            synchronized (this) {
                try {
                    if (this.f40211q == null) {
                        this.f40211q = this.f40215x.a(c.e(context.getApplicationContext()), new p194m4.b(), new h(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f40211q;
    }

    private o q(FragmentManager fragmentManager, Fragment fragment) {
        o oVar = (o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = this.f40212u.get(fragmentManager);
        if (oVar2 != null) {
            return oVar2;
        }
        o oVar3 = new o();
        oVar3.j(fragment);
        this.f40212u.put(fragmentManager, oVar3);
        fragmentManager.beginTransaction().add(oVar3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f40214w.obtainMessage(1, fragmentManager).sendToTarget();
        return oVar3;
    }

    private s s(q qVar, i iVar) {
        s sVar = (s) qVar.i0("com.bumptech.glide.manager");
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = this.f40213v.get(qVar);
        if (sVar2 != null) {
            return sVar2;
        }
        s sVar3 = new s();
        sVar3.u2(iVar);
        this.f40213v.put(qVar, sVar3);
        qVar.n().e(sVar3, "com.bumptech.glide.manager").h();
        this.f40214w.obtainMessage(2, qVar).sendToTarget();
        return sVar3;
    }

    private static boolean t(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    private l u(Context context, q qVar, i iVar, boolean z10) {
        s sVarS = s(qVar, iVar);
        l lVarO2 = sVarS.o2();
        if (lVarO2 == null) {
            lVarO2 = this.f40215x.a(c.e(context), sVarS.m2(), sVarS.p2(), context);
            if (z10) {
                lVarO2.onStart();
            }
            sVarS.v2(lVarO2);
        }
        return lVarO2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        ComponentCallbacks componentCallbacksRemove;
        Object obj2;
        ComponentCallbacks componentCallbacks;
        int i10 = message.what;
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                componentCallbacks = null;
                z10 = false;
                obj2 = null;
            } else {
                obj = (q) message.obj;
                componentCallbacksRemove = this.f40213v.remove(obj);
            }
            if (z10 && componentCallbacks == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z10;
        }
        obj = (FragmentManager) message.obj;
        componentCallbacksRemove = this.f40212u.remove(obj);
        ComponentCallbacks componentCallbacks2 = componentCallbacksRemove;
        obj2 = obj;
        componentCallbacks = componentCallbacks2;
        if (z10) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z10;
    }

    public l i(Activity activity) {
        if (k.q()) {
            return k(activity.getApplicationContext());
        }
        if (activity instanceof j) {
            return n((j) activity);
        }
        a(activity);
        this.f40210B.a(activity);
        return h(activity, activity.getFragmentManager(), null, t(activity));
    }

    @TargetApi(17)
    @Deprecated
    public l j(Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (k.q()) {
            return k(fragment.getActivity().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f40210B.a(fragment.getActivity());
        }
        return h(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    public l k(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (k.r() && !(context instanceof Application)) {
            if (context instanceof j) {
                return n((j) context);
            }
            if (context instanceof Activity) {
                return i((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return k(contextWrapper.getBaseContext());
                }
            }
        }
        return o(context);
    }

    public l l(View view) {
        if (k.q()) {
            return k(view.getContext().getApplicationContext());
        }
        p284s4.j.d(view);
        p284s4.j.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == null) {
            return k(view.getContext().getApplicationContext());
        }
        if (!(activityC instanceof j)) {
            Fragment fragmentF = f(view, activityC);
            return fragmentF == null ? i(activityC) : j(fragmentF);
        }
        j jVar = (j) activityC;
        i iVarG = g(view, jVar);
        return iVarG != null ? m(iVarG) : n(jVar);
    }

    public l m(i iVar) {
        p284s4.j.e(iVar.F(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (k.q()) {
            return k(iVar.F().getApplicationContext());
        }
        if (iVar.y() != null) {
            this.f40210B.a(iVar.y());
        }
        return u(iVar.F(), iVar.E(), iVar, iVar.C0());
    }

    public l n(j jVar) {
        if (k.q()) {
            return k(jVar.getApplicationContext());
        }
        a(jVar);
        this.f40210B.a(jVar);
        return u(jVar, jVar.i0(), null, t(jVar));
    }

    @Deprecated
    o p(Activity activity) {
        return q(activity.getFragmentManager(), null);
    }

    s r(q qVar) {
        return s(qVar, null);
    }
}
