package p118h3;

import Fc.o;
import java.io.Closeable;
import java.io.IOException;
import ke.B;
import ke.D;
import ke.InterfaceC2912e;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.l;
import p071e3.NetworkRequest;
import p071e3.NetworkResponse;
import p071e3.i;
import p262qc.p;
import p367xc.b;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001c"}, d2 = {"Lh3/a;", "Le3/i;", "Lke/e$a;", "callFactory", "c", "(Lke/e$a;)Lke/e$a;", "T", "Le3/o;", "request", "Lkotlin/Function2;", "Le3/q;", "Lwc/d;", "", "block", "e", "(Lke/e$a;Le3/o;LFc/o;Lwc/d;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lke/e$a;", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2912e.a callFactory;

    /* JADX INFO: renamed from: h3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.okhttp.internal.CallFactoryNetworkClient", f = "utils.kt", l = {24, 24, 25}, m = "executeRequest-impl")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0410a<T> extends d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f35468q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f35469u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f35470v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f35471w;

        C0410a(p352wc.d<? super C0410a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f35470v = obj;
            this.f35471w |= Integer.MIN_VALUE;
            return a.e(null, null, null, this);
        }
    }

    private /* synthetic */ a(InterfaceC2912e.a aVar) {
        this.callFactory = aVar;
    }

    public static final /* synthetic */ a b(InterfaceC2912e.a aVar) {
        return new a(aVar);
    }

    public static boolean d(InterfaceC2912e.a aVar, Object obj) {
        return (obj instanceof a) && l.c(aVar, ((a) obj).getCallFactory());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static <T> Object e(InterfaceC2912e.a aVar, NetworkRequest networkRequest, o<? super NetworkResponse, ? super p352wc.d<? super T>, ? extends Object> oVar, p352wc.d<? super T> dVar) throws IOException {
        C0410a c0410a;
        o<? super NetworkResponse, ? super p352wc.d<? super T>, ? extends Object> oVar2;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (dVar instanceof C0410a) {
            c0410a = (C0410a) dVar;
            int i10 = c0410a.f35471w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0410a.f35471w = i10 - Integer.MIN_VALUE;
            } else {
                c0410a = new C0410a(dVar);
            }
        } else {
            c0410a = new C0410a(dVar);
        }
        Object objH = c0410a.f35470v;
        Object objE = b.e();
        int i11 = c0410a.f35471w;
        if (i11 == 0) {
            p.b(objH);
            c0410a.f35468q = oVar;
            c0410a.f35469u = aVar;
            c0410a.f35471w = 1;
            objH = e.h(networkRequest, c0410a);
            if (objH == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable2 = (Closeable) c0410a.f35468q;
                    try {
                        p.b(objH);
                        Cc.a.a(closeable2, null);
                        return objH;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            Cc.a.a(closeable2, th);
                            throw th3;
                        }
                    }
                }
                oVar2 = (o) c0410a.f35468q;
                p.b(objH);
                closeable = (Closeable) objH;
                try {
                    NetworkResponse networkResponseG = e.g((D) closeable);
                    c0410a.f35468q = closeable;
                    c0410a.f35471w = 3;
                    objH = oVar2.invoke(networkResponseG, c0410a);
                    if (objH == objE) {
                        return objE;
                    }
                    closeable2 = closeable;
                    Cc.a.a(closeable2, null);
                    return objH;
                } catch (Throwable th4) {
                    th = th4;
                    closeable2 = closeable;
                    throw th;
                }
            }
            aVar = (InterfaceC2912e.a) c0410a.f35469u;
            oVar = (o) c0410a.f35468q;
            p.b(objH);
        }
        InterfaceC2912e interfaceC2912eA = aVar.a((B) objH);
        c0410a.f35468q = oVar;
        c0410a.f35469u = null;
        c0410a.f35471w = 2;
        objH = b.a(interfaceC2912eA, c0410a);
        if (objH == objE) {
            return objE;
        }
        oVar2 = oVar;
        closeable = (Closeable) objH;
        NetworkResponse networkResponseG2 = e.g((D) closeable);
        c0410a.f35468q = closeable;
        c0410a.f35471w = 3;
        objH = oVar2.invoke(networkResponseG2, c0410a);
        if (objH == objE) {
            return objE;
        }
        closeable2 = closeable;
        Cc.a.a(closeable2, null);
        return objH;
    }

    public static int f(InterfaceC2912e.a aVar) {
        return aVar.hashCode();
    }

    public static String g(InterfaceC2912e.a aVar) {
        return "CallFactoryNetworkClient(callFactory=" + aVar + ')';
    }

    @Override // p071e3.i
    public <T> Object a(NetworkRequest networkRequest, o<? super NetworkResponse, ? super p352wc.d<? super T>, ? extends Object> oVar, p352wc.d<? super T> dVar) {
        return e(this.callFactory, networkRequest, oVar, dVar);
    }

    public boolean equals(Object other) {
        return d(this.callFactory, other);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ InterfaceC2912e.a getCallFactory() {
        return this.callFactory;
    }

    public int hashCode() {
        return f(this.callFactory);
    }

    public String toString() {
        return g(this.callFactory);
    }

    public static InterfaceC2912e.a c(InterfaceC2912e.a aVar) {
        return aVar;
    }
}
