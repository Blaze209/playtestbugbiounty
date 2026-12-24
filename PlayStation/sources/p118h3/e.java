package p118h3;

import com.bugsnag.android.internal.ImmutableConfigKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.B;
import ke.C;
import ke.D;
import ke.E;
import ke.t;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import p071e3.NetworkHeaders;
import p071e3.NetworkRequest;
import p071e3.NetworkResponse;
import p071e3.j;
import p071e3.p;
import p262qc.n;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0082@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Le3/o;", "Lke/B;", "h", "(Le3/o;Lwc/d;)Ljava/lang/Object;", "Le3/p;", "Lze/h;", "d", "(Le3/p;Lwc/d;)Ljava/lang/Object;", "Lke/D;", "Le3/q;", "g", "(Lke/D;)Le3/q;", "Le3/n;", "Lke/t;", "e", "(Le3/n;)Lke/t;", "f", "(Lke/t;)Le3/n;", "coil-network-okhttp"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", l = {39}, m = "readByteString")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f35474q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f35475u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f35476v;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f35475u = obj;
            this.f35476v |= Integer.MIN_VALUE;
            return e.d(null, this);
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", l = {ImmutableConfigKt.VALID_API_KEY_LEN}, m = "toRequest")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f35477q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f35478u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f35479v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f35480w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f35481x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f35482y;

        b(p352wc.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f35481x = obj;
            this.f35482y |= Integer.MIN_VALUE;
            return e.h(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(p pVar, p352wc.d<? super C3376h> dVar) {
        a aVar;
        C3373e c3373e;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f35476v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f35476v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f35475u;
        Object objE = p367xc.b.e();
        int i11 = aVar.f35476v;
        if (i11 == 0) {
            p262qc.p.b(obj);
            C3373e c3373e2 = new C3373e();
            aVar.f35474q = c3373e2;
            aVar.f35476v = 1;
            if (pVar.r(c3373e2, aVar) == objE) {
                return objE;
            }
            c3373e = c3373e2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3373e = (C3373e) aVar.f35474q;
            p262qc.p.b(obj);
        }
        return c3373e.b1();
    }

    private static final t e(NetworkHeaders networkHeaders) {
        t.a aVar = new t.a();
        for (Map.Entry<String, List<String>> entry : networkHeaders.b().entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                aVar.d(key, it.next());
            }
        }
        return aVar.e();
    }

    private static final NetworkHeaders f(t tVar) {
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        for (n<? extends String, ? extends String> nVar : tVar) {
            aVar.a(nVar.a(), nVar.b());
        }
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkResponse g(D d10) {
        InterfaceC3375g bodySource;
        int code = d10.getCode();
        long sentRequestAtMillis = d10.getSentRequestAtMillis();
        long receivedResponseAtMillis = d10.getReceivedResponseAtMillis();
        NetworkHeaders networkHeadersF = f(d10.getHeaders());
        E body = d10.getBody();
        return new NetworkResponse(code, sentRequestAtMillis, receivedResponseAtMillis, networkHeadersF, (body == null || (bodySource = body.getBodySource()) == null) ? null : j.a(bodySource), d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(NetworkRequest networkRequest, p352wc.d<? super B> dVar) {
        b bVar;
        B.a aVar;
        String str;
        B.a aVar2;
        B.a aVar3;
        NetworkRequest networkRequest2;
        String str2;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f35482y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f35482y = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f35481x;
        Object objE = p367xc.b.e();
        int i11 = bVar.f35482y;
        C cJ = null;
        if (i11 == 0) {
            p262qc.p.b(obj);
            aVar = new B.a();
            aVar.l(networkRequest.getUrl());
            String method = networkRequest.getMethod();
            p body = networkRequest.getBody();
            if (body != null) {
                bVar.f35477q = networkRequest;
                bVar.f35478u = aVar;
                bVar.f35479v = aVar;
                bVar.f35480w = method;
                bVar.f35482y = 1;
                Object objD = d(body, bVar);
                if (objD == objE) {
                    return objE;
                }
                aVar3 = aVar;
                obj = objD;
                networkRequest2 = networkRequest;
                str2 = method;
                aVar2 = aVar3;
            } else {
                str = method;
                aVar2 = aVar;
            }
            aVar3 = aVar;
            String str3 = str;
            networkRequest2 = networkRequest;
            str2 = str3;
            aVar3.g(str2, cJ);
            aVar2.f(e(networkRequest2.getHeaders()));
            return aVar2.b();
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = (String) bVar.f35480w;
        aVar3 = (B.a) bVar.f35479v;
        aVar2 = (B.a) bVar.f35478u;
        networkRequest2 = (NetworkRequest) bVar.f35477q;
        p262qc.p.b(obj);
        C3376h c3376h = (C3376h) obj;
        if (c3376h != null) {
            cJ = C.Companion.j(C.INSTANCE, c3376h, null, 1, null);
        } else {
            aVar = aVar3;
            NetworkRequest networkRequest3 = networkRequest2;
            str = str2;
            networkRequest = networkRequest3;
            aVar3 = aVar;
            String str4 = str;
            networkRequest2 = networkRequest;
            str2 = str4;
        }
        aVar3.g(str2, cJ);
        aVar2.f(e(networkRequest2.getHeaders()));
        return aVar2.b();
    }
}
