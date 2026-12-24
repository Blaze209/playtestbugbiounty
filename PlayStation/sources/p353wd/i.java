package p353wd;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends p353wd.a implements Serializable {

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f48300a;

        static {
            int[] iArr = new int[z.c.values().length];
            f48300a = iArr;
            try {
                iArr[z.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48300a[z.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends i, BuilderType extends b> extends p353wd.a.AbstractC0571a<BuilderType> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private p353wd.d f48301q = p353wd.d.f48265q;

        protected b() {
        }

        @Override // 
        public BuilderType l() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final p353wd.d m() {
            return this.f48301q;
        }

        public abstract BuilderType n(MessageType messagetype);

        public final BuilderType o(p353wd.d dVar) {
            this.f48301q = dVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private h<e> f48302u = h.g();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f48303v;

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public h<e> r() {
            this.f48302u.q();
            this.f48303v = false;
            return this.f48302u;
        }

        private void s() {
            if (this.f48303v) {
                return;
            }
            this.f48302u = this.f48302u.clone();
            this.f48303v = true;
        }

        protected final void u(MessageType messagetype) {
            s();
            this.f48302u.r(((d) messagetype).f48304u);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class e implements h.b<e> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final j.b<?> f48309q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final int f48310u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final z.b f48311v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final boolean f48312w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final boolean f48313x;

        e(j.b<?> bVar, int i10, z.b bVar2, boolean z10, boolean z11) {
            this.f48309q = bVar;
            this.f48310u = i10;
            this.f48311v = bVar2;
            this.f48312w = z10;
            this.f48313x = z11;
        }

        @Override // wd.h.b
        public int a() {
            return this.f48310u;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f48310u - eVar.f48310u;
        }

        @Override // wd.h.b
        public boolean c() {
            return this.f48312w;
        }

        public j.b<?> d() {
            return this.f48309q;
        }

        @Override // wd.h.b
        public z.b g() {
            return this.f48311v;
        }

        @Override // wd.h.b
        public q.a i(q.a aVar, q qVar) {
            return ((b) aVar).n((i) qVar);
        }

        @Override // wd.h.b
        public z.c r() {
            return this.f48311v.b();
        }

        @Override // wd.h.b
        public boolean s() {
            return this.f48313x;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class f<ContainingType extends q, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ContainingType f48314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Type f48315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final q f48316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e f48317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class f48318e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Method f48319f;

        f(ContainingType containingtype, Type type, q qVar, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.g() == z.b.f48389F && qVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f48314a = containingtype;
            this.f48315b = type;
            this.f48316c = qVar;
            this.f48317d = eVar;
            this.f48318e = cls;
            if (j.a.class.isAssignableFrom(cls)) {
                this.f48319f = i.l(cls, "valueOf", Integer.TYPE);
            } else {
                this.f48319f = null;
            }
        }

        Object a(Object obj) {
            if (!this.f48317d.c()) {
                return e(obj);
            }
            if (this.f48317d.r() != z.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        public ContainingType b() {
            return this.f48314a;
        }

        public q c() {
            return this.f48316c;
        }

        public int d() {
            return this.f48317d.a();
        }

        Object e(Object obj) {
            return this.f48317d.r() == z.c.ENUM ? i.m(this.f48319f, null, (Integer) obj) : obj;
        }

        Object f(Object obj) {
            return this.f48317d.r() == z.c.ENUM ? Integer.valueOf(((j.a) obj).a()) : obj;
        }
    }

    protected i() {
    }

    static Method l(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    static Object m(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <ContainingType extends q, Type> f<ContainingType, Type> o(ContainingType containingtype, q qVar, j.b<?> bVar, int i10, z.b bVar2, boolean z10, Class cls) {
        return new f<>(containingtype, Collections.emptyList(), qVar, new e(bVar, i10, bVar2, true, z10), cls);
    }

    public static <ContainingType extends q, Type> f<ContainingType, Type> p(ContainingType containingtype, Type type, q qVar, j.b<?> bVar, int i10, z.b bVar2, Class cls) {
        return new f<>(containingtype, type, qVar, new e(bVar, i10, bVar2, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    public static <MessageType extends q> boolean r(h<e> hVar, MessageType messagetype, p353wd.e eVar, p353wd.f fVar, g gVar, int i10) throws k {
        boolean z10;
        boolean z11;
        Object objB;
        q qVar;
        int iB = z.b(i10);
        f fVarB = gVar.b(messagetype, z.a(i10));
        if (fVarB == null) {
            z11 = true;
            z10 = false;
        } else if (iB == h.l(fVarB.f48317d.g(), false)) {
            z11 = false;
            z10 = false;
        } else {
            e eVar2 = fVarB.f48317d;
            if (eVar2.f48312w && eVar2.f48311v.e() && iB == h.l(fVarB.f48317d.g(), true)) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        }
        if (z11) {
            return eVar.P(i10, fVar);
        }
        if (z10) {
            int iJ = eVar.j(eVar.A());
            if (fVarB.f48317d.g() == z.b.f48392I) {
                while (eVar.e() > 0) {
                    j.a aVarA = fVarB.f48317d.d().a(eVar.n());
                    if (aVarA == null) {
                        return true;
                    }
                    hVar.a(fVarB.f48317d, fVarB.f(aVarA));
                }
            } else {
                while (eVar.e() > 0) {
                    hVar.a(fVarB.f48317d, h.u(eVar, fVarB.f48317d.g(), false));
                }
            }
            eVar.i(iJ);
        } else {
            int i11 = a.f48300a[fVarB.f48317d.r().ordinal()];
            if (i11 == 1) {
                q.a aVarD = (fVarB.f48317d.c() || (qVar = (q) hVar.h(fVarB.f48317d)) == null) ? null : qVar.d();
                if (aVarD == null) {
                    aVarD = fVarB.c().f();
                }
                if (fVarB.f48317d.g() == z.b.f48388E) {
                    eVar.r(fVarB.d(), aVarD, gVar);
                } else {
                    eVar.v(aVarD, gVar);
                }
                objB = aVarD.b();
            } else if (i11 != 2) {
                objB = h.u(eVar, fVarB.f48317d.g(), false);
            } else {
                int iN = eVar.n();
                j.a aVarA2 = fVarB.f48317d.d().a(iN);
                if (aVarA2 == null) {
                    fVar.o0(i10);
                    fVar.y0(iN);
                    return true;
                }
                objB = aVarA2;
            }
            if (fVarB.f48317d.c()) {
                hVar.a(fVarB.f48317d, fVarB.f(objB));
            } else {
                hVar.v(fVarB.f48317d, fVarB.f(objB));
            }
        }
        return true;
    }

    @Override // p353wd.q
    public s<? extends q> i() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected boolean q(p353wd.e eVar, p353wd.f fVar, g gVar, int i10) {
        return eVar.P(i10, fVar);
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends d<MessageType>> extends i implements r {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final h<e> f48304u;

        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<e, Object>> f48305a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry<e, Object> f48306b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f48307c;

            /* synthetic */ a(d dVar, boolean z10, a aVar) {
                this(z10);
            }

            public void a(int i10, p353wd.f fVar) {
                while (true) {
                    Map.Entry<e, Object> entry = this.f48306b;
                    if (entry == null || entry.getKey().a() >= i10) {
                        return;
                    }
                    e key = this.f48306b.getKey();
                    if (this.f48307c && key.r() == z.c.MESSAGE && !key.c()) {
                        fVar.f0(key.a(), (q) this.f48306b.getValue());
                    } else {
                        h.z(key, this.f48306b.getValue(), fVar);
                    }
                    if (this.f48305a.hasNext()) {
                        this.f48306b = this.f48305a.next();
                    } else {
                        this.f48306b = null;
                    }
                }
            }

            private a(boolean z10) {
                Iterator<Map.Entry<e, Object>> itP = d.this.f48304u.p();
                this.f48305a = itP;
                if (itP.hasNext()) {
                    this.f48306b = itP.next();
                }
                this.f48307c = z10;
            }
        }

        protected d() {
            this.f48304u = h.t();
        }

        private void B(f<MessageType, ?> fVar) {
            if (fVar.b() != a()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        protected d<MessageType>.a A() {
            return new a(this, false, null);
        }

        @Override // p353wd.i
        protected void n() {
            this.f48304u.q();
        }

        @Override // p353wd.i
        protected boolean q(p353wd.e eVar, p353wd.f fVar, g gVar, int i10) {
            return i.r(this.f48304u, a(), eVar, fVar, gVar, i10);
        }

        protected boolean u() {
            return this.f48304u.n();
        }

        protected int v() {
            return this.f48304u.k();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> Type w(f<MessageType, Type> fVar) {
            B(fVar);
            Object objH = this.f48304u.h(fVar.f48317d);
            return objH == null ? fVar.f48315b : (Type) fVar.a(objH);
        }

        public final <Type> Type x(f<MessageType, List<Type>> fVar, int i10) {
            B(fVar);
            return (Type) fVar.e(this.f48304u.i(fVar.f48317d, i10));
        }

        public final <Type> int y(f<MessageType, List<Type>> fVar) {
            B(fVar);
            return this.f48304u.j(fVar.f48317d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean z(f<MessageType, Type> fVar) {
            B(fVar);
            return this.f48304u.m(fVar.f48317d);
        }

        protected d(c<MessageType, ?> cVar) {
            this.f48304u = cVar.r();
        }
    }

    protected i(b bVar) {
    }

    protected void n() {
    }
}
