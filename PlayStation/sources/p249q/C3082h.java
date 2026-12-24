package p249q;

import A.EnumC0638s;
import A.EnumC0640t;
import A.EnumC0642u;
import A.EnumC0644v;
import A.EnumC0646w;
import A.EnumC0648x;
import A.EnumC0650y;
import A.InterfaceC0652z;
import A.i1;
import D.i;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.nio.BufferUnderflowException;
import p354x.C3236g0;

/* JADX INFO: renamed from: q.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class C3082h implements InterfaceC0652z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f44389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureResult f44390b;

    public C3082h(i1 i1Var, CaptureResult captureResult) {
        this.f44389a = i1Var;
        this.f44390b = captureResult;
    }

    @Override // A.InterfaceC0652z
    public long b() {
        Long l10 = (Long) this.f44390b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // A.InterfaceC0652z
    public i1 c() {
        return this.f44389a;
    }

    @Override // A.InterfaceC0652z
    public void d(i.b bVar) {
        super.d(bVar);
        try {
            Integer num = (Integer) this.f44390b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            C3236g0.l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f44390b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.f(l10.longValue());
        }
        Float f10 = (Float) this.f44390b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.l(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.f44390b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.f44390b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f11 = (Float) this.f44390b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.h(f11.floatValue());
        }
        Integer num3 = (Integer) this.f44390b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            i.c cVar = i.c.AUTO;
            if (num3.intValue() == 0) {
                cVar = i.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // A.InterfaceC0652z
    public EnumC0648x e() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return EnumC0648x.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC0648x.INACTIVE;
        }
        if (iIntValue == 1) {
            return EnumC0648x.METERING;
        }
        if (iIntValue == 2) {
            return EnumC0648x.CONVERGED;
        }
        if (iIntValue == 3) {
            return EnumC0648x.LOCKED;
        }
        C3236g0.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return EnumC0648x.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0650y f() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return EnumC0650y.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return EnumC0650y.NONE;
        }
        if (iIntValue == 2) {
            return EnumC0650y.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return EnumC0650y.FIRED;
        }
        C3236g0.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return EnumC0650y.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0646w g() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return EnumC0646w.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC0646w.OFF;
            case 1:
                return EnumC0646w.AUTO;
            case 2:
                return EnumC0646w.INCANDESCENT;
            case 3:
                return EnumC0646w.FLUORESCENT;
            case 4:
                return EnumC0646w.WARM_FLUORESCENT;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return EnumC0646w.DAYLIGHT;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return EnumC0646w.CLOUDY_DAYLIGHT;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return EnumC0646w.TWILIGHT;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return EnumC0646w.SHADE;
            default:
                return EnumC0646w.UNKNOWN;
        }
    }

    @Override // A.InterfaceC0652z
    public EnumC0642u h() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return EnumC0642u.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return EnumC0642u.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return EnumC0642u.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                C3236g0.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return EnumC0642u.UNKNOWN;
            }
        }
        return EnumC0642u.OFF;
    }

    @Override // A.InterfaceC0652z
    public EnumC0640t i() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return EnumC0640t.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC0640t.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC0640t.CONVERGED;
            }
            if (iIntValue == 3) {
                return EnumC0640t.LOCKED;
            }
            if (iIntValue == 4) {
                return EnumC0640t.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                C3236g0.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return EnumC0640t.UNKNOWN;
            }
        }
        return EnumC0640t.SEARCHING;
    }

    @Override // A.InterfaceC0652z
    public CaptureResult j() {
        return this.f44390b;
    }

    @Override // A.InterfaceC0652z
    public EnumC0638s k() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return EnumC0638s.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC0638s.OFF;
        }
        if (iIntValue == 1) {
            return EnumC0638s.ON;
        }
        if (iIntValue == 2) {
            return EnumC0638s.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return EnumC0638s.ON_ALWAYS_FLASH;
        }
        if (iIntValue == 4) {
            return EnumC0638s.ON_AUTO_FLASH_REDEYE;
        }
        if (iIntValue != 5) {
            return EnumC0638s.UNKNOWN;
        }
        return Build.VERSION.SDK_INT >= 28 ? EnumC0638s.ON_EXTERNAL_FLASH : EnumC0638s.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0644v l() {
        Integer num = (Integer) this.f44390b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return EnumC0644v.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC0644v.INACTIVE;
            case 1:
            case 3:
                return EnumC0644v.SCANNING;
            case 2:
                return EnumC0644v.PASSIVE_FOCUSED;
            case 4:
                return EnumC0644v.LOCKED_FOCUSED;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return EnumC0644v.LOCKED_NOT_FOCUSED;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return EnumC0644v.PASSIVE_NOT_FOCUSED;
            default:
                C3236g0.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return EnumC0644v.UNKNOWN;
        }
    }

    public C3082h(CaptureResult captureResult) {
        this(i1.b(), captureResult);
    }
}
