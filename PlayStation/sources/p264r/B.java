package p264r;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p309u.m;

/* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f45341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f45342c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f45340a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private U f45343d = null;

    /* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
    public interface a {
        CameraCharacteristics a();

        <T> T b(CameraCharacteristics.Key<T> key);

        Set<String> c();
    }

    private B(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f45341b = new y(cameraCharacteristics);
        } else {
            this.f45341b = new z(cameraCharacteristics);
        }
        this.f45342c = str;
    }

    private boolean e(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public static B h(CameraCharacteristics cameraCharacteristics, String str) {
        return new B(cameraCharacteristics, str);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        if (e(key)) {
            return (T) this.f45341b.b(key);
        }
        synchronized (this) {
            try {
                T t10 = (T) this.f45340a.get(key);
                if (t10 != null) {
                    return t10;
                }
                T t11 = (T) this.f45341b.b(key);
                if (t11 != null) {
                    this.f45340a.put((CameraCharacteristics.Key<?>) key, t11);
                }
                return t11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String b() {
        return this.f45342c;
    }

    public Set<String> c() {
        return this.f45341b.c();
    }

    public U d() {
        if (this.f45343d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f45343d = U.e(streamConfigurationMap, new m(this.f45342c));
            } catch (AssertionError | NullPointerException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.f45343d;
    }

    public boolean f() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f45341b.b(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public CameraCharacteristics g() {
        return this.f45341b.a();
    }
}
