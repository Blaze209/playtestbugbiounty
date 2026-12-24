package V9;

import U.C1129x;
import U.InterfaceC1117k0;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.util.SizeF;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import p277rc.C3175i;
import p277rc.C3181o;
import p354x.C3242j0;
import p354x.InterfaceC3250o;
import p354x.M0;

/* JADX INFO: renamed from: V9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceDetails.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 k2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00102R\u0014\u00104\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010/R\u0014\u00106\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u00108\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00107R\u0014\u00109\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00107R\u001c\u0010<\u001a\n :*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010;R\u001c\u0010=\u001a\n :*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R\u0014\u0010>\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u0014\u0010?\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u00105R\u0014\u0010@\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u00105R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u00105R\u0014\u0010Q\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u0004\u0018\u00010Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010a\u001a\u0010\u0012\f\u0012\n :*\u0004\u0018\u00010.0.0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u00105R\u0016\u0010e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010;R\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010q\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010kR\u0014\u0010s\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\br\u00105R\u0014\u0010u\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bt\u00105¨\u0006v"}, d2 = {"LV9/b;", "", "Lx/o;", "cameraInfo", "<init>", "(Lx/o;)V", "Lcom/facebook/react/bridge/ReadableArray;", "e", "()Lcom/facebook/react/bridge/ReadableArray;", "Landroid/util/Size;", "photoSize", "videoSize", "Landroid/util/Range;", "", "fpsRange", "Lcom/facebook/react/bridge/ReadableMap;", "a", "(Landroid/util/Size;Landroid/util/Size;Landroid/util/Range;)Lcom/facebook/react/bridge/ReadableMap;", "", "j", "()Z", "k", "", "i", "()D", "f", "()Landroid/util/Range;", "b", "", "LX9/e;", "c", "()Ljava/util/List;", "", "focalLength", "Landroid/util/SizeF;", "sensorSize", "d", "(FLandroid/util/SizeF;)D", "", "focalLengths", "h", "([FLandroid/util/SizeF;)D", "g", "l", "()Lcom/facebook/react/bridge/ReadableMap;", "Lx/o;", "", "Ljava/lang/String;", "cameraId", "LX9/m;", "LX9/m;", "position", "name", "Z", "hasFlash", "F", "minZoom", "maxZoom", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "minExposure", "maxExposure", "supportsFocus", "supportsRawCapture", "supportsDepthCapture", "LX9/a;", "m", "LX9/a;", "autoFocusSystem", "Lx/s0;", "n", "Lx/s0;", "previewCapabilities", "LU/k0;", "o", "LU/k0;", "videoCapabilities", "p", "supports10BitHdr", "q", "I", "sensorRotationDegrees", "LX9/i;", "r", "LX9/i;", "sensorOrientation", "LA/I;", "s", "LA/I;", "cameraInfoInternal", "Lq/Y;", "t", "Lq/Y;", "camera2Details", "", "u", "Ljava/util/Set;", "physicalDeviceIds", "v", "isMultiCam", "w", "cameraHardwareLevel", "LX9/g;", "x", "LX9/g;", "hardwareLevel", "y", "D", "minFocusDistance", "z", "Landroid/util/Range;", "isoRange", "A", "maxFieldOfView", "B", "supportsHdrExtension", "C", "supportsLowLightBoostExtension", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"RestrictedApi"})
public final class C1138b {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final double maxFieldOfView;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final boolean supportsHdrExtension;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final boolean supportsLowLightBoostExtension;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3250o cameraInfo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String cameraId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final X9.m position;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean hasFlash;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float minZoom;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float maxZoom;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Integer minExposure;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Integer maxExposure;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean supportsFocus;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean supportsRawCapture;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean supportsDepthCapture;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final X9.a autoFocusSystem;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final p354x.s0 previewCapabilities;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1117k0 videoCapabilities;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final boolean supports10BitHdr;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int sensorRotationDegrees;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final X9.i sensorOrientation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final A.I cameraInfoInternal;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final p249q.Y camera2Details;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Set<String> physicalDeviceIds;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean isMultiCam;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Integer cameraHardwareLevel;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final X9.g hardwareLevel;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final double minFocusDistance;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Range<Integer> isoRange;

    public C1138b(InterfaceC3250o cameraInfo) throws f0 {
        p264r.B bZ;
        Map<String, CameraCharacteristics> mapA;
        kotlin.jvm.internal.l.g(cameraInfo, "cameraInfo");
        this.cameraInfo = cameraInfo;
        String strA = W9.a.a(cameraInfo);
        if (strA == null) {
            throw new f0();
        }
        this.cameraId = strA;
        X9.m mVarA = X9.m.INSTANCE.a(cameraInfo.k());
        this.position = mVarA;
        this.name = strA + " (" + mVarA + ") " + cameraInfo.n();
        this.hasFlash = cameraInfo.r();
        M0 m0F = cameraInfo.v().f();
        this.minZoom = m0F != null ? m0F.b() : 0.0f;
        M0 m0F2 = cameraInfo.v().f();
        this.maxZoom = m0F2 != null ? m0F2.a() : 1.0f;
        this.minExposure = (Integer) cameraInfo.j().b().getLower();
        this.maxExposure = (Integer) cameraInfo.j().b().getUpper();
        boolean zK = k();
        this.supportsFocus = zK;
        this.autoFocusSystem = zK ? X9.a.CONTRAST_DETECTION : X9.a.NONE;
        p354x.s0 s0VarB = B.a.b(cameraInfo);
        kotlin.jvm.internal.l.f(s0VarB, "from(...)");
        this.previewCapabilities = s0VarB;
        InterfaceC1117k0 interfaceC1117k0L = U.U.L(cameraInfo, 0);
        kotlin.jvm.internal.l.f(interfaceC1117k0L, "getVideoCapabilities(...)");
        this.videoCapabilities = interfaceC1117k0L;
        this.supports10BitHdr = j();
        int iA = cameraInfo.a();
        this.sensorRotationDegrees = iA;
        this.sensorOrientation = X9.i.INSTANCE.a(iA);
        kotlin.jvm.internal.l.e(cameraInfo, "null cannot be cast to non-null type androidx.camera.core.impl.CameraInfoInternal");
        this.cameraInfoInternal = (A.I) cameraInfo;
        Integer num = null;
        p249q.Y y10 = cameraInfo instanceof p249q.Y ? (p249q.Y) cameraInfo : null;
        this.camera2Details = y10;
        Set<String> setD = (y10 == null || (mapA = y10.A()) == null || (setD = mapA.keySet()) == null) ? p277rc.Q.d() : setD;
        this.physicalDeviceIds = setD;
        this.isMultiCam = setD.size() > 1;
        if (y10 != null && (bZ = y10.z()) != null) {
            num = (Integer) bZ.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        }
        this.cameraHardwareLevel = num;
        this.hardwareLevel = X9.g.INSTANCE.a(num != null ? num.intValue() : 2);
        this.minFocusDistance = i();
        this.isoRange = f();
        this.maxFieldOfView = g();
    }

    private final ReadableMap a(Size photoSize, Size videoSize, Range<Integer> fpsRange) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("photoHeight", photoSize.getHeight());
        writableMapCreateMap.putInt("photoWidth", photoSize.getWidth());
        writableMapCreateMap.putInt("videoHeight", videoSize.getHeight());
        writableMapCreateMap.putInt("videoWidth", videoSize.getWidth());
        Object lower = fpsRange.getLower();
        kotlin.jvm.internal.l.f(lower, "getLower(...)");
        writableMapCreateMap.putInt("minFps", ((Number) lower).intValue());
        Object upper = fpsRange.getUpper();
        kotlin.jvm.internal.l.f(upper, "getUpper(...)");
        writableMapCreateMap.putInt("maxFps", ((Number) upper).intValue());
        Object lower2 = this.isoRange.getLower();
        kotlin.jvm.internal.l.f(lower2, "getLower(...)");
        writableMapCreateMap.putInt("minISO", ((Number) lower2).intValue());
        Object upper2 = this.isoRange.getUpper();
        kotlin.jvm.internal.l.f(upper2, "getUpper(...)");
        writableMapCreateMap.putInt("maxISO", ((Number) upper2).intValue());
        writableMapCreateMap.putDouble("fieldOfView", this.maxFieldOfView);
        writableMapCreateMap.putBoolean("supportsVideoHdr", this.supports10BitHdr);
        writableMapCreateMap.putBoolean("supportsPhotoHdr", this.supportsHdrExtension);
        writableMapCreateMap.putBoolean("supportsDepthCapture", this.supportsDepthCapture);
        writableMapCreateMap.putString("autoFocusSystem", this.autoFocusSystem.getUnionValue());
        writableMapCreateMap.putArray("videoStabilizationModes", b());
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    private final ReadableArray b() {
        Set setF = p277rc.Q.f(X9.y.OFF);
        if (this.videoCapabilities.a()) {
            setF.add(X9.y.CINEMATIC);
        }
        if (this.previewCapabilities.a()) {
            setF.add(X9.y.CINEMATIC_EXTENDED);
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = setF.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(((X9.y) it.next()).getUnionValue());
        }
        kotlin.jvm.internal.l.d(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    private final List<X9.e> c() {
        X9.e eVar;
        List<X9.e> listE = C3181o.e(X9.e.WIDE_ANGLE);
        p249q.Y y10 = this.camera2Details;
        if (y10 == null) {
            return listE;
        }
        Map<String, CameraCharacteristics> mapA = y10.A();
        kotlin.jvm.internal.l.f(mapA, "getCameraCharacteristicsMap(...)");
        ArrayList arrayList = new ArrayList(mapA.size());
        Iterator<Map.Entry<String, CameraCharacteristics>> it = mapA.entrySet().iterator();
        while (it.hasNext()) {
            CameraCharacteristics value = it.next().getValue();
            SizeF sizeF = (SizeF) value.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            if (sizeF == null) {
                eVar = X9.e.WIDE_ANGLE;
            } else {
                float[] fArr = (float[]) value.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                if (fArr == null) {
                    eVar = X9.e.WIDE_ANGLE;
                } else {
                    double dH = h(fArr, sizeF);
                    if (dH > 94.0d) {
                        eVar = X9.e.ULTRA_WIDE_ANGLE;
                    } else if (60.0d <= dH && dH <= 94.0d) {
                        eVar = X9.e.WIDE_ANGLE;
                    } else {
                        if (dH >= 60.0d) {
                            throw new Error("Invalid Field Of View! (" + dH + ")");
                        }
                        eVar = X9.e.TELEPHOTO;
                    }
                }
            }
            arrayList.add(eVar);
        }
        return arrayList;
    }

    private final double d(float focalLength, SizeF sensorSize) {
        if (sensorSize.getWidth() == 0.0f || sensorSize.getHeight() == 0.0f) {
            return 0.0d;
        }
        return Math.toDegrees(Math.atan2(Math.sqrt((sensorSize.getWidth() * sensorSize.getWidth()) + (sensorSize.getHeight() * sensorSize.getHeight())), ((double) focalLength) * 2.0d) * 2.0d);
    }

    private final ReadableArray e() {
        Iterator it;
        List list;
        C1138b c1138b = this;
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Set<p354x.C> setB = c1138b.videoCapabilities.b();
        kotlin.jvm.internal.l.f(setB, "getSupportedDynamicRanges(...)");
        Iterator it2 = setB.iterator();
        while (it2.hasNext()) {
            p354x.C c10 = (p354x.C) it2.next();
            try {
                List<C1129x> listD = c1138b.videoCapabilities.d(c10);
                kotlin.jvm.internal.l.f(listD, "getSupportedQualities(...)");
                ArrayList arrayList = new ArrayList(C3181o.w(listD, 10));
                for (C1129x c1129x : listD) {
                    kotlin.jvm.internal.l.e(c1129x, "null cannot be cast to non-null type androidx.camera.video.Quality.ConstantQuality");
                    arrayList.add((C1129x.b) c1129x);
                }
                ArrayList<Size> arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    List<Size> listD2 = ((C1129x.b) it3.next()).d();
                    kotlin.jvm.internal.l.f(listD2, "getTypicalSizes(...)");
                    C3181o.C(arrayList2, listD2);
                }
                List<Size> listO = c1138b.cameraInfoInternal.o(256);
                kotlin.jvm.internal.l.f(listO, "getSupportedHighResolutions(...)");
                List<Size> listU = c1138b.cameraInfoInternal.u(256);
                kotlin.jvm.internal.l.f(listU, "getSupportedResolutions(...)");
                List<Size> listP0 = C3181o.P0(C3181o.U0(listO, listU));
                Set<Range<Integer>> setL = c1138b.cameraInfo.l();
                kotlin.jvm.internal.l.f(setL, "getSupportedFrameRateRanges(...)");
                Iterator<T> it4 = setL.iterator();
                if (!it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                Integer num = (Integer) ((Range) it4.next()).getLower();
                while (it4.hasNext()) {
                    Integer num2 = (Integer) ((Range) it4.next()).getLower();
                    if (num.compareTo(num2) > 0) {
                        num = num2;
                    }
                }
                Iterator<T> it5 = setL.iterator();
                if (!it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                Integer num3 = (Integer) ((Range) it5.next()).getUpper();
                while (it5.hasNext()) {
                    Integer num4 = (Integer) ((Range) it5.next()).getUpper();
                    if (num3.compareTo(num4) < 0) {
                        num3 = num4;
                    }
                }
                for (Size size : arrayList2) {
                    try {
                        Y9.f.Companion companion = Y9.f.INSTANCE;
                        String str = c1138b.cameraId;
                        kotlin.jvm.internal.l.d(size);
                        Integer numB = companion.b(str, size);
                        if (numB == null) {
                            numB = num3;
                        }
                        kotlin.jvm.internal.l.d(num);
                        int iIntValue = num.intValue();
                        kotlin.jvm.internal.l.d(numB);
                        Range<Integer> range = new Range<>(Integer.valueOf(Math.min(iIntValue, numB.intValue())), numB);
                        for (Size size2 : listP0) {
                            try {
                                kotlin.jvm.internal.l.d(size2);
                                writableArrayCreateArray.pushMap(c1138b.a(size2, size, range));
                                it = it2;
                                list = listP0;
                            } catch (Throwable th) {
                                int width = size2.getWidth();
                                int height = size2.getHeight();
                                it = it2;
                                try {
                                    StringBuilder sb2 = new StringBuilder();
                                    list = listP0;
                                    try {
                                        sb2.append("Photo size ");
                                        sb2.append(width);
                                        sb2.append("x");
                                        sb2.append(height);
                                        sb2.append(" cannot be used as a format!");
                                        Log.w("CameraDeviceDetails", sb2.toString(), th);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            Log.w("CameraDeviceDetails", "Video size " + size.getWidth() + "x" + size.getHeight() + " cannot be used as a format!", th);
                                            c1138b = this;
                                            it2 = it;
                                            listP0 = list;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            Log.w("CameraDeviceDetails", "Dynamic Range Profile " + c10 + " cannot be used as a format!", th);
                                            c1138b = this;
                                            it2 = it;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    list = listP0;
                                    Log.w("CameraDeviceDetails", "Video size " + size.getWidth() + "x" + size.getHeight() + " cannot be used as a format!", th);
                                    c1138b = this;
                                    it2 = it;
                                    listP0 = list;
                                }
                            }
                            c1138b = this;
                            it2 = it;
                            listP0 = list;
                        }
                        it = it2;
                        list = listP0;
                    } catch (Throwable th5) {
                        th = th5;
                        it = it2;
                        list = listP0;
                        Log.w("CameraDeviceDetails", "Video size " + size.getWidth() + "x" + size.getHeight() + " cannot be used as a format!", th);
                        c1138b = this;
                        it2 = it;
                        listP0 = list;
                    }
                    c1138b = this;
                    it2 = it;
                    listP0 = list;
                }
                it = it2;
                c1138b = this;
                it2 = it;
            } catch (Throwable th6) {
                th = th6;
                it = it2;
            }
        }
        kotlin.jvm.internal.l.d(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    private final Range<Integer> f() {
        InterfaceC3250o interfaceC3250o = this.cameraInfo;
        p249q.Y y10 = interfaceC3250o instanceof p249q.Y ? (p249q.Y) interfaceC3250o : null;
        if (y10 == null) {
            return new Range<>(0, 0);
        }
        Range<Integer> range = (Range) y10.z().a(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
        return range == null ? new Range<>(0, 0) : range;
    }

    private final double g() {
        p264r.B bZ;
        SizeF sizeF;
        float[] fArr;
        p249q.Y y10 = this.camera2Details;
        if (y10 == null || (bZ = y10.z()) == null || (sizeF = (SizeF) bZ.a(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE)) == null || (fArr = (float[]) bZ.a(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS)) == null) {
            return 0.0d;
        }
        return h(fArr, sizeF);
    }

    private final double h(float[] focalLengths, SizeF sensorSize) {
        Float fB0 = C3175i.b0(focalLengths);
        if (fB0 != null) {
            return d(fB0.floatValue(), sensorSize);
        }
        return 0.0d;
    }

    private final double i() {
        Float f10;
        InterfaceC3250o interfaceC3250o = this.cameraInfo;
        p249q.Y y10 = interfaceC3250o instanceof p249q.Y ? (p249q.Y) interfaceC3250o : null;
        if (y10 == null || (f10 = (Float) y10.z().a(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE)) == null || kotlin.jvm.internal.l.b(f10, 0.0f) || Float.isNaN(f10.floatValue()) || Float.isInfinite(f10.floatValue())) {
            return 0.0d;
        }
        return (1.0d / ((double) f10.floatValue())) * 100.0d;
    }

    private final boolean j() {
        Set<p354x.C> setB = this.videoCapabilities.b();
        kotlin.jvm.internal.l.f(setB, "getSupportedDynamicRanges(...)");
        if (setB != null && setB.isEmpty()) {
            return false;
        }
        for (p354x.C c10 : setB) {
            if (c10.d() || kotlin.jvm.internal.l.c(c10, p354x.C.f48431e)) {
                return true;
            }
        }
        return false;
    }

    private final boolean k() {
        C3242j0 c3242j0B = new p354x.x0(1.0f, 1.0f).b(0.5f, 0.5f);
        kotlin.jvm.internal.l.f(c3242j0B, "createPoint(...)");
        return this.cameraInfo.w(new x.F.a(c3242j0B).b());
    }

    public final ReadableMap l() {
        List<X9.e> listC = c();
        ReadableArray readableArrayE = e();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", this.cameraId);
        writableMapCreateMap.putArray("physicalDevices", Z9.a.a(listC));
        writableMapCreateMap.putString("position", this.position.getUnionValue());
        writableMapCreateMap.putString("name", this.name);
        writableMapCreateMap.putBoolean("hasFlash", this.hasFlash);
        writableMapCreateMap.putBoolean("hasTorch", this.hasFlash);
        writableMapCreateMap.putDouble("minFocusDistance", this.minFocusDistance);
        writableMapCreateMap.putBoolean("isMultiCam", this.isMultiCam);
        writableMapCreateMap.putBoolean("supportsRawCapture", this.supportsRawCapture);
        writableMapCreateMap.putBoolean("supportsLowLightBoost", this.supportsLowLightBoostExtension);
        writableMapCreateMap.putBoolean("supportsFocus", this.supportsFocus);
        writableMapCreateMap.putDouble("minZoom", this.minZoom);
        writableMapCreateMap.putDouble("maxZoom", this.maxZoom);
        writableMapCreateMap.putDouble("neutralZoom", 1.0d);
        Integer minExposure = this.minExposure;
        kotlin.jvm.internal.l.f(minExposure, "minExposure");
        writableMapCreateMap.putInt("minExposure", minExposure.intValue());
        Integer maxExposure = this.maxExposure;
        kotlin.jvm.internal.l.f(maxExposure, "maxExposure");
        writableMapCreateMap.putInt("maxExposure", maxExposure.intValue());
        writableMapCreateMap.putString("hardwareLevel", this.hardwareLevel.getUnionValue());
        writableMapCreateMap.putString("sensorOrientation", this.sensorOrientation.getUnionValue());
        writableMapCreateMap.putArray("formats", readableArrayE);
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
