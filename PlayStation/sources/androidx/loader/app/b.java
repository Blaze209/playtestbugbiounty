package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.P;
import androidx.p018lifecycle.Q;
import androidx.p018lifecycle.S;
import androidx.p018lifecycle.w;
import androidx.p018lifecycle.x;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import p145j0.l;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f17251c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1444n f17252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f17253b;

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends w<D> implements W0.c.b<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f17254l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Bundle f17255m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final W0.c<D> f17256n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private InterfaceC1444n f17257o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private C0230b<D> f17258p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private W0.c<D> f17259q;

        a(int i10, Bundle bundle, W0.c<D> cVar, W0.c<D> cVar2) {
            this.f17254l = i10;
            this.f17255m = bundle;
            this.f17256n = cVar;
            this.f17259q = cVar2;
            cVar.t(i10, this);
        }

        @Override // W0.c.b
        public void a(W0.c<D> cVar, D d10) {
            if (b.f17251c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                o(d10);
                return;
            }
            if (b.f17251c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            m(d10);
        }

        @Override // androidx.p018lifecycle.AbstractC1449t
        protected void k() {
            if (b.f17251c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f17256n.w();
        }

        @Override // androidx.p018lifecycle.AbstractC1449t
        protected void l() {
            if (b.f17251c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f17256n.x();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p018lifecycle.AbstractC1449t
        public void n(x<? super D> xVar) {
            super.n(xVar);
            this.f17257o = null;
            this.f17258p = null;
        }

        @Override // androidx.p018lifecycle.w, androidx.p018lifecycle.AbstractC1449t
        public void o(D d10) {
            super.o(d10);
            W0.c<D> cVar = this.f17259q;
            if (cVar != null) {
                cVar.u();
                this.f17259q = null;
            }
        }

        W0.c<D> p(boolean z10) {
            if (b.f17251c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f17256n.b();
            this.f17256n.a();
            C0230b<D> c0230b = this.f17258p;
            if (c0230b != null) {
                n(c0230b);
                if (z10) {
                    c0230b.d();
                }
            }
            this.f17256n.z(this);
            if ((c0230b == null || c0230b.c()) && !z10) {
                return this.f17256n;
            }
            this.f17256n.u();
            return this.f17259q;
        }

        public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f17254l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f17255m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f17256n);
            this.f17256n.g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f17258p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f17258p);
                this.f17258p.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(r().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        W0.c<D> r() {
            return this.f17256n;
        }

        void s() {
            InterfaceC1444n interfaceC1444n = this.f17257o;
            C0230b<D> c0230b = this.f17258p;
            if (interfaceC1444n == null || c0230b == null) {
                return;
            }
            super.n(c0230b);
            i(interfaceC1444n, c0230b);
        }

        W0.c<D> t(InterfaceC1444n interfaceC1444n, androidx.loader.app.a.InterfaceC0229a<D> interfaceC0229a) {
            C0230b<D> c0230b = new C0230b<>(this.f17256n, interfaceC0229a);
            i(interfaceC1444n, c0230b);
            C0230b<D> c0230b2 = this.f17258p;
            if (c0230b2 != null) {
                n(c0230b2);
            }
            this.f17257o = interfaceC1444n;
            this.f17258p = c0230b;
            return this.f17256n;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f17254l);
            sb2.append(" : ");
            Class<?> cls = this.f17256n.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class C0230b<D> implements x<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final W0.c<D> f17260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.loader.app.a.InterfaceC0229a<D> f17261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17262c = false;

        C0230b(W0.c<D> cVar, androidx.loader.app.a.InterfaceC0229a<D> interfaceC0229a) {
            this.f17260a = cVar;
            this.f17261b = interfaceC0229a;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f17262c);
        }

        @Override // androidx.p018lifecycle.x
        public void b(D d10) {
            if (b.f17251c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f17260a + ": " + this.f17260a.d(d10));
            }
            this.f17262c = true;
            this.f17261b.b(this.f17260a, d10);
        }

        boolean c() {
            return this.f17262c;
        }

        void d() {
            if (this.f17262c) {
                if (b.f17251c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f17260a);
                }
                this.f17261b.c(this.f17260a);
            }
        }

        public String toString() {
            return this.f17261b.toString();
        }
    }

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class c extends P {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Q.c f17263d = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l<a> f17264b = new l<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17265c = false;

        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class a implements Q.c {
            a() {
            }

            @Override // androidx.lifecycle.Q.c
            public <T extends P> T a(Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        static c g(S s10) {
            return (c) new Q(s10, f17263d).b(c.class);
        }

        @Override // androidx.p018lifecycle.P
        protected void d() {
            super.d();
            int iL = this.f17264b.l();
            for (int i10 = 0; i10 < iL; i10++) {
                this.f17264b.m(i10).p(true);
            }
            this.f17264b.d();
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f17264b.l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f17264b.l(); i10++) {
                    a aVarM = this.f17264b.m(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f17264b.j(i10));
                    printWriter.print(": ");
                    printWriter.println(aVarM.toString());
                    aVarM.q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void f() {
            this.f17265c = false;
        }

        <D> a<D> h(int i10) {
            return this.f17264b.g(i10);
        }

        boolean i() {
            return this.f17265c;
        }

        void j() {
            int iL = this.f17264b.l();
            for (int i10 = 0; i10 < iL; i10++) {
                this.f17264b.m(i10).s();
            }
        }

        void k(int i10, a aVar) {
            this.f17264b.k(i10, aVar);
        }

        void l() {
            this.f17265c = true;
        }
    }

    b(InterfaceC1444n interfaceC1444n, S s10) {
        this.f17252a = interfaceC1444n;
        this.f17253b = c.g(s10);
    }

    private <D> W0.c<D> e(int i10, Bundle bundle, androidx.loader.app.a.InterfaceC0229a<D> interfaceC0229a, W0.c<D> cVar) {
        try {
            this.f17253b.l();
            W0.c<D> cVarA = interfaceC0229a.a(i10, bundle);
            if (cVarA == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (cVarA.getClass().isMemberClass() && !Modifier.isStatic(cVarA.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + cVarA);
            }
            a aVar = new a(i10, bundle, cVarA, cVar);
            if (f17251c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f17253b.k(i10, aVar);
            this.f17253b.f();
            return aVar.t(this.f17252a, interfaceC0229a);
        } catch (Throwable th) {
            this.f17253b.f();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f17253b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public <D> W0.c<D> c(int i10, Bundle bundle, androidx.loader.app.a.InterfaceC0229a<D> interfaceC0229a) {
        if (this.f17253b.i()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarH = this.f17253b.h(i10);
        if (f17251c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarH == null) {
            return e(i10, bundle, interfaceC0229a, null);
        }
        if (f17251c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarH);
        }
        return aVarH.t(this.f17252a, interfaceC0229a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f17253b.j();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f17252a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
