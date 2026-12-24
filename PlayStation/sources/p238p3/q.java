package p238p3;

import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1434d;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.InterfaceC1444n;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.l;
import p017ae.C1321n;
import p017ae.InterfaceC1317l;
import p262qc.E;
import p262qc.o;
import p262qc.p;

/* JADX INFO: compiled from: lifecycles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/j;", "Lqc/E;", "a", "(Landroidx/lifecycle/j;Lwc/d;)Ljava/lang/Object;", "Landroidx/lifecycle/m;", "observer", "b", "(Landroidx/lifecycle/j;Landroidx/lifecycle/m;)V", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q {

    /* JADX INFO: compiled from: lifecycles.kt */
    @f(c = "coil3.util.LifecyclesKt", f = "lifecycles.kt", l = {42}, m = "awaitStarted")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f42401q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f42402u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42403v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f42404w;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f42403v = obj;
            this.f42404w |= Integer.MIN_VALUE;
            return q.a(null, this);
        }
    }

    /* JADX INFO: compiled from: lifecycles.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p3/q$b", "Landroidx/lifecycle/d;", "Landroidx/lifecycle/n;", "owner", "Lqc/E;", "onStart", "(Landroidx/lifecycle/n;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements InterfaceC1434d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1317l<E> f42405q;

        /* JADX WARN: Multi-variable type inference failed */
        b(InterfaceC1317l<? super E> interfaceC1317l) {
            this.f42405q = interfaceC1317l;
        }

        @Override // androidx.p018lifecycle.InterfaceC1434d
        public void onStart(InterfaceC1444n owner) {
            InterfaceC1317l<E> interfaceC1317l = this.f42405q;
            o.Companion companion = o.INSTANCE;
            interfaceC1317l.resumeWith(o.b(E.f45250a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, p3.q$b] */
    public static final Object a(AbstractC1440j abstractC1440j, p352wc.d<? super E> dVar) {
        a aVar;
        AbstractC1440j abstractC1440j2;
        C c10;
        Throwable th;
        InterfaceC1443m interfaceC1443m;
        InterfaceC1443m interfaceC1443m2;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f42404w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42404w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f42403v;
        Object objE = p367xc.b.e();
        int i11 = aVar.f42404w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10 = (C) aVar.f42402u;
            abstractC1440j2 = (AbstractC1440j) aVar.f42401q;
            try {
                p.b(obj);
                interfaceC1443m2 = (InterfaceC1443m) c10.f38641q;
                if (interfaceC1443m2 != null) {
                    abstractC1440j2.c(interfaceC1443m2);
                }
                return E.f45250a;
            } catch (Throwable th2) {
                th = th2;
                interfaceC1443m = (InterfaceC1443m) c10.f38641q;
                if (interfaceC1443m != null) {
                    abstractC1440j2.c(interfaceC1443m);
                }
                throw th;
            }
        }
        p.b(obj);
        if (abstractC1440j.getState().d(AbstractC1440j.b.STARTED)) {
            return E.f45250a;
        }
        C c11 = new C();
        try {
            aVar.f42401q = abstractC1440j;
            aVar.f42402u = c11;
            aVar.f42404w = 1;
            C1321n c1321n = new C1321n(p367xc.b.c(aVar), 1);
            c1321n.F();
            ?? bVar = new b(c1321n);
            c11.f38641q = bVar;
            l.d(bVar);
            abstractC1440j.a((InterfaceC1443m) bVar);
            Object objZ = c1321n.z();
            if (objZ == p367xc.b.e()) {
                h.c(aVar);
            }
            if (objZ == objE) {
                return objE;
            }
            abstractC1440j2 = abstractC1440j;
            c10 = c11;
            interfaceC1443m2 = (InterfaceC1443m) c10.f38641q;
            if (interfaceC1443m2 != null) {
                abstractC1440j2.c(interfaceC1443m2);
            }
            return E.f45250a;
        } catch (Throwable th3) {
            abstractC1440j2 = abstractC1440j;
            c10 = c11;
            th = th3;
            interfaceC1443m = (InterfaceC1443m) c10.f38641q;
            if (interfaceC1443m != null) {
                abstractC1440j2.c(interfaceC1443m);
            }
            throw th;
        }
    }

    public static final void b(AbstractC1440j abstractC1440j, InterfaceC1443m interfaceC1443m) {
        abstractC1440j.c(interfaceC1443m);
        abstractC1440j.a(interfaceC1443m);
    }
}
