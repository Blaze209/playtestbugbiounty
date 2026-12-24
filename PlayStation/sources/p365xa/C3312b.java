package p365xa;

import Fc.p;
import ie.g;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p017ae.InterfaceC1336v;
import p262qc.E;
import p352wc.d;
import p367xc.b;

/* JADX INFO: renamed from: xa.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MockWebSocket.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R*\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R*\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R0\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lxa/b;", "", "Lkotlin/Function0;", "", "isDisconnected", "shouldMaintainConnection", "Lkotlin/Function1;", "Lwc/d;", "Lqc/E;", "stopConnection", "startConnection", "onStateChanged", "Lkotlin/Function3;", "", "Lxa/c;", "result", "<init>", "(LFc/a;LFc/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LFc/a;LFc/p;)V", "a", "(Lwc/d;)Ljava/lang/Object;", "LFc/a;", "b", "c", "Lkotlin/jvm/functions/Function1;", "d", "e", "f", "LFc/p;", "g", "Ljava/lang/Object;", "lock", "Lie/a;", "h", "Lie/a;", "mutex", "Lae/v;", "i", "Lae/v;", "transitionGate", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C3312b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Fc.a<Boolean> isDisconnected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Fc.a<Boolean> shouldMaintainConnection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Function1<d<? super E>, Object> stopConnection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<d<? super E>, Object> startConnection;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Fc.a<E> onStateChanged;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p<Boolean, String, String, MockWebSocketTransitionResult> result;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ie.a mutex;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private InterfaceC1336v<E> transitionGate;

    /* JADX INFO: renamed from: xa.b$a */
    /* JADX INFO: compiled from: MockWebSocket.kt */
    @f(c = "com.playstation.pushcluster.MockWebSocketTransitionCoordinator", f = "MockWebSocket.kt", l = {63}, m = "awaitPendingTransitions")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f49589q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f49590u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f49592w;

        a(d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f49590u = obj;
            this.f49592w |= Integer.MIN_VALUE;
            return C3312b.this.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3312b(Fc.a<Boolean> isDisconnected, Fc.a<Boolean> shouldMaintainConnection, Function1<? super d<? super E>, ? extends Object> stopConnection, Function1<? super d<? super E>, ? extends Object> startConnection, Fc.a<E> onStateChanged, p<? super Boolean, ? super String, ? super String, MockWebSocketTransitionResult> result) {
        l.g(isDisconnected, "isDisconnected");
        l.g(shouldMaintainConnection, "shouldMaintainConnection");
        l.g(stopConnection, "stopConnection");
        l.g(startConnection, "startConnection");
        l.g(onStateChanged, "onStateChanged");
        l.g(result, "result");
        this.isDisconnected = isDisconnected;
        this.shouldMaintainConnection = shouldMaintainConnection;
        this.stopConnection = stopConnection;
        this.startConnection = startConnection;
        this.onStateChanged = onStateChanged;
        this.result = result;
        this.lock = new Object();
        this.mutex = g.b(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(d<? super E> dVar) {
        a aVar;
        C3312b c3312b;
        InterfaceC1336v<E> interfaceC1336v;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f49592w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f49592w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f49590u;
        Object objE = b.e();
        int i11 = aVar.f49592w;
        if (i11 == 0) {
            p262qc.p.b(obj);
            c3312b = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3312b = (C3312b) aVar.f49589q;
            p262qc.p.b(obj);
        }
        do {
            synchronized (c3312b.lock) {
                interfaceC1336v = c3312b.transitionGate;
            }
            if (interfaceC1336v == null) {
                return E.f45250a;
            }
            aVar.f49589q = c3312b;
            aVar.f49592w = 1;
        } while (interfaceC1336v.T(aVar) != objE);
        return objE;
    }
}
