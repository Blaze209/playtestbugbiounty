package A3;

import android.annotation.SuppressLint;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import p358x3.C3290e;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<K> f458c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected L3.c<A> f460e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<b> f456a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f457b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f459d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A f461f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f462g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f463h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // A3.a.d
        public boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // A3.a.d
        public L3.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // A3.a.d
        public boolean c(float f10) {
            return false;
        }

        @Override // A3.a.d
        public float d() {
            return 1.0f;
        }

        @Override // A3.a.d
        public float e() {
            return 0.0f;
        }

        @Override // A3.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        boolean a(float f10);

        L3.a<T> b();

        boolean c(float f10);

        float d();

        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends L3.a<T>> f464a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private L3.a<T> f466c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f467d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private L3.a<T> f465b = f(0.0f);

        e(List<? extends L3.a<T>> list) {
            this.f464a = list;
        }

        private L3.a<T> f(float f10) {
            List<? extends L3.a<T>> list = this.f464a;
            L3.a<T> aVar = list.get(list.size() - 1);
            if (f10 >= aVar.f()) {
                return aVar;
            }
            for (int size = this.f464a.size() - 2; size >= 1; size--) {
                L3.a<T> aVar2 = this.f464a.get(size);
                if (this.f465b != aVar2 && aVar2.a(f10)) {
                    return aVar2;
                }
            }
            return this.f464a.get(0);
        }

        @Override // A3.a.d
        public boolean a(float f10) {
            L3.a<T> aVar = this.f466c;
            L3.a<T> aVar2 = this.f465b;
            if (aVar == aVar2 && this.f467d == f10) {
                return true;
            }
            this.f466c = aVar2;
            this.f467d = f10;
            return false;
        }

        @Override // A3.a.d
        public L3.a<T> b() {
            return this.f465b;
        }

        @Override // A3.a.d
        public boolean c(float f10) {
            if (this.f465b.a(f10)) {
                return !this.f465b.i();
            }
            this.f465b = f(f10);
            return true;
        }

        @Override // A3.a.d
        public float d() {
            List<? extends L3.a<T>> list = this.f464a;
            return list.get(list.size() - 1).c();
        }

        @Override // A3.a.d
        public float e() {
            return this.f464a.get(0).f();
        }

        @Override // A3.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final L3.a<T> f468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f469b = -1.0f;

        f(List<? extends L3.a<T>> list) {
            this.f468a = list.get(0);
        }

        @Override // A3.a.d
        public boolean a(float f10) {
            if (this.f469b == f10) {
                return true;
            }
            this.f469b = f10;
            return false;
        }

        @Override // A3.a.d
        public L3.a<T> b() {
            return this.f468a;
        }

        @Override // A3.a.d
        public boolean c(float f10) {
            return !this.f468a.i();
        }

        @Override // A3.a.d
        public float d() {
            return this.f468a.c();
        }

        @Override // A3.a.d
        public float e() {
            return this.f468a.f();
        }

        @Override // A3.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends L3.a<K>> list) {
        this.f458c = p(list);
    }

    @SuppressLint({"Range"})
    private float g() {
        if (this.f462g == -1.0f) {
            this.f462g = this.f458c.e();
        }
        return this.f462g;
    }

    private static <T> d<T> p(List<? extends L3.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f456a.add(bVar);
    }

    protected L3.a<K> b() {
        if (C3290e.h()) {
            C3290e.b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        L3.a<K> aVarB = this.f458c.b();
        if (C3290e.h()) {
            C3290e.c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return aVarB;
    }

    @SuppressLint({"Range"})
    float c() {
        if (this.f463h == -1.0f) {
            this.f463h = this.f458c.d();
        }
        return this.f463h;
    }

    protected float d() {
        Interpolator interpolator;
        L3.a<K> aVarB = b();
        if (aVarB == null || aVarB.i() || (interpolator = aVarB.f5564d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    float e() {
        if (this.f457b) {
            return 0.0f;
        }
        L3.a<K> aVarB = b();
        if (aVarB.i()) {
            return 0.0f;
        }
        return (this.f459d - aVarB.f()) / (aVarB.c() - aVarB.f());
    }

    public float f() {
        return this.f459d;
    }

    public A h() {
        float fE = e();
        if (this.f460e == null && this.f458c.a(fE)) {
            return this.f461f;
        }
        L3.a<K> aVarB = b();
        Interpolator interpolator = aVarB.f5565e;
        A aI = (interpolator == null || aVarB.f5566f == null) ? i(aVarB, d()) : j(aVarB, fE, interpolator.getInterpolation(fE), aVarB.f5566f.getInterpolation(fE));
        this.f461f = aI;
        return aI;
    }

    abstract A i(L3.a<K> aVar, float f10);

    protected A j(L3.a<K> aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public boolean k() {
        return this.f460e != null;
    }

    public void l() {
        if (C3290e.h()) {
            C3290e.b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i10 = 0; i10 < this.f456a.size(); i10++) {
            this.f456a.get(i10).a();
        }
        if (C3290e.h()) {
            C3290e.c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public void m() {
        this.f457b = true;
    }

    public void n(float f10) {
        if (C3290e.h()) {
            C3290e.b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f458c.isEmpty()) {
            if (C3290e.h()) {
                C3290e.c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f10 < g()) {
            f10 = g();
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f459d) {
            if (C3290e.h()) {
                C3290e.c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f459d = f10;
            if (this.f458c.c(f10)) {
                l();
            }
            if (C3290e.h()) {
                C3290e.c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    public void o(L3.c<A> cVar) {
        L3.c<A> cVar2 = this.f460e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f460e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
