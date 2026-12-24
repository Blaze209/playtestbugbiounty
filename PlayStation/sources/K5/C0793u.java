package K5;

import I5.C0747c;
import I5.InterfaceC0745a;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.facebook.imagepipeline.producers.C1883o;
import com.facebook.imagepipeline.producers.Y;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: K5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImagePipelineConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 »\u00012\u00020\u0001:\u0003\u0014\u0007\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010.\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R \u00107\u001a\b\u0012\u0004\u0012\u0002050\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R \u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010\u000f\u001a\u0004\b9\u0010\u0011R\u001a\u0010?\u001a\u00020;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010D\u001a\u00020@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010J\u001a\u0004\u0018\u00010E8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010O\u001a\u0004\u0018\u00010K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010L\u001a\u0004\bM\u0010NR \u0010S\u001a\b\u0012\u0004\u0012\u00020P0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010\u000f\u001a\u0004\bR\u0010\u0011R\"\u0010[\u001a\u0004\u0018\u00010T8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\bU\u0010V\u0012\u0004\bY\u0010Z\u001a\u0004\bW\u0010XR \u0010^\u001a\b\u0012\u0004\u0012\u00020P0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010\u000f\u001a\u0004\b]\u0010\u0011R\u001a\u0010c\u001a\u00020_8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\b6\u0010bR\u001a\u0010h\u001a\u00020d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010e\u001a\u0004\bf\u0010gR \u0010l\u001a\u00020T8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b \u0010i\u0012\u0004\bk\u0010Z\u001a\u0004\b\u0014\u0010jR\u001e\u0010p\u001a\u0006\u0012\u0002\b\u00030m8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010n\u001a\u0004\b*\u0010oR\u0014\u0010r\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010iR\u001c\u0010w\u001a\u0004\u0018\u00010s8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010t\u001a\u0004\bu\u0010vR\u001a\u0010{\u001a\u00020x8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010y\u001a\u0004\b\u0007\u0010zR\u001a\u0010\u007f\u001a\u00020|8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010}\u001a\u0004\bU\u0010~R&\u0010\u0085\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b8\u0010\u0084\u0001R&\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0080\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0083\u0001\u001a\u0005\b\u000e\u0010\u0084\u0001R%\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0080\u00018\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b2\u0010\u0083\u0001\u001a\u0005\bQ\u0010\u0084\u0001R\u001e\u0010\u008e\u0001\u001a\u00020P8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\bF\u0010\u008d\u0001R\u001b\u0010\u008f\u0001\u001a\u00020_8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010a\u001a\u0004\b`\u0010bR!\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bH\u0010\u0091\u0001\u001a\u0006\b\u0082\u0001\u0010\u0092\u0001R \u0010\u0098\u0001\u001a\u00030\u0094\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0095\u0001\u0010\u0097\u0001R\u001e\u0010\u0099\u0001\u001a\u00020P8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b9\u0010\u008c\u0001\u001a\u0006\b\u0087\u0001\u0010\u008d\u0001R\u001e\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b=\u0010\u009b\u0001\u001a\u0005\b\u001e\u0010\u009c\u0001R.\u0010£\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0005\u0012\u00030\u009f\u0001\u0018\u00010\u009e\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bi\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R.\u0010¦\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0005\u0012\u00030¤\u0001\u0018\u00010\u009e\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¥\u0001\u0010 \u0001\u001a\u0005\b0\u0010¢\u0001R!\u0010«\u0001\u001a\u0005\u0018\u00010§\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0005\bq\u0010ª\u0001R\u001f\u0010°\u0001\u001a\u00030¬\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0005\b$\u0010¯\u0001R.\u0010¶\u0001\u001a\u0012\u0012\u0005\u0012\u00030²\u0001\u0012\u0004\u0012\u00020_\u0018\u00010±\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b³\u0001\u0010´\u0001\u001a\u0005\b\\\u0010µ\u0001R\"\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\b\u008b\u0001\u0010º\u0001¨\u0006¼\u0001"}, d2 = {"LK5/u;", "LK5/v;", "LK5/u$a;", "builder", "<init>", "(LK5/u$a;)V", "Landroid/graphics/Bitmap$Config;", "a", "Landroid/graphics/Bitmap$Config;", "getBitmapConfig", "()Landroid/graphics/Bitmap$Config;", "bitmapConfig", "LL4/n;", "LI5/y;", "b", "LL4/n;", "D", "()LL4/n;", "bitmapMemoryCacheParamsSupplier", "LI5/x$a;", "c", "LI5/x$a;", "n", "()LI5/x$a;", "bitmapMemoryCacheTrimStrategy", "d", "k", "encodedMemoryCacheTrimStrategy", "LI5/n$b;", "LF4/d;", "e", "LI5/n$b;", "t", "()LI5/n$b;", "bitmapMemoryCacheEntryStateObserver", "LI5/k;", "f", "LI5/k;", "l", "()LI5/k;", "cacheKeyFactory", "Landroid/content/Context;", "g", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "LK5/n;", "h", "LK5/n;", "B", "()LK5/n;", "downsampleMode", "LK5/c;", "i", "diskCachesStoreSupplier", "j", "G", "encodedMemoryCacheParamsSupplier", "LK5/p;", "LK5/p;", "H", "()LK5/p;", "executorSupplier", "LI5/t;", "LI5/t;", "s", "()LI5/t;", "imageCacheStatsTracker", "LM5/c;", "m", "LM5/c;", "E", "()LM5/c;", "imageDecoder", "LW5/d;", "LW5/d;", "x", "()LW5/d;", "imageTranscoderFactory", "", "o", "getEnableEncodedImageColorSpaceUsage", "enableEncodedImageColorSpaceUsage", "", "p", "Ljava/lang/Integer;", "w", "()Ljava/lang/Integer;", "getImageTranscoderType$annotations", "()V", "imageTranscoderType", "q", "u", "isPrefetchEnabledSupplier", "LG4/d;", "r", "LG4/d;", "()LG4/d;", "mainDiskCacheConfig", "LO4/d;", "LO4/d;", "y", "()LO4/d;", "memoryTrimmableRegistry", "I", "()I", "getMemoryChunkType$annotations", "memoryChunkType", "Lcom/facebook/imagepipeline/producers/Y;", "Lcom/facebook/imagepipeline/producers/Y;", "()Lcom/facebook/imagepipeline/producers/Y;", "networkFetcher", "v", "httpNetworkTimeout", "LH5/d;", "LH5/d;", "getPlatformBitmapFactory", "()LH5/d;", "platformBitmapFactory", "LR5/D;", "LR5/D;", "()LR5/D;", "poolFactory", "LM5/f;", "LM5/f;", "()LM5/f;", "progressiveJpegConfig", "", "LQ5/e;", "z", "Ljava/util/Set;", "()Ljava/util/Set;", "requestListeners", "LQ5/d;", "A", "requestListener2s", "Lcom/facebook/imagepipeline/producers/o;", "customProducerSequenceFactories", "C", "Z", "()Z", "isResizeAndRotateEnabledForNetwork", "smallImageDiskCacheConfig", "LM5/d;", "LM5/d;", "()LM5/d;", "imageDecoderConfig", "LK5/w;", "F", "LK5/w;", "()LK5/w;", "experiments", "isDiskCacheEnabled", "LL5/a;", "LL5/a;", "()LL5/a;", "closeableReferenceLeakTracker", "LI5/x;", "LO5/e;", "LI5/x;", "getBitmapCacheOverride", "()LI5/x;", "bitmapCacheOverride", "LO4/h;", "J", "encodedMemoryCacheOverride", "LJ4/g;", "K", "LJ4/g;", "()LJ4/g;", "executorServiceForAnimatedImages", "LI5/a;", "L", "LI5/a;", "()LI5/a;", "bitmapMemoryCacheFactory", "", "", "M", "Ljava/util/Map;", "()Ljava/util/Map;", "dynamicDiskCacheConfigMap", "LH4/a;", "callerContextVerifier", "LH4/a;", "()LH4/a;", "N", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C0793u implements InterfaceC0794v {

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static c f4719O = new c();

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Set<Q5.d> requestListener2s;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Set<C1883o> customProducerSequenceFactories;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final boolean isResizeAndRotateEnabledForNetwork;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final G4.d smallImageDiskCacheConfig;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final M5.d imageDecoderConfig;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final w experiments;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final boolean isDiskCacheEnabled;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final L5.a closeableReferenceLeakTracker;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final I5.x<F4.d, O5.e> bitmapCacheOverride;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final I5.x<F4.d, O4.h> encodedMemoryCacheOverride;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private final J4.g executorServiceForAnimatedImages;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0745a bitmapMemoryCacheFactory;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final Map<String, G4.d> dynamicDiskCacheConfigMap;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Bitmap.Config bitmapConfig;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final L4.n<I5.y> bitmapMemoryCacheParamsSupplier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final I5.x.a bitmapMemoryCacheTrimStrategy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final I5.x.a encodedMemoryCacheTrimStrategy;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final I5.n.b<F4.d> bitmapMemoryCacheEntryStateObserver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final I5.k cacheKeyFactory;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final EnumC0787n downsampleMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final L4.n<InterfaceC0776c> diskCachesStoreSupplier;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final L4.n<I5.y> encodedMemoryCacheParamsSupplier;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0789p executorSupplier;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final I5.t imageCacheStatsTracker;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final M5.c imageDecoder;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final W5.d imageTranscoderFactory;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final L4.n<Boolean> enableEncodedImageColorSpaceUsage;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Integer imageTranscoderType;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final L4.n<Boolean> isPrefetchEnabledSupplier;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final G4.d mainDiskCacheConfig;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final O4.d memoryTrimmableRegistry;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int memoryChunkType;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Y<?> networkFetcher;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int httpNetworkTimeout;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final H5.d platformBitmapFactory;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final R5.D poolFactory;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final M5.f progressiveJpegConfig;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Set<Q5.e> requestListeners;

    /* JADX INFO: renamed from: K5.u$a */
    /* JADX INFO: compiled from: ImagePipelineConfig.kt */
    @Metadata(d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00002\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR4\u0010%\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$R4\u0010,\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R(\u00101\u001a\u0004\u0018\u00010-2\b\u0010\u001b\u001a\u0004\u0018\u00010-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b/\u00100R(\u00104\u001a\u0004\u0018\u00010-2\b\u0010\u001b\u001a\u0004\u0018\u00010-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R(\u00109\u001a\u0004\u0018\u0001052\b\u0010\u001b\u001a\u0004\u0018\u0001058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b;\u0010<R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u0010=\u001a\u0004\b>\u0010?R4\u0010B\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\bA\u0010$R(\u0010H\u001a\u0004\u0018\u00010C2\b\u0010\u001b\u001a\u0004\u0018\u00010C8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR(\u0010M\u001a\u0004\u0018\u00010I2\b\u0010\u001b\u001a\u0004\u0018\u00010I8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u0010J\u001a\u0004\bK\u0010LR(\u0010S\u001a\u0004\u0018\u00010N2\b\u0010\u001b\u001a\u0004\u0018\u00010N8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR4\u0010W\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010 2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bU\u0010\"\u001a\u0004\bV\u0010$R(\u0010]\u001a\u0004\u0018\u00010X2\b\u0010\u001b\u001a\u0004\u0018\u00010X8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R*\u0010f\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b>\u0010_\u0012\u0004\bd\u0010e\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR4\u0010i\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010 2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bg\u0010\"\u001a\u0004\bh\u0010$R(\u0010n\u001a\u0004\u0018\u00010j2\b\u0010\u001b\u001a\u0004\u0018\u00010j8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bV\u0010k\u001a\u0004\bl\u0010mR(\u0010t\u001a\u0004\u0018\u00010o2\b\u0010\u001b\u001a\u0004\u0018\u00010o8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR*\u0010x\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bA\u0010_\u0012\u0004\bw\u0010e\u001a\u0004\bu\u0010a\"\u0004\bv\u0010cR0\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u0010y\u001a\u0004\bz\u0010{R)\u0010\u0080\u0001\u001a\u0004\u0018\u00010|2\b\u0010\u001b\u001a\u0004\u0018\u00010|8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010}\u001a\u0004\b~\u0010\u007fR/\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010\u0081\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R/\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010\u0087\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R8\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R:\u0010\u0093\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u000e2\u000f\u0010\u001b\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bK\u0010\u008e\u0001\u001a\u0006\b\u0092\u0001\u0010\u0090\u0001R9\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010\u000e2\u000f\u0010\u001b\u001a\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bQ\u0010\u008e\u0001\u001a\u0005\bO\u0010\u0090\u0001R)\u0010\u009a\u0001\u001a\u00020T2\u0006\u0010\u001b\u001a\u00020T8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009c\u0001\u001a\u0004\u0018\u00010j2\b\u0010\u001b\u001a\u0004\u0018\u00010j8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b[\u0010k\u001a\u0005\b\u009b\u0001\u0010mR.\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010\u009d\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b`\u0010\u009e\u0001\u001a\u0006\b\u0088\u0001\u0010\u009f\u0001R7\u0010¢\u0001\u001a\u000b\u0012\u0005\u0012\u00030¡\u0001\u0018\u00010 2\u000f\u0010\u001b\u001a\u000b\u0012\u0005\u0012\u00030¡\u0001\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bl\u0010\"\u001a\u0004\bY\u0010$R+\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bu\u0010£\u0001\u001a\u0006\b\u0096\u0001\u0010¤\u0001R(\u0010¦\u0001\u001a\u00020^2\u0006\u0010\u001b\u001a\u00020^8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\br\u0010\u0084\u0001\u001a\u0006\b\u008d\u0001\u0010¥\u0001R\u001c\u0010ª\u0001\u001a\u00030§\u00018\u0006¢\u0006\u000f\n\u0005\bz\u0010¨\u0001\u001a\u0006\b\u0082\u0001\u0010©\u0001R'\u0010«\u0001\u001a\u00020T2\u0006\u0010\u001b\u001a\u00020T8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b~\u0010\u0097\u0001\u001a\u0005\bU\u0010\u0099\u0001R*\u0010¯\u0001\u001a\u00030¬\u00012\u0007\u0010\u001b\u001a\u00030¬\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010\u00ad\u0001\u001a\u0005\bD\u0010®\u0001RH\u0010´\u0001\u001a\u0012\u0012\u0004\u0012\u00020'\u0012\u0005\u0012\u00030±\u0001\u0018\u00010°\u00012\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020'\u0012\u0005\u0012\u00030±\u0001\u0018\u00010°\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010²\u0001\u001a\u0005\b(\u0010³\u0001RH\u0010¶\u0001\u001a\u0012\u0012\u0004\u0012\u00020'\u0012\u0005\u0012\u00030µ\u0001\u0018\u00010°\u00012\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020'\u0012\u0005\u0012\u00030µ\u0001\u0018\u00010°\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010²\u0001\u001a\u0005\bp\u0010³\u0001R/\u0010»\u0001\u001a\u0005\u0018\u00010·\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010·\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R.\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010¼\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u0098\u0001\u0010½\u0001\u001a\u0005\b2\u0010¾\u0001RH\u0010Ä\u0001\u001a\u0012\u0012\u0005\u0012\u00030Á\u0001\u0012\u0004\u0012\u00020j\u0018\u00010À\u00012\u0016\u0010\u001b\u001a\u0012\u0012\u0005\u0012\u00030Á\u0001\u0012\u0004\u0012\u00020j\u0018\u00010À\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¹\u0001\u0010Â\u0001\u001a\u0005\bg\u0010Ã\u0001R.\u0010Æ\u0001\u001a\u0005\u0018\u00010Å\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010Å\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0005\b@\u0010È\u0001¨\u0006É\u0001"}, d2 = {"LK5/u$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LK5/n;", "downsampleMode", "Q", "(LK5/n;)LK5/u$a;", "Lcom/facebook/imagepipeline/producers/Y;", "networkFetcher", "S", "(Lcom/facebook/imagepipeline/producers/Y;)LK5/u$a;", "", "LQ5/e;", "requestListeners", "T", "(Ljava/util/Set;)LK5/u$a;", "LM5/d;", "imageDecoderConfig", "R", "(LM5/d;)LK5/u$a;", "LK5/u;", "a", "()LK5/u;", "Landroid/graphics/Bitmap$Config;", "value", "Landroid/graphics/Bitmap$Config;", "b", "()Landroid/graphics/Bitmap$Config;", "bitmapConfig", "LL4/n;", "LI5/y;", "LL4/n;", "f", "()LL4/n;", "bitmapMemoryCacheParamsSupplier", "LI5/n$b;", "LF4/d;", "c", "LI5/n$b;", "d", "()LI5/n$b;", "bitmapMemoryCacheEntryStateObserver", "LI5/x$a;", "LI5/x$a;", "g", "()LI5/x$a;", "bitmapMemoryCacheTrimStrategy", "e", "t", "encodedMemoryCacheTrimStrategy", "LI5/k;", "LI5/k;", "h", "()LI5/k;", "cacheKeyFactory", "Landroid/content/Context;", "k", "()Landroid/content/Context;", "LK5/n;", "o", "()LK5/n;", "i", "s", "encodedMemoryCacheParamsSupplier", "LK5/p;", "j", "LK5/p;", "u", "()LK5/p;", "executorSupplier", "LI5/t;", "LI5/t;", "y", "()LI5/t;", "imageCacheStatsTracker", "LM5/c;", "l", "LM5/c;", "z", "()LM5/c;", "imageDecoder", "", "m", "q", "enableEncodedImageColorSpaceUsage", "LW5/d;", "n", "LW5/d;", "B", "()LW5/d;", "imageTranscoderFactory", "", "Ljava/lang/Integer;", "C", "()Ljava/lang/Integer;", "setImageTranscoderType", "(Ljava/lang/Integer;)V", "getImageTranscoderType$annotations", "()V", "imageTranscoderType", "p", "P", "isPrefetchEnabledSupplier", "LG4/d;", "LG4/d;", "D", "()LG4/d;", "mainDiskCacheConfig", "LO4/d;", "r", "LO4/d;", "F", "()LO4/d;", "memoryTrimmableRegistry", "E", "setMemoryChunkType", "getMemoryChunkType$annotations", "memoryChunkType", "Lcom/facebook/imagepipeline/producers/Y;", "G", "()Lcom/facebook/imagepipeline/producers/Y;", "LH5/d;", "LH5/d;", "H", "()LH5/d;", "platformBitmapFactory", "LR5/D;", "v", "LR5/D;", "I", "()LR5/D;", "poolFactory", "LM5/f;", "w", "LM5/f;", "J", "()LM5/f;", "progressiveJpegConfig", "x", "Ljava/util/Set;", "L", "()Ljava/util/Set;", "LQ5/d;", "K", "requestListener2s", "Lcom/facebook/imagepipeline/producers/o;", "customProducerSequenceFactories", "A", "Z", "M", "()Z", "resizeAndRotateEnabledForNetwork", "O", "smallImageDiskCacheConfig", "LK5/q;", "LK5/q;", "()LK5/q;", "fileCacheFactory", "LK5/c;", "diskCachesStoreSupplier", "LM5/d;", "()LM5/d;", "()I", "httpConnectionTimeout", "LK5/w$a;", "LK5/w$a;", "()LK5/w$a;", "experimentsBuilder", "diskCacheEnabled", "LL5/a;", "LL5/a;", "()LL5/a;", "closeableReferenceLeakTracker", "LI5/x;", "LO5/e;", "LI5/x;", "()LI5/x;", "bitmapMemoryCache", "LO4/h;", "encodedMemoryCache", "LJ4/g;", "LJ4/g;", "N", "()LJ4/g;", "serialExecutorServiceForAnimatedImages", "LI5/a;", "LI5/a;", "()LI5/a;", "bitmapMemoryCacheFactory", "", "", "Ljava/util/Map;", "()Ljava/util/Map;", "dynamicDiskCacheConfigMap", "LH4/a;", "callerContextVerifier", "LH4/a;", "()LH4/a;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
        private boolean resizeAndRotateEnabledForNetwork;

        /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
        private G4.d smallImageDiskCacheConfig;

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private InterfaceC0790q fileCacheFactory;

        /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
        private L4.n<InterfaceC0776c> diskCachesStoreSupplier;

        /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
        private M5.d imageDecoderConfig;

        /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
        private int httpConnectionTimeout;

        /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
        private final w.a experimentsBuilder;

        /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
        private boolean diskCacheEnabled;

        /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
        private L5.a closeableReferenceLeakTracker;

        /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
        private I5.x<F4.d, O5.e> bitmapMemoryCache;

        /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
        private I5.x<F4.d, O4.h> encodedMemoryCache;

        /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
        private J4.g serialExecutorServiceForAnimatedImages;

        /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
        private InterfaceC0745a bitmapMemoryCacheFactory;

        /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
        private Map<String, ? extends G4.d> dynamicDiskCacheConfigMap;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Bitmap.Config bitmapConfig;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private L4.n<I5.y> bitmapMemoryCacheParamsSupplier;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private I5.n.b<F4.d> bitmapMemoryCacheEntryStateObserver;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private I5.x.a bitmapMemoryCacheTrimStrategy;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private I5.x.a encodedMemoryCacheTrimStrategy;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private I5.k cacheKeyFactory;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private EnumC0787n downsampleMode;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private L4.n<I5.y> encodedMemoryCacheParamsSupplier;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private InterfaceC0789p executorSupplier;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private I5.t imageCacheStatsTracker;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private M5.c imageDecoder;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private L4.n<Boolean> enableEncodedImageColorSpaceUsage;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private W5.d imageTranscoderFactory;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private Integer imageTranscoderType;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private L4.n<Boolean> isPrefetchEnabledSupplier;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private G4.d mainDiskCacheConfig;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private O4.d memoryTrimmableRegistry;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private Integer memoryChunkType;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private Y<?> networkFetcher;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private H5.d platformBitmapFactory;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private R5.D poolFactory;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private M5.f progressiveJpegConfig;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private Set<? extends Q5.e> requestListeners;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private Set<? extends Q5.d> requestListener2s;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private Set<? extends C1883o> customProducerSequenceFactories;

        public a(Context context) {
            kotlin.jvm.internal.l.g(context, "context");
            this.downsampleMode = EnumC0787n.AUTO;
            this.resizeAndRotateEnabledForNetwork = true;
            this.httpConnectionTimeout = -1;
            this.experimentsBuilder = new w.a(this);
            this.diskCacheEnabled = true;
            this.closeableReferenceLeakTracker = new L5.b();
            this.context = context;
        }

        /* JADX INFO: renamed from: A, reason: from getter */
        public final M5.d getImageDecoderConfig() {
            return this.imageDecoderConfig;
        }

        /* JADX INFO: renamed from: B, reason: from getter */
        public final W5.d getImageTranscoderFactory() {
            return this.imageTranscoderFactory;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final Integer getImageTranscoderType() {
            return this.imageTranscoderType;
        }

        /* JADX INFO: renamed from: D, reason: from getter */
        public final G4.d getMainDiskCacheConfig() {
            return this.mainDiskCacheConfig;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final Integer getMemoryChunkType() {
            return this.memoryChunkType;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final O4.d getMemoryTrimmableRegistry() {
            return this.memoryTrimmableRegistry;
        }

        public final Y<?> G() {
            return this.networkFetcher;
        }

        /* JADX INFO: renamed from: H, reason: from getter */
        public final H5.d getPlatformBitmapFactory() {
            return this.platformBitmapFactory;
        }

        /* JADX INFO: renamed from: I, reason: from getter */
        public final R5.D getPoolFactory() {
            return this.poolFactory;
        }

        /* JADX INFO: renamed from: J, reason: from getter */
        public final M5.f getProgressiveJpegConfig() {
            return this.progressiveJpegConfig;
        }

        public final Set<Q5.d> K() {
            return this.requestListener2s;
        }

        public final Set<Q5.e> L() {
            return this.requestListeners;
        }

        /* JADX INFO: renamed from: M, reason: from getter */
        public final boolean getResizeAndRotateEnabledForNetwork() {
            return this.resizeAndRotateEnabledForNetwork;
        }

        /* JADX INFO: renamed from: N, reason: from getter */
        public final J4.g getSerialExecutorServiceForAnimatedImages() {
            return this.serialExecutorServiceForAnimatedImages;
        }

        /* JADX INFO: renamed from: O, reason: from getter */
        public final G4.d getSmallImageDiskCacheConfig() {
            return this.smallImageDiskCacheConfig;
        }

        public final L4.n<Boolean> P() {
            return this.isPrefetchEnabledSupplier;
        }

        public final a Q(EnumC0787n downsampleMode) {
            kotlin.jvm.internal.l.g(downsampleMode, "downsampleMode");
            this.downsampleMode = downsampleMode;
            return this;
        }

        public final a R(M5.d imageDecoderConfig) {
            this.imageDecoderConfig = imageDecoderConfig;
            return this;
        }

        public final a S(Y<?> networkFetcher) {
            this.networkFetcher = networkFetcher;
            return this;
        }

        public final a T(Set<? extends Q5.e> requestListeners) {
            this.requestListeners = requestListeners;
            return this;
        }

        public final C0793u a() {
            return new C0793u(this, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Bitmap.Config getBitmapConfig() {
            return this.bitmapConfig;
        }

        public final I5.x<F4.d, O5.e> c() {
            return this.bitmapMemoryCache;
        }

        public final I5.n.b<F4.d> d() {
            return this.bitmapMemoryCacheEntryStateObserver;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC0745a getBitmapMemoryCacheFactory() {
            return this.bitmapMemoryCacheFactory;
        }

        public final L4.n<I5.y> f() {
            return this.bitmapMemoryCacheParamsSupplier;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final I5.x.a getBitmapMemoryCacheTrimStrategy() {
            return this.bitmapMemoryCacheTrimStrategy;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final I5.k getCacheKeyFactory() {
            return this.cacheKeyFactory;
        }

        public final H4.a i() {
            return null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final L5.a getCloseableReferenceLeakTracker() {
            return this.closeableReferenceLeakTracker;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        public final Set<C1883o> l() {
            return this.customProducerSequenceFactories;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getDiskCacheEnabled() {
            return this.diskCacheEnabled;
        }

        public final L4.n<InterfaceC0776c> n() {
            return this.diskCachesStoreSupplier;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final EnumC0787n getDownsampleMode() {
            return this.downsampleMode;
        }

        public final Map<String, G4.d> p() {
            return this.dynamicDiskCacheConfigMap;
        }

        public final L4.n<Boolean> q() {
            return this.enableEncodedImageColorSpaceUsage;
        }

        public final I5.x<F4.d, O4.h> r() {
            return this.encodedMemoryCache;
        }

        public final L4.n<I5.y> s() {
            return this.encodedMemoryCacheParamsSupplier;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final I5.x.a getEncodedMemoryCacheTrimStrategy() {
            return this.encodedMemoryCacheTrimStrategy;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final InterfaceC0789p getExecutorSupplier() {
            return this.executorSupplier;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final w.a getExperimentsBuilder() {
            return this.experimentsBuilder;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final InterfaceC0790q getFileCacheFactory() {
            return this.fileCacheFactory;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final int getHttpConnectionTimeout() {
            return this.httpConnectionTimeout;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final I5.t getImageCacheStatsTracker() {
            return this.imageCacheStatsTracker;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final M5.c getImageDecoder() {
            return this.imageDecoder;
        }
    }

    /* JADX INFO: renamed from: K5.u$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ImagePipelineConfig.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"LK5/u$b;", "", "<init>", "()V", "LU4/b;", "webpBitmapFactory", "LK5/w;", "imagePipelineExperiments", "LU4/a;", "bitmapCreator", "Lqc/E;", "j", "(LU4/b;LK5/w;LU4/a;)V", "Landroid/content/Context;", "context", "LG4/d;", "f", "(Landroid/content/Context;)LG4/d;", "LK5/u$a;", "builder", "LW5/d;", "g", "(LK5/u$a;)LW5/d;", "", "h", "(LK5/u$a;LK5/w;)I", "i", "(Landroid/content/Context;)LK5/u$a;", "LK5/u$c;", "value", "defaultImageRequestConfig", "LK5/u$c;", "e", "()LK5/u$c;", "getDefaultImageRequestConfig$annotations", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final G4.d f(Context context) {
            G4.d dVarN;
            if (V5.b.d()) {
                V5.b.a("DiskCacheConfig.getDefaultMainDiskCacheConfig");
                try {
                    dVarN = G4.d.m(context).n();
                    V5.b.b();
                } catch (Throwable th) {
                    V5.b.b();
                    throw th;
                }
            } else {
                dVarN = G4.d.m(context).n();
            }
            kotlin.jvm.internal.l.f(dVarN, "traceSection(...)");
            return dVarN;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final W5.d g(a builder) {
            if (builder.getImageTranscoderFactory() == null || builder.getImageTranscoderType() == null) {
                return builder.getImageTranscoderFactory();
            }
            throw new IllegalStateException("You can't define a custom ImageTranscoderFactory and provide an ImageTranscoderType");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int h(a builder, w imagePipelineExperiments) {
            Integer memoryChunkType = builder.getMemoryChunkType();
            if (memoryChunkType != null) {
                return memoryChunkType.intValue();
            }
            if (imagePipelineExperiments.getMemoryType() == 2 && Build.VERSION.SDK_INT >= 27) {
                return 2;
            }
            if (imagePipelineExperiments.getMemoryType() == 1) {
                return 1;
            }
            imagePipelineExperiments.getMemoryType();
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j(U4.b webpBitmapFactory, w imagePipelineExperiments, U4.a bitmapCreator) {
            U4.c.f9457c = webpBitmapFactory;
            imagePipelineExperiments.z();
            if (bitmapCreator != null) {
                webpBitmapFactory.b(bitmapCreator);
            }
        }

        public final c e() {
            return C0793u.f4719O;
        }

        public final a i(Context context) {
            kotlin.jvm.internal.l.g(context, "context");
            return new a(context);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: K5.u$c */
    /* JADX INFO: compiled from: ImagePipelineConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LK5/u$c;", "", "<init>", "()V", "", "a", "Z", "()Z", "setProgressiveRenderingEnabled", "(Z)V", "isProgressiveRenderingEnabled", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isProgressiveRenderingEnabled;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsProgressiveRenderingEnabled() {
            return this.isProgressiveRenderingEnabled;
        }
    }

    public /* synthetic */ C0793u(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public static final c J() {
        return INSTANCE.e();
    }

    public static final a K(Context context) {
        return INSTANCE.i(context);
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: A, reason: from getter */
    public boolean getIsDiskCacheEnabled() {
        return this.isDiskCacheEnabled;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: B, reason: from getter */
    public EnumC0787n getDownsampleMode() {
        return this.downsampleMode;
    }

    @Override // K5.InterfaceC0794v
    public H4.a C() {
        return null;
    }

    @Override // K5.InterfaceC0794v
    public L4.n<I5.y> D() {
        return this.bitmapMemoryCacheParamsSupplier;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: E, reason: from getter */
    public M5.c getImageDecoder() {
        return this.imageDecoder;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: F, reason: from getter */
    public w getExperiments() {
        return this.experiments;
    }

    @Override // K5.InterfaceC0794v
    public L4.n<I5.y> G() {
        return this.encodedMemoryCacheParamsSupplier;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: H, reason: from getter */
    public InterfaceC0789p getExecutorSupplier() {
        return this.executorSupplier;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: a, reason: from getter */
    public R5.D getPoolFactory() {
        return this.poolFactory;
    }

    @Override // K5.InterfaceC0794v
    public Set<Q5.d> b() {
        return this.requestListener2s;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getMemoryChunkType() {
        return this.memoryChunkType;
    }

    @Override // K5.InterfaceC0794v
    public L4.n<InterfaceC0776c> d() {
        return this.diskCachesStoreSupplier;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: e, reason: from getter */
    public L5.a getCloseableReferenceLeakTracker() {
        return this.closeableReferenceLeakTracker;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: f, reason: from getter */
    public InterfaceC0745a getBitmapMemoryCacheFactory() {
        return this.bitmapMemoryCacheFactory;
    }

    @Override // K5.InterfaceC0794v
    public Y<?> g() {
        return this.networkFetcher;
    }

    @Override // K5.InterfaceC0794v
    public Context getContext() {
        return this.context;
    }

    @Override // K5.InterfaceC0794v
    public I5.x<F4.d, O4.h> h() {
        return this.encodedMemoryCacheOverride;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: i, reason: from getter */
    public G4.d getMainDiskCacheConfig() {
        return this.mainDiskCacheConfig;
    }

    @Override // K5.InterfaceC0794v
    public Set<Q5.e> j() {
        return this.requestListeners;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: k, reason: from getter */
    public I5.x.a getEncodedMemoryCacheTrimStrategy() {
        return this.encodedMemoryCacheTrimStrategy;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: l, reason: from getter */
    public I5.k getCacheKeyFactory() {
        return this.cacheKeyFactory;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getIsResizeAndRotateEnabledForNetwork() {
        return this.isResizeAndRotateEnabledForNetwork;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: n, reason: from getter */
    public I5.x.a getBitmapMemoryCacheTrimStrategy() {
        return this.bitmapMemoryCacheTrimStrategy;
    }

    @Override // K5.InterfaceC0794v
    public Set<C1883o> o() {
        return this.customProducerSequenceFactories;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: p, reason: from getter */
    public M5.f getProgressiveJpegConfig() {
        return this.progressiveJpegConfig;
    }

    @Override // K5.InterfaceC0794v
    public Map<String, G4.d> q() {
        return this.dynamicDiskCacheConfigMap;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: r, reason: from getter */
    public G4.d getSmallImageDiskCacheConfig() {
        return this.smallImageDiskCacheConfig;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: s, reason: from getter */
    public I5.t getImageCacheStatsTracker() {
        return this.imageCacheStatsTracker;
    }

    @Override // K5.InterfaceC0794v
    public I5.n.b<F4.d> t() {
        return this.bitmapMemoryCacheEntryStateObserver;
    }

    @Override // K5.InterfaceC0794v
    public L4.n<Boolean> u() {
        return this.isPrefetchEnabledSupplier;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: v, reason: from getter */
    public J4.g getExecutorServiceForAnimatedImages() {
        return this.executorServiceForAnimatedImages;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: w, reason: from getter */
    public Integer getImageTranscoderType() {
        return this.imageTranscoderType;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: x, reason: from getter */
    public W5.d getImageTranscoderFactory() {
        return this.imageTranscoderFactory;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: y, reason: from getter */
    public O4.d getMemoryTrimmableRegistry() {
        return this.memoryTrimmableRegistry;
    }

    @Override // K5.InterfaceC0794v
    /* JADX INFO: renamed from: z, reason: from getter */
    public M5.d getImageDecoderConfig() {
        return this.imageDecoderConfig;
    }

    private C0793u(a aVar) {
        Y<?> yG;
        if (V5.b.d()) {
            V5.b.a("ImagePipelineConfig()");
        }
        this.experiments = aVar.getExperimentsBuilder().a();
        L4.n<I5.y> nVarF = aVar.f();
        if (nVarF == null) {
            Object systemService = aVar.getContext().getSystemService("activity");
            if (systemService == null) {
                throw new IllegalStateException("Required value was null.");
            }
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            nVarF = new I5.o((ActivityManager) systemService);
        }
        this.bitmapMemoryCacheParamsSupplier = nVarF;
        I5.x.a bitmapMemoryCacheTrimStrategy = aVar.getBitmapMemoryCacheTrimStrategy();
        this.bitmapMemoryCacheTrimStrategy = bitmapMemoryCacheTrimStrategy == null ? new C0747c() : bitmapMemoryCacheTrimStrategy;
        I5.x.a encodedMemoryCacheTrimStrategy = aVar.getEncodedMemoryCacheTrimStrategy();
        this.encodedMemoryCacheTrimStrategy = encodedMemoryCacheTrimStrategy == null ? new I5.A() : encodedMemoryCacheTrimStrategy;
        this.bitmapMemoryCacheEntryStateObserver = aVar.d();
        Bitmap.Config bitmapConfig = aVar.getBitmapConfig();
        this.bitmapConfig = bitmapConfig == null ? Bitmap.Config.ARGB_8888 : bitmapConfig;
        I5.k cacheKeyFactory = aVar.getCacheKeyFactory();
        if (cacheKeyFactory == null) {
            cacheKeyFactory = I5.p.f();
            kotlin.jvm.internal.l.f(cacheKeyFactory, "getInstance(...)");
        }
        this.cacheKeyFactory = cacheKeyFactory;
        Context context = aVar.getContext();
        if (context == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.context = context;
        this.downsampleMode = aVar.getDownsampleMode();
        L4.n<I5.y> nVarS = aVar.s();
        this.encodedMemoryCacheParamsSupplier = nVarS == null ? new I5.q() : nVarS;
        I5.t imageCacheStatsTracker = aVar.getImageCacheStatsTracker();
        if (imageCacheStatsTracker == null) {
            imageCacheStatsTracker = I5.B.o();
            kotlin.jvm.internal.l.f(imageCacheStatsTracker, "getInstance(...)");
        }
        this.imageCacheStatsTracker = imageCacheStatsTracker;
        this.imageDecoder = aVar.getImageDecoder();
        L4.n<Boolean> BOOLEAN_FALSE = aVar.q();
        if (BOOLEAN_FALSE == null) {
            BOOLEAN_FALSE = L4.o.f5599b;
            kotlin.jvm.internal.l.f(BOOLEAN_FALSE, "BOOLEAN_FALSE");
        }
        this.enableEncodedImageColorSpaceUsage = BOOLEAN_FALSE;
        Companion companion = INSTANCE;
        this.imageTranscoderFactory = companion.g(aVar);
        this.imageTranscoderType = aVar.getImageTranscoderType();
        L4.n<Boolean> BOOLEAN_TRUE = aVar.P();
        if (BOOLEAN_TRUE == null) {
            BOOLEAN_TRUE = L4.o.f5598a;
            kotlin.jvm.internal.l.f(BOOLEAN_TRUE, "BOOLEAN_TRUE");
        }
        this.isPrefetchEnabledSupplier = BOOLEAN_TRUE;
        G4.d mainDiskCacheConfig = aVar.getMainDiskCacheConfig();
        this.mainDiskCacheConfig = mainDiskCacheConfig == null ? companion.f(aVar.getContext()) : mainDiskCacheConfig;
        O4.d memoryTrimmableRegistry = aVar.getMemoryTrimmableRegistry();
        if (memoryTrimmableRegistry == null) {
            memoryTrimmableRegistry = O4.e.b();
            kotlin.jvm.internal.l.f(memoryTrimmableRegistry, "getInstance(...)");
        }
        this.memoryTrimmableRegistry = memoryTrimmableRegistry;
        this.memoryChunkType = companion.h(aVar, getExperiments());
        int httpConnectionTimeout = aVar.getHttpConnectionTimeout() < 0 ? 30000 : aVar.getHttpConnectionTimeout();
        this.httpNetworkTimeout = httpConnectionTimeout;
        if (V5.b.d()) {
            V5.b.a("ImagePipelineConfig->mNetworkFetcher");
            try {
                yG = aVar.G();
                yG = yG == null ? new com.facebook.imagepipeline.producers.E(httpConnectionTimeout) : yG;
                V5.b.b();
            } catch (Throwable th) {
                V5.b.b();
                throw th;
            }
        } else {
            yG = aVar.G();
            if (yG == null) {
                yG = new com.facebook.imagepipeline.producers.E(httpConnectionTimeout);
            }
        }
        this.networkFetcher = yG;
        this.platformBitmapFactory = aVar.getPlatformBitmapFactory();
        R5.D poolFactory = aVar.getPoolFactory();
        this.poolFactory = poolFactory == null ? new R5.D(R5.B.n().m()) : poolFactory;
        M5.f progressiveJpegConfig = aVar.getProgressiveJpegConfig();
        this.progressiveJpegConfig = progressiveJpegConfig == null ? new M5.h() : progressiveJpegConfig;
        Set<Q5.e> setL = aVar.L();
        this.requestListeners = setL == null ? p277rc.Q.d() : setL;
        Set<Q5.d> setK = aVar.K();
        this.requestListener2s = setK == null ? p277rc.Q.d() : setK;
        Set<C1883o> setL2 = aVar.l();
        this.customProducerSequenceFactories = setL2 == null ? p277rc.Q.d() : setL2;
        this.isResizeAndRotateEnabledForNetwork = aVar.getResizeAndRotateEnabledForNetwork();
        G4.d smallImageDiskCacheConfig = aVar.getSmallImageDiskCacheConfig();
        this.smallImageDiskCacheConfig = smallImageDiskCacheConfig == null ? getMainDiskCacheConfig() : smallImageDiskCacheConfig;
        this.imageDecoderConfig = aVar.getImageDecoderConfig();
        int iE = getPoolFactory().e();
        InterfaceC0789p executorSupplier = aVar.getExecutorSupplier();
        this.executorSupplier = executorSupplier == null ? new C0775b(iE) : executorSupplier;
        this.isDiskCacheEnabled = aVar.getDiskCacheEnabled();
        aVar.i();
        this.closeableReferenceLeakTracker = aVar.getCloseableReferenceLeakTracker();
        this.bitmapCacheOverride = aVar.c();
        InterfaceC0745a bitmapMemoryCacheFactory = aVar.getBitmapMemoryCacheFactory();
        this.bitmapMemoryCacheFactory = bitmapMemoryCacheFactory == null ? new I5.l() : bitmapMemoryCacheFactory;
        this.encodedMemoryCacheOverride = aVar.r();
        this.executorServiceForAnimatedImages = aVar.getSerialExecutorServiceForAnimatedImages();
        this.dynamicDiskCacheConfigMap = aVar.p();
        L4.n<InterfaceC0776c> nVarN = aVar.n();
        if (nVarN == null) {
            InterfaceC0790q fileCacheFactory = aVar.getFileCacheFactory();
            nVarN = new C0784k(fileCacheFactory == null ? new C0785l(new C0788o()) : fileCacheFactory, this);
        }
        this.diskCachesStoreSupplier = nVarN;
        U4.b bVarY = getExperiments().getWebpBitmapFactory();
        if (bVarY != null) {
            companion.j(bVarY, getExperiments(), new H5.c(getPoolFactory()));
        }
        if (V5.b.d()) {
            V5.b.b();
        }
    }
}
