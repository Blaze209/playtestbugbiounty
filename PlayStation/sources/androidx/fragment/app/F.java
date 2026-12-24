package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.C1382f0;
import androidx.fragment.app.F;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: SpecialEffectsController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\n\b \u0018\u0000 \u00192\u00020\u0001:\u0003+0\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0012¢\u0006\u0004\b#\u0010\u0016J\r\u0010$\u001a\u00020\u0012¢\u0006\u0004\b$\u0010\u0016J\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u0016J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010\u0016J%\u0010)\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0'2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0016\u00106\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105¨\u00069"}, d2 = {"Landroidx/fragment/app/F;", "", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "Landroidx/fragment/app/i;", "fragment", "Landroidx/fragment/app/F$c;", "l", "(Landroidx/fragment/app/i;)Landroidx/fragment/app/F$c;", "m", "Landroidx/fragment/app/F$c$b;", "finalState", "Landroidx/fragment/app/F$c$a;", "lifecycleImpact", "Landroidx/fragment/app/v;", "fragmentStateManager", "Lqc/E;", "c", "(Landroidx/fragment/app/F$c$b;Landroidx/fragment/app/F$c$a;Landroidx/fragment/app/v;)V", "u", "()V", "p", "(Landroidx/fragment/app/v;)Landroidx/fragment/app/F$c$a;", "f", "(Landroidx/fragment/app/F$c$b;Landroidx/fragment/app/v;)V", "i", "(Landroidx/fragment/app/v;)V", "g", "h", "", "isPop", "v", "(Z)V", "t", "o", "k", "n", "", "operations", "j", "(Ljava/util/List;Z)V", "a", "Landroid/view/ViewGroup;", "q", "()Landroid/view/ViewGroup;", "", "b", "Ljava/util/List;", "pendingOperations", "runningOperations", "d", "Z", "operationDirectionIsPop", "e", "isContainerPostponed", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public abstract class F {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<c> pendingOperations;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<c> runningOperations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean operationDirectionIsPop;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isContainerPostponed;

    /* JADX INFO: renamed from: androidx.fragment.app.F$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/F$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "Landroidx/fragment/app/q;", "fragmentManager", "Landroidx/fragment/app/F;", "a", "(Landroid/view/ViewGroup;Landroidx/fragment/app/q;)Landroidx/fragment/app/F;", "Landroidx/fragment/app/G;", "factory", "b", "(Landroid/view/ViewGroup;Landroidx/fragment/app/G;)Landroidx/fragment/app/F;", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F a(ViewGroup container, q fragmentManager) {
            kotlin.jvm.internal.l.g(container, "container");
            kotlin.jvm.internal.l.g(fragmentManager, "fragmentManager");
            G gA0 = fragmentManager.A0();
            kotlin.jvm.internal.l.f(gA0, "fragmentManager.specialEffectsControllerFactory");
            return b(container, gA0);
        }

        public final F b(ViewGroup container, G factory) {
            kotlin.jvm.internal.l.g(container, "container");
            kotlin.jvm.internal.l.g(factory, "factory");
            Object tag = container.getTag(P0.b.f6899b);
            if (tag instanceof F) {
                return (F) tag;
            }
            F fA = factory.a(container);
            kotlin.jvm.internal.l.f(fA, "factory.createController(container)");
            container.setTag(P0.b.f6899b, fA);
            return fA;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/fragment/app/F$b;", "Landroidx/fragment/app/F$c;", "Landroidx/fragment/app/F$c$b;", "finalState", "Landroidx/fragment/app/F$c$a;", "lifecycleImpact", "Landroidx/fragment/app/v;", "fragmentStateManager", "Landroidx/core/os/d;", "cancellationSignal", "<init>", "(Landroidx/fragment/app/F$c$b;Landroidx/fragment/app/F$c$a;Landroidx/fragment/app/v;Landroidx/core/os/d;)V", "Lqc/E;", "n", "()V", "e", "h", "Landroidx/fragment/app/v;", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    static final class b extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final v fragmentStateManager;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(c.b finalState, c.a lifecycleImpact, v fragmentStateManager, androidx.core.os.d cancellationSignal) {
            kotlin.jvm.internal.l.g(finalState, "finalState");
            kotlin.jvm.internal.l.g(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.l.g(fragmentStateManager, "fragmentStateManager");
            kotlin.jvm.internal.l.g(cancellationSignal, "cancellationSignal");
            i iVarK = fragmentStateManager.k();
            kotlin.jvm.internal.l.f(iVarK, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, iVarK, cancellationSignal);
            this.fragmentStateManager = fragmentStateManager;
        }

        @Override // androidx.fragment.app.F.c
        public void e() {
            super.e();
            this.fragmentStateManager.m();
        }

        @Override // androidx.fragment.app.F.c
        public void n() {
            if (getLifecycleImpact() != c.a.ADDING) {
                if (getLifecycleImpact() == c.a.REMOVING) {
                    i iVarK = this.fragmentStateManager.k();
                    kotlin.jvm.internal.l.f(iVarK, "fragmentStateManager.fragment");
                    View viewQ1 = iVarK.Q1();
                    kotlin.jvm.internal.l.f(viewQ1, "fragment.requireView()");
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewQ1.findFocus() + " on view " + viewQ1 + " for Fragment " + iVarK);
                    }
                    viewQ1.clearFocus();
                    return;
                }
                return;
            }
            i iVarK2 = this.fragmentStateManager.k();
            kotlin.jvm.internal.l.f(iVarK2, "fragmentStateManager.fragment");
            View viewFindFocus = iVarK2.f16887b0.findFocus();
            if (viewFindFocus != null) {
                iVarK2.W1(viewFindFocus);
                if (q.I0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + iVarK2);
                }
            }
            View viewQ2 = getFragment().Q1();
            kotlin.jvm.internal.l.f(viewQ2, "this.fragment.requireView()");
            if (viewQ2.getParent() == null) {
                this.fragmentStateManager.b();
                viewQ2.setAlpha(0.0f);
            }
            if (viewQ2.getAlpha() == 0.0f && viewQ2.getVisibility() == 0) {
                viewQ2.setVisibility(4);
            }
            viewQ2.setAlpha(iVarK2.Y());
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16784a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f16784a = iArr;
        }
    }

    public F(ViewGroup container) {
        kotlin.jvm.internal.l.g(container, "container");
        this.container = container;
        this.pendingOperations = new ArrayList();
        this.runningOperations = new ArrayList();
    }

    private final void c(c.b finalState, c.a lifecycleImpact, v fragmentStateManager) {
        synchronized (this.pendingOperations) {
            androidx.core.os.d dVar = new androidx.core.os.d();
            i iVarK = fragmentStateManager.k();
            kotlin.jvm.internal.l.f(iVarK, "fragmentStateManager.fragment");
            c cVarL = l(iVarK);
            if (cVarL != null) {
                cVarL.m(finalState, lifecycleImpact);
                return;
            }
            final b bVar = new b(finalState, lifecycleImpact, fragmentStateManager, dVar);
            this.pendingOperations.add(bVar);
            bVar.c(new Runnable() { // from class: androidx.fragment.app.D
                @Override // java.lang.Runnable
                public final void run() {
                    F.d(this.f16754q, bVar);
                }
            });
            bVar.c(new Runnable() { // from class: androidx.fragment.app.E
                @Override // java.lang.Runnable
                public final void run() {
                    F.e(this.f16756q, bVar);
                }
            });
            p262qc.E e10 = p262qc.E.f45250a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(F this$0, b operation) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(operation, "$operation");
        if (this$0.pendingOperations.contains(operation)) {
            c.b finalState = operation.getFinalState();
            View view = operation.getFragment().f16887b0;
            kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
            finalState.d(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(F this$0, b operation) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(operation, "$operation");
        this$0.pendingOperations.remove(operation);
        this$0.runningOperations.remove(operation);
    }

    private final c l(i fragment) {
        Object next;
        Iterator<T> it = this.pendingOperations.iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = (c) next;
            if (kotlin.jvm.internal.l.c(cVar.getFragment(), fragment) && !cVar.getIsCanceled()) {
                return (c) next;
            }
        }
        next = null;
        return (c) next;
    }

    private final c m(i fragment) {
        Object next;
        Iterator<T> it = this.runningOperations.iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = (c) next;
            if (kotlin.jvm.internal.l.c(cVar.getFragment(), fragment) && !cVar.getIsCanceled()) {
                return (c) next;
            }
        }
        next = null;
        return (c) next;
    }

    public static final F r(ViewGroup viewGroup, q qVar) {
        return INSTANCE.a(viewGroup, qVar);
    }

    public static final F s(ViewGroup viewGroup, G g10) {
        return INSTANCE.b(viewGroup, g10);
    }

    private final void u() {
        for (c cVar : this.pendingOperations) {
            if (cVar.getLifecycleImpact() == c.a.ADDING) {
                View viewQ1 = cVar.getFragment().Q1();
                kotlin.jvm.internal.l.f(viewQ1, "fragment.requireView()");
                cVar.m(c.b.INSTANCE.b(viewQ1.getVisibility()), c.a.NONE);
            }
        }
    }

    public final void f(c.b finalState, v fragmentStateManager) {
        kotlin.jvm.internal.l.g(finalState, "finalState");
        kotlin.jvm.internal.l.g(fragmentStateManager, "fragmentStateManager");
        if (q.I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.k());
        }
        c(finalState, c.a.ADDING, fragmentStateManager);
    }

    public final void g(v fragmentStateManager) {
        kotlin.jvm.internal.l.g(fragmentStateManager, "fragmentStateManager");
        if (q.I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.k());
        }
        c(c.b.GONE, c.a.NONE, fragmentStateManager);
    }

    public final void h(v fragmentStateManager) {
        kotlin.jvm.internal.l.g(fragmentStateManager, "fragmentStateManager");
        if (q.I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.k());
        }
        c(c.b.REMOVED, c.a.REMOVING, fragmentStateManager);
    }

    public final void i(v fragmentStateManager) {
        kotlin.jvm.internal.l.g(fragmentStateManager, "fragmentStateManager");
        if (q.I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.k());
        }
        c(c.b.VISIBLE, c.a.NONE, fragmentStateManager);
    }

    public abstract void j(List<c> operations, boolean isPop);

    public final void k() {
        if (this.isContainerPostponed) {
            return;
        }
        if (!C1382f0.Q(this.container)) {
            n();
            this.operationDirectionIsPop = false;
            return;
        }
        synchronized (this.pendingOperations) {
            try {
                if (!this.pendingOperations.isEmpty()) {
                    List<c> listR0 = C3181o.R0(this.runningOperations);
                    this.runningOperations.clear();
                    for (c cVar : listR0) {
                        if (q.I0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                        }
                        cVar.d();
                        if (!cVar.getIsComplete()) {
                            this.runningOperations.add(cVar);
                        }
                    }
                    u();
                    List<c> listR1 = C3181o.R0(this.pendingOperations);
                    this.pendingOperations.clear();
                    this.runningOperations.addAll(listR1);
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator<c> it = listR1.iterator();
                    while (it.hasNext()) {
                        it.next().n();
                    }
                    j(listR1, this.operationDirectionIsPop);
                    this.operationDirectionIsPop = false;
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        if (q.I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zQ = C1382f0.Q(this.container);
        synchronized (this.pendingOperations) {
            try {
                u();
                Iterator<c> it = this.pendingOperations.iterator();
                while (it.hasNext()) {
                    it.next().n();
                }
                for (c cVar : C3181o.R0(this.runningOperations)) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zQ ? "" : "Container " + this.container + " is not attached to window. ") + "Cancelling running operation " + cVar);
                    }
                    cVar.d();
                }
                for (c cVar2 : C3181o.R0(this.pendingOperations)) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zQ ? "" : "Container " + this.container + " is not attached to window. ") + "Cancelling pending operation " + cVar2);
                    }
                    cVar2.d();
                }
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.isContainerPostponed) {
            if (q.I0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.isContainerPostponed = false;
            k();
        }
    }

    public final c.a p(v fragmentStateManager) {
        kotlin.jvm.internal.l.g(fragmentStateManager, "fragmentStateManager");
        i iVarK = fragmentStateManager.k();
        kotlin.jvm.internal.l.f(iVarK, "fragmentStateManager.fragment");
        c cVarL = l(iVarK);
        c.a lifecycleImpact = cVarL != null ? cVarL.getLifecycleImpact() : null;
        c cVarM = m(iVarK);
        c.a lifecycleImpact2 = cVarM != null ? cVarM.getLifecycleImpact() : null;
        int i10 = lifecycleImpact == null ? -1 : d.f16784a[lifecycleImpact.ordinal()];
        return (i10 == -1 || i10 == 1) ? lifecycleImpact2 : lifecycleImpact;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ViewGroup getContainer() {
        return this.container;
    }

    public final void t() {
        c cVarPrevious;
        synchronized (this.pendingOperations) {
            try {
                u();
                List<c> list = this.pendingOperations;
                ListIterator<c> listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        cVarPrevious = null;
                        break;
                    }
                    cVarPrevious = listIterator.previous();
                    c cVar = cVarPrevious;
                    c.b.Companion companion = c.b.INSTANCE;
                    View view = cVar.getFragment().f16887b0;
                    kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
                    c.b bVarA = companion.a(view);
                    c.b finalState = cVar.getFinalState();
                    c.b bVar = c.b.VISIBLE;
                    if (finalState == bVar && bVarA != bVar) {
                        break;
                    }
                }
                c cVar2 = cVarPrevious;
                i fragment = cVar2 != null ? cVar2.getFragment() : null;
                this.isContainerPostponed = fragment != null ? fragment.y0() : false;
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean isPop) {
        this.operationDirectionIsPop = isPop;
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001:\u0002\u001e$B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u001d\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\b008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R$\u00108\u001a\u0002032\u0006\u00104\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\b6\u00107R$\u0010:\u001a\u0002032\u0006\u00104\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u00105\u001a\u0004\b9\u00107¨\u0006;"}, d2 = {"Landroidx/fragment/app/F$c;", "", "Landroidx/fragment/app/F$c$b;", "finalState", "Landroidx/fragment/app/F$c$a;", "lifecycleImpact", "Landroidx/fragment/app/i;", "fragment", "Landroidx/core/os/d;", "cancellationSignal", "<init>", "(Landroidx/fragment/app/F$c$b;Landroidx/fragment/app/F$c$a;Landroidx/fragment/app/i;Landroidx/core/os/d;)V", "", "toString", "()Ljava/lang/String;", "Lqc/E;", "d", "()V", "m", "(Landroidx/fragment/app/F$c$b;Landroidx/fragment/app/F$c$a;)V", "Ljava/lang/Runnable;", "listener", "c", "(Ljava/lang/Runnable;)V", "n", "signal", "l", "(Landroidx/core/os/d;)V", "f", "e", "a", "Landroidx/fragment/app/F$c$b;", "g", "()Landroidx/fragment/app/F$c$b;", "setFinalState", "(Landroidx/fragment/app/F$c$b;)V", "b", "Landroidx/fragment/app/F$c$a;", "i", "()Landroidx/fragment/app/F$c$a;", "setLifecycleImpact", "(Landroidx/fragment/app/F$c$a;)V", "Landroidx/fragment/app/i;", "h", "()Landroidx/fragment/app/i;", "", "Ljava/util/List;", "completionListeners", "", "Ljava/util/Set;", "specialEffectsSignals", "", "<set-?>", "Z", "j", "()Z", "isCanceled", "k", "isComplete", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private b finalState;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private a lifecycleImpact;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final i fragment;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<Runnable> completionListeners;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Set<androidx.core.os.d> specialEffectsSignals;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean isCanceled;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean isComplete;

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/fragment/app/F$c$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/F$c$b;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Lqc/E;", "d", "(Landroid/view/View;)V", "q", "a", "u", "v", "w", "x", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: androidx.fragment.app.F$c$b$a, reason: from kotlin metadata */
            /* JADX INFO: compiled from: SpecialEffectsController.kt */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/fragment/app/F$c$b$a;", "", "<init>", "()V", "Landroid/view/View;", "Landroidx/fragment/app/F$c$b;", "a", "(Landroid/view/View;)Landroidx/fragment/app/F$c$b;", "", "visibility", "b", "(I)Landroidx/fragment/app/F$c$b;", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final b a(View view) {
                    kotlin.jvm.internal.l.g(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int visibility) {
                    if (visibility == 0) {
                        return b.VISIBLE;
                    }
                    if (visibility == 4) {
                        return b.INVISIBLE;
                    }
                    if (visibility == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                }

                private Companion() {
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.F$c$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SpecialEffectsController.kt */
            @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
            public /* synthetic */ class C0221b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f16782a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f16782a = iArr;
                }
            }

            public static final b e(int i10) {
                return INSTANCE.b(i10);
            }

            public final void d(View view) {
                kotlin.jvm.internal.l.g(view, "view");
                int i10 = C0221b.f16782a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (q.I0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (q.I0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.F$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public /* synthetic */ class C0222c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16783a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16783a = iArr;
            }
        }

        public c(b finalState, a lifecycleImpact, i fragment, androidx.core.os.d cancellationSignal) {
            kotlin.jvm.internal.l.g(finalState, "finalState");
            kotlin.jvm.internal.l.g(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.l.g(fragment, "fragment");
            kotlin.jvm.internal.l.g(cancellationSignal, "cancellationSignal");
            this.finalState = finalState;
            this.lifecycleImpact = lifecycleImpact;
            this.fragment = fragment;
            this.completionListeners = new ArrayList();
            this.specialEffectsSignals = new LinkedHashSet();
            cancellationSignal.c(new androidx.core.os.d.a() { // from class: Q0.r
                @Override // androidx.core.os.d.a
                public final void onCancel() {
                    F.c.b(this.f7486a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(c this$0) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            this$0.d();
        }

        public final void c(Runnable listener) {
            kotlin.jvm.internal.l.g(listener, "listener");
            this.completionListeners.add(listener);
        }

        public final void d() {
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            if (this.specialEffectsSignals.isEmpty()) {
                e();
                return;
            }
            Iterator it = C3181o.S0(this.specialEffectsSignals).iterator();
            while (it.hasNext()) {
                ((androidx.core.os.d) it.next()).a();
            }
        }

        public void e() {
            if (this.isComplete) {
                return;
            }
            if (q.I0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.isComplete = true;
            Iterator<T> it = this.completionListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(androidx.core.os.d signal) {
            kotlin.jvm.internal.l.g(signal, "signal");
            if (this.specialEffectsSignals.remove(signal) && this.specialEffectsSignals.isEmpty()) {
                e();
            }
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final b getFinalState() {
            return this.finalState;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final i getFragment() {
            return this.fragment;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final a getLifecycleImpact() {
            return this.lifecycleImpact;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getIsCanceled() {
            return this.isCanceled;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        public final void l(androidx.core.os.d signal) {
            kotlin.jvm.internal.l.g(signal, "signal");
            n();
            this.specialEffectsSignals.add(signal);
        }

        public final void m(b finalState, a lifecycleImpact) {
            kotlin.jvm.internal.l.g(finalState, "finalState");
            kotlin.jvm.internal.l.g(lifecycleImpact, "lifecycleImpact");
            int i10 = C0222c.f16783a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.finalState == b.REMOVED) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.lifecycleImpact + " to ADDING.");
                    }
                    this.finalState = b.VISIBLE;
                    this.lifecycleImpact = a.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (q.I0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> REMOVED. mLifecycleImpact  = " + this.lifecycleImpact + " to REMOVING.");
                }
                this.finalState = b.REMOVED;
                this.lifecycleImpact = a.REMOVING;
                return;
            }
            if (i10 == 3 && this.finalState != b.REMOVED) {
                if (q.I0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> " + finalState + '.');
                }
                this.finalState = finalState;
            }
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.finalState + " lifecycleImpact = " + this.lifecycleImpact + " fragment = " + this.fragment + '}';
        }

        public void n() {
        }
    }
}
