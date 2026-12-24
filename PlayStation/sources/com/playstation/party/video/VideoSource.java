package com.playstation.party.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.playstation.party.video.VideoSource;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p262qc.E;
import p382yc.a;

/* JADX INFO: compiled from: VideoSource.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 H2\u00020\u0001:\u0002IHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010 \u001a\u00020\u001a2\n\u0010\u0019\u001a\u00060\u001ej\u0002`\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0010J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\u0003J-\u0010,\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020\u001a2\u0006\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u0006¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u001a¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0004¢\u0006\u0004\b7\u0010\u0003R\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010CR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00108¨\u0006J"}, d2 = {"Lcom/playstation/party/video/VideoSource;", "", "<init>", "()V", "Lqc/E;", "updateBaseRenderTimestampNs", "", "presentationTimeUs", "decideRenderTimestampNs", "(J)J", "Landroid/view/Surface;", "s", "setSurface", "(Landroid/view/Surface;)V", "ptr", "nativeUpdateSurface", "(J)V", "callNativeUpdateSurface", "nativeResume", "callNativeResume", "nativePause", "callNativePause", "nativeOnFirstFrameRendered", "callNativeOnFirstFrameRendered", "Landroid/media/MediaCodec$CodecException;", "e", "", "parseCodecException", "(Landroid/media/MediaCodec$CodecException;)I", "handleCodecException", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "handleIllegalStateException", "(Ljava/lang/IllegalStateException;)I", "nativePtr", "setNativePtr", "onUpdateSurface", "onResume", "onPause", Snapshot.WIDTH, Snapshot.HEIGHT, "Ljava/nio/ByteBuffer;", "sps", "pps", "start", "(IILjava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", "", "stop", "()Z", "buffer", "timestampUs", "feedFrame", "(Ljava/nio/ByteBuffer;J)I", "render", "()I", "release", "J", "", "mimeType", "Ljava/lang/String;", "Landroid/media/MediaCodec;", "codec", "Landroid/media/MediaCodec;", "Landroid/media/MediaFormat;", "outputFormat", "Landroid/media/MediaFormat;", "started", "Z", "surface", "Landroid/view/Surface;", "useLegacyCodecRecovery", "baseRenderTimestampNs", "Companion", "ErrorCode", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private long baseRenderTimestampNs;
    private final MediaCodec codec;
    private long nativePtr;
    private MediaFormat outputFormat;
    private boolean started;
    private Surface surface;
    private final String mimeType = "video/avc";
    private final boolean useLegacyCodecRecovery = INSTANCE.needsLegacyCodecRecovery$sie_ps_mobile_rn_party_core_productionRelease(Build.VERSION.SDK_INT);

    /* JADX INFO: compiled from: VideoSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/playstation/party/video/VideoSource$Companion;", "", "<init>", "()V", "needsLegacyCodecRecovery", "", "sdkInt", "", "needsLegacyCodecRecovery$sie_ps_mobile_rn_party_core_productionRelease", "classifyIllegalStateException", "Lcom/playstation/party/video/VideoSource$ErrorCode;", "started", "hasSurface", "classifyIllegalStateException$sie_ps_mobile_rn_party_core_productionRelease", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ErrorCode classifyIllegalStateException$sie_ps_mobile_rn_party_core_productionRelease(boolean started, boolean hasSurface) {
            return (started && hasSurface) ? ErrorCode.RECOVERABLE : ErrorCode.SUCCESS;
        }

        public final boolean needsLegacyCodecRecovery$sie_ps_mobile_rn_party_core_productionRelease(int sdkInt) {
            return sdkInt <= 34;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VideoSource.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/playstation/party/video/VideoSource$ErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SUCCESS", "TRANSIENT", "RECOVERABLE", "FATAL", "Companion", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ErrorCode {
        SUCCESS(0),
        TRANSIENT(-1),
        RECOVERABLE(-2),
        FATAL(-3);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: VideoSource.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/playstation/party/video/VideoSource$ErrorCode$Companion;", "", "<init>", "()V", "success", "", "transient", "recoverable", "fatal", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int fatal() {
                return ErrorCode.FATAL.getValue();
            }

            public final int recoverable() {
                return ErrorCode.RECOVERABLE.getValue();
            }

            public final int success() {
                return ErrorCode.SUCCESS.getValue();
            }

            /* JADX INFO: renamed from: transient, reason: not valid java name */
            public final int m47transient() {
                return ErrorCode.TRANSIENT.getValue();
            }

            private Companion() {
            }
        }

        ErrorCode(int i10) {
            this.value = i10;
        }

        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public VideoSource() throws IOException {
        C3028c c3028c = C3028c.f40820a;
        c3028c.a("init");
        SurfaceManagerImpl surfaceManagerImpl = SurfaceManagerImpl.f29503a;
        surfaceManagerImpl.d(new Function1() { // from class: sa.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoSource._init_$lambda$0(this.f46220q, (Surface) obj);
            }
        });
        this.surface = surfaceManagerImpl.b();
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("video/avc");
        this.codec = mediaCodecCreateDecoderByType;
        c3028c.a("Codec name: " + mediaCodecCreateDecoderByType.getCodecInfo().getName());
        String[] supportedTypes = mediaCodecCreateDecoderByType.getCodecInfo().getSupportedTypes();
        l.f(supportedTypes, "getSupportedTypes(...)");
        for (String str : supportedTypes) {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = this.codec.getCodecInfo().getCapabilitiesForType(str);
            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("adaptive-playback");
            C3028c c3028c2 = C3028c.f40820a;
            c3028c2.a("AdaptivePlayback: " + zIsFeatureSupported);
            c3028c2.a("Support  360p:" + capabilitiesForType.getVideoCapabilities().isSizeSupported(640, 360));
            c3028c2.a("Support  480p:" + capabilitiesForType.getVideoCapabilities().isSizeSupported(720, 480));
            c3028c2.a("Support  720p:" + capabilitiesForType.getVideoCapabilities().isSizeSupported(1280, 720));
            c3028c2.a("Support 1080p:" + capabilitiesForType.getVideoCapabilities().isSizeSupported(1920, 1080));
            c3028c2.a("Support 2160p:" + capabilitiesForType.getVideoCapabilities().isSizeSupported(3840, 2160));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E _init_$lambda$0(VideoSource videoSource, Surface surface) {
        videoSource.setSurface(surface);
        return E.f45250a;
    }

    private final void callNativeOnFirstFrameRendered() {
        nativeOnFirstFrameRendered(this.nativePtr);
    }

    private final void callNativePause() {
        nativePause(this.nativePtr);
    }

    private final void callNativeResume() {
        nativeResume(this.nativePtr);
    }

    private final void callNativeUpdateSurface() {
        nativeUpdateSurface(this.nativePtr);
    }

    private final long decideRenderTimestampNs(long presentationTimeUs) {
        return this.baseRenderTimestampNs + TimeUnit.MICROSECONDS.toNanos(presentationTimeUs);
    }

    private final int handleCodecException(MediaCodec.CodecException e10) {
        if (!this.useLegacyCodecRecovery) {
            C3028c.f40820a.a(e10);
            return ErrorCode.INSTANCE.success();
        }
        C3028c.f40820a.j(e10 + ", isRecoverable: " + e10.isRecoverable() + ", isTransient: " + e10.isTransient() + ", errorCode: " + e10.getErrorCode());
        return parseCodecException(e10);
    }

    private final int handleIllegalStateException(IllegalStateException e10) {
        C3028c.f40820a.a(e10);
        if (this.useLegacyCodecRecovery) {
            return INSTANCE.classifyIllegalStateException$sie_ps_mobile_rn_party_core_productionRelease(this.started, this.surface != null).getValue();
        }
        return ErrorCode.INSTANCE.success();
    }

    private final native void nativeOnFirstFrameRendered(long ptr);

    private final native void nativePause(long ptr);

    private final native void nativeResume(long ptr);

    private final native void nativeUpdateSurface(long ptr);

    private final int parseCodecException(MediaCodec.CodecException e10) {
        if (e10.isTransient()) {
            return ErrorCode.INSTANCE.m47transient();
        }
        return e10.isRecoverable() ? ErrorCode.INSTANCE.recoverable() : ErrorCode.INSTANCE.fatal();
    }

    private final void setSurface(Surface s10) {
        C3028c.f40820a.a("Surface changed");
        Surface surface = this.surface;
        boolean z10 = this.useLegacyCodecRecovery;
        if (z10 && surface == s10) {
            return;
        }
        this.surface = s10;
        if (surface != null) {
            if (s10 == null || z10) {
                callNativePause();
            } else {
                callNativeUpdateSurface();
            }
            if (!this.useLegacyCodecRecovery) {
                return;
            }
        }
        if (this.surface != null) {
            callNativeResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5(VideoSource videoSource, MediaCodec codec, long j10, long j11) {
        l.g(codec, "codec");
        codec.setOnFrameRenderedListener(null, null);
        videoSource.callNativeOnFirstFrameRendered();
    }

    private final void updateBaseRenderTimestampNs() {
        this.baseRenderTimestampNs = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(100L);
    }

    public final int feedFrame(ByteBuffer buffer, long timestampUs) {
        l.g(buffer, "buffer");
        try {
            buffer.order(ByteOrder.nativeOrder());
            int iDequeueInputBuffer = this.codec.dequeueInputBuffer(60000L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.codec.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer != null) {
                    inputBuffer.put(buffer);
                }
                this.codec.queueInputBuffer(iDequeueInputBuffer, 0, buffer.capacity(), timestampUs, 0);
            }
            return ErrorCode.INSTANCE.success();
        } catch (MediaCodec.CodecException e10) {
            return handleCodecException(e10);
        } catch (IllegalStateException e11) {
            return handleIllegalStateException(e11);
        } catch (Exception e12) {
            C3028c.f40820a.d(e12);
            return ErrorCode.INSTANCE.fatal();
        }
    }

    public final void onPause() {
        C3028c.f40820a.a("Paused");
    }

    public final void onResume() {
        C3028c.f40820a.a("Resumed");
    }

    public final void onUpdateSurface() {
        Surface surface;
        if (this.started && (surface = this.surface) != null) {
            this.codec.setOutputSurface(surface);
            C3028c.f40820a.a("Surface updated");
        }
    }

    public final void release() {
        C3028c.f40820a.a("release");
        stop();
        this.codec.release();
        SurfaceManagerImpl.f29503a.d(null);
        this.nativePtr = 0L;
    }

    public final int render() {
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, 30000L);
            if (iDequeueOutputBuffer >= 0) {
                this.codec.releaseOutputBuffer(iDequeueOutputBuffer, decideRenderTimestampNs(bufferInfo.presentationTimeUs));
            } else if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.codec.getOutputFormat();
                this.outputFormat = outputFormat;
                C3028c.f40820a.a("Output format changed: " + outputFormat);
            } else if (iDequeueOutputBuffer != -1) {
                C3028c.f40820a.a("Unexpected info code: " + iDequeueOutputBuffer);
            }
            return ErrorCode.INSTANCE.success();
        } catch (MediaCodec.CodecException e10) {
            return handleCodecException(e10);
        } catch (IllegalStateException e11) {
            return handleIllegalStateException(e11);
        } catch (Exception e12) {
            C3028c.f40820a.d(e12);
            return ErrorCode.INSTANCE.fatal();
        }
    }

    public final void setNativePtr(long nativePtr) {
        this.nativePtr = nativePtr;
    }

    public final int start(int width, int height, ByteBuffer sps, ByteBuffer pps) {
        l.g(sps, "sps");
        l.g(pps, "pps");
        C3028c c3028c = C3028c.f40820a;
        c3028c.a("start: " + width + " x " + height);
        if (this.started) {
            c3028c.a("Already started");
            return ErrorCode.INSTANCE.success();
        }
        if (this.surface == null) {
            c3028c.a("No valid surface to render");
            return ErrorCode.INSTANCE.success();
        }
        sps.order(ByteOrder.nativeOrder());
        pps.order(ByteOrder.nativeOrder());
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.mimeType, width, height);
        mediaFormatCreateVideoFormat.setByteBuffer("csd-0", sps);
        mediaFormatCreateVideoFormat.setByteBuffer("csd-1", pps);
        c3028c.a("Input format: " + mediaFormatCreateVideoFormat);
        l.f(mediaFormatCreateVideoFormat, "apply(...)");
        this.codec.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: sa.g
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                VideoSource.start$lambda$5(this.f46221a, mediaCodec, j10, j11);
            }
        }, null);
        try {
            this.codec.configure(mediaFormatCreateVideoFormat, this.surface, (MediaCrypto) null, 0);
            MediaFormat outputFormat = this.codec.getOutputFormat();
            this.outputFormat = outputFormat;
            c3028c.a("Initial output format: " + outputFormat);
            this.codec.start();
            this.started = true;
            updateBaseRenderTimestampNs();
            return ErrorCode.INSTANCE.success();
        } catch (Exception e10) {
            C3028c.f40820a.d(e10);
            return ErrorCode.INSTANCE.fatal();
        }
    }

    public final boolean stop() {
        C3028c c3028c = C3028c.f40820a;
        c3028c.a("stop");
        boolean z10 = false;
        if (!this.started) {
            c3028c.a("Not started");
            return false;
        }
        try {
            this.codec.stop();
            this.started = false;
            return true;
        } catch (Exception e10) {
            C3028c.f40820a.d(e10);
            if (!this.useLegacyCodecRecovery) {
                return false;
            }
            try {
                this.codec.reset();
                this.started = false;
                z10 = true;
            } catch (Exception e11) {
                C3028c.f40820a.d(e11);
            }
            return z10;
        }
    }
}
