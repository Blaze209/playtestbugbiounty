package K5;

import android.net.Uri;
import android.os.StrictMode;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.m0;
import com.facebook.imagepipeline.producers.q0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;

/* JADX INFO: renamed from: K5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImagePipeline.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001aB±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#Jc\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0.\"\u0004\b\u0000\u0010$2\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0%2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100Jw\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0.\"\u0004\b\u0000\u0010$2\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0%2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010,2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0002\b\u0003\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104JS\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050.2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050%2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u00107\u001a\u0002062\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020,¢\u0006\u0004\b?\u0010@J+\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0&0.2\u0006\u0010!\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bA\u0010BJQ\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0&0.2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\bC\u0010DJ-\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0&0.2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bE\u0010BJ5\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0&0.2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\bF\u0010GJ)\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050.2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bH\u0010BJ=\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050.2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u00107\u001a\u0002062\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020K2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020K2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\bN\u0010MJ\u0017\u0010O\u001a\u00020K2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020K2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\bQ\u0010MJ\r\u0010R\u001a\u00020K¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020K¢\u0006\u0004\bT\u0010SJ\r\u0010U\u001a\u00020K¢\u0006\u0004\bU\u0010SJ\u0017\u0010V\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\bX\u0010#J\u0017\u0010Y\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\bY\u0010WJ!\u0010\\\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b^\u0010#J!\u0010_\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010+\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b_\u0010`R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010fR\u0014\u0010+\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010gR\u0014\u0010i\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010hR#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010kR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bO\u0010n\u001a\u0004\bo\u0010pR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010qR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010fR\u0014\u0010t\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010sR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\bF\u0010f\u001a\u0004\bu\u0010vR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bC\u0010w\u001a\u0004\bx\u0010y¨\u0006{"}, d2 = {"LK5/t;", "", "LK5/V;", "producerSequenceFactory", "", "LQ5/e;", "requestListeners", "LQ5/d;", "requestListener2s", "LL4/n;", "", "isPrefetchEnabledSupplier", "LI5/x;", "LF4/d;", "LO5/e;", "bitmapMemoryCache", "LO4/h;", "encodedMemoryCache", "LK5/c;", "diskCachesStoreSupplier", "LI5/k;", "cacheKeyFactory", "Lcom/facebook/imagepipeline/producers/q0;", "threadHandoffProducerQueue", "suppressBitmapPrefetchingSupplier", "lazyDataSource", "LH4/a;", "callerContextVerifier", "LK5/v;", "config", "<init>", "(LK5/V;Ljava/util/Set;Ljava/util/Set;LL4/n;LI5/x;LI5/x;LL4/n;LI5/k;Lcom/facebook/imagepipeline/producers/q0;LL4/n;LL4/n;LH4/a;LK5/v;)V", "LU5/b;", "imageRequest", "y", "(LU5/b;)Z", "T", "Lcom/facebook/imagepipeline/producers/e0;", "LP4/a;", "producerSequence", "LU5/b$c;", "lowestPermittedRequestLevelOnSubmit", "callerContext", "requestListener", "", "uiComponentId", "Lcom/facebook/datasource/c;", "D", "(Lcom/facebook/imagepipeline/producers/e0;LU5/b;LU5/b$c;Ljava/lang/Object;LQ5/e;Ljava/lang/String;)Lcom/facebook/datasource/c;", "", "extras", "E", "(Lcom/facebook/imagepipeline/producers/e0;LU5/b;LU5/b$c;Ljava/lang/Object;LQ5/e;Ljava/lang/String;Ljava/util/Map;)Lcom/facebook/datasource/c;", "Ljava/lang/Void;", "LJ5/e;", "priority", "F", "(Lcom/facebook/imagepipeline/producers/e0;LU5/b;LU5/b$c;Ljava/lang/Object;LJ5/e;LQ5/e;)Lcom/facebook/datasource/c;", "Landroid/net/Uri;", "uri", "LL4/l;", "z", "(Landroid/net/Uri;)LL4/l;", "p", "()Ljava/lang/String;", "o", "(LU5/b;Ljava/lang/Object;)Lcom/facebook/datasource/c;", "m", "(LU5/b;Ljava/lang/Object;LU5/b$c;LQ5/e;Ljava/lang/String;)Lcom/facebook/datasource/c;", "k", "l", "(LU5/b;Ljava/lang/Object;LU5/b$c;)Lcom/facebook/datasource/c;", "B", "C", "(LU5/b;Ljava/lang/Object;LJ5/e;LQ5/e;)Lcom/facebook/datasource/c;", "Lqc/E;", "j", "(Landroid/net/Uri;)V", "i", "h", "(LU5/b;)V", "g", "e", "()V", "d", "c", "u", "(Landroid/net/Uri;)Z", "t", "w", "LU5/b$b;", "cacheChoice", "x", "(Landroid/net/Uri;LU5/b$b;)Z", "v", "s", "(LU5/b;LQ5/e;)LQ5/e;", "a", "LK5/V;", "getProducerSequenceFactory", "()LK5/V;", "b", "LL4/n;", "LQ5/e;", "LQ5/d;", "requestListener2", "f", "LI5/x;", "q", "()LI5/x;", "LI5/k;", "r", "()LI5/k;", "Lcom/facebook/imagepipeline/producers/q0;", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "idCounter", "isLazyDataSource", "()LL4/n;", "LK5/v;", "getConfig", "()LK5/v;", "n", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C0792t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final CancellationException f4701o = new CancellationException("Prefetching is not enabled");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final CancellationException f4702p = new CancellationException("ImageRequest is null");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final CancellationException f4703q = new CancellationException("Modified URL is null");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final V producerSequenceFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final L4.n<Boolean> isPrefetchEnabledSupplier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final L4.n<InterfaceC0776c> diskCachesStoreSupplier;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Q5.e requestListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Q5.d requestListener2;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final I5.x<F4.d, O5.e> bitmapMemoryCache;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final I5.x<F4.d, O4.h> encodedMemoryCache;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final I5.k cacheKeyFactory;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final q0 threadHandoffProducerQueue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final L4.n<Boolean> suppressBitmapPrefetchingSupplier;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final AtomicLong idCounter;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final L4.n<Boolean> isLazyDataSource;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0794v config;

    /* JADX INFO: renamed from: K5.t$b */
    /* JADX INFO: compiled from: ImagePipeline.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4717a;

        static {
            int[] iArr = new int[U5.b.EnumC0134b.values().length];
            try {
                iArr[U5.b.EnumC0134b.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U5.b.EnumC0134b.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U5.b.EnumC0134b.DYNAMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4717a = iArr;
        }
    }

    public C0792t(V producerSequenceFactory, Set<? extends Q5.e> requestListeners, Set<? extends Q5.d> requestListener2s, L4.n<Boolean> isPrefetchEnabledSupplier, I5.x<F4.d, O5.e> bitmapMemoryCache, I5.x<F4.d, O4.h> encodedMemoryCache, L4.n<InterfaceC0776c> diskCachesStoreSupplier, I5.k cacheKeyFactory, q0 threadHandoffProducerQueue, L4.n<Boolean> suppressBitmapPrefetchingSupplier, L4.n<Boolean> lazyDataSource, H4.a aVar, InterfaceC0794v config) {
        kotlin.jvm.internal.l.g(producerSequenceFactory, "producerSequenceFactory");
        kotlin.jvm.internal.l.g(requestListeners, "requestListeners");
        kotlin.jvm.internal.l.g(requestListener2s, "requestListener2s");
        kotlin.jvm.internal.l.g(isPrefetchEnabledSupplier, "isPrefetchEnabledSupplier");
        kotlin.jvm.internal.l.g(bitmapMemoryCache, "bitmapMemoryCache");
        kotlin.jvm.internal.l.g(encodedMemoryCache, "encodedMemoryCache");
        kotlin.jvm.internal.l.g(diskCachesStoreSupplier, "diskCachesStoreSupplier");
        kotlin.jvm.internal.l.g(cacheKeyFactory, "cacheKeyFactory");
        kotlin.jvm.internal.l.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        kotlin.jvm.internal.l.g(suppressBitmapPrefetchingSupplier, "suppressBitmapPrefetchingSupplier");
        kotlin.jvm.internal.l.g(lazyDataSource, "lazyDataSource");
        kotlin.jvm.internal.l.g(config, "config");
        this.producerSequenceFactory = producerSequenceFactory;
        this.isPrefetchEnabledSupplier = isPrefetchEnabledSupplier;
        this.diskCachesStoreSupplier = diskCachesStoreSupplier;
        this.requestListener = new Q5.c((Set<Q5.e>) requestListeners);
        this.requestListener2 = new Q5.b(requestListener2s);
        this.idCounter = new AtomicLong();
        this.bitmapMemoryCache = bitmapMemoryCache;
        this.encodedMemoryCache = encodedMemoryCache;
        this.cacheKeyFactory = cacheKeyFactory;
        this.threadHandoffProducerQueue = threadHandoffProducerQueue;
        this.suppressBitmapPrefetchingSupplier = suppressBitmapPrefetchingSupplier;
        this.isLazyDataSource = lazyDataSource;
        this.config = config;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(Uri uri, F4.d key) {
        kotlin.jvm.internal.l.g(uri, "$uri");
        kotlin.jvm.internal.l.g(key, "key");
        return key.a(uri);
    }

    private final <T> com.facebook.datasource.c<P4.a<T>> D(e0<P4.a<T>> producerSequence, U5.b imageRequest, U5.b.c lowestPermittedRequestLevelOnSubmit, Object callerContext, Q5.e requestListener, String uiComponentId) {
        return E(producerSequence, imageRequest, lowestPermittedRequestLevelOnSubmit, callerContext, requestListener, uiComponentId, null);
    }

    private final <T> com.facebook.datasource.c<P4.a<T>> E(e0<P4.a<T>> producerSequence, U5.b imageRequest, U5.b.c lowestPermittedRequestLevelOnSubmit, Object callerContext, Q5.e requestListener, String uiComponentId, Map<String, ?> extras) {
        com.facebook.datasource.c<P4.a<T>> cVarB;
        if (!V5.b.d()) {
            com.facebook.imagepipeline.producers.G g10 = new com.facebook.imagepipeline.producers.G(s(imageRequest, requestListener), this.requestListener2);
            try {
                U5.b.c cVarB2 = U5.b.c.b(imageRequest.k(), lowestPermittedRequestLevelOnSubmit);
                kotlin.jvm.internal.l.f(cVarB2, "getMax(...)");
                m0 m0Var = new m0(imageRequest, p(), uiComponentId, g10, callerContext, cVarB2, false, imageRequest.p() || !T4.f.o(imageRequest.v()), imageRequest.o(), this.config);
                m0Var.I(extras);
                return com.facebook.imagepipeline.datasource.c.G(producerSequence, m0Var, g10);
            } catch (Exception e10) {
                return com.facebook.datasource.d.b(e10);
            }
        }
        V5.b.a("ImagePipeline#submitFetchRequest");
        try {
            com.facebook.imagepipeline.producers.G g11 = new com.facebook.imagepipeline.producers.G(s(imageRequest, requestListener), this.requestListener2);
            try {
                U5.b.c cVarB3 = U5.b.c.b(imageRequest.k(), lowestPermittedRequestLevelOnSubmit);
                kotlin.jvm.internal.l.f(cVarB3, "getMax(...)");
                m0 m0Var2 = new m0(imageRequest, p(), uiComponentId, g11, callerContext, cVarB3, false, imageRequest.p() || !T4.f.o(imageRequest.v()), imageRequest.o(), this.config);
                m0Var2.I(extras);
                cVarB = com.facebook.imagepipeline.datasource.c.G(producerSequence, m0Var2, g11);
            } catch (Exception e11) {
                cVarB = com.facebook.datasource.d.b(e11);
            }
            V5.b.b();
            return cVarB;
        } catch (Throwable th) {
            V5.b.b();
            throw th;
        }
    }

    private final com.facebook.datasource.c<Void> F(e0<Void> producerSequence, U5.b imageRequest, U5.b.c lowestPermittedRequestLevelOnSubmit, Object callerContext, J5.e priority, Q5.e requestListener) {
        U5.b bVarA = imageRequest;
        com.facebook.imagepipeline.producers.G g10 = new com.facebook.imagepipeline.producers.G(s(imageRequest, requestListener), this.requestListener2);
        Uri uriV = imageRequest.v();
        kotlin.jvm.internal.l.f(uriV, "getSourceUri(...)");
        Uri uriA = p360x5.b.INSTANCE.a(uriV, callerContext);
        if (uriA == null) {
            com.facebook.datasource.c<Void> cVarB = com.facebook.datasource.d.b(f4703q);
            kotlin.jvm.internal.l.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (!kotlin.jvm.internal.l.c(uriV, uriA)) {
            bVarA = U5.c.b(imageRequest).R(uriA).a();
        }
        U5.b bVar = bVarA;
        try {
            U5.b.c cVarB2 = U5.b.c.b(bVar.k(), lowestPermittedRequestLevelOnSubmit);
            kotlin.jvm.internal.l.f(cVarB2, "getMax(...)");
            String strP = p();
            w experiments = this.config.getExperiments();
            return com.facebook.imagepipeline.datasource.d.INSTANCE.a(producerSequence, new m0(bVar, strP, g10, callerContext, cVarB2, true, experiments != null && experiments.getAllowProgressiveOnPrefetch() && bVar.p(), priority, this.config), g10);
        } catch (Exception e10) {
            return com.facebook.datasource.d.b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(F4.d it) {
        kotlin.jvm.internal.l.g(it, "it");
        return true;
    }

    public static /* synthetic */ com.facebook.datasource.c n(C0792t c0792t, U5.b bVar, Object obj, U5.b.c cVar, Q5.e eVar, String str, int i10, Object obj2) {
        return c0792t.m(bVar, obj, (i10 & 4) != 0 ? null : cVar, (i10 & 8) != 0 ? null : eVar, (i10 & 16) != 0 ? null : str);
    }

    private final boolean y(U5.b imageRequest) {
        InterfaceC0776c interfaceC0776c = this.diskCachesStoreSupplier.get();
        kotlin.jvm.internal.l.f(interfaceC0776c, "get(...)");
        InterfaceC0776c interfaceC0776c2 = interfaceC0776c;
        F4.d dVarC = this.cacheKeyFactory.c(imageRequest, null);
        String strF = imageRequest.f();
        if (strF != null) {
            I5.j jVar = interfaceC0776c2.a().get(strF);
            if (jVar == null) {
                return false;
            }
            kotlin.jvm.internal.l.d(dVarC);
            return jVar.k(dVarC);
        }
        Iterator<Map.Entry<String, I5.j>> it = interfaceC0776c2.a().entrySet().iterator();
        while (it.hasNext()) {
            I5.j value = it.next().getValue();
            kotlin.jvm.internal.l.d(dVarC);
            if (value.k(dVarC)) {
                return true;
            }
        }
        return false;
    }

    private final L4.l<F4.d> z(final Uri uri) {
        return new L4.l() { // from class: K5.r
            @Override // L4.l
            public final boolean apply(Object obj) {
                return C0792t.A(uri, (F4.d) obj);
            }
        };
    }

    public final com.facebook.datasource.c<Void> B(U5.b imageRequest, Object callerContext) {
        return C(imageRequest, callerContext, J5.e.MEDIUM, null);
    }

    public final com.facebook.datasource.c<Void> C(U5.b imageRequest, Object callerContext, J5.e priority, Q5.e requestListener) {
        kotlin.jvm.internal.l.g(priority, "priority");
        if (!this.isPrefetchEnabledSupplier.get().booleanValue()) {
            com.facebook.datasource.c<Void> cVarB = com.facebook.datasource.d.b(f4701o);
            kotlin.jvm.internal.l.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (imageRequest == null) {
            com.facebook.datasource.c<Void> cVarB2 = com.facebook.datasource.d.b(new NullPointerException("imageRequest is null"));
            kotlin.jvm.internal.l.d(cVarB2);
            return cVarB2;
        }
        try {
            return F(this.producerSequenceFactory.G(imageRequest), imageRequest, U5.b.c.FULL_FETCH, callerContext, priority, requestListener);
        } catch (Exception e10) {
            return com.facebook.datasource.d.b(e10);
        }
    }

    public final void c() {
        e();
        d();
    }

    public final void d() {
        InterfaceC0776c interfaceC0776c = this.diskCachesStoreSupplier.get();
        kotlin.jvm.internal.l.f(interfaceC0776c, "get(...)");
        InterfaceC0776c interfaceC0776c2 = interfaceC0776c;
        interfaceC0776c2.c().h();
        interfaceC0776c2.b().h();
        Iterator<Map.Entry<String, I5.j>> it = interfaceC0776c2.a().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().h();
        }
    }

    public final void e() {
        L4.l<F4.d> lVar = new L4.l() { // from class: K5.s
            @Override // L4.l
            public final boolean apply(Object obj) {
                return C0792t.f((F4.d) obj);
            }
        };
        this.bitmapMemoryCache.g(lVar);
        this.encodedMemoryCache.g(lVar);
    }

    public final void g(Uri uri) {
        kotlin.jvm.internal.l.g(uri, "uri");
        j(uri);
        i(uri);
    }

    public final void h(U5.b imageRequest) {
        if (imageRequest == null) {
            return;
        }
        F4.d dVarC = this.cacheKeyFactory.c(imageRequest, null);
        InterfaceC0776c interfaceC0776c = this.diskCachesStoreSupplier.get();
        kotlin.jvm.internal.l.f(interfaceC0776c, "get(...)");
        InterfaceC0776c interfaceC0776c2 = interfaceC0776c;
        I5.j jVarC = interfaceC0776c2.c();
        kotlin.jvm.internal.l.d(dVarC);
        jVarC.s(dVarC);
        interfaceC0776c2.b().s(dVarC);
        Iterator<Map.Entry<String, I5.j>> it = interfaceC0776c2.a().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().s(dVarC);
        }
    }

    public final void i(Uri uri) {
        U5.b bVarA = U5.b.a(uri);
        if (bVarA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        h(bVarA);
    }

    public final void j(Uri uri) {
        kotlin.jvm.internal.l.g(uri, "uri");
        L4.l<F4.d> lVarZ = z(uri);
        this.bitmapMemoryCache.g(lVarZ);
        this.encodedMemoryCache.g(lVarZ);
    }

    public final com.facebook.datasource.c<P4.a<O5.e>> k(U5.b imageRequest, Object callerContext) {
        return n(this, imageRequest, callerContext, null, null, null, 24, null);
    }

    public final com.facebook.datasource.c<P4.a<O5.e>> l(U5.b imageRequest, Object callerContext, U5.b.c lowestPermittedRequestLevelOnSubmit) {
        kotlin.jvm.internal.l.g(lowestPermittedRequestLevelOnSubmit, "lowestPermittedRequestLevelOnSubmit");
        return n(this, imageRequest, callerContext, lowestPermittedRequestLevelOnSubmit, null, null, 16, null);
    }

    public final com.facebook.datasource.c<P4.a<O5.e>> m(U5.b imageRequest, Object callerContext, U5.b.c lowestPermittedRequestLevelOnSubmit, Q5.e requestListener, String uiComponentId) {
        if (imageRequest == null) {
            com.facebook.datasource.c<P4.a<O5.e>> cVarB = com.facebook.datasource.d.b(new NullPointerException());
            kotlin.jvm.internal.l.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        try {
            e0<P4.a<O5.e>> e0VarE = this.producerSequenceFactory.E(imageRequest);
            if (lowestPermittedRequestLevelOnSubmit == null) {
                lowestPermittedRequestLevelOnSubmit = U5.b.c.FULL_FETCH;
            }
            return D(e0VarE, imageRequest, lowestPermittedRequestLevelOnSubmit, callerContext, requestListener, uiComponentId);
        } catch (Exception e10) {
            return com.facebook.datasource.d.b(e10);
        }
    }

    public final com.facebook.datasource.c<P4.a<O5.e>> o(U5.b imageRequest, Object callerContext) {
        kotlin.jvm.internal.l.g(imageRequest, "imageRequest");
        return l(imageRequest, callerContext, U5.b.c.BITMAP_MEMORY_CACHE);
    }

    public final String p() {
        return String.valueOf(this.idCounter.getAndIncrement());
    }

    public final I5.x<F4.d, O5.e> q() {
        return this.bitmapMemoryCache;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final I5.k getCacheKeyFactory() {
        return this.cacheKeyFactory;
    }

    public final Q5.e s(U5.b imageRequest, Q5.e requestListener) {
        if (imageRequest == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (requestListener == null) {
            return imageRequest.q() == null ? this.requestListener : new Q5.c(this.requestListener, imageRequest.q());
        }
        return imageRequest.q() == null ? new Q5.c(this.requestListener, requestListener) : new Q5.c(this.requestListener, requestListener, imageRequest.q());
    }

    public final boolean t(U5.b imageRequest) {
        if (imageRequest == null) {
            return false;
        }
        F4.d dVarB = this.cacheKeyFactory.b(imageRequest, null);
        I5.x<F4.d, O5.e> xVar = this.bitmapMemoryCache;
        kotlin.jvm.internal.l.d(dVarB);
        P4.a<O5.e> aVar = xVar.get(dVarB);
        try {
            return P4.a.L0(aVar);
        } finally {
            P4.a.i0(aVar);
        }
    }

    public final boolean u(Uri uri) {
        if (uri == null) {
            return false;
        }
        return this.bitmapMemoryCache.b(z(uri));
    }

    public final boolean v(U5.b imageRequest) {
        boolean zK;
        kotlin.jvm.internal.l.g(imageRequest, "imageRequest");
        InterfaceC0776c interfaceC0776c = this.diskCachesStoreSupplier.get();
        kotlin.jvm.internal.l.f(interfaceC0776c, "get(...)");
        InterfaceC0776c interfaceC0776c2 = interfaceC0776c;
        F4.d dVarC = this.cacheKeyFactory.c(imageRequest, null);
        U5.b.EnumC0134b enumC0134bC = imageRequest.c();
        kotlin.jvm.internal.l.f(enumC0134bC, "getCacheChoice(...)");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i10 = b.f4717a[enumC0134bC.ordinal()];
            if (i10 == 1) {
                I5.j jVarC = interfaceC0776c2.c();
                kotlin.jvm.internal.l.d(dVarC);
                zK = jVarC.k(dVarC);
            } else if (i10 == 2) {
                I5.j jVarB = interfaceC0776c2.b();
                kotlin.jvm.internal.l.d(dVarC);
                zK = jVarB.k(dVarC);
            } else {
                if (i10 != 3) {
                    throw new p262qc.l();
                }
                zK = y(imageRequest);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zK;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public final boolean w(Uri uri) {
        return x(uri, U5.b.EnumC0134b.SMALL) || x(uri, U5.b.EnumC0134b.DEFAULT) || x(uri, U5.b.EnumC0134b.DYNAMIC);
    }

    public final boolean x(Uri uri, U5.b.EnumC0134b cacheChoice) {
        U5.b bVarA = U5.c.x(uri).A(cacheChoice).a();
        kotlin.jvm.internal.l.d(bVarA);
        return v(bVarA);
    }
}
