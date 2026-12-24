package com.mrousavy.camera.react;

import X9.CameraDeviceFormat;
import X9.CodeScannerOptions;
import android.view.View;
import com.dylanvann.fastimage.FastImageErrorConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0016\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001f\u0010\u001bJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0018H\u0007¢\u0006\u0004\b!\u0010\u001bJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0018H\u0007¢\u0006\u0004\b#\u0010\u001bJ\u001f\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0018H\u0007¢\u0006\u0004\b%\u0010\u001bJ\u001f\u0010'\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0018H\u0007¢\u0006\u0004\b'\u0010\u001bJ!\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b)\u0010\u0017J\u001f\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0018H\u0007¢\u0006\u0004\b+\u0010\u001bJ\u001f\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0018H\u0007¢\u0006\u0004\b-\u0010\u001bJ!\u0010/\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b/\u0010\u0017J\u001f\u00101\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0018H\u0007¢\u0006\u0004\b1\u0010\u001bJ!\u00104\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b7\u0010\u0017J!\u00109\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b9\u0010\u0017J\u001f\u0010<\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010>\u001a\u00020:H\u0007¢\u0006\u0004\b?\u0010=J\u001f\u0010A\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u0018H\u0007¢\u0006\u0004\bA\u0010\u001bJ!\u0010C\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u0010B\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bC\u0010\u0017J\u001f\u0010E\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0018H\u0007¢\u0006\u0004\bE\u0010\u001bJ\u001f\u0010H\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010J\u001a\u00020FH\u0007¢\u0006\u0004\bK\u0010IJ\u001f\u0010M\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u0018H\u0007¢\u0006\u0004\bM\u0010\u001bJ\u001f\u0010O\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u0018H\u0007¢\u0006\u0004\bO\u0010\u001bJ!\u0010Q\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bQ\u0010\u0017J\u001f\u0010S\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010R\u001a\u00020FH\u0007¢\u0006\u0004\bS\u0010IJ\u001f\u0010U\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010T\u001a\u00020FH\u0007¢\u0006\u0004\bU\u0010IJ!\u0010W\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u0010V\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bW\u0010\u0017J!\u0010Y\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\b\u0010X\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\bY\u00105¨\u0006\\"}, d2 = {"Lcom/mrousavy/camera/react/CameraViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/mrousavy/camera/react/o;", "<init>", "()V", "Lcom/facebook/react/uimanager/D0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/mrousavy/camera/react/o;", "view", "Lqc/E;", "onAfterUpdateTransaction", "(Lcom/mrousavy/camera/react/o;)V", "", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "onDropViewInstance", "cameraId", "setCameraId", "(Lcom/mrousavy/camera/react/o;Ljava/lang/String;)V", "", "isMirrored", "setIsMirrored", "(Lcom/mrousavy/camera/react/o;Z)V", "preview", "setPreview", "photo", "setPhoto", "video", "setVideo", "audio", "setAudio", "enableLocation", "setEnableLocation", "enableFrameProcessor", "setEnableFrameProcessor", "pixelFormat", "setPixelFormat", "enableDepthData", "setEnableDepthData", "enableZoomGesture", "setEnableZoomGesture", "videoStabilizationMode", "setVideoStabilizationMode", "enablePortraitEffectsMatteDelivery", "setEnablePortraitEffectsMatteDelivery", "Lcom/facebook/react/bridge/ReadableMap;", "format", "setFormat", "(Lcom/mrousavy/camera/react/o;Lcom/facebook/react/bridge/ReadableMap;)V", "resizeMode", "setResizeMode", "androidPreviewViewType", "setAndroidPreviewViewType", "", "minFps", "setMinFps", "(Lcom/mrousavy/camera/react/o;I)V", "maxFps", "setMaxFps", "photoHdr", "setPhotoHdr", "photoQualityBalance", "setPhotoQualityBalance", "videoHdr", "setVideoHdr", "", "videoBitRateOverride", "setVideoBitRateOverride", "(Lcom/mrousavy/camera/react/o;D)V", "videoBitRateMultiplier", "setVideoBitRateMultiplier", "lowLightBoost", "setLowLightBoost", "isActive", "setIsActive", "torch", "setTorch", "zoom", "setZoom", "exposure", "setExposure", "outputOrientation", "setOrientation", "codeScannerOptions", "setCodeScanner", "Companion", "a", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CameraViewManager extends ViewGroupManager<o> {
    public static final String TAG = "CameraView";

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return p058d6.d.a().b("topCameraViewReady", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onViewReady")).b("topCameraInitialized", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onInitialized")).b("topCameraStarted", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onStarted")).b("topCameraStopped", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onStopped")).b("topCameraShutter", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onShutter")).b("topCameraError", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onError")).b("topCameraCodeScanned", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onCodeScanned")).b("topCameraPreviewStarted", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onPreviewStarted")).b("topCameraPreviewStopped", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onPreviewStopped")).b("topCameraOutputOrientationChanged", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onOutputOrientationChanged")).b("topCameraPreviewOrientationChanged", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onPreviewOrientationChanged")).b("topCameraAverageFpsChanged", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onAverageFpsChanged")).a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "CameraView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @F6.a(name = "androidPreviewViewType")
    public final void setAndroidPreviewViewType(o view, String androidPreviewViewType) {
        kotlin.jvm.internal.l.g(view, "view");
        if (androidPreviewViewType != null) {
            view.setAndroidPreviewViewType(X9.n.INSTANCE.a(androidPreviewViewType));
        } else {
            view.setAndroidPreviewViewType(X9.n.SURFACE_VIEW);
        }
    }

    @F6.a(name = "audio")
    public final void setAudio(o view, boolean audio) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setAudio(audio);
    }

    @F6.a(name = "cameraId")
    public final void setCameraId(o view, String cameraId) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(cameraId, "cameraId");
        view.setCameraId(cameraId);
    }

    @F6.a(name = "codeScannerOptions")
    public final void setCodeScanner(o view, ReadableMap codeScannerOptions) {
        kotlin.jvm.internal.l.g(view, "view");
        if (codeScannerOptions != null) {
            view.setCodeScannerOptions(CodeScannerOptions.INSTANCE.a(codeScannerOptions));
        } else {
            view.setCodeScannerOptions(null);
        }
    }

    @F6.a(name = "enableDepthData")
    public final void setEnableDepthData(o view, boolean enableDepthData) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setEnableDepthData(enableDepthData);
    }

    @F6.a(name = "enableFrameProcessor")
    public final void setEnableFrameProcessor(o view, boolean enableFrameProcessor) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setEnableFrameProcessor(enableFrameProcessor);
    }

    @F6.a(name = "enableLocation")
    public final void setEnableLocation(o view, boolean enableLocation) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setEnableLocation(enableLocation);
    }

    @F6.a(name = "enablePortraitEffectsMatteDelivery")
    public final void setEnablePortraitEffectsMatteDelivery(o view, boolean enablePortraitEffectsMatteDelivery) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setEnablePortraitEffectsMatteDelivery(enablePortraitEffectsMatteDelivery);
    }

    @F6.a(name = "enableZoomGesture")
    public final void setEnableZoomGesture(o view, boolean enableZoomGesture) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setEnableZoomGesture(enableZoomGesture);
    }

    @F6.a(name = "exposure")
    public final void setExposure(o view, double exposure) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setExposure(exposure);
    }

    @F6.a(name = "format")
    public final void setFormat(o view, ReadableMap format) {
        kotlin.jvm.internal.l.g(view, "view");
        if (format != null) {
            view.setFormat(CameraDeviceFormat.INSTANCE.a(format));
        } else {
            view.setFormat(null);
        }
    }

    @F6.a(name = "isActive")
    public final void setIsActive(o view, boolean isActive) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setActive(isActive);
    }

    @F6.a(name = "isMirrored")
    public final void setIsMirrored(o view, boolean isMirrored) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setMirrored(isMirrored);
    }

    @F6.a(name = "lowLightBoost")
    public final void setLowLightBoost(o view, boolean lowLightBoost) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setLowLightBoost(lowLightBoost);
    }

    @F6.a(defaultInt = FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR, name = "maxFps")
    public final void setMaxFps(o view, int maxFps) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setMaxFps(maxFps > 0 ? Integer.valueOf(maxFps) : null);
    }

    @F6.a(defaultInt = FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR, name = "minFps")
    public final void setMinFps(o view, int minFps) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setMinFps(minFps > 0 ? Integer.valueOf(minFps) : null);
    }

    @F6.a(name = "outputOrientation")
    public final void setOrientation(o view, String outputOrientation) {
        kotlin.jvm.internal.l.g(view, "view");
        if (outputOrientation != null) {
            view.setOutputOrientation(X9.j.INSTANCE.a(outputOrientation));
        } else {
            view.setOutputOrientation(X9.j.DEVICE);
        }
    }

    @F6.a(name = "photo")
    public final void setPhoto(o view, boolean photo) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setPhoto(photo);
    }

    @F6.a(name = "photoHdr")
    public final void setPhotoHdr(o view, boolean photoHdr) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setPhotoHdr(photoHdr);
    }

    @F6.a(name = "photoQualityBalance")
    public final void setPhotoQualityBalance(o view, String photoQualityBalance) {
        kotlin.jvm.internal.l.g(view, "view");
        if (photoQualityBalance != null) {
            view.setPhotoQualityBalance(X9.o.INSTANCE.a(photoQualityBalance));
        } else {
            view.setPhotoQualityBalance(X9.o.BALANCED);
        }
    }

    @F6.a(name = "pixelFormat")
    public final void setPixelFormat(o view, String pixelFormat) {
        kotlin.jvm.internal.l.g(view, "view");
        if (pixelFormat != null) {
            view.setPixelFormat(X9.l.INSTANCE.b(pixelFormat));
        } else {
            view.setPixelFormat(X9.l.YUV);
        }
    }

    @F6.a(defaultBoolean = true, name = "preview")
    public final void setPreview(o view, boolean preview) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setPreview(preview);
    }

    @F6.a(name = "resizeMode")
    public final void setResizeMode(o view, String resizeMode) {
        kotlin.jvm.internal.l.g(view, "view");
        if (resizeMode != null) {
            view.setResizeMode(X9.q.INSTANCE.a(resizeMode));
        } else {
            view.setResizeMode(X9.q.COVER);
        }
    }

    @F6.a(name = "torch")
    public final void setTorch(o view, String torch) {
        kotlin.jvm.internal.l.g(view, "view");
        if (torch != null) {
            view.setTorch(X9.u.INSTANCE.a(torch));
        } else {
            view.setTorch(X9.u.OFF);
        }
    }

    @F6.a(name = "video")
    public final void setVideo(o view, boolean video) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setVideo(video);
    }

    @F6.a(defaultDouble = -1.0d, name = "videoBitRateMultiplier")
    public final void setVideoBitRateMultiplier(o view, double videoBitRateMultiplier) {
        kotlin.jvm.internal.l.g(view, "view");
        if (videoBitRateMultiplier == -1.0d) {
            view.setVideoBitRateMultiplier(null);
        } else {
            view.setVideoBitRateMultiplier(Double.valueOf(videoBitRateMultiplier));
        }
    }

    @F6.a(defaultDouble = -1.0d, name = "videoBitRateOverride")
    public final void setVideoBitRateOverride(o view, double videoBitRateOverride) {
        kotlin.jvm.internal.l.g(view, "view");
        if (videoBitRateOverride == -1.0d) {
            view.setVideoBitRateOverride(null);
        } else {
            view.setVideoBitRateOverride(Double.valueOf(videoBitRateOverride));
        }
    }

    @F6.a(name = "videoHdr")
    public final void setVideoHdr(o view, boolean videoHdr) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setVideoHdr(videoHdr);
    }

    @F6.a(name = "videoStabilizationMode")
    public final void setVideoStabilizationMode(o view, String videoStabilizationMode) {
        kotlin.jvm.internal.l.g(view, "view");
        if (videoStabilizationMode != null) {
            view.setVideoStabilizationMode(X9.y.INSTANCE.a(videoStabilizationMode));
        } else {
            view.setVideoStabilizationMode(null);
        }
    }

    @F6.a(name = "zoom")
    public final void setZoom(o view, double zoom) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setZoom((float) zoom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public o createViewInstance(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new o(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(o view) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.s();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(o view) {
        kotlin.jvm.internal.l.g(view, "view");
        view.p();
        super.onDropViewInstance(view);
    }
}
