package R0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import app.notifee.core.event.NotificationEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;

/* JADX INFO: compiled from: FragmentStrictMode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00037\u0007+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\u0018J\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b \u0010\u0011J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J7\u0010)\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00062\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040&2\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0&H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100R\"\u00106\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00068"}, d2 = {"LR0/c;", "", "<init>", "()V", "Landroidx/fragment/app/i;", "fragment", "LR0/c$c;", "b", "(Landroidx/fragment/app/i;)LR0/c$c;", "", "previousFragmentId", "Lqc/E;", "f", "(Landroidx/fragment/app/i;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "container", "g", "(Landroidx/fragment/app/i;Landroid/view/ViewGroup;)V", "expectedParentFragment", "", "containerId", "n", "(Landroidx/fragment/app/i;Landroidx/fragment/app/i;I)V", "k", "(Landroidx/fragment/app/i;)V", "h", "", "isVisibleToUser", "l", "(Landroidx/fragment/app/i;Z)V", "j", "i", "m", "LR0/l;", "violation", "e", "(LR0/l;)V", "policy", "Ljava/lang/Class;", "fragmentClass", "violationClass", "p", "(LR0/c$c;Ljava/lang/Class;Ljava/lang/Class;)Z", "c", "(LR0/c$c;LR0/l;)V", "Ljava/lang/Runnable;", "runnable", "o", "(Landroidx/fragment/app/i;Ljava/lang/Runnable;)V", "LR0/c$c;", "getDefaultPolicy", "()LR0/c$c;", "setDefaultPolicy", "(LR0/c$c;)V", "defaultPolicy", "a", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7630a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static C0106c defaultPolicy = C0106c.f7643d;

    /* JADX INFO: compiled from: FragmentStrictMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"LR0/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "x", "y", "z", "A", "B", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: compiled from: FragmentStrictMode.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"LR0/c$b;", "", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public interface b {
    }

    /* JADX INFO: renamed from: R0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentStrictMode.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fBC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t0\u0007¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R4\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"LR0/c$c;", "", "", "LR0/c$a;", "flags", "LR0/c$b;", "listener", "", "", "", "Ljava/lang/Class;", "LR0/l;", "allowedViolations", "<init>", "(Ljava/util/Set;LR0/c$b;Ljava/util/Map;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "mAllowedViolations", "LR0/c$b;", "()LR0/c$b;", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class C0106c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0106c f7643d = new C0106c(Q.d(), null, I.h());

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Set<a> flags;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Map<String, Set<Class<? extends l>>> mAllowedViolations;

        /* JADX WARN: Multi-variable type inference failed */
        public C0106c(Set<? extends a> flags, b bVar, Map<String, ? extends Set<Class<? extends l>>> allowedViolations) {
            kotlin.jvm.internal.l.g(flags, "flags");
            kotlin.jvm.internal.l.g(allowedViolations, "allowedViolations");
            this.flags = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends l>>> entry : allowedViolations.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.mAllowedViolations = linkedHashMap;
        }

        public final Set<a> a() {
            return this.flags;
        }

        public final b b() {
            return null;
        }

        public final Map<String, Set<Class<? extends l>>> c() {
            return this.mAllowedViolations;
        }
    }

    private c() {
    }

    private final C0106c b(androidx.fragment.app.i fragment) {
        while (fragment != null) {
            if (fragment.s0()) {
                q qVarU = fragment.U();
                kotlin.jvm.internal.l.f(qVarU, "declaringFragment.parentFragmentManager");
                if (qVarU.B0() != null) {
                    C0106c c0106cB0 = qVarU.B0();
                    kotlin.jvm.internal.l.d(c0106cB0);
                    return c0106cB0;
                }
            }
            fragment = fragment.T();
        }
        return defaultPolicy;
    }

    private final void c(C0106c policy, final l violation) {
        androidx.fragment.app.i iVarA = violation.getFragment();
        final String name = iVarA.getClass().getName();
        if (policy.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, violation);
        }
        policy.b();
        if (policy.a().contains(a.PENALTY_DEATH)) {
            o(iVarA, new Runnable() { // from class: R0.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.d(name, violation);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, l violation) {
        kotlin.jvm.internal.l.g(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    private final void e(l violation) {
        if (q.I0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation.getFragment().getClass().getName(), violation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(androidx.fragment.app.i fragment, String previousFragmentId) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        kotlin.jvm.internal.l.g(previousFragmentId, "previousFragmentId");
        R0.a aVar = new R0.a(fragment, previousFragmentId);
        c cVar = f7630a;
        cVar.e(aVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_FRAGMENT_REUSE) && cVar.p(c0106cB, fragment.getClass(), aVar.getClass())) {
            cVar.c(c0106cB, aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(androidx.fragment.app.i fragment, ViewGroup container) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        d dVar = new d(fragment, container);
        c cVar = f7630a;
        cVar.e(dVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && cVar.p(c0106cB, fragment.getClass(), dVar.getClass())) {
            cVar.c(c0106cB, dVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(androidx.fragment.app.i fragment) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        e eVar = new e(fragment);
        c cVar = f7630a;
        cVar.e(eVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.p(c0106cB, fragment.getClass(), eVar.getClass())) {
            cVar.c(c0106cB, eVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(androidx.fragment.app.i fragment) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        f fVar = new f(fragment);
        c cVar = f7630a;
        cVar.e(fVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.p(c0106cB, fragment.getClass(), fVar.getClass())) {
            cVar.c(c0106cB, fVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j(androidx.fragment.app.i fragment) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        g gVar = new g(fragment);
        c cVar = f7630a;
        cVar.e(gVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.p(c0106cB, fragment.getClass(), gVar.getClass())) {
            cVar.c(c0106cB, gVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(androidx.fragment.app.i fragment) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        i iVar = new i(fragment);
        c cVar = f7630a;
        cVar.e(iVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.p(c0106cB, fragment.getClass(), iVar.getClass())) {
            cVar.c(c0106cB, iVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(androidx.fragment.app.i fragment, boolean isVisibleToUser) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        j jVar = new j(fragment, isVisibleToUser);
        c cVar = f7630a;
        cVar.e(jVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && cVar.p(c0106cB, fragment.getClass(), jVar.getClass())) {
            cVar.c(c0106cB, jVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(androidx.fragment.app.i fragment, ViewGroup container) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        kotlin.jvm.internal.l.g(container, "container");
        m mVar = new m(fragment, container);
        c cVar = f7630a;
        cVar.e(mVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && cVar.p(c0106cB, fragment.getClass(), mVar.getClass())) {
            cVar.c(c0106cB, mVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(androidx.fragment.app.i fragment, androidx.fragment.app.i expectedParentFragment, int containerId) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        kotlin.jvm.internal.l.g(expectedParentFragment, "expectedParentFragment");
        n nVar = new n(fragment, expectedParentFragment, containerId);
        c cVar = f7630a;
        cVar.e(nVar);
        C0106c c0106cB = cVar.b(fragment);
        if (c0106cB.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && cVar.p(c0106cB, fragment.getClass(), nVar.getClass())) {
            cVar.c(c0106cB, nVar);
        }
    }

    private final void o(androidx.fragment.app.i fragment, Runnable runnable) {
        if (!fragment.s0()) {
            runnable.run();
            return;
        }
        Handler handlerN = fragment.U().v0().n();
        kotlin.jvm.internal.l.f(handlerN, "fragment.parentFragmentManager.host.handler");
        if (kotlin.jvm.internal.l.c(handlerN.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerN.post(runnable);
        }
    }

    private final boolean p(C0106c policy, Class<? extends androidx.fragment.app.i> fragmentClass, Class<? extends l> violationClass) {
        Set<Class<? extends l>> set = policy.c().get(fragmentClass.getName());
        if (set == null) {
            return true;
        }
        if (kotlin.jvm.internal.l.c(violationClass.getSuperclass(), l.class) || !C3181o.Y(set, violationClass.getSuperclass())) {
            return !set.contains(violationClass);
        }
        return false;
    }
}
