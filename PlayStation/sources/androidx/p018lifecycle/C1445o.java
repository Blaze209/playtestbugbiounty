package androidx.p018lifecycle;

import app.notifee.core.event.NotificationEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p050ce.c;
import p174l.a;

/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0002\"%B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010)R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\t03j\b\u0012\u0004\u0012\u00020\t`48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\t088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00109R\u0014\u0010<\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010;R$\u0010?\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010=\"\u0004\b>\u0010\r¨\u0006@"}, d2 = {"Landroidx/lifecycle/o;", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/n;", "provider", "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/n;Z)V", "(Landroidx/lifecycle/n;)V", "Landroidx/lifecycle/j$b;", "next", "Lqc/E;", "j", "(Landroidx/lifecycle/j$b;)V", "Landroidx/lifecycle/m;", "observer", "e", "(Landroidx/lifecycle/m;)Landroidx/lifecycle/j$b;", "k", "()V", "state", "l", "lifecycleOwner", "g", "d", "n", "", "methodName", "f", "(Ljava/lang/String;)V", "Landroidx/lifecycle/j$a;", "event", "h", "(Landroidx/lifecycle/j$a;)V", "a", "(Landroidx/lifecycle/m;)V", "c", "b", "Z", "Ll/a;", "Landroidx/lifecycle/o$b;", "Ll/a;", "observerMap", "Landroidx/lifecycle/j$b;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "", "I", "addingObserverCounter", "handlingEvent", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "i", "Ljava/util/ArrayList;", "parentStates", "Lce/a;", "Lce/a;", "_currentStateFlow", "()Z", "isSynced", "()Landroidx/lifecycle/j$b;", "m", "currentState", "lifecycle-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public class C1445o extends AbstractC1440j {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean enforceMainThread;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a<InterfaceC1443m, b> observerMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AbstractC1440j.b state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final WeakReference<InterfaceC1444n> lifecycleOwner;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int addingObserverCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean handlingEvent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean newEventOccurred;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<AbstractC1440j.b> parentStates;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p050ce.a<AbstractC1440j.b> _currentStateFlow;

    /* JADX INFO: renamed from: androidx.lifecycle.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/o$a;", "", "<init>", "()V", "Landroidx/lifecycle/j$b;", "state1", "state2", "a", "(Landroidx/lifecycle/j$b;Landroidx/lifecycle/j$b;)Landroidx/lifecycle/j$b;", "lifecycle-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC1440j.b a(AbstractC1440j.b state1, AbstractC1440j.b state2) {
            l.g(state1, "state1");
            return (state2 == null || state2.compareTo(state1) >= 0) ? state1 : state2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.o$b */
    /* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/o$b;", "", "Landroidx/lifecycle/m;", "observer", "Landroidx/lifecycle/j$b;", "initialState", "<init>", "(Landroidx/lifecycle/m;Landroidx/lifecycle/j$b;)V", "Landroidx/lifecycle/n;", "owner", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "a", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "Landroidx/lifecycle/j$b;", "b", "()Landroidx/lifecycle/j$b;", "setState", "(Landroidx/lifecycle/j$b;)V", "state", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/l;", "getLifecycleObserver", "()Landroidx/lifecycle/l;", "setLifecycleObserver", "(Landroidx/lifecycle/l;)V", "lifecycleObserver", "lifecycle-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private AbstractC1440j.b state;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private InterfaceC1442l lifecycleObserver;

        public b(InterfaceC1443m interfaceC1443m, AbstractC1440j.b initialState) {
            l.g(initialState, "initialState");
            l.d(interfaceC1443m);
            this.lifecycleObserver = C1448s.f(interfaceC1443m);
            this.state = initialState;
        }

        public final void a(InterfaceC1444n owner, AbstractC1440j.a event) {
            l.g(event, "event");
            AbstractC1440j.b bVarD = event.d();
            this.state = C1445o.INSTANCE.a(this.state, bVarD);
            InterfaceC1442l interfaceC1442l = this.lifecycleObserver;
            l.d(owner);
            interfaceC1442l.p(owner, event);
            this.state = bVarD;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AbstractC1440j.b getState() {
            return this.state;
        }
    }

    private C1445o(InterfaceC1444n interfaceC1444n, boolean z10) {
        this.enforceMainThread = z10;
        this.observerMap = new a<>();
        AbstractC1440j.b bVar = AbstractC1440j.b.INITIALIZED;
        this.state = bVar;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(interfaceC1444n);
        this._currentStateFlow = c.a(bVar);
    }

    private final void d(InterfaceC1444n lifecycleOwner) {
        Iterator<Map.Entry<InterfaceC1443m, b>> itDescendingIterator = this.observerMap.descendingIterator();
        l.f(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry<InterfaceC1443m, b> next = itDescendingIterator.next();
            l.f(next, "next()");
            InterfaceC1443m key = next.getKey();
            b value = next.getValue();
            while (value.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                AbstractC1440j.a aVarA = AbstractC1440j.a.INSTANCE.a(value.getState());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + value.getState());
                }
                l(aVarA.d());
                value.a(lifecycleOwner, aVarA);
                k();
            }
        }
    }

    private final AbstractC1440j.b e(InterfaceC1443m observer) {
        b value;
        Map.Entry<InterfaceC1443m, b> entryQ = this.observerMap.q(observer);
        AbstractC1440j.b bVar = null;
        AbstractC1440j.b state = (entryQ == null || (value = entryQ.getValue()) == null) ? null : value.getState();
        if (!this.parentStates.isEmpty()) {
            ArrayList<AbstractC1440j.b> arrayList = this.parentStates;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        Companion companion = INSTANCE;
        return companion.a(companion.a(this.state, state), bVar);
    }

    private final void f(String methodName) {
        if (!this.enforceMainThread || C1447q.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + methodName + " must be called on the main thread").toString());
    }

    private final void g(InterfaceC1444n lifecycleOwner) {
        p174l.b<InterfaceC1443m, b>.d dVarF = this.observerMap.f();
        l.f(dVarF, "observerMap.iteratorWithAdditions()");
        while (dVarF.hasNext() && !this.newEventOccurred) {
            Map.Entry next = dVarF.next();
            InterfaceC1443m interfaceC1443m = (InterfaceC1443m) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(interfaceC1443m)) {
                l(bVar.getState());
                AbstractC1440j.a aVarB = AbstractC1440j.a.INSTANCE.b(bVar.getState());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.a(lifecycleOwner, aVarB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry<InterfaceC1443m, b> entryB = this.observerMap.b();
        l.d(entryB);
        AbstractC1440j.b state = entryB.getValue().getState();
        Map.Entry<InterfaceC1443m, b> entryM = this.observerMap.m();
        l.d(entryM);
        AbstractC1440j.b state2 = entryM.getValue().getState();
        return state == state2 && this.state == state2;
    }

    private final void j(AbstractC1440j.b next) {
        AbstractC1440j.b bVar = this.state;
        if (bVar == next) {
            return;
        }
        if (bVar == AbstractC1440j.b.INITIALIZED && next == AbstractC1440j.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + next + ", but was " + this.state + " in component " + this.lifecycleOwner.get()).toString());
        }
        this.state = next;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        n();
        this.handlingEvent = false;
        if (this.state == AbstractC1440j.b.DESTROYED) {
            this.observerMap = new a<>();
        }
    }

    private final void k() {
        ArrayList<AbstractC1440j.b> arrayList = this.parentStates;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void l(AbstractC1440j.b state) {
        this.parentStates.add(state);
    }

    private final void n() {
        InterfaceC1444n interfaceC1444n = this.lifecycleOwner.get();
        if (interfaceC1444n == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.newEventOccurred = false;
            AbstractC1440j.b bVar = this.state;
            Map.Entry<InterfaceC1443m, b> entryB = this.observerMap.b();
            l.d(entryB);
            if (bVar.compareTo(entryB.getValue().getState()) < 0) {
                d(interfaceC1444n);
            }
            Map.Entry<InterfaceC1443m, b> entryM = this.observerMap.m();
            if (!this.newEventOccurred && entryM != null && this.state.compareTo(entryM.getValue().getState()) > 0) {
                g(interfaceC1444n);
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getState());
    }

    @Override // androidx.p018lifecycle.AbstractC1440j
    public void a(InterfaceC1443m observer) {
        InterfaceC1444n interfaceC1444n;
        l.g(observer, "observer");
        f("addObserver");
        AbstractC1440j.b bVar = this.state;
        AbstractC1440j.b bVar2 = AbstractC1440j.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC1440j.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.observerMap.o(observer, bVar3) == null && (interfaceC1444n = this.lifecycleOwner.get()) != null) {
            boolean z10 = this.addingObserverCounter != 0 || this.handlingEvent;
            AbstractC1440j.b bVarE = e(observer);
            this.addingObserverCounter++;
            while (bVar3.getState().compareTo(bVarE) < 0 && this.observerMap.contains(observer)) {
                l(bVar3.getState());
                AbstractC1440j.a aVarB = AbstractC1440j.a.INSTANCE.b(bVar3.getState());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.getState());
                }
                bVar3.a(interfaceC1444n, aVarB);
                k();
                bVarE = e(observer);
            }
            if (!z10) {
                n();
            }
            this.addingObserverCounter--;
        }
    }

    @Override // androidx.p018lifecycle.AbstractC1440j
    /* JADX INFO: renamed from: b, reason: from getter */
    public AbstractC1440j.b getState() {
        return this.state;
    }

    @Override // androidx.p018lifecycle.AbstractC1440j
    public void c(InterfaceC1443m observer) {
        l.g(observer, "observer");
        f("removeObserver");
        this.observerMap.p(observer);
    }

    public void h(AbstractC1440j.a event) {
        l.g(event, "event");
        f("handleLifecycleEvent");
        j(event.d());
    }

    public void m(AbstractC1440j.b state) {
        l.g(state, "state");
        f("setCurrentState");
        j(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1445o(InterfaceC1444n provider) {
        this(provider, true);
        l.g(provider, "provider");
    }
}
