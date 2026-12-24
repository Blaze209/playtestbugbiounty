package p342w2;

import android.os.Bundle;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1442l;
import androidx.p018lifecycle.InterfaceC1444n;
import app.notifee.core.event.NotificationEvent;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: Recreator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0002\t\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lw2/b;", "Landroidx/lifecycle/l;", "Lw2/f;", "owner", "<init>", "(Lw2/f;)V", "", "className", "Lqc/E;", "a", "(Ljava/lang/String;)V", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "q", "Lw2/f;", "u", "b", "savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class b implements InterfaceC1442l {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f owner;

    /* JADX INFO: renamed from: w2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Recreator.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lw2/b$b;", "Lw2/d$c;", "Lw2/d;", "registry", "<init>", "(Lw2/d;)V", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;", "", "className", "Lqc/E;", "b", "(Ljava/lang/String;)V", "", "Ljava/util/Set;", "classes", "savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class C0564b implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Set<String> classes;

        public C0564b(d registry) {
            l.g(registry, "registry");
            this.classes = new LinkedHashSet();
            registry.h("androidx.savedstate.Restarter", this);
        }

        @Override // w2.d.c
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.classes));
            return bundle;
        }

        public final void b(String className) {
            l.g(className, "className");
            this.classes.add(className);
        }
    }

    public b(f owner) {
        l.g(owner, "owner");
        this.owner = owner;
    }

    private final void a(String className) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(className, false, b.class.getClassLoader()).asSubclass(d.a.class);
            l.f(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                    l.f(objNewInstance, "{\n                constr…wInstance()\n            }");
                    ((d.a) objNewInstance).a(this.owner);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + className, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + className + " wasn't found", e12);
        }
    }

    @Override // androidx.p018lifecycle.InterfaceC1442l
    public void p(InterfaceC1444n source, AbstractC1440j.a event) {
        l.g(source, "source");
        l.g(event, "event");
        if (event != AbstractC1440j.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.p().c(this);
        Bundle bundleB = this.owner.A().b("androidx.savedstate.Restarter");
        if (bundleB == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleB.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }
}
