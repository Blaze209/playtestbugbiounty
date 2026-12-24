package com.mrousavy.camera.react;

import V9.C1146j;
import V9.CameraConfiguration;
import V9.CodeScannerFrame;
import X9.CameraDeviceFormat;
import X9.CodeScannerOptions;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import com.mrousavy.camera.frameprocessors.Frame;
import com.mrousavy.camera.frameprocessors.FrameProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InterfaceC2923g;
import p017ae.C1300c0;
import p017ae.C1311i;
import p017ae.M;
import p017ae.N;
import p262qc.E;
import p262qc.InterfaceC3140c;
import p354x.r0;

/* JADX INFO: compiled from: CameraView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0081\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b'\u0010%J%\u0010-\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010A\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010E\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R\"\u0010I\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010<\u001a\u0004\bG\u0010>\"\u0004\bH\u0010@R\"\u0010M\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010<\u001a\u0004\bK\u0010>\"\u0004\bL\u0010@R\"\u0010Q\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010<\u001a\u0004\bO\u0010>\"\u0004\bP\u0010@R\"\u0010U\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010<\u001a\u0004\bS\u0010>\"\u0004\bT\u0010@R\"\u0010Y\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010<\u001a\u0004\bW\u0010>\"\u0004\bX\u0010@R\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010e\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010<\u001a\u0004\bc\u0010>\"\u0004\bd\u0010@R*\u0010j\u001a\u00020;2\u0006\u0010f\u001a\u00020;8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010<\u001a\u0004\bh\u0010>\"\u0004\bi\u0010@R$\u0010r\u001a\u0004\u0018\u00010k8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010z\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR$\u0010~\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010u\u001a\u0004\b|\u0010w\"\u0004\b}\u0010yR+\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R&\u0010\u008a\u0001\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010<\u001a\u0005\b\u0088\u0001\u0010>\"\u0005\b\u0089\u0001\u0010@R&\u0010\u008e\u0001\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010<\u001a\u0005\b\u008c\u0001\u0010>\"\u0005\b\u008d\u0001\u0010@R+\u0010\u0095\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R+\u0010\u0099\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0090\u0001\u001a\u0006\b\u0097\u0001\u0010\u0092\u0001\"\u0006\b\u0098\u0001\u0010\u0094\u0001R*\u0010¡\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R&\u0010¥\u0001\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010<\u001a\u0005\b£\u0001\u0010>\"\u0005\b¤\u0001\u0010@R%\u0010¨\u0001\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b¦\u0001\u0010<\u001a\u0004\b4\u0010>\"\u0005\b§\u0001\u0010@R*\u0010°\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R)\u0010·\u0001\u001a\u00030±\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b²\u0001\u0010t\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R'\u0010¼\u0001\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¸\u0001\u0010g\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0005\b»\u0001\u00102R)\u0010#\u001a\u00030½\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R3\u0010Ë\u0001\u001a\u00030Ä\u00012\u0007\u0010f\u001a\u00030Ä\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R.\u0010Ï\u0001\u001a\u00020;2\u0006\u0010f\u001a\u00020;8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010<\u001a\u0005\bÍ\u0001\u0010>\"\u0005\bÎ\u0001\u0010@R3\u0010×\u0001\u001a\u00030Ð\u00012\u0007\u0010f\u001a\u00030Ð\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R,\u0010ß\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010á\u0001\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bà\u0001\u0010<R\u0018\u0010å\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R \u0010ë\u0001\u001a\u00030æ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001R,\u0010ó\u0001\u001a\u0005\u0018\u00010ì\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R*\u0010ù\u0001\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0005\bö\u0001\u0010\u000e\"\u0006\b÷\u0001\u0010ø\u0001R\u001a\u0010ü\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010\u008b\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001¨\u0006\u0082\u0002"}, d2 = {"Lcom/mrousavy/camera/react/o;", "Landroid/widget/FrameLayout;", "LV9/j$b;", "Lcom/mrousavy/camera/react/z$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqc/E;", "u", "()V", "t", "Le0/m;", "n", "()Le0/m;", "onAttachedToWindow", "onDetachedFromWindow", "p", "s", "Lcom/mrousavy/camera/frameprocessors/Frame;", "frame", "h", "(Lcom/mrousavy/camera/frameprocessors/Frame;)V", "", "error", "onError", "(Ljava/lang/Throwable;)V", "a", "g", "d", "LX9/r;", "type", "i", "(LX9/r;)V", "LX9/i;", "outputOrientation", "b", "(LX9/i;)V", "previewOrientation", "c", "", "LM9/a;", "codes", "LV9/x;", "scannerFrame", "f", "(Ljava/util/List;LV9/x;)V", "", "averageFps", "e", "(D)V", "", "q", "Ljava/lang/String;", "getCameraId", "()Ljava/lang/String;", "setCameraId", "(Ljava/lang/String;)V", "cameraId", "", "Z", "getEnableDepthData", "()Z", "setEnableDepthData", "(Z)V", "enableDepthData", "v", "getEnablePortraitEffectsMatteDelivery", "setEnablePortraitEffectsMatteDelivery", "enablePortraitEffectsMatteDelivery", "w", "r", "setMirrored", "isMirrored", "x", "getPhoto", "setPhoto", "photo", "y", "getVideo", "setVideo", "video", "z", "getAudio", "setAudio", "audio", "A", "getEnableFrameProcessor", "setEnableFrameProcessor", "enableFrameProcessor", "LX9/l;", "B", "LX9/l;", "getPixelFormat", "()LX9/l;", "setPixelFormat", "(LX9/l;)V", "pixelFormat", "C", "getEnableLocation", "setEnableLocation", "enableLocation", "value", "D", "getPreview", "setPreview", "preview", "LX9/b;", "E", "LX9/b;", "getFormat", "()LX9/b;", "setFormat", "(LX9/b;)V", "format", "", "F", "Ljava/lang/Integer;", "getMinFps", "()Ljava/lang/Integer;", "setMinFps", "(Ljava/lang/Integer;)V", "minFps", "G", "getMaxFps", "setMaxFps", "maxFps", "LX9/y;", "H", "LX9/y;", "getVideoStabilizationMode", "()LX9/y;", "setVideoStabilizationMode", "(LX9/y;)V", "videoStabilizationMode", "I", "getVideoHdr", "setVideoHdr", "videoHdr", "J", "getPhotoHdr", "setPhotoHdr", "photoHdr", "K", "Ljava/lang/Double;", "getVideoBitRateOverride", "()Ljava/lang/Double;", "setVideoBitRateOverride", "(Ljava/lang/Double;)V", "videoBitRateOverride", "L", "getVideoBitRateMultiplier", "setVideoBitRateMultiplier", "videoBitRateMultiplier", "LX9/o;", "M", "LX9/o;", "getPhotoQualityBalance", "()LX9/o;", "setPhotoQualityBalance", "(LX9/o;)V", "photoQualityBalance", "N", "getLowLightBoost", "setLowLightBoost", "lowLightBoost", "O", "setActive", "isActive", "LX9/u;", "P", "LX9/u;", "getTorch", "()LX9/u;", "setTorch", "(LX9/u;)V", "torch", "", "Q", "getZoom", "()F", "setZoom", "(F)V", "zoom", "R", "getExposure", "()D", "setExposure", "exposure", "LX9/j;", "S", "LX9/j;", "getOutputOrientation", "()LX9/j;", "setOutputOrientation", "(LX9/j;)V", "LX9/n;", "T", "LX9/n;", "getAndroidPreviewViewType", "()LX9/n;", "setAndroidPreviewViewType", "(LX9/n;)V", "androidPreviewViewType", "U", "getEnableZoomGesture", "setEnableZoomGesture", "enableZoomGesture", "LX9/q;", "V", "LX9/q;", "getResizeMode", "()LX9/q;", "setResizeMode", "(LX9/q;)V", "resizeMode", "LX9/c;", "W", "LX9/c;", "getCodeScannerOptions", "()LX9/c;", "setCodeScannerOptions", "(LX9/c;)V", "codeScannerOptions", "a0", "isMounted", "Lae/M;", "b0", "Lae/M;", "mainCoroutineScope", "LV9/j;", "c0", "LV9/j;", "getCameraSession$react_native_vision_camera_release", "()LV9/j;", "cameraSession", "Lcom/mrousavy/camera/frameprocessors/FrameProcessor;", "d0", "Lcom/mrousavy/camera/frameprocessors/FrameProcessor;", "getFrameProcessor$react_native_vision_camera_release", "()Lcom/mrousavy/camera/frameprocessors/FrameProcessor;", "setFrameProcessor$react_native_vision_camera_release", "(Lcom/mrousavy/camera/frameprocessors/FrameProcessor;)V", "frameProcessor", "e0", "Le0/m;", "getPreviewView$react_native_vision_camera_release", "setPreviewView$react_native_vision_camera_release", "(Le0/m;)V", "previewView", "", "f0", "currentConfigureCall", "Lcom/mrousavy/camera/react/z;", "g0", "Lcom/mrousavy/camera/react/z;", "fpsSampleCollector", "h0", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ClickableViewAccessibility", "ViewConstructor", "MissingPermission"})
public final class o extends FrameLayout implements C1146j.b, z.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private boolean enableFrameProcessor;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private X9.l pixelFormat;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean enableLocation;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private boolean preview;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private CameraDeviceFormat format;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private Integer minFps;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private Integer maxFps;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private X9.y videoStabilizationMode;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean videoHdr;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean photoHdr;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private Double videoBitRateOverride;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private Double videoBitRateMultiplier;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private X9.o photoQualityBalance;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private boolean lowLightBoost;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private boolean isActive;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private X9.u torch;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private float zoom;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private double exposure;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private X9.j outputOrientation;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private X9.n androidPreviewViewType;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private boolean enableZoomGesture;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private X9.q resizeMode;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private CodeScannerOptions codeScannerOptions;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private boolean isMounted;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    private final M mainCoroutineScope;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    private final C1146j cameraSession;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    private FrameProcessor frameProcessor;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    private p068e0.m previewView;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private long currentConfigureCall;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final z fpsSampleCollector;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String cameraId;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean enableDepthData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean enablePortraitEffectsMatteDelivery;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isMirrored;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean photo;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean video;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean audio;

    /* JADX INFO: compiled from: CameraView.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements androidx.p018lifecycle.x, InterfaceC2923g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f29303a;

        b(Function1 function) {
            kotlin.jvm.internal.l.g(function, "function");
            this.f29303a = function;
        }

        @Override // kotlin.jvm.internal.InterfaceC2923g
        public final InterfaceC3140c<?> a() {
            return this.f29303a;
        }

        @Override // androidx.p018lifecycle.x
        public final /* synthetic */ void b(Object obj) {
            this.f29303a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.p018lifecycle.x) && (obj instanceof InterfaceC2923g)) {
                return kotlin.jvm.internal.l.c(a(), ((InterfaceC2923g) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: compiled from: CameraView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraView$update$1", f = "CameraView.kt", l = {157}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29304q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f29306v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, p352wc.d<? super c> dVar) {
            super(2, dVar);
            this.f29306v = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E b(o oVar, long j10, CameraConfiguration c1137a) throws CameraConfiguration.C0141a {
            if (oVar.currentConfigureCall != j10) {
                Log.i("CameraView", "A new configure { ... } call arrived, aborting this one...");
                throw new CameraConfiguration.C0141a();
            }
            c1137a.w(oVar.getCameraId());
            p068e0.m previewView = oVar.getPreviewView();
            if (previewView != null) {
                CameraConfiguration.g.b.Companion c0144a = CameraConfiguration.g.b.INSTANCE;
                r0.c surfaceProvider = previewView.getSurfaceProvider();
                kotlin.jvm.internal.l.f(surfaceProvider, "getSurfaceProvider(...)");
                c1137a.H(c0144a.a(new CameraConfiguration.Preview(surfaceProvider)));
            } else {
                c1137a.H(CameraConfiguration.g.C0142a.INSTANCE.a());
            }
            if (oVar.getPhoto()) {
                c1137a.G(CameraConfiguration.g.b.INSTANCE.a(new CameraConfiguration.Photo(oVar.getIsMirrored(), oVar.getPhotoHdr(), oVar.getPhotoQualityBalance())));
            } else {
                c1137a.G(CameraConfiguration.g.C0142a.INSTANCE.a());
            }
            if (oVar.getVideo() || oVar.getEnableFrameProcessor()) {
                c1137a.J(CameraConfiguration.g.b.INSTANCE.a(new CameraConfiguration.Video(oVar.getIsMirrored(), oVar.getVideoHdr(), oVar.getVideoBitRateOverride(), oVar.getVideoBitRateMultiplier())));
            } else {
                c1137a.J(CameraConfiguration.g.C0142a.INSTANCE.a());
            }
            if (oVar.getEnableFrameProcessor()) {
                c1137a.C(CameraConfiguration.g.b.INSTANCE.a(new CameraConfiguration.FrameProcessor(oVar.getIsMirrored(), oVar.getPixelFormat())));
            } else {
                c1137a.C(CameraConfiguration.g.C0142a.INSTANCE.a());
            }
            if (oVar.getAudio()) {
                c1137a.v(CameraConfiguration.g.b.INSTANCE.a(new CameraConfiguration.Audio(E.f45250a)));
            } else {
                c1137a.v(CameraConfiguration.g.C0142a.INSTANCE.a());
            }
            c1137a.y(oVar.getEnableLocation() && oVar.getIsActive());
            CodeScannerOptions codeScannerOptions = oVar.getCodeScannerOptions();
            if (codeScannerOptions != null) {
                c1137a.x(CameraConfiguration.g.b.INSTANCE.a(new CameraConfiguration.CodeScanner(codeScannerOptions.a())));
            } else {
                c1137a.x(CameraConfiguration.g.C0142a.INSTANCE.a());
            }
            c1137a.F(oVar.getOutputOrientation());
            c1137a.B(oVar.getFormat());
            c1137a.E(oVar.getMinFps());
            c1137a.D(oVar.getMaxFps());
            c1137a.z(oVar.getLowLightBoost());
            c1137a.I(oVar.getTorch());
            c1137a.A(Double.valueOf(oVar.getExposure()));
            c1137a.K(oVar.getZoom());
            c1137a.u(oVar.getIsActive());
            return E.f45250a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return o.this.new c(this.f29306v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f29304q;
            if (i10 == 0) {
                p262qc.p.b(obj);
                C1146j cameraSession = o.this.getCameraSession();
                final o oVar = o.this;
                final long j10 = this.f29306v;
                Function1<? super CameraConfiguration, E> function1 = new Function1() { // from class: com.mrousavy.camera.react.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return o.c.b(oVar, j10, (CameraConfiguration) obj2);
                    }
                };
                this.f29304q = 1;
                if (cameraSession.S(function1, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(obj);
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CameraView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraView$updatePreview$1", f = "CameraView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29307q;

        d(p352wc.d<? super d> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return o.this.new d(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29307q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            if (o.this.getPreview() && o.this.getPreviewView() == null) {
                o oVar = o.this;
                oVar.setPreviewView$react_native_vision_camera_release(oVar.n());
                o oVar2 = o.this;
                oVar2.addView(oVar2.getPreviewView());
            } else if (!o.this.getPreview() && o.this.getPreviewView() != null) {
                o oVar3 = o.this;
                oVar3.removeView(oVar3.getPreviewView());
                o.this.setPreviewView$react_native_vision_camera_release(null);
            }
            p068e0.m previewView = o.this.getPreviewView();
            if (previewView != null) {
                o oVar4 = o.this;
                previewView.setImplementationMode(oVar4.getAndroidPreviewViewType().e());
                previewView.setScaleType(oVar4.getResizeMode().e());
            }
            o.this.s();
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CameraView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/mrousavy/camera/react/o$e", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", "", "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        e() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            kotlin.jvm.internal.l.g(detector, "detector");
            o oVar = o.this;
            oVar.setZoom(oVar.getZoom() * detector.getScaleFactor());
            o.this.s();
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        this.pixelFormat = X9.l.YUV;
        this.preview = true;
        this.photoQualityBalance = X9.o.SPEED;
        this.torch = X9.u.OFF;
        this.zoom = 1.0f;
        this.outputOrientation = X9.j.DEVICE;
        this.androidPreviewViewType = X9.n.SURFACE_VIEW;
        this.resizeMode = X9.q.COVER;
        this.mainCoroutineScope = N.a(C1300c0.c());
        this.currentConfigureCall = System.currentTimeMillis();
        this.fpsSampleCollector = new z(this);
        setClipToOutline(true);
        this.cameraSession = new C1146j(context, this);
        Z9.b.a(this);
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p068e0.m n() {
        p068e0.m mVar = new p068e0.m(getContext());
        Z9.b.a(mVar);
        mVar.setImplementationMode(this.androidPreviewViewType.e());
        mVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        final kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
        mVar.getPreviewStreamState().i(this.cameraSession, new b(new Function1() { // from class: com.mrousavy.camera.react.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o.o(zVar, this, (e0.m.e) obj);
            }
        }));
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E o(kotlin.jvm.internal.z zVar, o oVar, e0.m.e eVar) {
        Log.i("CameraView", "PreviewView Stream State changed to " + eVar);
        boolean z10 = eVar == e0.m.e.STREAMING;
        if (z10 != zVar.f38662q) {
            if (z10) {
                s.h(oVar);
            } else {
                s.i(oVar);
            }
            zVar.f38662q = z10;
        }
        return E.f45250a;
    }

    private final void t() {
        C1311i.d(this.mainCoroutineScope, null, null, new d(null), 3, null);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void u() {
        if (!this.enableZoomGesture) {
            setOnTouchListener(null);
        } else {
            final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(getContext(), new e());
            setOnTouchListener(new View.OnTouchListener() { // from class: com.mrousavy.camera.react.m
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return o.v(scaleGestureDetector, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        return scaleGestureDetector.onTouchEvent(motionEvent);
    }

    @Override // V9.C1146j.b
    public void a() {
        s.e(this);
    }

    @Override // V9.C1146j.b
    public void b(X9.i outputOrientation) {
        kotlin.jvm.internal.l.g(outputOrientation, "outputOrientation");
        s.f(this, outputOrientation);
    }

    @Override // V9.C1146j.b
    public void c(X9.i previewOrientation) {
        kotlin.jvm.internal.l.g(previewOrientation, "previewOrientation");
        s.g(this, previewOrientation);
    }

    @Override // V9.C1146j.b
    public void d() {
        s.l(this);
    }

    @Override // com.mrousavy.camera.react.z.a
    public void e(double averageFps) {
        s.b(this, averageFps);
    }

    @Override // V9.C1146j.b
    public void f(List<? extends M9.a> codes, CodeScannerFrame scannerFrame) {
        kotlin.jvm.internal.l.g(codes, "codes");
        kotlin.jvm.internal.l.g(scannerFrame, "scannerFrame");
        s.c(this, codes, scannerFrame);
    }

    @Override // V9.C1146j.b
    public void g() {
        s.k(this);
    }

    public final X9.n getAndroidPreviewViewType() {
        return this.androidPreviewViewType;
    }

    public final boolean getAudio() {
        return this.audio;
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    /* JADX INFO: renamed from: getCameraSession$react_native_vision_camera_release, reason: from getter */
    public final C1146j getCameraSession() {
        return this.cameraSession;
    }

    public final CodeScannerOptions getCodeScannerOptions() {
        return this.codeScannerOptions;
    }

    public final boolean getEnableDepthData() {
        return this.enableDepthData;
    }

    public final boolean getEnableFrameProcessor() {
        return this.enableFrameProcessor;
    }

    public final boolean getEnableLocation() {
        return this.enableLocation;
    }

    public final boolean getEnablePortraitEffectsMatteDelivery() {
        return this.enablePortraitEffectsMatteDelivery;
    }

    public final boolean getEnableZoomGesture() {
        return this.enableZoomGesture;
    }

    public final double getExposure() {
        return this.exposure;
    }

    public final CameraDeviceFormat getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: getFrameProcessor$react_native_vision_camera_release, reason: from getter */
    public final FrameProcessor getFrameProcessor() {
        return this.frameProcessor;
    }

    public final boolean getLowLightBoost() {
        return this.lowLightBoost;
    }

    public final Integer getMaxFps() {
        return this.maxFps;
    }

    public final Integer getMinFps() {
        return this.minFps;
    }

    public final X9.j getOutputOrientation() {
        return this.outputOrientation;
    }

    public final boolean getPhoto() {
        return this.photo;
    }

    public final boolean getPhotoHdr() {
        return this.photoHdr;
    }

    public final X9.o getPhotoQualityBalance() {
        return this.photoQualityBalance;
    }

    public final X9.l getPixelFormat() {
        return this.pixelFormat;
    }

    public final boolean getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: getPreviewView$react_native_vision_camera_release, reason: from getter */
    public final p068e0.m getPreviewView() {
        return this.previewView;
    }

    public final X9.q getResizeMode() {
        return this.resizeMode;
    }

    public final X9.u getTorch() {
        return this.torch;
    }

    public final boolean getVideo() {
        return this.video;
    }

    public final Double getVideoBitRateMultiplier() {
        return this.videoBitRateMultiplier;
    }

    public final Double getVideoBitRateOverride() {
        return this.videoBitRateOverride;
    }

    public final boolean getVideoHdr() {
        return this.videoHdr;
    }

    public final X9.y getVideoStabilizationMode() {
        return this.videoStabilizationMode;
    }

    public final float getZoom() {
        return this.zoom;
    }

    @Override // V9.C1146j.b
    public void h(Frame frame) {
        kotlin.jvm.internal.l.g(frame, "frame");
        this.fpsSampleCollector.d();
        FrameProcessor frameProcessor = this.frameProcessor;
        if (frameProcessor != null) {
            frameProcessor.call(frame);
        }
    }

    @Override // V9.C1146j.b
    public void i(X9.r type) {
        kotlin.jvm.internal.l.g(type, "type");
        s.j(this, type);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.i("CameraView", "CameraView attached to window!");
        super.onAttachedToWindow();
        if (!this.isMounted) {
            this.isMounted = true;
            s.m(this);
        }
        this.fpsSampleCollector.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Log.i("CameraView", "CameraView detached from window!");
        super.onDetachedFromWindow();
        this.fpsSampleCollector.f();
    }

    @Override // V9.C1146j.b
    public void onError(Throwable error) {
        kotlin.jvm.internal.l.g(error, "error");
        s.d(this, error);
    }

    public final void p() {
        this.cameraSession.close();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getIsMirrored() {
        return this.isMirrored;
    }

    public final void s() {
        Log.i("CameraView", "Updating CameraSession...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.currentConfigureCall = jCurrentTimeMillis;
        C1311i.d(this.mainCoroutineScope, null, null, new c(jCurrentTimeMillis, null), 3, null);
    }

    public final void setActive(boolean z10) {
        this.isActive = z10;
    }

    public final void setAndroidPreviewViewType(X9.n value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.androidPreviewViewType = value;
        t();
    }

    public final void setAudio(boolean z10) {
        this.audio = z10;
    }

    public final void setCameraId(String str) {
        this.cameraId = str;
    }

    public final void setCodeScannerOptions(CodeScannerOptions cVar) {
        this.codeScannerOptions = cVar;
    }

    public final void setEnableDepthData(boolean z10) {
        this.enableDepthData = z10;
    }

    public final void setEnableFrameProcessor(boolean z10) {
        this.enableFrameProcessor = z10;
    }

    public final void setEnableLocation(boolean z10) {
        this.enableLocation = z10;
    }

    public final void setEnablePortraitEffectsMatteDelivery(boolean z10) {
        this.enablePortraitEffectsMatteDelivery = z10;
    }

    public final void setEnableZoomGesture(boolean z10) {
        this.enableZoomGesture = z10;
        u();
    }

    public final void setExposure(double d10) {
        this.exposure = d10;
    }

    public final void setFormat(CameraDeviceFormat bVar) {
        this.format = bVar;
    }

    public final void setFrameProcessor$react_native_vision_camera_release(FrameProcessor frameProcessor) {
        this.frameProcessor = frameProcessor;
    }

    public final void setLowLightBoost(boolean z10) {
        this.lowLightBoost = z10;
    }

    public final void setMaxFps(Integer num) {
        this.maxFps = num;
    }

    public final void setMinFps(Integer num) {
        this.minFps = num;
    }

    public final void setMirrored(boolean z10) {
        this.isMirrored = z10;
    }

    public final void setOutputOrientation(X9.j jVar) {
        kotlin.jvm.internal.l.g(jVar, "<set-?>");
        this.outputOrientation = jVar;
    }

    public final void setPhoto(boolean z10) {
        this.photo = z10;
    }

    public final void setPhotoHdr(boolean z10) {
        this.photoHdr = z10;
    }

    public final void setPhotoQualityBalance(X9.o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<set-?>");
        this.photoQualityBalance = oVar;
    }

    public final void setPixelFormat(X9.l lVar) {
        kotlin.jvm.internal.l.g(lVar, "<set-?>");
        this.pixelFormat = lVar;
    }

    public final void setPreview(boolean z10) {
        this.preview = z10;
        t();
    }

    public final void setPreviewView$react_native_vision_camera_release(p068e0.m mVar) {
        this.previewView = mVar;
    }

    public final void setResizeMode(X9.q value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.resizeMode = value;
        t();
    }

    public final void setTorch(X9.u uVar) {
        kotlin.jvm.internal.l.g(uVar, "<set-?>");
        this.torch = uVar;
    }

    public final void setVideo(boolean z10) {
        this.video = z10;
    }

    public final void setVideoBitRateMultiplier(Double d10) {
        this.videoBitRateMultiplier = d10;
    }

    public final void setVideoBitRateOverride(Double d10) {
        this.videoBitRateOverride = d10;
    }

    public final void setVideoHdr(boolean z10) {
        this.videoHdr = z10;
    }

    public final void setVideoStabilizationMode(X9.y yVar) {
        this.videoStabilizationMode = yVar;
    }

    public final void setZoom(float f10) {
        this.zoom = f10;
    }
}
