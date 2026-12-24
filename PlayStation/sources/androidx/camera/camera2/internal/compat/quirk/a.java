package androidx.camera.camera2.internal.compat.quirk;

import A.Q0;
import A.R0;
import A.T0;
import java.util.ArrayList;
import p264r.B;
import p354x.C3236g0;

/* JADX INFO: compiled from: CameraQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static T0 a(String str, B b10) {
        Q0 q0A = R0.b().a();
        ArrayList arrayList = new ArrayList();
        if (q0A.a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.h(b10))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(b10));
        }
        if (q0A.a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.h(b10))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (q0A.a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.g(b10))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (q0A.a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.g(b10))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (q0A.a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.h(b10))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(b10));
        }
        if (q0A.a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.g(b10))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (q0A.a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.g(b10))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (q0A.a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.h(b10))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (q0A.a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.g(b10))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (q0A.a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.g(b10))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (q0A.a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.m(b10))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (q0A.a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.h(b10))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (q0A.a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.g(b10))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (q0A.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.g(b10))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (q0A.a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.g(b10))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (q0A.a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.g(b10))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (q0A.a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.g(b10))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (q0A.a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.g(b10))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (q0A.a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.g(b10))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (q0A.a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.g(b10))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (q0A.a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.l(b10))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(b10));
        }
        if (q0A.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.m())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (q0A.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.g())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (q0A.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.n())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (q0A.a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.h(b10))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (q0A.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.i())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (q0A.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.g(b10))) {
            arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
        }
        T0 t10 = new T0(arrayList);
        C3236g0.a("CameraQuirks", "camera2 CameraQuirks = " + T0.d(t10));
        return t10;
    }
}
