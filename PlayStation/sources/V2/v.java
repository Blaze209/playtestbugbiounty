package V2;

import android.content.Context;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Metadata;
import p017ae.C1311i;
import p017ae.M;
import p133i3.ErrorResult;
import p133i3.ImageRequest;
import p133i3.SuccessResult;
import p148j3.Size;

/* JADX INFO: compiled from: RealImageLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00103\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u00105R\u001d\u0010;\u001a\u0004\u0018\u0001078VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b+\u00108*\u0004\b9\u0010:R\u001d\u0010?\u001a\u0004\u0018\u00010<8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b\u001f\u0010=*\u0004\b>\u0010:R\u000b\u0010A\u001a\u00020@8\u0002X\u0082\u0004¨\u0006B"}, d2 = {"LV2/v;", "LV2/r;", "LV2/v$a;", "options", "<init>", "(LV2/v$a;)V", "Li3/f;", "initialRequest", "", "type", "Li3/i;", "f", "(Li3/f;ILwc/d;)Ljava/lang/Object;", "Li3/r;", "result", "Lm3/a;", "target", "LV2/j;", "eventListener", "Lqc/E;", "j", "(Li3/r;Lm3/a;LV2/j;)V", "Li3/e;", "i", "(Li3/e;Lm3/a;LV2/j;)V", "request", "h", "(Li3/f;LV2/j;)V", "Li3/d;", "b", "(Li3/f;)Li3/d;", "a", "LV2/v$a;", "g", "()LV2/v$a;", "Lae/M;", "Lae/M;", "scope", "Lp3/A;", "c", "Lp3/A;", "systemCallbacks", "Li3/p;", "d", "Li3/p;", "requestService", "LV2/h;", "e", "LV2/h;", "getComponents", "()LV2/h;", "components", "Li3/f$b;", "()Li3/f$b;", "defaults", "Ld3/d;", "()Ld3/d;", "getMemoryCache$delegate", "(LV2/v;)Ljava/lang/Object;", "memoryCache", "LY2/a;", "()LY2/a;", "getDiskCache$delegate", "diskCache", "Lkotlinx/atomicfu/AtomicBoolean;", "shutdown", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9737g = AtomicIntegerFieldUpdater.newUpdater(v.class, "f");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final M scope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p238p3.A systemCallbacks;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p133i3.p requestService;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h components;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile /* synthetic */ int f9743f;

    /* JADX INFO: renamed from: V2.v$a, reason: from toString */
    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b!\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b,\u00100¨\u00061"}, d2 = {"LV2/v$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "application", "Li3/f$b;", "defaults", "Lkotlin/Lazy;", "Ld3/d;", "memoryCacheLazy", "LY2/a;", "diskCacheLazy", "LV2/j$c;", "eventListenerFactory", "LV2/h;", "componentRegistry", "Lp3/s;", "logger", "<init>", "(Landroid/content/Context;Li3/f$b;Lkotlin/Lazy;Lkotlin/Lazy;LV2/j$c;LV2/h;Lp3/s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Li3/f$b;", "c", "()Li3/f$b;", "Lkotlin/Lazy;", "g", "()Lkotlin/Lazy;", "d", "e", "LV2/j$c;", "()LV2/j$c;", "f", "LV2/h;", "()LV2/h;", "Lp3/s;", "()Lp3/s;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Context application;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final ImageRequest.Defaults defaults;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Lazy<p055d3.d> memoryCacheLazy;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final Lazy<Y2.a> diskCacheLazy;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final j.c eventListenerFactory;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final h componentRegistry;

        /* JADX WARN: Multi-variable type inference failed */
        public Options(Context context, ImageRequest.Defaults defaults, Lazy<? extends p055d3.d> lazy, Lazy<? extends Y2.a> lazy2, j.c cVar, h hVar, p238p3.s sVar) {
            this.application = context;
            this.defaults = defaults;
            this.memoryCacheLazy = lazy;
            this.diskCacheLazy = lazy2;
            this.eventListenerFactory = cVar;
            this.componentRegistry = hVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Context getApplication() {
            return this.application;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final h getComponentRegistry() {
            return this.componentRegistry;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageRequest.Defaults getDefaults() {
            return this.defaults;
        }

        public final Lazy<Y2.a> d() {
            return this.diskCacheLazy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final j.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return kotlin.jvm.internal.l.c(this.application, options.application) && kotlin.jvm.internal.l.c(this.defaults, options.defaults) && kotlin.jvm.internal.l.c(this.memoryCacheLazy, options.memoryCacheLazy) && kotlin.jvm.internal.l.c(this.diskCacheLazy, options.diskCacheLazy) && kotlin.jvm.internal.l.c(this.eventListenerFactory, options.eventListenerFactory) && kotlin.jvm.internal.l.c(this.componentRegistry, options.componentRegistry) && kotlin.jvm.internal.l.c(null, null);
        }

        public final p238p3.s f() {
            return null;
        }

        public final Lazy<p055d3.d> g() {
            return this.memoryCacheLazy;
        }

        public int hashCode() {
            return ((((((((((this.application.hashCode() * 31) + this.defaults.hashCode()) * 31) + this.memoryCacheLazy.hashCode()) * 31) + this.diskCacheLazy.hashCode()) * 31) + this.eventListenerFactory.hashCode()) * 31) + this.componentRegistry.hashCode()) * 31;
        }

        public String toString() {
            return "Options(application=" + this.application + ", defaults=" + this.defaults + ", memoryCacheLazy=" + this.memoryCacheLazy + ", diskCacheLazy=" + this.diskCacheLazy + ", eventListenerFactory=" + this.eventListenerFactory + ", componentRegistry=" + this.componentRegistry + ", logger=" + ((Object) null) + ')';
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", l = {66}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Li3/i;", "<anonymous>", "(Lae/M;)Li3/i;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super p133i3.i>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f9750q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ImageRequest f9752v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageRequest imageRequest, p352wc.d<? super b> dVar) {
            super(2, dVar);
            this.f9752v = imageRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<p262qc.E> create(Object obj, p352wc.d<?> dVar) {
            return v.this.new b(this.f9752v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super p133i3.i> dVar) {
            return ((b) create(m10, dVar)).invokeSuspend(p262qc.E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f9750q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                v vVar = v.this;
                ImageRequest imageRequest = this.f9752v;
                this.f9750q = 1;
                obj = vVar.f(imageRequest, 0, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", l = {116, 128, 132}, m = "execute")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f9753A;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f9754q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f9755u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f9756v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f9757w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f9758x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        /* synthetic */ Object f9759y;

        c(p352wc.d<? super c> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9759y = obj;
            this.f9753A |= Integer.MIN_VALUE;
            return v.this.f(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader$execute$result$1", f = "RealImageLoader.kt", l = {141}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Li3/i;", "<anonymous>", "(Lae/M;)Li3/i;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super p133i3.i>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f9761q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ImageRequest f9762u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ v f9763v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Size f9764w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ j f9765x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ n f9766y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ImageRequest imageRequest, v vVar, Size size, j jVar, n nVar, p352wc.d<? super d> dVar) {
            super(2, dVar);
            this.f9762u = imageRequest;
            this.f9763v = vVar;
            this.f9764w = size;
            this.f9765x = jVar;
            this.f9766y = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<p262qc.E> create(Object obj, p352wc.d<?> dVar) {
            return new d(this.f9762u, this.f9763v, this.f9764w, this.f9765x, this.f9766y, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super p133i3.i> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(p262qc.E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f9761q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                p006a3.d dVar = new p006a3.d(this.f9762u, this.f9763v.getComponents().g(), 0, this.f9762u, this.f9764w, this.f9765x, this.f9766y != null);
                this.f9761q = 1;
                obj = dVar.h(this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            return obj;
        }
    }

    public v(Options options) {
        this.options = options;
        options.f();
        this.scope = y.c(null);
        p238p3.A a10 = p238p3.B.a(this);
        this.systemCallbacks = a10;
        options.f();
        p133i3.p pVarA = p133i3.q.a(this, a10, null);
        this.requestService = pVarA;
        options.g();
        options.d();
        h.a aVarE = y.e(B.a(A.a(z.a(y.f(options.getComponentRegistry().l(), options), options), options), options));
        options.f();
        this.components = aVarE.i(new p006a3.a(this, a10, pVarA, null)).p();
        this.f9743f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4551. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object f(p133i3.ImageRequest r21, int r22, p352wc.d<? super p133i3.i> r23) {
        /*
            Method dump skipped, instruction units count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.v.f(i3.f, int, wc.d):java.lang.Object");
    }

    private final void h(ImageRequest request, j eventListener) {
        this.options.f();
        eventListener.b(request);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.b(request);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    private final void i(ErrorResult result, p193m3.a target, j eventListener) {
        ImageRequest request = result.getRequest();
        this.options.f();
        if (target instanceof p223o3.c) {
            p223o3.b bVarA = p133i3.h.m(result.getRequest()).a((p223o3.c) target, result);
            if (bVarA instanceof p223o3.a) {
                target.d(result.getImage());
            } else {
                eventListener.r(result.getRequest(), bVarA);
                bVarA.a();
                eventListener.q(result.getRequest(), bVarA);
            }
        } else if (target != null) {
            target.d(result.getImage());
        }
        eventListener.a(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.a(request, result);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    private final void j(SuccessResult result, p193m3.a target, j eventListener) {
        ImageRequest request = result.getRequest();
        result.getDataSource();
        this.options.f();
        if (target instanceof p223o3.c) {
            p223o3.b bVarA = p133i3.h.m(result.getRequest()).a((p223o3.c) target, result);
            if (bVarA instanceof p223o3.a) {
                target.c(result.getImage());
            } else {
                eventListener.r(result.getRequest(), bVarA);
                bVarA.a();
                eventListener.q(result.getRequest(), bVarA);
            }
        } else if (target != null) {
            target.c(result.getImage());
        }
        eventListener.d(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.d(request, result);
        }
    }

    @Override // V2.r
    public Y2.a a() {
        return this.options.d().getValue();
    }

    @Override // V2.r
    public p133i3.d b(ImageRequest request) {
        return z.c(request, C1311i.b(this.scope, null, null, new b(request, null), 3, null));
    }

    @Override // V2.r
    public ImageRequest.Defaults c() {
        return this.options.getDefaults();
    }

    @Override // V2.r
    public p055d3.d d() {
        return this.options.g().getValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Options getOptions() {
        return this.options;
    }

    @Override // V2.r
    public h getComponents() {
        return this.components;
    }
}
