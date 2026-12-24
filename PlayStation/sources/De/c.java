package De;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final d f1678s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Map<Class<?>, List<Class<?>>> f1679t = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f1684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f1685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final De.b f1686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final De.a f1687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f1688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f1689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f1690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f1691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f1692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f1693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f1694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f1695p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f1696q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f1697r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<C0028c> f1683d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<q>> f1680a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f1681b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, Object> f1682c = new ConcurrentHashMap();

    /* JADX INFO: compiled from: EventBus.java */
    class a extends ThreadLocal<C0028c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0028c initialValue() {
            return new C0028c();
        }
    }

    /* JADX INFO: compiled from: EventBus.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1699a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f1699a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1699a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1699a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1699a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1699a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: De.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventBus.java */
    static final class C0028c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Object> f1700a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        q f1703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f1704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f1705f;

        C0028c() {
        }
    }

    c(d dVar) {
        this.f1697r = dVar.b();
        h hVarC = dVar.c();
        this.f1684e = hVarC;
        this.f1685f = hVarC != null ? hVarC.a(this) : null;
        this.f1686g = new De.b(this);
        this.f1687h = new De.a(this);
        List<Fe.b> list = dVar.f1716j;
        this.f1696q = list != null ? list.size() : 0;
        this.f1688i = new p(dVar.f1716j, dVar.f1714h, dVar.f1713g);
        this.f1691l = dVar.f1707a;
        this.f1692m = dVar.f1708b;
        this.f1693n = dVar.f1709c;
        this.f1694o = dVar.f1710d;
        this.f1690k = dVar.f1711e;
        this.f1695p = dVar.f1712f;
        this.f1689j = dVar.f1715i;
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        return new d();
    }

    private void c(q qVar, Object obj) {
        if (obj != null) {
            o(qVar, obj, i());
        }
    }

    private void f(q qVar, Object obj, Throwable th) {
        if (!(obj instanceof n)) {
            if (this.f1690k) {
                throw new e("Invoking subscriber failed", th);
            }
            if (this.f1691l) {
                this.f1697r.b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + qVar.f1753a.getClass(), th);
            }
            if (this.f1693n) {
                k(new n(this, th, obj, qVar.f1753a));
                return;
            }
            return;
        }
        if (this.f1691l) {
            g gVar = this.f1697r;
            Level level = Level.SEVERE;
            gVar.b(level, "SubscriberExceptionEvent subscriber " + qVar.f1753a.getClass() + " threw an exception", th);
            n nVar = (n) obj;
            this.f1697r.b(level, "Initial event " + nVar.f1733c + " caused exception in " + nVar.f1734d, nVar.f1732b);
        }
    }

    private boolean i() {
        h hVar = this.f1684e;
        return hVar == null || hVar.b();
    }

    private static List<Class<?>> j(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = f1679t;
        synchronized (map) {
            try {
                arrayList = map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f1679t.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private void l(Object obj, C0028c c0028c) {
        boolean zM;
        Class<?> cls = obj.getClass();
        if (this.f1695p) {
            List<Class<?>> listJ = j(cls);
            int size = listJ.size();
            zM = false;
            for (int i10 = 0; i10 < size; i10++) {
                zM |= m(obj, c0028c, listJ.get(i10));
            }
        } else {
            zM = m(obj, c0028c, cls);
        }
        if (zM) {
            return;
        }
        if (this.f1692m) {
            this.f1697r.a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f1694o || cls == i.class || cls == n.class) {
            return;
        }
        k(new i(this, obj));
    }

    private boolean m(Object obj, C0028c c0028c, Class<?> cls) {
        CopyOnWriteArrayList<q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f1680a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (q qVar : copyOnWriteArrayList) {
            c0028c.f1704e = obj;
            c0028c.f1703d = qVar;
            try {
                o(qVar, obj, c0028c.f1702c);
                boolean z10 = c0028c.f1705f;
                c0028c.f1704e = null;
                c0028c.f1703d = null;
                c0028c.f1705f = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th) {
                c0028c.f1704e = null;
                c0028c.f1703d = null;
                c0028c.f1705f = false;
                throw th;
            }
        }
        return true;
    }

    private void o(q qVar, Object obj, boolean z10) {
        int i10 = b.f1699a[qVar.f1754b.f1736b.ordinal()];
        if (i10 == 1) {
            h(qVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                h(qVar, obj);
                return;
            } else {
                this.f1685f.a(qVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            l lVar = this.f1685f;
            if (lVar != null) {
                lVar.a(qVar, obj);
                return;
            } else {
                h(qVar, obj);
                return;
            }
        }
        if (i10 == 4) {
            if (z10) {
                this.f1686g.a(qVar, obj);
                return;
            } else {
                h(qVar, obj);
                return;
            }
        }
        if (i10 == 5) {
            this.f1687h.a(qVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + qVar.f1754b.f1736b);
    }

    private void r(Object obj, o oVar) {
        Class<?> cls = oVar.f1737c;
        q qVar = new q(obj, oVar);
        CopyOnWriteArrayList<q> copyOnWriteArrayList = this.f1680a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f1680a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(qVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || oVar.f1738d > copyOnWriteArrayList.get(i10).f1754b.f1738d) {
                copyOnWriteArrayList.add(i10, qVar);
                break;
            }
        }
        List<Class<?>> arrayList = this.f1681b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f1681b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (oVar.f1739e) {
            if (!this.f1695p) {
                c(qVar, this.f1682c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f1682c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    c(qVar, entry.getValue());
                }
            }
        }
    }

    ExecutorService d() {
        return this.f1689j;
    }

    public g e() {
        return this.f1697r;
    }

    void g(j jVar) {
        Object obj = jVar.f1726a;
        q qVar = jVar.f1727b;
        j.b(jVar);
        if (qVar.f1755c) {
            h(qVar, obj);
        }
    }

    void h(q qVar, Object obj) {
        try {
            qVar.f1754b.f1735a.invoke(qVar.f1753a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            f(qVar, obj, e11.getCause());
        }
    }

    public void k(Object obj) {
        C0028c c0028c = this.f1683d.get();
        List<Object> list = c0028c.f1700a;
        list.add(obj);
        if (c0028c.f1701b) {
            return;
        }
        c0028c.f1702c = i();
        c0028c.f1701b = true;
        if (c0028c.f1705f) {
            throw new e("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                l(list.remove(0), c0028c);
            } catch (Throwable th) {
                c0028c.f1701b = false;
                c0028c.f1702c = false;
                throw th;
            }
        }
        c0028c.f1701b = false;
        c0028c.f1702c = false;
    }

    public void n(Object obj) {
        synchronized (this.f1682c) {
            this.f1682c.put(obj.getClass(), obj);
        }
        k(obj);
    }

    public void p(Object obj) {
        if (Ee.b.c() && !Ee.b.a()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List<o> listA = this.f1688i.a(obj.getClass());
        synchronized (this) {
            try {
                Iterator<o> it = listA.iterator();
                while (it.hasNext()) {
                    r(obj, it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <T> T q(Class<T> cls) {
        T tCast;
        synchronized (this.f1682c) {
            tCast = cls.cast(this.f1682c.remove(cls));
        }
        return tCast;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f1696q + ", eventInheritance=" + this.f1695p + "]";
    }
}
