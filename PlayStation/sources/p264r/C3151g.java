package p264r;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: r.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraAccessExceptionCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C3151g extends Exception {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Set<Integer> f45380v = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Set<Integer> f45381w = Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f45382q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CameraAccessException f45383u;

    public C3151g(int i10, String str, Throwable th) {
        super(a(i10, str), th);
        this.f45382q = i10;
        this.f45383u = f45380v.contains(Integer.valueOf(i10)) ? new CameraAccessException(i10, str, th) : null;
    }

    private static String a(int i10, String str) {
        return String.format("%s (%d): %s", c(i10), Integer.valueOf(i10), str);
    }

    private static String b(int i10) {
        if (i10 == 1) {
            return "The camera is disabled due to a device policy, and cannot be opened.";
        }
        if (i10 == 2) {
            return "The camera device is removable and has been disconnected from the Android device, or the camera service has shut down the connection due to a higher-priority access request for the camera device.";
        }
        if (i10 == 3) {
            return "The camera device is currently in the error state; no further calls to it will succeed.";
        }
        if (i10 == 4) {
            return "The camera device is in use already";
        }
        if (i10 == 5) {
            return "The system-wide limit for number of open cameras has been reached, and more camera devices cannot be opened until previous instances are closed.";
        }
        if (i10 == 10001) {
            return "Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.";
        }
        if (i10 != 10002) {
            return null;
        }
        return "Failed to create CameraCharacteristics.";
    }

    private static String c(int i10) {
        if (i10 == 1) {
            return "CAMERA_DISABLED";
        }
        if (i10 == 2) {
            return "CAMERA_DISCONNECTED";
        }
        if (i10 == 3) {
            return "CAMERA_ERROR";
        }
        if (i10 == 4) {
            return "CAMERA_IN_USE";
        }
        if (i10 == 5) {
            return "MAX_CAMERAS_IN_USE";
        }
        if (i10 == 1000) {
            return "CAMERA_DEPRECATED_HAL";
        }
        if (i10 != 10001) {
            return i10 != 10002 ? "<UNKNOWN ERROR>" : "CAMERA_CHARACTERISTICS_CREATION_ERROR";
        }
        return "CAMERA_UNAVAILABLE_DO_NOT_DISTURB";
    }

    public static C3151g e(CameraAccessException cameraAccessException) {
        if (cameraAccessException != null) {
            return new C3151g(cameraAccessException);
        }
        throw new NullPointerException("cameraAccessException should not be null");
    }

    public final int d() {
        return this.f45382q;
    }

    public C3151g(int i10, Throwable th) {
        super(b(i10), th);
        this.f45382q = i10;
        this.f45383u = f45380v.contains(Integer.valueOf(i10)) ? new CameraAccessException(i10, null, th) : null;
    }

    private C3151g(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.f45382q = cameraAccessException.getReason();
        this.f45383u = cameraAccessException;
    }
}
