package K5;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.imagepipeline.producers.C1869a;
import com.facebook.imagepipeline.producers.C1875g;
import com.facebook.imagepipeline.producers.C1876h;
import com.facebook.imagepipeline.producers.C1877i;
import com.facebook.imagepipeline.producers.C1879k;
import com.facebook.imagepipeline.producers.C1880l;
import com.facebook.imagepipeline.producers.C1883o;
import com.facebook.imagepipeline.producers.C1884p;
import com.facebook.imagepipeline.producers.C1885q;
import com.facebook.imagepipeline.producers.C1887t;
import com.facebook.imagepipeline.producers.C1890w;
import com.facebook.imagepipeline.producers.C1891x;
import com.facebook.imagepipeline.producers.C1893z;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.Z;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.l0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.q0;
import com.facebook.imagepipeline.producers.s0;
import com.facebook.imagepipeline.producers.u0;
import com.facebook.imagepipeline.producers.v0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProducerSequenceFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010%\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b-\u0018\u0000 \u0083\u00012\u00020\u0001:\u0001;B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0002¢\u0006\u0004\b%\u0010&J=\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0(0'H\u0002¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0002¢\u0006\u0004\b,\u0010&J#\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0002¢\u0006\u0004\b-\u0010&J/\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0002¢\u0006\u0004\b.\u0010&J7\u0010/\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0(0'H\u0002¢\u0006\u0004\b/\u0010+J)\u00100\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0(0'H\u0002¢\u0006\u0004\b0\u00101J/\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0002¢\u0006\u0004\b2\u0010&J/\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0002¢\u0006\u0004\b3\u0010&J/\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0002¢\u0006\u0004\b4\u0010&J\u001d\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b6\u0010\"J!\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b7\u0010\"J\u001f\u00108\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001e¢\u0006\u0004\b:\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010BR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010BR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010BR\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010BR\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010BR\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QRL\u0010[\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0R8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010Z\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XRH\u0010`\u001a\"\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001e0R8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\\\u0010T\u0012\u0004\b_\u0010Z\u001a\u0004\b]\u0010V\"\u0004\b^\u0010XRL\u0010e\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0R8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\ba\u0010T\u0012\u0004\bd\u0010Z\u001a\u0004\bb\u0010V\"\u0004\bc\u0010XR'\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR-\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0\u001f0\u001e8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bl\u0010h\u0012\u0004\bn\u0010Z\u001a\u0004\bm\u0010jR'\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010h\u001a\u0004\bq\u0010jR'\u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010h\u001a\u0004\bt\u0010jR#\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bv\u0010h\u001a\u0004\bw\u0010jR#\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u0010h\u001a\u0004\bz\u0010jR!\u0010~\u001a\b\u0012\u0004\u0012\u00020#0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010h\u001a\u0004\b}\u0010jR$\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bw\u0010h\u001a\u0004\b\u007f\u0010jR$\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010h\u001a\u0004\b|\u0010jR$\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010h\u001a\u0004\by\u0010jR)\u0010\u0084\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b}\u0010h\u001a\u0005\b\u0083\u0001\u0010jR*\u0010\u0087\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010h\u001a\u0005\b\u0086\u0001\u0010jR)\u0010\u0089\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b7\u0010h\u001a\u0005\b\u0088\u0001\u0010jR)\u0010\u008b\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8GX\u0086\u0084\u0002¢\u0006\r\n\u0004\b4\u0010h\u001a\u0005\b\u008a\u0001\u0010jR)\u0010\u008d\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b6\u0010h\u001a\u0005\b\u008c\u0001\u0010jR*\u0010\u0090\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010h\u001a\u0005\b\u008f\u0001\u0010jR*\u0010\u0091\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010h\u001a\u0005\b\u008e\u0001\u0010jR)\u0010\u0092\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b\u007f\u0010h\u001a\u0005\b\u0085\u0001\u0010j¨\u0006\u0093\u0001"}, d2 = {"LK5/V;", "", "Landroid/content/ContentResolver;", "contentResolver", "LK5/B;", "producerFactory", "Lcom/facebook/imagepipeline/producers/Y;", "networkFetcher", "", "resizeAndRotateEnabledForNetwork", "webpSupportEnabled", "Lcom/facebook/imagepipeline/producers/q0;", "threadHandoffProducerQueue", "LK5/n;", "downsampleMode", "useBitmapPrepareToDraw", "partialImageCachingEnabled", "diskCacheEnabled", "LW5/d;", "imageTranscoderFactory", "isEncodedMemoryCacheProbingEnabled", "isDiskCacheProbingEnabled", "allowDelay", "", "Lcom/facebook/imagepipeline/producers/o;", "customProducerSequenceFactories", "<init>", "(Landroid/content/ContentResolver;LK5/B;Lcom/facebook/imagepipeline/producers/Y;ZZLcom/facebook/imagepipeline/producers/q0;LK5/n;ZZZLW5/d;ZZZLjava/util/Set;)V", "LU5/b;", "imageRequest", "Lcom/facebook/imagepipeline/producers/e0;", "LP4/a;", "LO5/e;", "A", "(LU5/b;)Lcom/facebook/imagepipeline/producers/e0;", "LO5/j;", "inputProducer", "g0", "(Lcom/facebook/imagepipeline/producers/e0;)Lcom/facebook/imagepipeline/producers/e0;", "", "Lcom/facebook/imagepipeline/producers/v0;", "thumbnailProducers", "h0", "(Lcom/facebook/imagepipeline/producers/e0;[Lcom/facebook/imagepipeline/producers/v0;)Lcom/facebook/imagepipeline/producers/e0;", "k0", "j0", "e0", "m0", "l0", "([Lcom/facebook/imagepipeline/producers/v0;)Lcom/facebook/imagepipeline/producers/e0;", "Q", "B", "F", "Ljava/lang/Void;", "G", "E", "i0", "(Lcom/facebook/imagepipeline/producers/Y;)Lcom/facebook/imagepipeline/producers/e0;", "f0", "a", "Landroid/content/ContentResolver;", "b", "LK5/B;", "c", "Lcom/facebook/imagepipeline/producers/Y;", "d", "Z", "e", "f", "Lcom/facebook/imagepipeline/producers/q0;", "g", "LK5/n;", "h", "i", "j", "k", "LW5/d;", "l", "m", "n", "o", "Ljava/util/Set;", "", "p", "Ljava/util/Map;", "getPostprocessorSequences", "()Ljava/util/Map;", "setPostprocessorSequences", "(Ljava/util/Map;)V", "getPostprocessorSequences$annotations", "()V", "postprocessorSequences", "q", "getCloseableImagePrefetchSequences", "setCloseableImagePrefetchSequences", "getCloseableImagePrefetchSequences$annotations", "closeableImagePrefetchSequences", "r", "getBitmapPrepareSequences", "setBitmapPrepareSequences", "getBitmapPrepareSequences$annotations", "bitmapPrepareSequences", "LO4/h;", "s", "Lkotlin/Lazy;", "getNetworkFetchEncodedImageProducerSequence", "()Lcom/facebook/imagepipeline/producers/e0;", "networkFetchEncodedImageProducerSequence", "t", "getLocalFileFetchEncodedImageProducerSequence", "getLocalFileFetchEncodedImageProducerSequence$annotations", "localFileFetchEncodedImageProducerSequence", "u", "getLocalContentUriFetchEncodedImageProducerSequence", "localContentUriFetchEncodedImageProducerSequence", "v", "O", "networkFetchSequence", "w", "z", "backgroundNetworkFetchToEncodedMemorySequence", "x", "P", "networkFetchToEncodedMemoryPrefetchSequence", "y", "C", "commonNetworkFetchToEncodedMemorySequence", "J", "localFileFetchToEncodedMemoryPrefetchSequence", "backgroundLocalFileFetchToEncodeMemorySequence", "backgroundLocalContentUriFetchToEncodeMemorySequence", "K", "localImageFileFetchSequence", "D", "N", "localVideoFileFetchSequence", "I", "localContentUriFetchSequence", "M", "localThumbnailBitmapSdk29FetchSequence", "R", "qualifiedResourceFetchSequence", "H", "L", "localResourceFetchSequence", "localAssetFetchSequence", "dataFetchSequence", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class V {

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Lazy backgroundLocalFileFetchToEncodeMemorySequence;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Lazy backgroundLocalContentUriFetchToEncodeMemorySequence;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final Lazy localImageFileFetchSequence;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final Lazy localVideoFileFetchSequence;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final Lazy localContentUriFetchSequence;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final Lazy localThumbnailBitmapSdk29FetchSequence;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final Lazy qualifiedResourceFetchSequence;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final Lazy localResourceFetchSequence;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final Lazy localAssetFetchSequence;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Lazy dataFetchSequence;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ContentResolver contentResolver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final B producerFactory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Y<?> networkFetcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean resizeAndRotateEnabledForNetwork;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean webpSupportEnabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final q0 threadHandoffProducerQueue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final EnumC0787n downsampleMode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean useBitmapPrepareToDraw;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean partialImageCachingEnabled;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean diskCacheEnabled;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final W5.d imageTranscoderFactory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean isEncodedMemoryCacheProbingEnabled;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean isDiskCacheProbingEnabled;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final boolean allowDelay;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Set<C1883o> customProducerSequenceFactories;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Map<e0<P4.a<O5.e>>, e0<P4.a<O5.e>>> postprocessorSequences;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Map<e0<P4.a<O5.e>>, e0<Void>> closeableImagePrefetchSequences;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Map<e0<P4.a<O5.e>>, e0<P4.a<O5.e>>> bitmapPrepareSequences;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Lazy networkFetchEncodedImageProducerSequence;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final Lazy localFileFetchEncodedImageProducerSequence;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Lazy localContentUriFetchEncodedImageProducerSequence;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Lazy networkFetchSequence;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Lazy backgroundNetworkFetchToEncodedMemorySequence;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Lazy networkFetchToEncodedMemoryPrefetchSequence;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Lazy commonNetworkFetchToEncodedMemorySequence;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Lazy localFileFetchToEncodedMemoryPrefetchSequence;

    /* JADX INFO: renamed from: K5.V$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProducerSequenceFactory.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LK5/V$a;", "", "<init>", "()V", "LU5/b;", "imageRequest", "Lqc/E;", "d", "(LU5/b;)V", "Landroid/net/Uri;", "uri", "", "c", "(Landroid/net/Uri;)Ljava/lang/String;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(Uri uri) {
            String string = uri.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            if (string.length() <= 30) {
                return string;
            }
            String strSubstring = string.substring(0, 30);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            return strSubstring + "...";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(U5.b imageRequest) {
            L4.k.b(Boolean.valueOf(imageRequest.k().d() <= U5.b.c.ENCODED_MEMORY_CACHE.d()));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V(ContentResolver contentResolver, B producerFactory, Y<?> networkFetcher, boolean z10, boolean z11, q0 threadHandoffProducerQueue, EnumC0787n downsampleMode, boolean z12, boolean z13, boolean z14, W5.d imageTranscoderFactory, boolean z15, boolean z16, boolean z17, Set<? extends C1883o> set) {
        kotlin.jvm.internal.l.g(contentResolver, "contentResolver");
        kotlin.jvm.internal.l.g(producerFactory, "producerFactory");
        kotlin.jvm.internal.l.g(networkFetcher, "networkFetcher");
        kotlin.jvm.internal.l.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        kotlin.jvm.internal.l.g(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.l.g(imageTranscoderFactory, "imageTranscoderFactory");
        this.contentResolver = contentResolver;
        this.producerFactory = producerFactory;
        this.networkFetcher = networkFetcher;
        this.resizeAndRotateEnabledForNetwork = z10;
        this.webpSupportEnabled = z11;
        this.threadHandoffProducerQueue = threadHandoffProducerQueue;
        this.downsampleMode = downsampleMode;
        this.useBitmapPrepareToDraw = z12;
        this.partialImageCachingEnabled = z13;
        this.diskCacheEnabled = z14;
        this.imageTranscoderFactory = imageTranscoderFactory;
        this.isEncodedMemoryCacheProbingEnabled = z15;
        this.isDiskCacheProbingEnabled = z16;
        this.allowDelay = z17;
        this.customProducerSequenceFactories = set;
        this.postprocessorSequences = new LinkedHashMap();
        this.closeableImagePrefetchSequences = new LinkedHashMap();
        this.bitmapPrepareSequences = new LinkedHashMap();
        this.networkFetchEncodedImageProducerSequence = p262qc.h.a(new Fc.a() { // from class: K5.C
            @Override // Fc.a
            public final Object invoke() {
                return V.b0(this.f4603q);
            }
        });
        this.localFileFetchEncodedImageProducerSequence = p262qc.h.a(new Fc.a() { // from class: K5.U
            @Override // Fc.a
            public final Object invoke() {
                return V.V(this.f4620q);
            }
        });
        this.localContentUriFetchEncodedImageProducerSequence = p262qc.h.a(new Fc.a() { // from class: K5.D
            @Override // Fc.a
            public final Object invoke() {
                return V.T(this.f4604q);
            }
        });
        this.networkFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.E
            @Override // Fc.a
            public final Object invoke() {
                return V.c0(this.f4605q);
            }
        });
        this.backgroundNetworkFetchToEncodedMemorySequence = p262qc.h.a(new Fc.a() { // from class: K5.F
            @Override // Fc.a
            public final Object invoke() {
                return V.u(this.f4606q);
            }
        });
        this.networkFetchToEncodedMemoryPrefetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.G
            @Override // Fc.a
            public final Object invoke() {
                return V.d0(this.f4607q);
            }
        });
        this.commonNetworkFetchToEncodedMemorySequence = p262qc.h.a(new Fc.a() { // from class: K5.H
            @Override // Fc.a
            public final Object invoke() {
                return V.v(this.f4608q);
            }
        });
        this.localFileFetchToEncodedMemoryPrefetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.I
            @Override // Fc.a
            public final Object invoke() {
                return V.W(this.f4609q);
            }
        });
        this.backgroundLocalFileFetchToEncodeMemorySequence = p262qc.h.a(new Fc.a() { // from class: K5.J
            @Override // Fc.a
            public final Object invoke() {
                return V.t(this.f4610q);
            }
        });
        this.backgroundLocalContentUriFetchToEncodeMemorySequence = p262qc.h.a(new Fc.a() { // from class: K5.K
            @Override // Fc.a
            public final Object invoke() {
                return V.s(this.f4611q);
            }
        });
        this.localImageFileFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.L
            @Override // Fc.a
            public final Object invoke() {
                return V.X(this.f4612q);
            }
        });
        this.localVideoFileFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.M
            @Override // Fc.a
            public final Object invoke() {
                return V.a0(this.f4613q);
            }
        });
        this.localContentUriFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.N
            @Override // Fc.a
            public final Object invoke() {
                return V.U(this.f4614q);
            }
        });
        this.localThumbnailBitmapSdk29FetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.O
            @Override // Fc.a
            public final Object invoke() {
                return V.Z(this.f4615q);
            }
        });
        this.qualifiedResourceFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.P
            @Override // Fc.a
            public final Object invoke() {
                return V.n0(this.f4616q);
            }
        });
        this.localResourceFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.Q
            @Override // Fc.a
            public final Object invoke() {
                return V.Y(this.f4617q);
            }
        });
        this.localAssetFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.S
            @Override // Fc.a
            public final Object invoke() {
                return V.S(this.f4618q);
            }
        });
        this.dataFetchSequence = p262qc.h.a(new Fc.a() { // from class: K5.T
            @Override // Fc.a
            public final Object invoke() {
                return V.w(this.f4619q);
            }
        });
    }

    private final e0<P4.a<O5.e>> A(U5.b imageRequest) {
        e0<P4.a<O5.e>> e0VarO;
        if (!V5.b.d()) {
            Uri uriV = imageRequest.v();
            kotlin.jvm.internal.l.f(uriV, "getSourceUri(...)");
            if (uriV == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iW = imageRequest.w();
            if (iW == 0) {
                return O();
            }
            switch (iW) {
                case 2:
                    return imageRequest.i() ? M() : N();
                case 3:
                    return imageRequest.i() ? M() : K();
                case 4:
                    if (imageRequest.i()) {
                        return M();
                    }
                    return N4.a.c(this.contentResolver.getType(uriV)) ? N() : I();
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return H();
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return L();
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return D();
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return R();
                default:
                    Set<C1883o> set = this.customProducerSequenceFactories;
                    if (set != null) {
                        Iterator<C1883o> it = set.iterator();
                        while (it.hasNext()) {
                            e0<P4.a<O5.e>> e0VarB = it.next().b(imageRequest, this, this.producerFactory, this.threadHandoffProducerQueue, this.isEncodedMemoryCacheProbingEnabled, this.isDiskCacheProbingEnabled);
                            if (e0VarB != null) {
                                return e0VarB;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + INSTANCE.c(uriV));
            }
        }
        V5.b.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri uriV2 = imageRequest.v();
            kotlin.jvm.internal.l.f(uriV2, "getSourceUri(...)");
            if (uriV2 == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iW2 = imageRequest.w();
            if (iW2 != 0) {
                switch (iW2) {
                    case 2:
                        if (imageRequest.i()) {
                            e0<P4.a<O5.e>> e0VarM = M();
                            V5.b.b();
                            return e0VarM;
                        }
                        e0VarO = N();
                        break;
                    case 3:
                        if (imageRequest.i()) {
                            e0<P4.a<O5.e>> e0VarM2 = M();
                            V5.b.b();
                            return e0VarM2;
                        }
                        e0VarO = K();
                        break;
                    case 4:
                        if (imageRequest.i()) {
                            e0<P4.a<O5.e>> e0VarM3 = M();
                            V5.b.b();
                            return e0VarM3;
                        }
                        if (N4.a.c(this.contentResolver.getType(uriV2))) {
                            e0<P4.a<O5.e>> e0VarN = N();
                            V5.b.b();
                            return e0VarN;
                        }
                        e0VarO = I();
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        e0VarO = H();
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        e0VarO = L();
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        e0VarO = D();
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        e0VarO = R();
                        break;
                    default:
                        Set<C1883o> set2 = this.customProducerSequenceFactories;
                        if (set2 != null) {
                            Iterator<C1883o> it2 = set2.iterator();
                            while (it2.hasNext()) {
                                e0<P4.a<O5.e>> e0VarB2 = it2.next().b(imageRequest, this, this.producerFactory, this.threadHandoffProducerQueue, this.isEncodedMemoryCacheProbingEnabled, this.isDiskCacheProbingEnabled);
                                if (e0VarB2 != null) {
                                    V5.b.b();
                                    return e0VarB2;
                                }
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + INSTANCE.c(uriV2));
                }
            } else {
                e0VarO = O();
            }
            V5.b.b();
            return e0VarO;
        } catch (Throwable th) {
            V5.b.b();
            throw th;
        }
    }

    private final synchronized e0<P4.a<O5.e>> B(e0<P4.a<O5.e>> inputProducer) {
        e0<P4.a<O5.e>> e0VarF;
        e0VarF = this.bitmapPrepareSequences.get(inputProducer);
        if (e0VarF == null) {
            e0VarF = this.producerFactory.f(inputProducer);
            this.bitmapPrepareSequences.put(inputProducer, e0VarF);
        }
        return e0VarF;
    }

    private final synchronized e0<P4.a<O5.e>> F(e0<P4.a<O5.e>> inputProducer) {
        C1887t c1887tK;
        c1887tK = this.producerFactory.k(inputProducer);
        kotlin.jvm.internal.l.f(c1887tK, "newDelayProducer(...)");
        return c1887tK;
    }

    private final synchronized e0<P4.a<O5.e>> Q(e0<P4.a<O5.e>> inputProducer) {
        e0<P4.a<O5.e>> e0VarA;
        e0VarA = this.postprocessorSequences.get(inputProducer);
        if (e0VarA == null) {
            c0 c0VarB = this.producerFactory.B(inputProducer);
            kotlin.jvm.internal.l.f(c0VarB, "newPostprocessorProducer(...)");
            e0VarA = this.producerFactory.A(c0VarB);
            this.postprocessorSequences.put(inputProducer, e0VarA);
        }
        return e0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 S(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        com.facebook.imagepipeline.producers.I iQ = this$0.producerFactory.q();
        kotlin.jvm.internal.l.f(iQ, "newLocalAssetFetchProducer(...)");
        return this$0.g0(iQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 T(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return new k0(this$0.x());
        }
        V5.b.a("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init");
        try {
            return new k0(this$0.x());
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 U(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        com.facebook.imagepipeline.producers.J jR = this$0.producerFactory.r();
        kotlin.jvm.internal.l.f(jR, "newLocalContentUriFetchProducer(...)");
        return this$0.h0(jR, new v0[]{this$0.producerFactory.s(), this$0.producerFactory.t()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 V(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return new k0(this$0.y());
        }
        V5.b.a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
        try {
            return new k0(this$0.y());
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 W(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return this$0.producerFactory.E(this$0.y());
        }
        V5.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
        try {
            return this$0.producerFactory.E(this$0.y());
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 X(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        com.facebook.imagepipeline.producers.N nU = this$0.producerFactory.u();
        kotlin.jvm.internal.l.f(nU, "newLocalFileFetchProducer(...)");
        return this$0.g0(nU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 Y(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        com.facebook.imagepipeline.producers.O oV = this$0.producerFactory.v();
        kotlin.jvm.internal.l.f(oV, "newLocalResourceFetchProducer(...)");
        return this$0.g0(oV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 Z(V this$0) throws Throwable {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (Build.VERSION.SDK_INT < 29) {
            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
        }
        com.facebook.imagepipeline.producers.T tW = this$0.producerFactory.w();
        kotlin.jvm.internal.l.f(tW, "newLocalThumbnailBitmapSdk29Producer(...)");
        return this$0.e0(tW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 a0(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        com.facebook.imagepipeline.producers.U uX = this$0.producerFactory.x();
        kotlin.jvm.internal.l.f(uX, "newLocalVideoThumbnailProducer(...)");
        return this$0.e0(uX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 b0(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return new k0(this$0.z());
        }
        V5.b.a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
        try {
            return new k0(this$0.z());
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 c0(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return this$0.f0(this$0.C());
        }
        V5.b.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
        try {
            return this$0.f0(this$0.C());
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 d0(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return this$0.producerFactory.E(this$0.z());
        }
        V5.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        try {
            return this$0.producerFactory.E(this$0.z());
        } finally {
            V5.b.b();
        }
    }

    private final e0<P4.a<O5.e>> e0(e0<P4.a<O5.e>> inputProducer) {
        C1877i c1877iE = this.producerFactory.e(inputProducer);
        kotlin.jvm.internal.l.f(c1877iE, "newBitmapMemoryCacheProducer(...)");
        C1876h c1876hD = this.producerFactory.d(c1877iE);
        kotlin.jvm.internal.l.f(c1876hD, "newBitmapMemoryCacheKeyMultiplexProducer(...)");
        e0<P4.a<O5.e>> e0VarB = this.producerFactory.b(c1876hD, this.threadHandoffProducerQueue);
        kotlin.jvm.internal.l.f(e0VarB, "newBackgroundThreadHandoffProducer(...)");
        if (!this.isEncodedMemoryCacheProbingEnabled && !this.isDiskCacheProbingEnabled) {
            C1875g c1875gC = this.producerFactory.c(e0VarB);
            kotlin.jvm.internal.l.f(c1875gC, "newBitmapMemoryCacheGetProducer(...)");
            return c1875gC;
        }
        C1875g c1875gC2 = this.producerFactory.c(e0VarB);
        kotlin.jvm.internal.l.f(c1875gC2, "newBitmapMemoryCacheGetProducer(...)");
        C1879k c1879kG = this.producerFactory.g(c1875gC2);
        kotlin.jvm.internal.l.f(c1879kG, "newBitmapProbeProducer(...)");
        return c1879kG;
    }

    private final e0<P4.a<O5.e>> g0(e0<O5.j> inputProducer) {
        return h0(inputProducer, new v0[]{this.producerFactory.t()});
    }

    private final e0<P4.a<O5.e>> h0(e0<O5.j> inputProducer, v0<O5.j>[] thumbnailProducers) {
        return f0(m0(k0(inputProducer), thumbnailProducers));
    }

    private final e0<O5.j> j0(e0<O5.j> inputProducer) {
        C1891x c1891xM;
        C1891x c1891xM2;
        if (!V5.b.d()) {
            if (this.partialImageCachingEnabled) {
                Z z10 = this.producerFactory.z(inputProducer);
                kotlin.jvm.internal.l.f(z10, "newPartialDiskCacheProducer(...)");
                c1891xM2 = this.producerFactory.m(z10);
            } else {
                c1891xM2 = this.producerFactory.m(inputProducer);
            }
            kotlin.jvm.internal.l.d(c1891xM2);
            C1890w c1890wL = this.producerFactory.l(c1891xM2);
            kotlin.jvm.internal.l.f(c1890wL, "newDiskCacheReadProducer(...)");
            return c1890wL;
        }
        V5.b.a("ProducerSequenceFactory#newDiskCacheSequence");
        try {
            if (this.partialImageCachingEnabled) {
                Z z11 = this.producerFactory.z(inputProducer);
                kotlin.jvm.internal.l.f(z11, "newPartialDiskCacheProducer(...)");
                c1891xM = this.producerFactory.m(z11);
            } else {
                c1891xM = this.producerFactory.m(inputProducer);
            }
            kotlin.jvm.internal.l.d(c1891xM);
            C1890w c1890wL2 = this.producerFactory.l(c1891xM);
            kotlin.jvm.internal.l.f(c1890wL2, "newDiskCacheReadProducer(...)");
            return c1890wL2;
        } finally {
            V5.b.b();
        }
    }

    private final e0<O5.j> k0(e0<O5.j> inputProducer) {
        if (this.diskCacheEnabled) {
            inputProducer = j0(inputProducer);
        }
        e0<O5.j> e0VarO = this.producerFactory.o(inputProducer);
        kotlin.jvm.internal.l.f(e0VarO, "newEncodedMemoryCacheProducer(...)");
        if (!this.isDiskCacheProbingEnabled) {
            C1893z c1893zN = this.producerFactory.n(e0VarO);
            kotlin.jvm.internal.l.f(c1893zN, "newEncodedCacheKeyMultiplexProducer(...)");
            return c1893zN;
        }
        com.facebook.imagepipeline.producers.B bP = this.producerFactory.p(e0VarO);
        kotlin.jvm.internal.l.f(bP, "newEncodedProbeProducer(...)");
        C1893z c1893zN2 = this.producerFactory.n(bP);
        kotlin.jvm.internal.l.f(c1893zN2, "newEncodedCacheKeyMultiplexProducer(...)");
        return c1893zN2;
    }

    private final e0<O5.j> l0(v0<O5.j>[] thumbnailProducers) {
        u0 u0VarG = this.producerFactory.G(thumbnailProducers);
        kotlin.jvm.internal.l.f(u0VarG, "newThumbnailBranchProducer(...)");
        l0 l0VarD = this.producerFactory.D(u0VarG, true, this.imageTranscoderFactory);
        kotlin.jvm.internal.l.f(l0VarD, "newResizeAndRotateProducer(...)");
        return l0VarD;
    }

    private final e0<O5.j> m0(e0<O5.j> inputProducer, v0<O5.j>[] thumbnailProducers) {
        C1869a c1869aA = B.a(inputProducer);
        kotlin.jvm.internal.l.f(c1869aA, "newAddImageTransformMetaDataProducer(...)");
        s0 s0VarF = this.producerFactory.F(this.producerFactory.D(c1869aA, true, this.imageTranscoderFactory));
        kotlin.jvm.internal.l.f(s0VarF, "newThrottlingProducer(...)");
        C1880l c1880lH = B.h(l0(thumbnailProducers), s0VarF);
        kotlin.jvm.internal.l.f(c1880lH, "newBranchOnSeparateImagesProducer(...)");
        return c1880lH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 n0(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        j0 j0VarC = this$0.producerFactory.C();
        kotlin.jvm.internal.l.f(j0VarC, "newQualifiedResourceFetchProducer(...)");
        return this$0.g0(j0VarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 s(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            com.facebook.imagepipeline.producers.J jR = this$0.producerFactory.r();
            kotlin.jvm.internal.l.f(jR, "newLocalContentUriFetchProducer(...)");
            return this$0.producerFactory.b(this$0.k0(jR), this$0.threadHandoffProducerQueue);
        }
        V5.b.a("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init");
        try {
            com.facebook.imagepipeline.producers.J jR2 = this$0.producerFactory.r();
            kotlin.jvm.internal.l.f(jR2, "newLocalContentUriFetchProducer(...)");
            return this$0.producerFactory.b(this$0.k0(jR2), this$0.threadHandoffProducerQueue);
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 t(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            com.facebook.imagepipeline.producers.N nU = this$0.producerFactory.u();
            kotlin.jvm.internal.l.f(nU, "newLocalFileFetchProducer(...)");
            return this$0.producerFactory.b(this$0.k0(nU), this$0.threadHandoffProducerQueue);
        }
        V5.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        try {
            com.facebook.imagepipeline.producers.N nU2 = this$0.producerFactory.u();
            kotlin.jvm.internal.l.f(nU2, "newLocalFileFetchProducer(...)");
            return this$0.producerFactory.b(this$0.k0(nU2), this$0.threadHandoffProducerQueue);
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 u(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return this$0.producerFactory.b(this$0.C(), this$0.threadHandoffProducerQueue);
        }
        V5.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
        try {
            return this$0.producerFactory.b(this$0.C(), this$0.threadHandoffProducerQueue);
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 v(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (!V5.b.d()) {
            return this$0.i0(this$0.networkFetcher);
        }
        V5.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        try {
            return this$0.i0(this$0.networkFetcher);
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 w(V this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        C1884p c1884pI = this$0.producerFactory.i();
        kotlin.jvm.internal.l.f(c1884pI, "newDataFetchProducer(...)");
        return this$0.f0(this$0.producerFactory.D(B.a(c1884pI), true, this$0.imageTranscoderFactory));
    }

    public final e0<O5.j> C() {
        return (e0) this.commonNetworkFetchToEncodedMemorySequence.getValue();
    }

    public final e0<P4.a<O5.e>> D() {
        return (e0) this.dataFetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> E(U5.b imageRequest) {
        kotlin.jvm.internal.l.g(imageRequest, "imageRequest");
        if (!V5.b.d()) {
            e0<P4.a<O5.e>> e0VarA = A(imageRequest);
            if (imageRequest.l() != null) {
                e0VarA = Q(e0VarA);
            }
            if (this.useBitmapPrepareToDraw) {
                e0VarA = B(e0VarA);
            }
            return (!this.allowDelay || imageRequest.e() <= 0) ? e0VarA : F(e0VarA);
        }
        V5.b.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            e0<P4.a<O5.e>> e0VarA2 = A(imageRequest);
            if (imageRequest.l() != null) {
                e0VarA2 = Q(e0VarA2);
            }
            if (this.useBitmapPrepareToDraw) {
                e0VarA2 = B(e0VarA2);
            }
            if (this.allowDelay && imageRequest.e() > 0) {
                e0VarA2 = F(e0VarA2);
            }
            return e0VarA2;
        } finally {
            V5.b.b();
        }
    }

    public final e0<Void> G(U5.b imageRequest) {
        kotlin.jvm.internal.l.g(imageRequest, "imageRequest");
        Companion companion = INSTANCE;
        companion.d(imageRequest);
        int iW = imageRequest.w();
        if (iW == 0) {
            return P();
        }
        if (iW == 2 || iW == 3) {
            return J();
        }
        Uri uriV = imageRequest.v();
        kotlin.jvm.internal.l.f(uriV, "getSourceUri(...)");
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + companion.c(uriV));
    }

    public final e0<P4.a<O5.e>> H() {
        return (e0) this.localAssetFetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> I() {
        return (e0) this.localContentUriFetchSequence.getValue();
    }

    public final e0<Void> J() {
        Object value = this.localFileFetchToEncodedMemoryPrefetchSequence.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (e0) value;
    }

    public final e0<P4.a<O5.e>> K() {
        return (e0) this.localImageFileFetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> L() {
        return (e0) this.localResourceFetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> M() {
        return (e0) this.localThumbnailBitmapSdk29FetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> N() {
        return (e0) this.localVideoFileFetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> O() {
        return (e0) this.networkFetchSequence.getValue();
    }

    public final e0<Void> P() {
        Object value = this.networkFetchToEncodedMemoryPrefetchSequence.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (e0) value;
    }

    public final e0<P4.a<O5.e>> R() {
        return (e0) this.qualifiedResourceFetchSequence.getValue();
    }

    public final e0<P4.a<O5.e>> f0(e0<O5.j> inputProducer) {
        kotlin.jvm.internal.l.g(inputProducer, "inputProducer");
        if (!V5.b.d()) {
            C1885q c1885qJ = this.producerFactory.j(inputProducer);
            kotlin.jvm.internal.l.f(c1885qJ, "newDecodeProducer(...)");
            return e0(c1885qJ);
        }
        V5.b.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            C1885q c1885qJ2 = this.producerFactory.j(inputProducer);
            kotlin.jvm.internal.l.f(c1885qJ2, "newDecodeProducer(...)");
            return e0(c1885qJ2);
        } finally {
            V5.b.b();
        }
    }

    public final synchronized e0<O5.j> i0(Y<?> networkFetcher) {
        try {
            kotlin.jvm.internal.l.g(networkFetcher, "networkFetcher");
            boolean z10 = false;
            if (!V5.b.d()) {
                e0<O5.j> e0VarY = this.producerFactory.y(networkFetcher);
                kotlin.jvm.internal.l.f(e0VarY, "newNetworkFetchProducer(...)");
                C1869a c1869aA = B.a(k0(e0VarY));
                kotlin.jvm.internal.l.f(c1869aA, "newAddImageTransformMetaDataProducer(...)");
                B b10 = this.producerFactory;
                if (this.resizeAndRotateEnabledForNetwork && this.downsampleMode != EnumC0787n.NEVER) {
                    z10 = true;
                }
                return b10.D(c1869aA, z10, this.imageTranscoderFactory);
            }
            V5.b.a("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
            try {
                e0<O5.j> e0VarY2 = this.producerFactory.y(networkFetcher);
                kotlin.jvm.internal.l.f(e0VarY2, "newNetworkFetchProducer(...)");
                C1869a c1869aA2 = B.a(k0(e0VarY2));
                kotlin.jvm.internal.l.f(c1869aA2, "newAddImageTransformMetaDataProducer(...)");
                B b11 = this.producerFactory;
                if (this.resizeAndRotateEnabledForNetwork && this.downsampleMode != EnumC0787n.NEVER) {
                    z10 = true;
                }
                l0 l0VarD = b11.D(c1869aA2, z10, this.imageTranscoderFactory);
                V5.b.b();
                return l0VarD;
            } catch (Throwable th) {
                V5.b.b();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final e0<O5.j> x() {
        Object value = this.backgroundLocalContentUriFetchToEncodeMemorySequence.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (e0) value;
    }

    public final e0<O5.j> y() {
        Object value = this.backgroundLocalFileFetchToEncodeMemorySequence.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (e0) value;
    }

    public final e0<O5.j> z() {
        Object value = this.backgroundNetworkFetchToEncodedMemorySequence.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (e0) value;
    }
}
