package U0;

import androidx.p018lifecycle.P;
import androidx.p018lifecycle.Q;
import androidx.p018lifecycle.S;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ViewModelProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LU0/d;", "", "Landroidx/lifecycle/S;", "store", "Landroidx/lifecycle/Q$c;", "factory", "LU0/a;", "extras", "<init>", "(Landroidx/lifecycle/S;Landroidx/lifecycle/Q$c;LU0/a;)V", "Landroidx/lifecycle/P;", "T", "LMc/d;", "modelClass", "", "key", "a", "(LMc/d;Ljava/lang/String;)Landroidx/lifecycle/P;", "Landroidx/lifecycle/S;", "b", "Landroidx/lifecycle/Q$c;", "c", "LU0/a;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final S store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Q.c factory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a extras;

    public d(S store, Q.c factory, a extras) {
        l.g(store, "store");
        l.g(factory, "factory");
        l.g(extras, "extras");
        this.store = store;
        this.factory = factory;
        this.extras = extras;
    }

    public static /* synthetic */ P b(d dVar, Mc.d dVar2, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = V0.d.f9670a.b(dVar2);
        }
        return dVar.a(dVar2, str);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <T extends P> T a(Mc.d<T> modelClass, String key) {
        l.g(modelClass, "modelClass");
        l.g(key, "key");
        T t10 = (T) this.store.b(key);
        if (!modelClass.s(t10)) {
            b bVar = new b(this.extras);
            bVar.c(V0.d.a.f9671a, key);
            T t11 = (T) e.a(this.factory, modelClass, bVar);
            this.store.d(key, t11);
            return t11;
        }
        Object obj = this.factory;
        if (obj instanceof Q.e) {
            l.d(t10);
            ((Q.e) obj).d(t10);
        }
        l.e(t10, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return t10;
    }
}
