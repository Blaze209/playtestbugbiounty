package p087f3;

import Zd.l;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import p071e3.NetworkHeaders;
import p071e3.NetworkResponse;
import p071e3.r;
import p262qc.p;
import p367xc.b;
import ze.C3373e;
import ze.InterfaceC3374f;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\tH\u0080@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0080\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\t*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u0006*\u00060\u0014j\u0002`\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Le3/n$a;", "", "line", "b", "(Le3/n$a;Ljava/lang/String;)Le3/n$a;", "LY2/a$b;", "Lqc/E;", "a", "(LY2/a$b;)V", "Le3/r;", "Lze/e;", "e", "(Le3/r;Lwc/d;)Ljava/lang/Object;", "Le3/n;", "other", "d", "(Le3/n;Le3/n;)Le3/n;", "Le3/q;", "f", "(Le3/q;)Le3/r;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "c", "(Ljava/lang/AutoCloseable;)V", "coil-network-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.internal.UtilsKt", f = "utils.kt", l = {31}, m = "readBuffer")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f32542q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f32543u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f32544v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f32545w;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f32544v = obj;
            this.f32545w |= Integer.MIN_VALUE;
            return e.e(null, this);
        }
    }

    public static final void a(Y2.a.b bVar) {
        try {
            bVar.a();
        } catch (Exception unused) {
        }
    }

    public static final NetworkHeaders.a b(NetworkHeaders.a aVar, String str) {
        int iY = l.Y(str, ':', 0, false, 6, null);
        if (iY == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iY);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        String string = l.a1(strSubstring).toString();
        String strSubstring2 = str.substring(iY + 1);
        kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
        aVar.a(string, strSubstring2);
        return aVar;
    }

    public static final void c(AutoCloseable autoCloseable) {
        try {
            autoCloseable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final NetworkHeaders d(NetworkHeaders networkHeaders, NetworkHeaders networkHeaders2) {
        NetworkHeaders.a aVarD = networkHeaders.d();
        for (Map.Entry<String, List<String>> entry : networkHeaders2.b().entrySet()) {
            aVarD.d(entry.getKey(), entry.getValue());
        }
        return aVarD.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(r rVar, p352wc.d<? super C3373e> dVar) throws Exception {
        a aVar;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        InterfaceC3374f interfaceC3374f;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f32545w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f32545w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f32544v;
        Object objE = b.e();
        int i11 = aVar.f32545w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3374f = (C3373e) aVar.f32543u;
            autoCloseable = (AutoCloseable) aVar.f32542q;
            try {
                p.b(obj);
                autoCloseable2 = autoCloseable;
                Dc.a.a(autoCloseable2, null);
                return interfaceC3374f;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    Dc.a.a(autoCloseable, th);
                    throw th3;
                }
            }
        }
        p.b(obj);
        try {
            InterfaceC3374f c3373e = new C3373e();
            aVar.f32542q = rVar;
            aVar.f32543u = c3373e;
            aVar.f32545w = 1;
            if (rVar.r(c3373e, aVar) == objE) {
                return objE;
            }
            autoCloseable2 = rVar;
            interfaceC3374f = c3373e;
            Dc.a.a(autoCloseable2, null);
            return interfaceC3374f;
        } catch (Throwable th4) {
            autoCloseable = rVar;
            th = th4;
            throw th;
        }
    }

    public static final r f(NetworkResponse networkResponse) {
        r body = networkResponse.getBody();
        if (body != null) {
            return body;
        }
        throw new IllegalStateException("body == null");
    }
}
