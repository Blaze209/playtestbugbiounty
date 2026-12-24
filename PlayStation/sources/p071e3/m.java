package p071e3;

import Fc.o;
import V2.r;
import X2.EnumC1197f;
import X2.s;
import X2.t;
import Z2.SourceFetchResult;
import Z2.i;
import Z2.j;
import android.content.Context;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.C2926j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p133i3.Options;
import p238p3.u;
import p262qc.C3138a;
import p262qc.E;
import p262qc.h;
import p262qc.p;
import ze.AbstractC3380l;
import ze.C3373e;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.w;

/* JADX INFO: compiled from: NetworkFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJB\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0082@¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020(*\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J\u0014\u0010,\u001a\u00020(*\u00020+H\u0082@¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020(*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b2\u00103J#\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Le3/m;", "LZ2/j;", "", "url", "Li3/n;", "options", "Lkotlin/Lazy;", "Le3/i;", "networkClient", "LY2/a;", "diskCache", "Le3/b;", "cacheStrategy", "Le3/d;", "connectivityChecker", "<init>", "(Ljava/lang/String;Li3/n;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Le3/d;)V", "LY2/a$c;", "m", "()LY2/a$c;", "snapshot", "Le3/q;", "cacheResponse", "Le3/o;", "networkRequest", "networkResponse", "r", "(LY2/a$c;Le3/q;Le3/o;Le3/q;Lwc/d;)Ljava/lang/Object;", "l", "()Le3/o;", "T", "request", "Lkotlin/Function2;", "Lwc/d;", "", "block", "h", "(Le3/o;LFc/o;Lwc/d;)Ljava/lang/Object;", "q", "(LY2/a$c;)Le3/q;", "LX2/s;", "n", "(LY2/a$c;)LX2/s;", "Le3/r;", "p", "(Le3/r;Lwc/d;)Ljava/lang/Object;", "Lze/e;", "o", "(Lze/e;)LX2/s;", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "contentType", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "Li3/n;", "c", "Lkotlin/Lazy;", "d", "e", "f", "Le3/d;", "i", "()Ljava/lang/String;", "diskCacheKey", "Lze/l;", "j", "()Lze/l;", "fileSystem", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Lazy<i> networkClient;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Lazy<Y2.a> diskCache;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Lazy<p071e3.b> cacheStrategy;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p071e3.d connectivityChecker;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", f = "NetworkFetcher.kt", l = {204}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"T", "Le3/q;", "response", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b<T> extends l implements o<NetworkResponse, p352wc.d<? super T>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f31922q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f31923u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ o<NetworkResponse, p352wc.d<? super T>, Object> f31924v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(o<? super NetworkResponse, ? super p352wc.d<? super T>, ? extends Object> oVar, p352wc.d<? super b> dVar) {
            super(2, dVar);
            this.f31924v = oVar;
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, p352wc.d<? super T> dVar) {
            return ((b) create(networkResponse, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            b bVar = new b(this.f31924v, dVar);
            bVar.f31923u = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f31922q;
            if (i10 == 0) {
                p.b(obj);
                NetworkResponse networkResponse = (NetworkResponse) this.f31923u;
                int code = networkResponse.getCode();
                if ((200 > code || code >= 300) && networkResponse.getCode() != 304) {
                    throw new p071e3.g(networkResponse);
                }
                o<NetworkResponse, p352wc.d<? super T>, Object> oVar = this.f31924v;
                this.f31922q = 1;
                obj = oVar.invoke(networkResponse, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {61, 74, 102}, m = "fetch")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f31925q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f31926u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f31927v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f31928w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f31930y;

        c(p352wc.d<? super c> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31928w = obj;
            this.f31930y |= Integer.MIN_VALUE;
            return m.this.a(this);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher$fetch$2", f = "NetworkFetcher.kt", l = {104}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le3/q;", "response", "LZ2/o;", "<anonymous>", "(Le3/q;)LZ2/o;"}, k = 3, mv = {2, 0, 0})
    static final class d extends l implements o<NetworkResponse, p352wc.d<? super SourceFetchResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f31931q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f31932u;

        d(p352wc.d<? super d> dVar) {
            super(2, dVar);
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, p352wc.d<? super SourceFetchResult> dVar) {
            return ((d) create(networkResponse, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            d dVar2 = m.this.new d(dVar);
            dVar2.f31932u = obj;
            return dVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse;
            Object objE = p367xc.b.e();
            int i10 = this.f31931q;
            if (i10 == 0) {
                p.b(obj);
                NetworkResponse networkResponse2 = (NetworkResponse) this.f31932u;
                m mVar = m.this;
                r rVarF = p087f3.e.f(networkResponse2);
                this.f31932u = networkResponse2;
                this.f31931q = 1;
                Object objP = mVar.p(rVarF, this);
                if (objP == objE) {
                    return objE;
                }
                networkResponse = networkResponse2;
                obj = objP;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                networkResponse = (NetworkResponse) this.f31932u;
                p.b(obj);
            }
            m mVar2 = m.this;
            return new SourceFetchResult((s) obj, mVar2.k(mVar2.url, networkResponse.getHeaders().c("Content-Type")), EnumC1197f.NETWORK);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", f = "NetworkFetcher.kt", l = {76, 87}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le3/q;", "response", "LZ2/o;", "<anonymous>", "(Le3/q;)LZ2/o;"}, k = 3, mv = {2, 0, 0})
    static final class e extends l implements o<NetworkResponse, p352wc.d<? super SourceFetchResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f31934q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f31935u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f31936v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ C<Y2.a.c> f31937w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ m f31938x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ C<NetworkResponse> f31939y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ NetworkRequest f31940z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C<Y2.a.c> c10, m mVar, C<NetworkResponse> c11, NetworkRequest networkRequest, p352wc.d<? super e> dVar) {
            super(2, dVar);
            this.f31937w = c10;
            this.f31938x = mVar;
            this.f31939y = c11;
            this.f31940z = networkRequest;
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, p352wc.d<? super SourceFetchResult> dVar) {
            return ((e) create(networkResponse, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            e eVar = new e(this.f31937w, this.f31938x, this.f31939y, this.f31940z, dVar);
            eVar.f31936v = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:31:0x00df A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v10, types: [T, e3.q] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            C<Y2.a.c> c10;
            NetworkResponse networkResponse;
            T t10;
            NetworkResponse networkResponse2;
            NetworkHeaders headers;
            Object obj2;
            C3373e c3373e;
            Object objE = p367xc.b.e();
            int i10 = this.f31935u;
            String strC = null;
            if (i10 != 0) {
                if (i10 == 1) {
                    c10 = (C) this.f31934q;
                    networkResponse = (NetworkResponse) this.f31936v;
                    p.b(obj);
                    t10 = obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    networkResponse2 = (NetworkResponse) this.f31936v;
                    p.b(obj);
                    obj2 = obj;
                }
                c3373e = (C3373e) obj2;
                if (c3373e.getSize() > 0) {
                    return null;
                }
                s sVarO = this.f31938x.o(c3373e);
                m mVar = this.f31938x;
                return new SourceFetchResult(sVarO, mVar.k(mVar.url, networkResponse2.getHeaders().c("Content-Type")), EnumC1197f.NETWORK);
            }
            p.b(obj);
            NetworkResponse networkResponse3 = (NetworkResponse) this.f31936v;
            c10 = this.f31937w;
            m mVar2 = this.f31938x;
            Y2.a.c cVar = c10.f38641q;
            NetworkResponse networkResponse4 = this.f31939y.f38641q;
            NetworkRequest networkRequest = this.f31940z;
            this.f31936v = networkResponse3;
            this.f31934q = c10;
            this.f31935u = 1;
            Object objR = mVar2.r(cVar, networkResponse4, networkRequest, networkResponse3, this);
            if (objR == objE) {
                return objE;
            }
            networkResponse = networkResponse3;
            t10 = objR;
            c10.f38641q = t10;
            Y2.a.c cVar2 = this.f31937w.f38641q;
            if (cVar2 != null) {
                C<NetworkResponse> c11 = this.f31939y;
                m mVar3 = this.f31938x;
                kotlin.jvm.internal.l.d(cVar2);
                c11.f38641q = mVar3.q(cVar2);
                m mVar4 = this.f31938x;
                Y2.a.c cVar3 = this.f31937w.f38641q;
                kotlin.jvm.internal.l.d(cVar3);
                s sVarN = mVar4.n(cVar3);
                m mVar5 = this.f31938x;
                String str = mVar5.url;
                NetworkResponse networkResponse5 = this.f31939y.f38641q;
                if (networkResponse5 != null && (headers = networkResponse5.getHeaders()) != null) {
                    strC = headers.c("Content-Type");
                }
                return new SourceFetchResult(sVarN, mVar5.k(str, strC), EnumC1197f.NETWORK);
            }
            r rVarF = p087f3.e.f(networkResponse);
            this.f31936v = networkResponse;
            this.f31934q = null;
            this.f31935u = 2;
            Object objE2 = p087f3.e.e(rVarF, this);
            if (objE2 == objE) {
                return objE;
            }
            networkResponse2 = networkResponse;
            obj2 = objE2;
            c3373e = (C3373e) obj2;
            if (c3373e.getSize() > 0) {
                return null;
            }
            s sVarO2 = this.f31938x.o(c3373e);
            m mVar6 = this.f31938x;
            return new SourceFetchResult(sVarO2, mVar6.k(mVar6.url, networkResponse2.getHeaders().c("Content-Type")), EnumC1197f.NETWORK);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {244}, m = "toImageSource")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f31941q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f31942u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f31943v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f31945x;

        f(p352wc.d<? super f> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31943v = obj;
            this.f31945x |= Integer.MIN_VALUE;
            return m.this.p(null, this);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {138, 153}, m = "writeToDiskCache")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f31946q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f31947u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f31948v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f31949w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f31951y;

        g(p352wc.d<? super g> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31949w = obj;
            this.f31951y |= Integer.MIN_VALUE;
            return m.this.r(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(String str, Options options, Lazy<? extends i> lazy, Lazy<? extends Y2.a> lazy2, Lazy<? extends p071e3.b> lazy3, p071e3.d dVar) {
        this.url = str;
        this.options = options;
        this.networkClient = lazy;
        this.diskCache = lazy2;
        this.cacheStrategy = lazy3;
        this.connectivityChecker = dVar;
    }

    private final <T> Object h(NetworkRequest networkRequest, o<? super NetworkResponse, ? super p352wc.d<? super T>, ? extends Object> oVar, p352wc.d<? super T> dVar) {
        if (this.options.getNetworkCachePolicy().getReadEnabled()) {
            p087f3.f.a();
        }
        return this.networkClient.getValue().a(networkRequest, new b(oVar, null), dVar);
    }

    private final String i() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    private final AbstractC3380l j() {
        AbstractC3380l fileSystem;
        Y2.a value = this.diskCache.getValue();
        return (value == null || (fileSystem = value.getFileSystem()) == null) ? this.options.getFileSystem() : fileSystem;
    }

    private final NetworkRequest l() {
        NetworkHeaders.a aVarD = h.b(this.options).d();
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean z10 = this.options.getNetworkCachePolicy().getReadEnabled() && this.connectivityChecker.b();
        if (!z10 && readEnabled) {
            aVarD.c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z10 || readEnabled) {
            if (!z10 && !readEnabled) {
                aVarD.c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            aVarD.c("Cache-Control", "no-cache");
        } else {
            aVarD.c("Cache-Control", "no-cache, no-store");
        }
        return new NetworkRequest(this.url, h.c(this.options), aVarD.b(), h.a(this.options));
    }

    private final Y2.a.c m() {
        Y2.a value;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (value = this.diskCache.getValue()) == null) {
            return null;
        }
        return value.b(i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s n(Y2.a.c cVar) {
        return t.d(cVar.getData(), j(), i(), cVar, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s o(C3373e c3373e) {
        return t.c(c3373e, j(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(r rVar, p352wc.d<? super s> dVar) {
        f fVar;
        m mVar;
        C3373e c3373e;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i10 = fVar.f31945x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f31945x = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object obj = fVar.f31943v;
        Object objE = p367xc.b.e();
        int i11 = fVar.f31945x;
        if (i11 == 0) {
            p.b(obj);
            C3373e c3373e2 = new C3373e();
            fVar.f31941q = this;
            fVar.f31942u = c3373e2;
            fVar.f31945x = 1;
            if (rVar.r(c3373e2, fVar) == objE) {
                return objE;
            }
            mVar = this;
            c3373e = c3373e2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3373e = (C3373e) fVar.f31942u;
            mVar = (m) fVar.f31941q;
            p.b(obj);
        }
        return mVar.o(c3373e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkResponse q(Y2.a.c cVar) throws Throwable {
        Throwable th;
        NetworkResponse networkResponseA;
        try {
            InterfaceC3375g interfaceC3375gD = w.d(j().q(cVar.getMetadata()));
            try {
                networkResponseA = p071e3.a.f31894a.a(interfaceC3375gD);
                if (interfaceC3375gD != null) {
                    try {
                        interfaceC3375gD.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = null;
            } catch (Throwable th3) {
                if (interfaceC3375gD != null) {
                    try {
                        interfaceC3375gD.close();
                    } catch (Throwable th4) {
                        C3138a.a(th3, th4);
                    }
                }
                th = th3;
                networkResponseA = null;
            }
            if (th == null) {
                return networkResponseA;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:41:0x00c1, B:59:0x00f7, B:61:0x00fd, B:67:0x011c, B:55:0x00ec, B:42:0x00d2, B:51:0x00e6), top: B:75:0x00c1, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:41:0x00c1, B:59:0x00f7, B:61:0x00fd, B:67:0x011c, B:55:0x00ec, B:42:0x00d2, B:51:0x00e6), top: B:75:0x00c1, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x011c A[Catch: Exception -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:41:0x00c1, B:59:0x00f7, B:61:0x00fd, B:67:0x011c, B:55:0x00ec, B:42:0x00d2, B:51:0x00e6), top: B:75:0x00c1, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object r(Y2.a.c cVar, NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, p352wc.d<? super Y2.a.c> dVar) throws Exception {
        g gVar;
        NetworkResponse networkResponse3;
        Object objB;
        m mVar;
        Y2.a.b bVar;
        Y2.a.b bVarA;
        NetworkResponse networkResponse4;
        NetworkResponse networkResponse5;
        Y2.a.b bVar2;
        InterfaceC3374f interfaceC3374fC;
        r body;
        AbstractC3380l abstractC3380lJ;
        ze.C data;
        r body2;
        r body3;
        Y2.a.c cVar2 = cVar;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i10 = gVar.f31951y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f31951y = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(dVar);
            }
        } else {
            gVar = new g(dVar);
        }
        Object obj = gVar.f31949w;
        Object objE = p367xc.b.e();
        int i11 = gVar.f31951y;
        Throwable th = null;
        if (i11 == 0) {
            p.b(obj);
            if (!this.options.getDiskCachePolicy().getWriteEnabled()) {
                if (cVar2 != null) {
                    p087f3.e.c(cVar);
                }
                return null;
            }
            p071e3.b value = this.cacheStrategy.getValue();
            Options options = this.options;
            gVar.f31946q = this;
            gVar.f31947u = cVar2;
            networkResponse3 = networkResponse2;
            gVar.f31948v = networkResponse3;
            gVar.f31951y = 1;
            objB = value.b(networkResponse, networkRequest, networkResponse2, options, gVar);
            if (objB == objE) {
                return objE;
            }
            mVar = this;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = (Y2.a.b) gVar.f31948v;
                networkResponse5 = (NetworkResponse) gVar.f31947u;
                networkResponse4 = (NetworkResponse) gVar.f31946q;
                try {
                    p.b(obj);
                    return bVar2.b();
                } catch (Exception e10) {
                    e = e10;
                    p087f3.e.a(bVar2);
                    body2 = networkResponse4.getBody();
                    if (body2 != null) {
                        p087f3.e.c(body2);
                    }
                    body3 = networkResponse5.getBody();
                    if (body3 != null) {
                        p087f3.e.c(body3);
                    }
                    throw e;
                }
            }
            NetworkResponse networkResponse6 = (NetworkResponse) gVar.f31948v;
            Y2.a.c cVar3 = (Y2.a.c) gVar.f31947u;
            mVar = (m) gVar.f31946q;
            p.b(obj);
            networkResponse3 = networkResponse6;
            cVar2 = cVar3;
            objB = obj;
        }
        NetworkResponse response = ((p071e3.b.WriteResult) objB).getResponse();
        if (response == null) {
            return null;
        }
        if (cVar2 == null) {
            Y2.a value2 = mVar.diskCache.getValue();
            if (value2 != null) {
                bVarA = value2.a(mVar.i());
            } else {
                bVar = null;
            }
            if (bVar == null) {
                return null;
            }
            try {
                interfaceC3374fC = w.c(mVar.j().p(bVar.getMetadata(), false));
                try {
                    p071e3.a.f31894a.b(response, interfaceC3374fC);
                    E e11 = E.f45250a;
                    if (interfaceC3374fC != null) {
                        try {
                            interfaceC3374fC.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (interfaceC3374fC != null) {
                        try {
                            interfaceC3374fC.close();
                        } catch (Throwable th4) {
                            C3138a.a(th, th4);
                        }
                    }
                }
                if (th == null) {
                    throw th;
                }
                body = response.getBody();
                if (body != null) {
                    abstractC3380lJ = mVar.j();
                    data = bVar.getData();
                    gVar.f31946q = networkResponse3;
                    gVar.f31947u = response;
                    gVar.f31948v = bVar;
                    gVar.f31951y = 2;
                    if (body.s1(abstractC3380lJ, data, gVar) == objE) {
                        return objE;
                    }
                }
                networkResponse4 = networkResponse3;
                networkResponse5 = response;
                bVar2 = bVar;
                return bVar2.b();
            } catch (Exception e12) {
                e = e12;
                networkResponse4 = networkResponse3;
                networkResponse5 = response;
                bVar2 = bVar;
                p087f3.e.a(bVar2);
                body2 = networkResponse4.getBody();
                if (body2 != null) {
                    p087f3.e.c(body2);
                }
                body3 = networkResponse5.getBody();
                if (body3 != null) {
                    p087f3.e.c(body3);
                }
                throw e;
            }
        }
        bVarA = cVar2.x0();
        bVar = bVarA;
        if (bVar == null) {
            return null;
        }
        interfaceC3374fC = w.c(mVar.j().p(bVar.getMetadata(), false));
        p071e3.a.f31894a.b(response, interfaceC3374fC);
        E e13 = E.f45250a;
        if (interfaceC3374fC != null) {
            interfaceC3374fC.close();
        }
        if (th == null) {
            throw th;
        }
        body = response.getBody();
        if (body != null) {
            abstractC3380lJ = mVar.j();
            data = bVar.getData();
            gVar.f31946q = networkResponse3;
            gVar.f31947u = response;
            gVar.f31948v = bVar;
            gVar.f31951y = 2;
            if (body.s1(abstractC3380lJ, data, gVar) == objE) {
                return objE;
            }
        }
        networkResponse4 = networkResponse3;
        networkResponse5 = response;
        bVar2 = bVar;
        return bVar2.b();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0124 A[Catch: Exception -> 0x0051, TryCatch #2 {Exception -> 0x0051, blocks: (B:21:0x004c, B:60:0x0148, B:62:0x014c, B:46:0x00f0, B:48:0x00f8, B:53:0x0124, B:56:0x012e, B:55:0x012a, B:31:0x007d, B:33:0x0086, B:40:0x00bd, B:42:0x00c9, B:36:0x009d, B:38:0x00a7), top: B:76:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x012a A[Catch: Exception -> 0x0051, TryCatch #2 {Exception -> 0x0051, blocks: (B:21:0x004c, B:60:0x0148, B:62:0x014c, B:46:0x00f0, B:48:0x00f8, B:53:0x0124, B:56:0x012e, B:55:0x012a, B:31:0x007d, B:33:0x0086, B:40:0x00bd, B:42:0x00c9, B:36:0x009d, B:38:0x00a7), top: B:76:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0147  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #2 {Exception -> 0x0051, blocks: (B:21:0x004c, B:60:0x0148, B:62:0x014c, B:46:0x00f0, B:48:0x00f8, B:53:0x0124, B:56:0x012e, B:55:0x012a, B:31:0x007d, B:33:0x0086, B:40:0x00bd, B:42:0x00c9, B:36:0x009d, B:38:0x00a7), top: B:76:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0161 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, Y2.a$c] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17, types: [kotlin.jvm.internal.C] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.internal.C] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, e3.q] */
    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) throws Exception {
        c cVar;
        ?? r10;
        Y2.a.c cVar2;
        C c10;
        C c11;
        m mVar;
        p071e3.b.ReadResult readResult;
        m mVar2;
        C c12;
        NetworkRequest networkRequestL;
        m mVar3;
        SourceFetchResult sourceFetchResult;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f31930y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f31930y = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object objH = cVar.f31928w;
        Object objE = p367xc.b.e();
        ?? r11 = cVar.f31930y;
        try {
            if (r11 == 0) {
                p.b(objH);
                c10 = new C();
                c10.f38641q = m();
                C c13 = new C();
                if (c10.f38641q != null) {
                    Long size = j().l(((Y2.a.c) c10.f38641q).getMetadata()).getSize();
                    if (size != null && size.longValue() == 0) {
                        return new SourceFetchResult(n((Y2.a.c) c10.f38641q), k(this.url, null), EnumC1197f.DISK);
                    }
                    ?? Q10 = q((Y2.a.c) c10.f38641q);
                    c13.f38641q = Q10;
                    if (Q10 != 0) {
                        p071e3.b value = this.cacheStrategy.getValue();
                        NetworkResponse networkResponse = (NetworkResponse) c13.f38641q;
                        NetworkRequest networkRequestL2 = l();
                        Options options = this.options;
                        cVar.f31925q = this;
                        cVar.f31926u = c10;
                        cVar.f31927v = c13;
                        cVar.f31930y = 1;
                        Object objA = value.a(networkResponse, networkRequestL2, options, cVar);
                        if (objA == objE) {
                            return objE;
                        }
                        mVar2 = this;
                        c12 = c13;
                        objH = objA;
                    }
                    if (readResult != null || (networkRequestL = readResult.getRequest()) == null) {
                        networkRequestL = mVar.l();
                    }
                    e eVar = new e(c10, mVar, c11, networkRequestL, null);
                    cVar.f31925q = mVar;
                    cVar.f31926u = c10;
                    cVar.f31927v = null;
                    cVar.f31930y = 2;
                    objH = mVar.h(networkRequestL, eVar, cVar);
                    if (objH == objE) {
                        return objE;
                    }
                    mVar3 = mVar;
                    sourceFetchResult = (SourceFetchResult) objH;
                    if (sourceFetchResult == null) {
                        return sourceFetchResult;
                    }
                    NetworkRequest networkRequestL3 = mVar3.l();
                    d dVar2 = mVar3.new d(null);
                    cVar.f31925q = c10;
                    cVar.f31926u = null;
                    cVar.f31930y = 3;
                    objH = mVar3.h(networkRequestL3, dVar2, cVar);
                    if (objH == objE) {
                        return objE;
                    }
                    r10 = c10;
                    return (SourceFetchResult) objH;
                }
                c11 = c13;
                mVar = this;
                readResult = null;
                if (readResult != null) {
                    networkRequestL = mVar.l();
                } else {
                    networkRequestL = mVar.l();
                }
                e eVar2 = new e(c10, mVar, c11, networkRequestL, null);
                cVar.f31925q = mVar;
                cVar.f31926u = c10;
                cVar.f31927v = null;
                cVar.f31930y = 2;
                objH = mVar.h(networkRequestL, eVar2, cVar);
                if (objH == objE) {
                    return objE;
                }
                mVar3 = mVar;
                sourceFetchResult = (SourceFetchResult) objH;
                if (sourceFetchResult == null) {
                    return sourceFetchResult;
                }
                NetworkRequest networkRequestL4 = mVar3.l();
                d dVar3 = mVar3.new d(null);
                cVar.f31925q = c10;
                cVar.f31926u = null;
                cVar.f31930y = 3;
                objH = mVar3.h(networkRequestL4, dVar3, cVar);
                if (objH == objE) {
                    return objE;
                }
                r10 = c10;
                return (SourceFetchResult) objH;
            }
            if (r11 != 1) {
                if (r11 != 2) {
                    if (r11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r10 = (C) cVar.f31925q;
                    try {
                        p.b(objH);
                        r10 = r10;
                        return (SourceFetchResult) objH;
                    } catch (Exception e10) {
                        e = e10;
                        cVar2 = (Y2.a.c) r10.f38641q;
                        if (cVar2 != null) {
                            p087f3.e.c(cVar2);
                        }
                        throw e;
                    }
                }
                c10 = (C) cVar.f31926u;
                mVar3 = (m) cVar.f31925q;
                p.b(objH);
                sourceFetchResult = (SourceFetchResult) objH;
                if (sourceFetchResult == null) {
                    return sourceFetchResult;
                }
                NetworkRequest networkRequestL5 = mVar3.l();
                d dVar4 = mVar3.new d(null);
                cVar.f31925q = c10;
                cVar.f31926u = null;
                cVar.f31930y = 3;
                objH = mVar3.h(networkRequestL5, dVar4, cVar);
                if (objH == objE) {
                    return objE;
                }
                r10 = c10;
                return (SourceFetchResult) objH;
            }
            C c14 = (C) cVar.f31927v;
            C c15 = (C) cVar.f31926u;
            mVar2 = (m) cVar.f31925q;
            try {
                p.b(objH);
                c12 = c14;
                c10 = c15;
            } catch (Exception e11) {
                e = e11;
                r10 = c15;
                cVar2 = (Y2.a.c) r10.f38641q;
                if (cVar2 != null) {
                    p087f3.e.c(cVar2);
                }
                throw e;
            }
            readResult = (p071e3.b.ReadResult) objH;
            if (readResult.getResponse() != null) {
                return new SourceFetchResult(mVar2.n((Y2.a.c) c10.f38641q), mVar2.k(mVar2.url, readResult.getResponse().getHeaders().c("Content-Type")), EnumC1197f.DISK);
            }
            c11 = c12;
            mVar = mVar2;
            if (readResult != null) {
                networkRequestL = mVar.l();
            } else {
                networkRequestL = mVar.l();
            }
            e eVar3 = new e(c10, mVar, c11, networkRequestL, null);
            cVar.f31925q = mVar;
            cVar.f31926u = c10;
            cVar.f31927v = null;
            cVar.f31930y = 2;
            objH = mVar.h(networkRequestL, eVar3, cVar);
            if (objH == objE) {
                return objE;
            }
            mVar3 = mVar;
            sourceFetchResult = (SourceFetchResult) objH;
            if (sourceFetchResult == null) {
                return sourceFetchResult;
            }
            NetworkRequest networkRequestL6 = mVar3.l();
            d dVar5 = mVar3.new d(null);
            cVar.f31925q = c10;
            cVar.f31926u = null;
            cVar.f31930y = 3;
            objH = mVar3.h(networkRequestL6, dVar5, cVar);
            if (objH == objE) {
                return objE;
            }
            r10 = c10;
            return (SourceFetchResult) objH;
        } catch (Exception e12) {
            e = e12;
            r10 = r11;
        }
    }

    public final String k(String url, String contentType) {
        String strB;
        if ((contentType == null || Zd.l.H(contentType, "text/plain", false, 2, null)) && (strB = u.f42417a.b(url)) != null) {
            return strB;
        }
        if (contentType != null) {
            return Zd.l.U0(contentType, ';', null, 2, null);
        }
        return null;
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR$\u0010#\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Le3/m$a;", "LZ2/j$a;", "LV2/C;", "Lkotlin/Function0;", "Le3/i;", "networkClient", "Le3/b;", "cacheStrategy", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Le3/d;", "connectivityChecker", "<init>", "(LFc/a;LFc/a;Lkotlin/jvm/functions/Function1;)V", "data", "", "g", "(LV2/C;)Z", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "e", "(LV2/C;Li3/n;LV2/r;)LZ2/j;", "Lkotlin/Lazy;", "a", "Lkotlin/Lazy;", "networkClientLazy", "b", "cacheStrategyLazy", "Lf3/b;", "c", "Lf3/b;", "connectivityCheckerLazy", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<V2.C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Lazy<i> networkClientLazy;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Lazy<p071e3.b> cacheStrategyLazy;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final p087f3.b<Context, p071e3.d> connectivityCheckerLazy;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: e3.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NetworkFetcher.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class C0387a extends C2926j implements Function1<Context, p071e3.d> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0387a f31921q = new C0387a();

            C0387a() {
                super(1, p071e3.f.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public final p071e3.d invoke(Context context) {
                return p071e3.f.a(context);
            }
        }

        public a(Fc.a<? extends i> aVar, Fc.a<? extends p071e3.b> aVar2, Function1<? super Context, ? extends p071e3.d> function1) {
            this.networkClientLazy = h.a(aVar);
            this.cacheStrategyLazy = h.a(aVar2);
            this.connectivityCheckerLazy = p087f3.c.a(function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p071e3.b d() {
            return p071e3.b.f31896b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.a f(r rVar) {
            return rVar.a();
        }

        private final boolean g(V2.C data) {
            return kotlin.jvm.internal.l.c(data.getScheme(), "http") || kotlin.jvm.internal.l.c(data.getScheme(), "https");
        }

        @Override // Z2.j.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public j a(V2.C data, Options options, final r imageLoader) {
            if (g(data)) {
                return new m(data.getData(), options, this.networkClientLazy, h.a(new Fc.a() { // from class: e3.k
                    @Override // Fc.a
                    public final Object invoke() {
                        return m.a.f(imageLoader);
                    }
                }), this.cacheStrategyLazy, this.connectivityCheckerLazy.a(options.getContext()));
            }
            return null;
        }

        public /* synthetic */ a(Fc.a aVar, Fc.a aVar2, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, (i10 & 2) != 0 ? new Fc.a() { // from class: e3.l
                @Override // Fc.a
                public final Object invoke() {
                    return m.a.d();
                }
            } : aVar2, (i10 & 4) != 0 ? C0387a.f31921q : function1);
        }
    }
}
