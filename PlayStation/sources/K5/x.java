package K5;

import android.content.Context;
import com.facebook.imagepipeline.producers.q0;
import com.facebook.imagepipeline.producers.r0;
import java.util.Set;

/* JADX INFO: compiled from: ImagePipelineFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Class<?> f4878p = x.class;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static x f4879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static C0792t f4880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f4881s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f4882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0794v f4883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0774a f4884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L4.n<InterfaceC0776c> f4885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private I5.n<F4.d, O5.e> f4886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private I5.u<F4.d, O5.e> f4887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private I5.n<F4.d, O4.h> f4888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private I5.u<F4.d, O4.h> f4889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private M5.c f4890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private W5.d f4891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private B f4892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private V f4893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private H5.d f4894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private S5.c f4895n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private D5.a f4896o;

    public x(InterfaceC0794v interfaceC0794v) {
        if (V5.b.d()) {
            V5.b.a("ImagePipelineConfig()");
        }
        InterfaceC0794v interfaceC0794v2 = (InterfaceC0794v) L4.k.g(interfaceC0794v);
        this.f4883b = interfaceC0794v2;
        this.f4882a = interfaceC0794v2.getExperiments().getIsExperimentalThreadHandoffQueueEnabled() ? new com.facebook.imagepipeline.producers.C(interfaceC0794v.getExecutorSupplier().getLightWeightBackgroundExecutor()) : new r0(interfaceC0794v.getExecutorSupplier().getLightWeightBackgroundExecutor());
        this.f4884c = new C0774a(interfaceC0794v.getCloseableReferenceLeakTracker());
        if (V5.b.d()) {
            V5.b.b();
        }
        this.f4885d = interfaceC0794v2.d();
        if (interfaceC0794v2.getExperiments().getIsBinaryXmlEnabled()) {
            B5.e.e().g(true);
        }
    }

    private C0792t a() {
        V vP = p();
        Set<Q5.e> setJ = this.f4883b.j();
        Set<Q5.d> setB = this.f4883b.b();
        L4.n<Boolean> nVarU = this.f4883b.u();
        I5.u<F4.d, O5.e> uVarE = e();
        I5.u<F4.d, O4.h> uVarH = h();
        L4.n<InterfaceC0776c> nVar = this.f4885d;
        I5.k cacheKeyFactory = this.f4883b.getCacheKeyFactory();
        q0 q0Var = this.f4882a;
        L4.n<Boolean> nVarT = this.f4883b.getExperiments().t();
        L4.n<Boolean> nVarI = this.f4883b.getExperiments().I();
        this.f4883b.C();
        return new C0792t(vP, setJ, setB, nVarU, uVarE, uVarH, nVar, cacheKeyFactory, q0Var, nVarT, nVarI, null, this.f4883b);
    }

    private D5.a c() {
        if (this.f4896o == null) {
            this.f4896o = D5.b.a(m(), this.f4883b.getExecutorSupplier(), d(), this.f4883b.getExperiments().getDownscaleFrameToDrawableDimensions(), this.f4883b.getExperiments().getUseBalancedAnimationStrategy(), this.f4883b.getExperiments().getAnimationRenderFpsLimit(), this.f4883b.getExperiments().getAnimationStrategyBufferLengthMilliseconds(), this.f4883b.getExecutorServiceForAnimatedImages());
        }
        return this.f4896o;
    }

    private M5.c i() {
        M5.c cVar;
        M5.c cVarC;
        if (this.f4890i == null) {
            if (this.f4883b.getImageDecoder() != null) {
                this.f4890i = this.f4883b.getImageDecoder();
            } else {
                D5.a aVarC = c();
                if (aVarC != null) {
                    M5.c cVarB = aVarC.b();
                    cVarC = aVarC.c();
                    cVar = cVarB;
                } else {
                    cVar = null;
                    cVarC = null;
                }
                M5.c cVarQ = q();
                if (this.f4883b.getImageDecoderConfig() == null) {
                    this.f4890i = new M5.b(cVar, cVarC, cVarQ, n());
                } else {
                    this.f4890i = new M5.b(cVar, cVarC, cVarQ, n(), this.f4883b.getImageDecoderConfig().a());
                    B5.e.e().h(this.f4883b.getImageDecoderConfig().b());
                }
            }
        }
        return this.f4890i;
    }

    private W5.d k() {
        if (this.f4891j == null) {
            if (this.f4883b.getImageTranscoderFactory() == null && this.f4883b.getImageTranscoderType() == null && this.f4883b.getExperiments().getIsNativeCodeDisabled()) {
                this.f4891j = new W5.h(this.f4883b.getExperiments().getMaxBitmapDimension());
            } else {
                this.f4891j = new W5.f(this.f4883b.getExperiments().getMaxBitmapDimension(), this.f4883b.getExperiments().getUseDownsamplingRatioForResizing(), this.f4883b.getImageTranscoderFactory(), this.f4883b.getImageTranscoderType(), this.f4883b.getExperiments().getIsEnsureTranscoderLibraryLoaded());
            }
        }
        return this.f4891j;
    }

    public static x l() {
        return (x) L4.k.h(f4879q, "ImagePipelineFactory was not initialized!");
    }

    private B o() {
        if (this.f4892k == null) {
            this.f4892k = this.f4883b.getExperiments().getProducerFactoryMethod().a(this.f4883b.getContext(), this.f4883b.getPoolFactory().k(), i(), this.f4883b.getProgressiveJpegConfig(), this.f4883b.getDownsampleMode(), this.f4883b.getIsResizeAndRotateEnabledForNetwork(), this.f4883b.getExperiments().getIsDecodeCancellationEnabled(), this.f4883b.getExecutorSupplier(), this.f4883b.getPoolFactory().i(this.f4883b.getMemoryChunkType()), this.f4883b.getPoolFactory().j(), e(), h(), this.f4885d, this.f4883b.getCacheKeyFactory(), m(), this.f4883b.getExperiments().getBitmapPrepareToDrawMinSizeBytes(), this.f4883b.getExperiments().getBitmapPrepareToDrawMaxSizeBytes(), this.f4883b.getExperiments().getBitmapPrepareToDrawForPrefetch(), this.f4883b.getExperiments().getMaxBitmapDimension(), f(), this.f4883b.getExperiments().getKeepCancelledFetchAsLowPriority(), this.f4883b.getExperiments().getTrackedKeysSize());
        }
        return this.f4892k;
    }

    private V p() {
        boolean useBitmapPrepareToDraw = this.f4883b.getExperiments().getUseBitmapPrepareToDraw();
        if (this.f4893l == null) {
            this.f4893l = new V(this.f4883b.getContext().getApplicationContext().getContentResolver(), o(), this.f4883b.g(), this.f4883b.getIsResizeAndRotateEnabledForNetwork(), this.f4883b.getExperiments().getIsWebpSupportEnabled(), this.f4882a, this.f4883b.getDownsampleMode(), useBitmapPrepareToDraw, this.f4883b.getExperiments().getIsPartialImageCachingEnabled(), this.f4883b.getIsDiskCacheEnabled(), k(), this.f4883b.getExperiments().getIsEncodedMemoryCacheProbingEnabled(), this.f4883b.getExperiments().getIsDiskCacheProbingEnabled(), this.f4883b.getExperiments().getAllowDelay(), this.f4883b.o());
        }
        return this.f4893l;
    }

    public static synchronized void r(InterfaceC0794v interfaceC0794v) {
        if (f4879q != null) {
            M4.a.F(f4878p, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            if (f4881s) {
                return;
            }
        }
        f4879q = new x(interfaceC0794v);
    }

    public static synchronized void s(Context context) {
        try {
            if (V5.b.d()) {
                V5.b.a("ImagePipelineFactory#initialize");
            }
            r(C0793u.K(context).a());
            if (V5.b.d()) {
                V5.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public N5.a b(Context context) {
        D5.a aVarC = c();
        if (aVarC == null) {
            return null;
        }
        return aVarC.a(context);
    }

    public I5.n<F4.d, O5.e> d() {
        if (this.f4886e == null) {
            this.f4886e = this.f4883b.getBitmapMemoryCacheFactory().a(this.f4883b.D(), this.f4883b.getMemoryTrimmableRegistry(), this.f4883b.getBitmapMemoryCacheTrimStrategy(), this.f4883b.getExperiments().getShouldStoreCacheEntrySize(), this.f4883b.getExperiments().getShouldIgnoreCacheSizeMismatch(), this.f4883b.t());
        }
        return this.f4886e;
    }

    public I5.u<F4.d, O5.e> e() {
        if (this.f4887f == null) {
            this.f4887f = I5.v.a(d(), this.f4883b.getImageCacheStatsTracker());
        }
        return this.f4887f;
    }

    public C0774a f() {
        return this.f4884c;
    }

    public I5.n<F4.d, O4.h> g() {
        if (this.f4888g == null) {
            this.f4888g = I5.r.a(this.f4883b.G(), this.f4883b.getMemoryTrimmableRegistry(), this.f4883b.getEncodedMemoryCacheTrimStrategy());
        }
        return this.f4888g;
    }

    public I5.u<F4.d, O4.h> h() {
        if (this.f4889h == null) {
            this.f4889h = I5.s.a(this.f4883b.h() != null ? this.f4883b.h() : g(), this.f4883b.getImageCacheStatsTracker());
        }
        return this.f4889h;
    }

    public C0792t j() {
        if (f4880r == null) {
            f4880r = a();
        }
        return f4880r;
    }

    public H5.d m() {
        if (this.f4894m == null) {
            this.f4894m = H5.e.a(this.f4883b.getPoolFactory(), n(), f());
        }
        return this.f4894m;
    }

    public S5.c n() {
        if (this.f4895n == null) {
            this.f4895n = S5.d.a(this.f4883b.getPoolFactory(), this.f4883b.getExperiments().getIsGingerbreadDecoderEnabled(), this.f4883b.getExperiments().getShouldUseDecodingBufferHelper(), this.f4883b.getExperiments().getPlatformDecoderOptions());
        }
        return this.f4895n;
    }

    public M5.c q() {
        if (this.f4883b.getExperiments().getIsBinaryXmlEnabled()) {
            return new Y5.a(this.f4883b.getContext().getApplicationContext().getResources());
        }
        return null;
    }
}
