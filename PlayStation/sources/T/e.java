package T;

import A.C0630n0;
import A.D;
import A.E;
import A.G;
import A.I;
import A.J;
import A.X0;
import D.s;
import android.content.Context;
import androidx.p018lifecycle.InterfaceC1444n;
import app.notifee.core.event.NotificationEvent;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p277rc.C3175i;
import p277rc.C3181o;
import p354x.AbstractC3243k;
import p354x.B;
import p354x.C3252q;
import p354x.C3259y;
import p354x.C3260z;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3249n;
import p354x.InterfaceC3250o;
import p354x.InterfaceC3251p;
import p354x.K0;
import p354x.L0;

/* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 W2\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00120\u0011\"\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0000¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020%2\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00120\u0011\"\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020%H\u0017¢\u0006\u0004\b,\u0010\u0003J7\u0010-\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00120\u0011\"\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u00100R\u0014\u00103\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010=\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\"0\"0!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010O\u001a\u00020N2\u0006\u0010O\u001a\u00020N8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006X"}, d2 = {"LT/e;", "", "<init>", "()V", "Landroidx/lifecycle/n;", "lifecycleOwner", "Lx/q;", "primaryCameraSelector", "secondaryCameraSelector", "Lx/B;", "primaryCompositionSettings", "secondaryCompositionSettings", "Lx/L0;", "viewPort", "", "Lx/k;", "effects", "", "Lx/K0;", "useCases", "Lx/i;", "o", "(Landroidx/lifecycle/n;Lx/q;Lx/q;Lx/B;Lx/B;Lx/L0;Ljava/util/List;[Lx/K0;)Lx/i;", "cameraSelector", "Lx/o;", "cameraInfo", "LA/B;", "s", "(Lx/q;Lx/o;)LA/B;", "Landroid/content/Context;", "context", "Lx/z;", "cameraXConfig", "Lcom/google/common/util/concurrent/q;", "Ljava/lang/Void;", "v", "(Landroid/content/Context;Lx/z;)Lcom/google/common/util/concurrent/q;", "Lqc/E;", "q", "(Lx/z;)V", "y", "()Lcom/google/common/util/concurrent/q;", "A", "([Lx/K0;)V", "B", "p", "(Landroidx/lifecycle/n;Lx/q;[Lx/K0;)Lx/i;", "t", "(Lx/q;)Lx/o;", "a", "Ljava/lang/Object;", "lock", "Lx/z$b;", "b", "Lx/z$b;", "cameraXConfigProvider", "c", "Lcom/google/common/util/concurrent/q;", "cameraXInitializeFuture", "kotlin.jvm.PlatformType", "d", "cameraXShutdownFuture", "LT/f;", "e", "LT/f;", "lifecycleCameraRepository", "Lx/y;", "f", "Lx/y;", "cameraX", "g", "Landroid/content/Context;", "", "LG/f$b;", "LA/X0;", "h", "Ljava/util/Map;", "cameraInfoMap", "", "cameraOperatingMode", "u", "()I", "x", "(I)V", "r", "()Ljava/util/List;", "availableCameraInfos", "i", "camera-lifecycle_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class e implements InterfaceC3251p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C3260z.b cameraXConfigProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private q<Void> cameraXInitializeFuture;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private q<Void> cameraXShutdownFuture;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f lifecycleCameraRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private C3259y cameraX;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Context context;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<G.f.b, X0> cameraInfoMap;

    /* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lx/z;", "getCameraXConfig", "()Lx/z;", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class b implements C3260z.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3260z f8461a;

        b(C3260z c3260z) {
            this.f8461a = c3260z;
        }

        @Override // p354x.C3260z.b
        public final C3260z getCameraXConfig() {
            return this.f8461a;
        }
    }

    /* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T/e$c", "LF/c;", "Ljava/lang/Void;", "void", "Lqc/E;", "b", "(Ljava/lang/Void;)V", "", "t", "a", "(Ljava/lang/Throwable;)V", "camera-lifecycle_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class c implements F.c<Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3259y f8463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f8464c;

        c(C3259y c3259y, Context context) {
            this.f8463b = c3259y;
            this.f8464c = context;
        }

        @Override // F.c
        public void a(Throwable t10) {
            l.g(t10, "t");
            e.this.y();
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            e.this.cameraX = this.f8463b;
            e.this.context = D.f.a(this.f8464c);
        }
    }

    /* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00000\u00000\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/lang/Void;", "it", "Lcom/google/common/util/concurrent/q;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Void;)Lcom/google/common/util/concurrent/q;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class d extends n implements Function1<Void, q<Void>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C3259y f8465q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C3259y c3259y) {
            super(1);
            this.f8465q = c3259y;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q<Void> invoke(Void r10) {
            return this.f8465q.l();
        }
    }

    public e() {
        q<Void> qVarP = F.n.p(null);
        l.f(qVarP, "immediateFuture<Void>(null)");
        this.cameraXShutdownFuture = qVarP;
        f fVarD = f.d();
        l.f(fVarD, "getInstance()");
        this.lifecycleCameraRepository = fVarD;
        this.cameraInfoMap = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC3239i o(InterfaceC1444n lifecycleOwner, C3252q primaryCameraSelector, C3252q secondaryCameraSelector, B primaryCompositionSettings, B secondaryCompositionSettings, L0 viewPort, List<? extends AbstractC3243k> effects, K0... useCases) {
        J j10;
        X0 x10;
        C2.a.c("CX:bindToLifecycle-internal");
        try {
            s.b();
            C3259y c3259y = this.cameraX;
            l.d(c3259y);
            J jE = primaryCameraSelector.e(c3259y.i().d());
            l.f(jE, "primaryCameraSelector.se…cameraRepository.cameras)");
            jE.o(true);
            InterfaceC3250o interfaceC3250oT = t(primaryCameraSelector);
            l.e(interfaceC3250oT, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
            X0 x11 = (X0) interfaceC3250oT;
            if (secondaryCameraSelector != null) {
                C3259y c3259y2 = this.cameraX;
                l.d(c3259y2);
                J jE2 = secondaryCameraSelector.e(c3259y2.i().d());
                jE2.o(false);
                InterfaceC3250o interfaceC3250oT2 = t(secondaryCameraSelector);
                l.e(interfaceC3250oT2, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
                j10 = jE2;
                x10 = (X0) interfaceC3250oT2;
            } else {
                j10 = null;
                x10 = null;
            }
            T.b bVarE = this.lifecycleCameraRepository.e(lifecycleOwner, G.f.B(x11, x10));
            Collection<T.b> collectionG = this.lifecycleCameraRepository.g();
            for (K0 k10 : C3175i.B(useCases)) {
                for (T.b lifecycleCameras : collectionG) {
                    l.f(lifecycleCameras, "lifecycleCameras");
                    T.b bVar = lifecycleCameras;
                    if (bVar.u(k10) && !l.c(bVar, bVarE)) {
                        H h10 = H.f38645a;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{k10}, 1));
                        l.f(str, "format(format, *args)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (bVarE == null) {
                f fVar = this.lifecycleCameraRepository;
                C3259y c3259y3 = this.cameraX;
                l.d(c3259y3);
                p369y.a aVarD = c3259y3.h().d();
                C3259y c3259y4 = this.cameraX;
                l.d(c3259y4);
                G g10 = c3259y4.g();
                C3259y c3259y5 = this.cameraX;
                l.d(c3259y5);
                bVarE = fVar.c(lifecycleOwner, new G.f(jE, j10, x11, x10, primaryCompositionSettings, secondaryCompositionSettings, aVarD, g10, c3259y5.k()));
            }
            if (useCases.length == 0) {
                l.d(bVarE);
            } else {
                f fVar2 = this.lifecycleCameraRepository;
                l.d(bVarE);
                List listO = C3181o.o(Arrays.copyOf(useCases, useCases.length));
                C3259y c3259y6 = this.cameraX;
                l.d(c3259y6);
                fVar2.a(bVarE, viewPort, effects, listO, c3259y6.h().d());
            }
            C2.a.f();
            return bVarE;
        } catch (Throwable th) {
            C2.a.f();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final A.B s(C3252q cameraSelector, InterfaceC3250o cameraInfo) {
        A.B b10 = null;
        for (InterfaceC3249n interfaceC3249n : cameraSelector.c()) {
            l.f(interfaceC3249n, "cameraSelector.cameraFilterSet");
            InterfaceC3249n interfaceC3249n2 = interfaceC3249n;
            if (!l.c(interfaceC3249n2.a(), InterfaceC3249n.f48613a)) {
                D dA = C0630n0.a(interfaceC3249n2.a());
                Context context = this.context;
                l.d(context);
                A.B bA = dA.a(cameraInfo, context);
                if (bA == null) {
                    continue;
                } else {
                    if (b10 != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    b10 = bA;
                }
            }
        }
        return b10 == null ? E.a() : b10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int u() {
        C3259y c3259y = this.cameraX;
        if (c3259y == null) {
            return 0;
        }
        l.d(c3259y);
        return c3259y.h().d().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q w(Function1 tmp0, Object obj) {
        l.g(tmp0, "$tmp0");
        return (q) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i10) {
        C3259y c3259y = this.cameraX;
        if (c3259y == null) {
            return;
        }
        l.d(c3259y);
        c3259y.h().d().d(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(e this$0) {
        l.g(this$0, "this$0");
        this$0.B();
        this$0.lifecycleCameraRepository.b();
    }

    public void A(K0... useCases) {
        l.g(useCases, "useCases");
        C2.a.c("CX:unbind");
        try {
            s.b();
            if (u() == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.lifecycleCameraRepository.m(C3181o.o(Arrays.copyOf(useCases, useCases.length)));
            p262qc.E e10 = p262qc.E.f45250a;
            C2.a.f();
        } catch (Throwable th) {
            C2.a.f();
            throw th;
        }
    }

    public void B() {
        C2.a.c("CX:unbindAll");
        try {
            s.b();
            x(0);
            this.lifecycleCameraRepository.n();
            p262qc.E e10 = p262qc.E.f45250a;
        } finally {
            C2.a.f();
        }
    }

    public InterfaceC3239i p(InterfaceC1444n lifecycleOwner, C3252q cameraSelector, K0... useCases) {
        l.g(lifecycleOwner, "lifecycleOwner");
        l.g(cameraSelector, "cameraSelector");
        l.g(useCases, "useCases");
        C2.a.c("CX:bindToLifecycle");
        try {
            if (u() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            x(1);
            B DEFAULT = B.f48420d;
            l.f(DEFAULT, "DEFAULT");
            l.f(DEFAULT, "DEFAULT");
            InterfaceC3239i interfaceC3239iO = o(lifecycleOwner, cameraSelector, null, DEFAULT, DEFAULT, null, C3181o.l(), (K0[]) Arrays.copyOf(useCases, useCases.length));
            C2.a.f();
            return interfaceC3239iO;
        } catch (Throwable th) {
            C2.a.f();
            throw th;
        }
    }

    public final void q(C3260z cameraXConfig) {
        l.g(cameraXConfig, "cameraXConfig");
        C2.a.c("CX:configureInstanceInternal");
        try {
            synchronized (this.lock) {
                p340w0.f.g(cameraXConfig);
                p340w0.f.j(this.cameraXConfigProvider == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                this.cameraXConfigProvider = new b(cameraXConfig);
                p262qc.E e10 = p262qc.E.f45250a;
            }
            C2.a.f();
        } catch (Throwable th) {
            C2.a.f();
            throw th;
        }
    }

    public List<InterfaceC3250o> r() {
        C2.a.c("CX:getAvailableCameraInfos");
        try {
            ArrayList arrayList = new ArrayList();
            C3259y c3259y = this.cameraX;
            l.d(c3259y);
            LinkedHashSet<J> linkedHashSetD = c3259y.i().d();
            l.f(linkedHashSetD, "cameraX!!.cameraRepository.cameras");
            Iterator<J> it = linkedHashSetD.iterator();
            while (it.hasNext()) {
                InterfaceC3250o interfaceC3250oD = it.next().d();
                l.f(interfaceC3250oD, "camera.cameraInfo");
                arrayList.add(interfaceC3250oD);
            }
            C2.a.f();
            return arrayList;
        } catch (Throwable th) {
            C2.a.f();
            throw th;
        }
    }

    public InterfaceC3250o t(C3252q cameraSelector) {
        Object x10;
        l.g(cameraSelector, "cameraSelector");
        C2.a.c("CX:getCameraInfo");
        try {
            C3259y c3259y = this.cameraX;
            l.d(c3259y);
            I iQ = cameraSelector.e(c3259y.i().d()).q();
            l.f(iQ, "cameraSelector.select(ca…meras).cameraInfoInternal");
            A.B bS = s(cameraSelector, iQ);
            G.f.b bVarA = G.f.b.a(iQ.e(), bS.Q());
            l.f(bVarA, "create(\n                …ilityId\n                )");
            synchronized (this.lock) {
                try {
                    x10 = this.cameraInfoMap.get(bVarA);
                    if (x10 == null) {
                        x10 = new X0(iQ, bS);
                        this.cameraInfoMap.put(bVarA, x10);
                    }
                    p262qc.E e10 = p262qc.E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            X0 x11 = (X0) x10;
            C2.a.f();
            return x11;
        } catch (Throwable th2) {
            C2.a.f();
            throw th2;
        }
    }

    public final q<Void> v(Context context, C3260z cameraXConfig) {
        l.g(context, "context");
        synchronized (this.lock) {
            q<Void> qVar = this.cameraXInitializeFuture;
            if (qVar != null) {
                l.e(qVar, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<java.lang.Void>");
                return qVar;
            }
            if (cameraXConfig != null) {
                q(cameraXConfig);
            }
            C3259y c3259y = new C3259y(context, this.cameraXConfigProvider);
            F.d dVarA = F.d.a(this.cameraXShutdownFuture);
            final d dVar = new d(c3259y);
            F.d dVarF = dVarA.f(new F.a() { // from class: T.c
                @Override // F.a
                public final q apply(Object obj) {
                    return e.w(dVar, obj);
                }
            }, E.c.b());
            l.f(dVarF, "cameraX = CameraX(contex…ecutors.directExecutor())");
            this.cameraXInitializeFuture = dVarF;
            F.n.j(dVarF, new c(c3259y, context), E.c.b());
            q<Void> qVarB = F.n.B(dVarF);
            l.f(qVarB, "nonCancellationPropagating(initFuture)");
            return qVarB;
        }
    }

    public final q<Void> y() {
        q<Void> qVarP;
        s.g(new Runnable() { // from class: T.d
            @Override // java.lang.Runnable
            public final void run() {
                e.z(this.f8451q);
            }
        });
        C3259y c3259y = this.cameraX;
        if (c3259y != null) {
            l.d(c3259y);
            c3259y.h().d().shutdown();
        }
        C3259y c3259y2 = this.cameraX;
        if (c3259y2 != null) {
            l.d(c3259y2);
            qVarP = c3259y2.v();
        } else {
            qVarP = F.n.p(null);
        }
        l.f(qVarP, "if (cameraX != null) cam…mediateFuture<Void>(null)");
        synchronized (this.lock) {
            this.cameraXConfigProvider = null;
            this.cameraXInitializeFuture = null;
            this.cameraXShutdownFuture = qVarP;
            this.cameraInfoMap.clear();
            p262qc.E e10 = p262qc.E.f45250a;
        }
        this.cameraX = null;
        this.context = null;
        return qVarP;
    }
}
