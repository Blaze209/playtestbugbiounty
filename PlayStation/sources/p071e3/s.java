package p071e3;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.b;
import kotlin.jvm.internal.l;
import p262qc.C3138a;
import p262qc.E;
import p352wc.d;
import ze.AbstractC3380l;
import ze.C;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.w;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006 "}, d2 = {"Le3/s;", "Le3/r;", "Lze/g;", "source", "p", "(Lze/g;)Lze/g;", "Lze/f;", "sink", "Lqc/E;", "S", "(Lze/g;Lze/f;Lwc/d;)Ljava/lang/Object;", "Lze/l;", "fileSystem", "Lze/C;", "path", "T", "(Lze/g;Lze/l;Lze/C;Lwc/d;)Ljava/lang/Object;", "c", "(Lze/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "q", "Lze/g;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class s implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g source;

    private /* synthetic */ s(InterfaceC3375g interfaceC3375g) {
        this.source = interfaceC3375g;
    }

    public static int A(InterfaceC3375g interfaceC3375g) {
        return interfaceC3375g.hashCode();
    }

    public static String D(InterfaceC3375g interfaceC3375g) {
        return "SourceResponseBody(source=" + interfaceC3375g + ')';
    }

    public static Object S(InterfaceC3375g interfaceC3375g, InterfaceC3374f interfaceC3374f, d<? super E> dVar) {
        interfaceC3375g.R0(interfaceC3374f);
        return E.f45250a;
    }

    public static Object T(InterfaceC3375g interfaceC3375g, AbstractC3380l abstractC3380l, C c10, d<? super E> dVar) throws Throwable {
        InterfaceC3374f interfaceC3374fC = w.c(abstractC3380l.p(c10, false));
        try {
            b.c(interfaceC3375g.R0(interfaceC3374fC));
            if (interfaceC3374fC != null) {
                try {
                    interfaceC3374fC.close();
                } catch (Throwable th) {
                    th = th;
                }
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
            if (interfaceC3374fC != null) {
                try {
                    interfaceC3374fC.close();
                } catch (Throwable th3) {
                    C3138a.a(th, th3);
                }
            }
        }
        if (th == null) {
            return E.f45250a;
        }
        throw th;
    }

    public static final /* synthetic */ s b(InterfaceC3375g interfaceC3375g) {
        return new s(interfaceC3375g);
    }

    public static void c(InterfaceC3375g interfaceC3375g) {
        interfaceC3375g.close();
    }

    public static boolean t(InterfaceC3375g interfaceC3375g, Object obj) {
        return (obj instanceof s) && l.c(interfaceC3375g, ((s) obj).getSource());
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final /* synthetic */ InterfaceC3375g getSource() {
        return this.source;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        c(this.source);
    }

    public boolean equals(Object other) {
        return t(this.source, other);
    }

    public int hashCode() {
        return A(this.source);
    }

    @Override // p071e3.r
    public Object r(InterfaceC3374f interfaceC3374f, d<? super E> dVar) {
        return S(this.source, interfaceC3374f, dVar);
    }

    @Override // p071e3.r
    public Object s1(AbstractC3380l abstractC3380l, C c10, d<? super E> dVar) {
        return T(this.source, abstractC3380l, c10, dVar);
    }

    public String toString() {
        return D(this.source);
    }

    public static InterfaceC3375g p(InterfaceC3375g interfaceC3375g) {
        return interfaceC3375g;
    }
}
