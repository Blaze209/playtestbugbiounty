package com.facebook.imagepipeline.producers;

import K5.C0774a;
import K5.EnumC0787n;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DecodeProducer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\u0018\u0000 J2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0004/\"+$Bw\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u00020!2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b/\u00107R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u00106\u001a\u0004\b8\u00107R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00018\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b+\u0010CR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b9\u0010FR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b=\u0010I¨\u0006K"}, d2 = {"Lcom/facebook/imagepipeline/producers/q;", "Lcom/facebook/imagepipeline/producers/e0;", "LP4/a;", "LO5/e;", "LO4/a;", "byteArrayPool", "Ljava/util/concurrent/Executor;", "executor", "LM5/c;", "imageDecoder", "LM5/f;", "progressiveJpegConfig", "LK5/n;", "downsampleMode", "", "downsampleEnabledForNetwork", "decodeCancellationEnabled", "LO5/j;", "inputProducer", "", "maxBitmapDimension", "LK5/a;", "closeableReferenceFactory", "Ljava/lang/Runnable;", "reclaimMemoryRunnable", "LL4/n;", "recoverFromDecoderOOM", "<init>", "(LO4/a;Ljava/util/concurrent/Executor;LM5/c;LM5/f;LK5/n;ZZLcom/facebook/imagepipeline/producers/e0;ILK5/a;Ljava/lang/Runnable;LL4/n;)V", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "context", "Lqc/E;", "b", "(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;)V", "a", "LO4/a;", "getByteArrayPool", "()LO4/a;", "Ljava/util/concurrent/Executor;", "f", "()Ljava/util/concurrent/Executor;", "c", "LM5/c;", "g", "()LM5/c;", "d", "LM5/f;", "getProgressiveJpegConfig", "()LM5/f;", "e", "LK5/n;", "()LK5/n;", "Z", "()Z", "getDecodeCancellationEnabled", "h", "Lcom/facebook/imagepipeline/producers/e0;", "getInputProducer", "()Lcom/facebook/imagepipeline/producers/e0;", "i", "I", "getMaxBitmapDimension", "()I", "j", "LK5/a;", "()LK5/a;", "k", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "l", "LL4/n;", "()LL4/n;", "m", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1885q implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final O4.a byteArrayPool;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Executor executor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final M5.c imageDecoder;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final M5.f progressiveJpegConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final EnumC0787n downsampleMode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean downsampleEnabledForNetwork;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean decodeCancellationEnabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final e0<O5.j> inputProducer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int maxBitmapDimension;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final C0774a closeableReferenceFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Runnable reclaimMemoryRunnable;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final L4.n<Boolean> recoverFromDecoderOOM;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0014\u0010\u0019\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/facebook/imagepipeline/producers/q$a;", "", "<init>", "()V", "LO5/j;", "encodedImage", "LJ5/c;", "imageDecodeOptions", "", "b", "(LO5/j;LJ5/c;)Z", "", "PRODUCER_NAME", "Ljava/lang/String;", "", "DECODE_EXCEPTION_MESSAGE_NUM_HEADER_BYTES", "I", "MAX_BITMAP_SIZE", "EXTRA_BITMAP_SIZE", "EXTRA_HAS_GOOD_QUALITY", "EXTRA_IS_FINAL", "EXTRA_IMAGE_FORMAT_NAME", "EXTRA_BITMAP_BYTES", "ENCODED_IMAGE_SIZE", "REQUESTED_IMAGE_SIZE", "SAMPLE_SIZE", "NON_FATAL_DECODE_ERROR", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(O5.j encodedImage, J5.c imageDecodeOptions) {
            return (((long) encodedImage.getWidth()) * ((long) encodedImage.getHeight())) * ((long) Z5.c.h(imageDecodeOptions.f4209h)) > 104857600;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q$b */
    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B3\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/facebook/imagepipeline/producers/q$b;", "Lcom/facebook/imagepipeline/producers/q$d;", "Lcom/facebook/imagepipeline/producers/q;", "Lcom/facebook/imagepipeline/producers/n;", "LP4/a;", "LO5/e;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "", "decodeCancellationEnabled", "", "maxBitmapDimension", "<init>", "(Lcom/facebook/imagepipeline/producers/q;Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;ZI)V", "LO5/j;", "encodedImage", "status", "J", "(LO5/j;I)Z", "x", "(LO5/j;)I", "LO5/o;", "z", "()LO5/o;", "qualityInfo", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b extends d {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C1885q f24049k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1885q c1885q, InterfaceC1882n<P4.a<O5.e>> consumer, f0 producerContext, boolean z10, int i10) {
            super(c1885q, consumer, producerContext, z10, i10);
            kotlin.jvm.internal.l.g(consumer, "consumer");
            kotlin.jvm.internal.l.g(producerContext, "producerContext");
            this.f24049k = c1885q;
        }

        @Override // com.facebook.imagepipeline.producers.C1885q.d
        protected synchronized boolean J(O5.j encodedImage, int status) {
            return AbstractC1871c.f(status) ? false : super.J(encodedImage, status);
        }

        @Override // com.facebook.imagepipeline.producers.C1885q.d
        protected int x(O5.j encodedImage) {
            kotlin.jvm.internal.l.g(encodedImage, "encodedImage");
            return encodedImage.j0();
        }

        @Override // com.facebook.imagepipeline.producers.C1885q.d
        protected O5.o z() {
            O5.o oVarD = O5.n.d(0, false, false);
            kotlin.jvm.internal.l.f(oVarD, "of(...)");
            return oVarD;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q$c */
    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002BC\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/facebook/imagepipeline/producers/q$c;", "Lcom/facebook/imagepipeline/producers/q$d;", "Lcom/facebook/imagepipeline/producers/q;", "Lcom/facebook/imagepipeline/producers/n;", "LP4/a;", "LO5/e;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "LM5/g;", "progressiveJpegParser", "LM5/f;", "progressiveJpegConfig", "", "decodeCancellationEnabled", "", "maxBitmapDimension", "<init>", "(Lcom/facebook/imagepipeline/producers/q;Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;LM5/g;LM5/f;ZI)V", "LO5/j;", "encodedImage", "status", "J", "(LO5/j;I)Z", "x", "(LO5/j;)I", "k", "LM5/g;", "getProgressiveJpegParser", "()LM5/g;", "l", "LM5/f;", "getProgressiveJpegConfig", "()LM5/f;", "LO5/o;", "z", "()LO5/o;", "qualityInfo", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class c extends d {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final M5.g progressiveJpegParser;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final M5.f progressiveJpegConfig;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1885q f24052m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1885q c1885q, InterfaceC1882n<P4.a<O5.e>> consumer, f0 producerContext, M5.g progressiveJpegParser, M5.f progressiveJpegConfig, boolean z10, int i10) {
            super(c1885q, consumer, producerContext, z10, i10);
            kotlin.jvm.internal.l.g(consumer, "consumer");
            kotlin.jvm.internal.l.g(producerContext, "producerContext");
            kotlin.jvm.internal.l.g(progressiveJpegParser, "progressiveJpegParser");
            kotlin.jvm.internal.l.g(progressiveJpegConfig, "progressiveJpegConfig");
            this.f24052m = c1885q;
            this.progressiveJpegParser = progressiveJpegParser;
            this.progressiveJpegConfig = progressiveJpegConfig;
            I(0);
        }

        @Override // com.facebook.imagepipeline.producers.C1885q.d
        protected synchronized boolean J(O5.j encodedImage, int status) {
            if (encodedImage == null) {
                return false;
            }
            try {
                boolean zJ = super.J(encodedImage, status);
                if (AbstractC1871c.f(status) || AbstractC1871c.n(status, 8)) {
                    if (!AbstractC1871c.n(status, 4) && O5.j.Y0(encodedImage) && encodedImage.T() == B5.b.JPEG) {
                        if (!this.progressiveJpegParser.g(encodedImage)) {
                            return false;
                        }
                        int iD = this.progressiveJpegParser.d();
                        if (iD <= getLastScheduledScanNumber()) {
                            return false;
                        }
                        if (iD < this.progressiveJpegConfig.b(getLastScheduledScanNumber()) && !this.progressiveJpegParser.e()) {
                            return false;
                        }
                        I(iD);
                    }
                }
                return zJ;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.facebook.imagepipeline.producers.C1885q.d
        protected int x(O5.j encodedImage) {
            kotlin.jvm.internal.l.g(encodedImage, "encodedImage");
            return this.progressiveJpegParser.c();
        }

        @Override // com.facebook.imagepipeline.producers.C1885q.d
        protected O5.o z() {
            O5.o oVarA = this.progressiveJpegConfig.a(this.progressiveJpegParser.d());
            kotlin.jvm.internal.l.f(oVarA, "getQualityInfo(...)");
            return oVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q$d */
    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b¢\u0004\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B3\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ_\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010'2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00102\u0006\u0010:\u001a\u000209H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b=\u00103J\u000f\u0010>\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u00105J!\u0010@\u001a\u00020\t2\b\u0010?\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H$¢\u0006\u0004\bB\u0010CR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010TR\"\u0010\u0014\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bW\u0010ZR\u0014\u0010]\u001a\u00020\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Lcom/facebook/imagepipeline/producers/q$d;", "Lcom/facebook/imagepipeline/producers/u;", "LO5/j;", "LP4/a;", "LO5/e;", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "", "decodeCancellationEnabled", "", "maxBitmapDimension", "<init>", "(Lcom/facebook/imagepipeline/producers/q;Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;ZI)V", "encodedImage", "Lqc/E;", "F", "(LO5/j;)V", "status", "lastScheduledScanNumber", "v", "(LO5/j;II)V", "length", "LO5/o;", "quality", "D", "(LO5/j;ILO5/o;)LO5/e;", "image", "H", "(LO5/j;LO5/e;I)V", "", "queueTime", "isFinal", "", "imageFormatName", "encodedImageSize", "requestImageSize", "sampleSize", "", "w", "(LO5/e;JLO5/o;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "shouldFinish", "E", "(Z)V", "decodedImage", "C", "(LO5/e;I)V", "", "t", "B", "(Ljava/lang/Throwable;)V", "A", "()V", "newResult", "G", "(LO5/j;I)V", "", ReactProgressBarViewManager.PROP_PROGRESS, "j", "(F)V", "h", "g", "ref", "J", "(LO5/j;I)Z", "x", "(LO5/j;)I", "c", "Lcom/facebook/imagepipeline/producers/f0;", "d", "Ljava/lang/String;", "TAG", "Lcom/facebook/imagepipeline/producers/h0;", "e", "Lcom/facebook/imagepipeline/producers/h0;", "producerListener", "LJ5/c;", "f", "LJ5/c;", "imageDecodeOptions", "Z", "isFinished", "Lcom/facebook/imagepipeline/producers/H;", "Lcom/facebook/imagepipeline/producers/H;", "jobScheduler", "i", "I", "y", "()I", "(I)V", "z", "()LO5/o;", "qualityInfo", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    abstract class d extends AbstractC1888u<O5.j, P4.a<O5.e>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final f0 producerContext;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final String TAG;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final h0 producerListener;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final J5.c imageDecodeOptions;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean isFinished;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final H jobScheduler;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private int lastScheduledScanNumber;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C1885q f24060j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q$d$a */
        /* JADX INFO: compiled from: DecodeProducer.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/facebook/imagepipeline/producers/q$d$a", "Lcom/facebook/imagepipeline/producers/f;", "Lqc/E;", "b", "()V", "a", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a extends C1874f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f24062b;

            a(boolean z10) {
                this.f24062b = z10;
            }

            @Override // com.facebook.imagepipeline.producers.g0
            public void a() {
                if (this.f24062b) {
                    d.this.A();
                }
            }

            @Override // com.facebook.imagepipeline.producers.C1874f, com.facebook.imagepipeline.producers.g0
            public void b() {
                if (d.this.producerContext.m0()) {
                    d.this.jobScheduler.h();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final C1885q c1885q, InterfaceC1882n<P4.a<O5.e>> consumer, f0 producerContext, boolean z10, final int i10) {
            super(consumer);
            kotlin.jvm.internal.l.g(consumer, "consumer");
            kotlin.jvm.internal.l.g(producerContext, "producerContext");
            this.f24060j = c1885q;
            this.producerContext = producerContext;
            this.TAG = "ProgressiveDecoder";
            this.producerListener = producerContext.j0();
            J5.c cVarH = producerContext.p().h();
            kotlin.jvm.internal.l.f(cVarH, "getImageDecodeOptions(...)");
            this.imageDecodeOptions = cVarH;
            this.jobScheduler = new H(c1885q.getExecutor(), new H.d() { // from class: com.facebook.imagepipeline.producers.r
                @Override // com.facebook.imagepipeline.producers.H.d
                public final void a(O5.j jVar, int i11) {
                    C1885q.d.r(this.f24063a, c1885q, i10, jVar, i11);
                }
            }, cVarH.f4202a);
            producerContext.t(new a(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void A() {
            E(true);
            p().b();
        }

        private final void B(Throwable t10) {
            E(true);
            p().a(t10);
        }

        private final void C(O5.e decodedImage, int status) {
            P4.a<O5.e> aVarB = this.f24060j.getCloseableReferenceFactory().b(decodedImage);
            try {
                E(AbstractC1871c.e(status));
                p().d(aVarB, status);
            } finally {
                P4.a.i0(aVarB);
            }
        }

        private final O5.e D(O5.j encodedImage, int length, O5.o quality) {
            boolean z10 = this.f24060j.getReclaimMemoryRunnable() != null && this.f24060j.i().get().booleanValue();
            try {
                return this.f24060j.getImageDecoder().a(encodedImage, length, quality, this.imageDecodeOptions);
            } catch (OutOfMemoryError e10) {
                if (!z10) {
                    throw e10;
                }
                Runnable reclaimMemoryRunnable = this.f24060j.getReclaimMemoryRunnable();
                if (reclaimMemoryRunnable != null) {
                    reclaimMemoryRunnable.run();
                }
                System.gc();
                return this.f24060j.getImageDecoder().a(encodedImage, length, quality, this.imageDecodeOptions);
            }
        }

        private final void E(boolean shouldFinish) {
            synchronized (this) {
                if (shouldFinish) {
                    if (!this.isFinished) {
                        p().c(1.0f);
                        this.isFinished = true;
                        p262qc.E e10 = p262qc.E.f45250a;
                        this.jobScheduler.c();
                    }
                }
            }
        }

        private final void F(O5.j encodedImage) {
            if (encodedImage.T() != B5.b.JPEG) {
                return;
            }
            encodedImage.M1(W5.a.c(encodedImage, Z5.c.h(this.imageDecodeOptions.f4209h), 104857600));
        }

        private final void H(O5.j encodedImage, O5.e image, int lastScheduledScanNumber) {
            this.producerContext.e0("encoded_width", Integer.valueOf(encodedImage.getWidth()));
            this.producerContext.e0("encoded_height", Integer.valueOf(encodedImage.getHeight()));
            this.producerContext.e0("encoded_size", Integer.valueOf(encodedImage.j0()));
            this.producerContext.e0("image_color_space", encodedImage.I());
            if (image instanceof O5.d) {
                this.producerContext.e0("bitmap_config", String.valueOf(((O5.d) image).S0().getConfig()));
            }
            if (image != null) {
                image.I(this.producerContext.getExtras());
            }
            this.producerContext.e0("last_scan_num", Integer.valueOf(lastScheduledScanNumber));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(d this$0, C1885q this$1, int i10, O5.j jVar, int i11) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            kotlin.jvm.internal.l.g(this$1, "this$1");
            if (jVar != null) {
                U5.b bVarP = this$0.producerContext.p();
                this$0.producerContext.e0("image_format", jVar.T().getName());
                Uri uriV = bVarP.v();
                jVar.N1(uriV != null ? uriV.toString() : null);
                EnumC0787n enumC0787nG = bVarP.g();
                if (enumC0787nG == null) {
                    enumC0787nG = this$1.getDownsampleMode();
                }
                boolean zN = AbstractC1871c.n(i11, 16);
                if ((enumC0787nG == EnumC0787n.ALWAYS || (enumC0787nG == EnumC0787n.AUTO && !zN)) && (this$1.getDownsampleEnabledForNetwork() || !T4.f.o(bVarP.v()))) {
                    J5.g gVarT = bVarP.t();
                    kotlin.jvm.internal.l.f(gVarT, "getRotationOptions(...)");
                    jVar.M1(W5.a.b(gVarT, bVarP.r(), jVar, i10));
                }
                if (this$0.producerContext.A().getExperiments().getDownsampleIfLargeBitmap()) {
                    this$0.F(jVar);
                }
                this$0.v(jVar, i11, this$0.lastScheduledScanNumber);
            }
        }

        private final void v(O5.j encodedImage, int status, int lastScheduledScanNumber) {
            String str;
            O5.e eVar;
            int i10 = status;
            if ((encodedImage.T() != B5.b.JPEG && AbstractC1871c.f(status)) || this.isFinished || !O5.j.Y0(encodedImage)) {
                return;
            }
            if (kotlin.jvm.internal.l.c(encodedImage.T(), B5.b.GIF) && C1885q.INSTANCE.b(encodedImage, this.imageDecodeOptions)) {
                IllegalStateException illegalStateException = new IllegalStateException("Image is too big to attempt decoding: w = " + encodedImage.getWidth() + ", h = " + encodedImage.getHeight() + ", pixel config = " + this.imageDecodeOptions.f4209h + ", max bitmap size = 104857600");
                this.producerListener.k(this.producerContext, "DecodeProducer", illegalStateException, null);
                B(illegalStateException);
                return;
            }
            B5.c cVarT = encodedImage.T();
            kotlin.jvm.internal.l.f(cVarT, "getImageFormat(...)");
            String name = cVarT.getName();
            String str2 = name == null ? "unknown" : name;
            String str3 = encodedImage.getWidth() + "x" + encodedImage.getHeight();
            String strValueOf = String.valueOf(encodedImage.i0());
            boolean zE = AbstractC1871c.e(status);
            boolean z10 = zE && !AbstractC1871c.n(i10, 8);
            boolean zN = AbstractC1871c.n(i10, 4);
            J5.f fVarR = this.producerContext.p().r();
            if (fVarR != null) {
                str = fVarR.com.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String + "x" + fVarR.com.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String;
            } else {
                str = "unknown";
            }
            try {
                long jF = this.jobScheduler.f();
                String string = this.producerContext.p().v().toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                int iJ0 = (z10 || zN) ? encodedImage.j0() : x(encodedImage);
                O5.o oVarZ = (z10 || zN) ? O5.n.f6611d : z();
                this.producerListener.e(this.producerContext, "DecodeProducer");
                try {
                    try {
                        kotlin.jvm.internal.l.d(oVarZ);
                        O5.e eVarD = D(encodedImage, iJ0, oVarZ);
                        try {
                            if (encodedImage.i0() != 1) {
                                i10 |= 16;
                            }
                            this.producerListener.j(this.producerContext, "DecodeProducer", w(eVarD, jF, oVarZ, zE, str2, str3, str, strValueOf));
                            H(encodedImage, eVarD, lastScheduledScanNumber);
                            C(eVarD, i10);
                        } catch (Exception e10) {
                            e = e10;
                            eVar = eVarD;
                            kotlin.jvm.internal.l.d(oVarZ);
                            this.producerListener.k(this.producerContext, "DecodeProducer", e, w(eVar, jF, oVarZ, zE, str2, str3, str, strValueOf));
                            B(e);
                        }
                    } catch (M5.a e11) {
                        O5.j encodedImage2 = e11.getEncodedImage();
                        M4.a.L(this.TAG, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e11.getMessage(), string, encodedImage2.S(10), Integer.valueOf(encodedImage2.j0()));
                        throw e11;
                    }
                } catch (Exception e12) {
                    e = e12;
                    eVar = null;
                }
            } finally {
                O5.j.p(encodedImage);
            }
        }

        private final Map<String, String> w(O5.e image, long queueTime, O5.o quality, boolean isFinal, String imageFormatName, String encodedImageSize, String requestImageSize, String sampleSize) {
            Map<String, Object> extras;
            Object obj;
            String string = null;
            if (!this.producerListener.g(this.producerContext, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(queueTime);
            String strValueOf2 = String.valueOf(quality.b());
            String strValueOf3 = String.valueOf(isFinal);
            if (image != null && (extras = image.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            String str = string;
            if (!(image instanceof O5.f)) {
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", encodedImageSize);
                map.put("imageFormat", imageFormatName);
                map.put("requestedImageSize", requestImageSize);
                map.put("sampleSize", sampleSize);
                if (str != null) {
                    map.put("non_fatal_decode_error", str);
                }
                return L4.g.a(map);
            }
            Bitmap bitmapS0 = ((O5.f) image).S0();
            kotlin.jvm.internal.l.f(bitmapS0, "getUnderlyingBitmap(...)");
            String str2 = bitmapS0.getWidth() + "x" + bitmapS0.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str2);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", encodedImageSize);
            map2.put("imageFormat", imageFormatName);
            map2.put("requestedImageSize", requestImageSize);
            map2.put("sampleSize", sampleSize);
            int byteCount = bitmapS0.getByteCount();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(byteCount);
            map2.put("byteCount", sb2.toString());
            if (str != null) {
                map2.put("non_fatal_decode_error", str);
            }
            return L4.g.a(map2);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void i(O5.j newResult, int status) {
            if (!V5.b.d()) {
                boolean zE = AbstractC1871c.e(status);
                if (zE) {
                    if (newResult == null) {
                        boolean zC = kotlin.jvm.internal.l.c(this.producerContext.T("cached_value_found"), Boolean.TRUE);
                        if (!this.producerContext.A().getExperiments().getCancelDecodeOnCacheMiss() || this.producerContext.v0() == U5.b.c.FULL_FETCH || zC) {
                            B(new T4.a("Encoded image is null."));
                            return;
                        }
                    } else if (!newResult.V0()) {
                        B(new T4.a("Encoded image is not valid."));
                        return;
                    }
                }
                if (J(newResult, status)) {
                    boolean zN = AbstractC1871c.n(status, 4);
                    if (zE || zN || this.producerContext.m0()) {
                        this.jobScheduler.h();
                        return;
                    }
                    return;
                }
                return;
            }
            V5.b.a("DecodeProducer#onNewResultImpl");
            try {
                boolean zE2 = AbstractC1871c.e(status);
                if (zE2) {
                    if (newResult == null) {
                        boolean zC2 = kotlin.jvm.internal.l.c(this.producerContext.T("cached_value_found"), Boolean.TRUE);
                        if (this.producerContext.A().getExperiments().getCancelDecodeOnCacheMiss()) {
                            if (this.producerContext.v0() != U5.b.c.FULL_FETCH) {
                                if (zC2) {
                                }
                            }
                        }
                        B(new T4.a("Encoded image is null."));
                        return;
                    }
                    if (!newResult.V0()) {
                        B(new T4.a("Encoded image is not valid."));
                        return;
                    }
                }
                if (J(newResult, status)) {
                    boolean zN2 = AbstractC1871c.n(status, 4);
                    if (zE2 || zN2 || this.producerContext.m0()) {
                        this.jobScheduler.h();
                    }
                    p262qc.E e10 = p262qc.E.f45250a;
                }
            } finally {
                V5.b.b();
            }
        }

        protected final void I(int i10) {
            this.lastScheduledScanNumber = i10;
        }

        protected boolean J(O5.j ref, int status) {
            return this.jobScheduler.k(ref, status);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        public void g() {
            A();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        public void h(Throwable t10) {
            kotlin.jvm.internal.l.g(t10, "t");
            B(t10);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void j(float progress) {
            super.j(progress * 0.99f);
        }

        protected abstract int x(O5.j encodedImage);

        /* JADX INFO: renamed from: y, reason: from getter */
        protected final int getLastScheduledScanNumber() {
            return this.lastScheduledScanNumber;
        }

        protected abstract O5.o z();
    }

    public C1885q(O4.a byteArrayPool, Executor executor, M5.c imageDecoder, M5.f progressiveJpegConfig, EnumC0787n downsampleMode, boolean z10, boolean z11, e0<O5.j> inputProducer, int i10, C0774a closeableReferenceFactory, Runnable runnable, L4.n<Boolean> recoverFromDecoderOOM) {
        kotlin.jvm.internal.l.g(byteArrayPool, "byteArrayPool");
        kotlin.jvm.internal.l.g(executor, "executor");
        kotlin.jvm.internal.l.g(imageDecoder, "imageDecoder");
        kotlin.jvm.internal.l.g(progressiveJpegConfig, "progressiveJpegConfig");
        kotlin.jvm.internal.l.g(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.l.g(inputProducer, "inputProducer");
        kotlin.jvm.internal.l.g(closeableReferenceFactory, "closeableReferenceFactory");
        kotlin.jvm.internal.l.g(recoverFromDecoderOOM, "recoverFromDecoderOOM");
        this.byteArrayPool = byteArrayPool;
        this.executor = executor;
        this.imageDecoder = imageDecoder;
        this.progressiveJpegConfig = progressiveJpegConfig;
        this.downsampleMode = downsampleMode;
        this.downsampleEnabledForNetwork = z10;
        this.decodeCancellationEnabled = z11;
        this.inputProducer = inputProducer;
        this.maxBitmapDimension = i10;
        this.closeableReferenceFactory = closeableReferenceFactory;
        this.reclaimMemoryRunnable = runnable;
        this.recoverFromDecoderOOM = recoverFromDecoderOOM;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> consumer, f0 context) {
        kotlin.jvm.internal.l.g(consumer, "consumer");
        kotlin.jvm.internal.l.g(context, "context");
        if (!V5.b.d()) {
            U5.b bVarP = context.p();
            this.inputProducer.b((T4.f.o(bVarP.v()) || U5.c.s(bVarP.v())) ? new c(this, consumer, context, new M5.g(this.byteArrayPool), this.progressiveJpegConfig, this.decodeCancellationEnabled, this.maxBitmapDimension) : new b(this, consumer, context, this.decodeCancellationEnabled, this.maxBitmapDimension), context);
            return;
        }
        V5.b.a("DecodeProducer#produceResults");
        try {
            U5.b bVarP2 = context.p();
            this.inputProducer.b((T4.f.o(bVarP2.v()) || U5.c.s(bVarP2.v())) ? new c(this, consumer, context, new M5.g(this.byteArrayPool), this.progressiveJpegConfig, this.decodeCancellationEnabled, this.maxBitmapDimension) : new b(this, consumer, context, this.decodeCancellationEnabled, this.maxBitmapDimension), context);
            p262qc.E e10 = p262qc.E.f45250a;
        } finally {
            V5.b.b();
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C0774a getCloseableReferenceFactory() {
        return this.closeableReferenceFactory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getDownsampleEnabledForNetwork() {
        return this.downsampleEnabledForNetwork;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final EnumC0787n getDownsampleMode() {
        return this.downsampleMode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final M5.c getImageDecoder() {
        return this.imageDecoder;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Runnable getReclaimMemoryRunnable() {
        return this.reclaimMemoryRunnable;
    }

    public final L4.n<Boolean> i() {
        return this.recoverFromDecoderOOM;
    }
}
