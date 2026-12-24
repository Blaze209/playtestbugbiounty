package androidx.p018lifecycle;

import android.os.Bundle;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p342w2.f;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001e\u001a\u00020\u001b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lw2/f;", "Landroidx/lifecycle/T;", "T", "Lqc/E;", "c", "(Lw2/f;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/F;", "b", "(Lw2/f;Landroidx/lifecycle/T;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/F;", "LU0/a;", "a", "(LU0/a;)Landroidx/lifecycle/F;", "LU0/a$b;", "LU0/a$b;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/K;", "e", "(Landroidx/lifecycle/T;)Landroidx/lifecycle/K;", "savedStateHandlesVM", "Landroidx/lifecycle/J;", "d", "(Lw2/f;)Landroidx/lifecycle/J;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U0.a.b<f> f17148a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U0.a.b<T> f17149b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U0.a.b<Bundle> f17150c = new a();

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/I$a", "LU0/a$b;", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a implements U0.a.b<Bundle> {
        a() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/I$b", "LU0/a$b;", "Lw2/f;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b implements U0.a.b<f> {
        b() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/I$c", "LU0/a$b;", "Landroidx/lifecycle/T;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class c implements U0.a.b<T> {
        c() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/lifecycle/I$d", "Landroidx/lifecycle/Q$c;", "Landroidx/lifecycle/P;", "T", "Ljava/lang/Class;", "modelClass", "LU0/a;", "extras", "c", "(Ljava/lang/Class;LU0/a;)Landroidx/lifecycle/P;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class d implements Q.c {
        d() {
        }

        @Override // androidx.lifecycle.Q.c
        public <T extends P> T c(Class<T> modelClass, U0.a extras) {
            l.g(modelClass, "modelClass");
            l.g(extras, "extras");
            return new K();
        }
    }

    public static final F a(U0.a aVar) {
        l.g(aVar, "<this>");
        f fVar = (f) aVar.a(f17148a);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        T t10 = (T) aVar.a(f17149b);
        if (t10 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f17150c);
        String str = (String) aVar.a(Q.d.f17183d);
        if (str != null) {
            return b(fVar, t10, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final F b(f fVar, T t10, String str, Bundle bundle) {
        J jD = d(fVar);
        K kE = e(t10);
        F f10 = kE.e().get(str);
        if (f10 != null) {
            return f10;
        }
        F fA = F.INSTANCE.a(jD.b(str), bundle);
        kE.e().put(str, fA);
        return fA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends f & T> void c(T t10) {
        l.g(t10, "<this>");
        AbstractC1440j.b state = t10.p().getState();
        if (state != AbstractC1440j.b.INITIALIZED && state != AbstractC1440j.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t10.A().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            J j10 = new J(t10.A(), t10);
            t10.A().h("androidx.lifecycle.internal.SavedStateHandlesProvider", j10);
            t10.p().a(new G(j10));
        }
    }

    public static final J d(f fVar) {
        l.g(fVar, "<this>");
        w2.d.c cVarC = fVar.A().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        J j10 = cVarC instanceof J ? (J) cVarC : null;
        if (j10 != null) {
            return j10;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final K e(T t10) {
        l.g(t10, "<this>");
        return (K) new Q(t10, new d()).c("androidx.lifecycle.internal.SavedStateHandlesVM", K.class);
    }
}
