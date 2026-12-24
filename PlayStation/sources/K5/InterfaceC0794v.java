package K5;

import I5.InterfaceC0745a;
import android.content.Context;
import com.facebook.imagepipeline.producers.C1883o;
import com.facebook.imagepipeline.producers.Y;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: renamed from: K5.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImagePipelineConfigInterface.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u0004\u0018\u00010+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00106\u001a\u0004\u0018\u0001038&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0016\u0010>\u001a\u0004\u0018\u00010;8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020!0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0005R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020;8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0018\u0010O\u001a\u0006\u0012\u0002\b\u00030L8&X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0X8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010]0X8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010[R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020`0X8&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010[R\u0014\u0010d\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010#R\u0014\u0010f\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010CR\u0016\u0010j\u001a\u0004\u0018\u00010g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0016\u0010n\u001a\u0004\u0018\u00010k8&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8&X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\"\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020x\u0018\u00010w8&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010\u007f\u001a\u00020|8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R'\u0010\u0084\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0004\u0012\u00020A\u0018\u00010\u0080\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0085\u0001"}, d2 = {"LK5/v;", "", "LL4/n;", "LI5/y;", "D", "()LL4/n;", "bitmapMemoryCacheParamsSupplier", "LI5/x$a;", "n", "()LI5/x$a;", "bitmapMemoryCacheTrimStrategy", "k", "encodedMemoryCacheTrimStrategy", "LI5/n$b;", "LF4/d;", "t", "()LI5/n$b;", "bitmapMemoryCacheEntryStateObserver", "LI5/k;", "l", "()LI5/k;", "cacheKeyFactory", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "LK5/c;", "d", "diskCachesStoreSupplier", "LK5/n;", "B", "()LK5/n;", "downsampleMode", "", "A", "()Z", "isDiskCacheEnabled", "G", "encodedMemoryCacheParamsSupplier", "LK5/p;", "H", "()LK5/p;", "executorSupplier", "LJ4/g;", "v", "()LJ4/g;", "executorServiceForAnimatedImages", "LI5/t;", "s", "()LI5/t;", "imageCacheStatsTracker", "LM5/c;", "E", "()LM5/c;", "imageDecoder", "LW5/d;", "x", "()LW5/d;", "imageTranscoderFactory", "", "w", "()Ljava/lang/Integer;", "imageTranscoderType", "u", "isPrefetchEnabledSupplier", "LG4/d;", "i", "()LG4/d;", "mainDiskCacheConfig", "LO4/d;", "y", "()LO4/d;", "memoryTrimmableRegistry", "c", "()I", "memoryChunkType", "Lcom/facebook/imagepipeline/producers/Y;", "g", "()Lcom/facebook/imagepipeline/producers/Y;", "networkFetcher", "LR5/D;", "a", "()LR5/D;", "poolFactory", "LM5/f;", "p", "()LM5/f;", "progressiveJpegConfig", "", "LQ5/e;", "j", "()Ljava/util/Set;", "requestListeners", "LQ5/d;", "b", "requestListener2s", "Lcom/facebook/imagepipeline/producers/o;", "o", "customProducerSequenceFactories", "m", "isResizeAndRotateEnabledForNetwork", "r", "smallImageDiskCacheConfig", "LM5/d;", "z", "()LM5/d;", "imageDecoderConfig", "LH4/a;", "C", "()LH4/a;", "callerContextVerifier", "LK5/w;", "F", "()LK5/w;", "experiments", "LL5/a;", "e", "()LL5/a;", "closeableReferenceLeakTracker", "LI5/x;", "LO4/h;", "h", "()LI5/x;", "encodedMemoryCacheOverride", "LI5/a;", "f", "()LI5/a;", "bitmapMemoryCacheFactory", "", "", "q", "()Ljava/util/Map;", "dynamicDiskCacheConfigMap", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InterfaceC0794v {
    /* JADX INFO: renamed from: A */
    boolean getIsDiskCacheEnabled();

    /* JADX INFO: renamed from: B */
    EnumC0787n getDownsampleMode();

    H4.a C();

    L4.n<I5.y> D();

    /* JADX INFO: renamed from: E */
    M5.c getImageDecoder();

    /* JADX INFO: renamed from: F */
    w getExperiments();

    L4.n<I5.y> G();

    /* JADX INFO: renamed from: H */
    InterfaceC0789p getExecutorSupplier();

    /* JADX INFO: renamed from: a */
    R5.D getPoolFactory();

    Set<Q5.d> b();

    /* JADX INFO: renamed from: c */
    int getMemoryChunkType();

    L4.n<InterfaceC0776c> d();

    /* JADX INFO: renamed from: e */
    L5.a getCloseableReferenceLeakTracker();

    /* JADX INFO: renamed from: f */
    InterfaceC0745a getBitmapMemoryCacheFactory();

    Y<?> g();

    Context getContext();

    I5.x<F4.d, O4.h> h();

    /* JADX INFO: renamed from: i */
    G4.d getMainDiskCacheConfig();

    Set<Q5.e> j();

    /* JADX INFO: renamed from: k */
    I5.x.a getEncodedMemoryCacheTrimStrategy();

    /* JADX INFO: renamed from: l */
    I5.k getCacheKeyFactory();

    /* JADX INFO: renamed from: m */
    boolean getIsResizeAndRotateEnabledForNetwork();

    /* JADX INFO: renamed from: n */
    I5.x.a getBitmapMemoryCacheTrimStrategy();

    Set<C1883o> o();

    /* JADX INFO: renamed from: p */
    M5.f getProgressiveJpegConfig();

    Map<String, G4.d> q();

    /* JADX INFO: renamed from: r */
    G4.d getSmallImageDiskCacheConfig();

    /* JADX INFO: renamed from: s */
    I5.t getImageCacheStatsTracker();

    I5.n.b<F4.d> t();

    L4.n<Boolean> u();

    /* JADX INFO: renamed from: v */
    J4.g getExecutorServiceForAnimatedImages();

    /* JADX INFO: renamed from: w */
    Integer getImageTranscoderType();

    /* JADX INFO: renamed from: x */
    W5.d getImageTranscoderFactory();

    /* JADX INFO: renamed from: y */
    O4.d getMemoryTrimmableRegistry();

    /* JADX INFO: renamed from: z */
    M5.d getImageDecoderConfig();
}
