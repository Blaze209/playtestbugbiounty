package androidx.camera.core.internal.compat.quirk;

import A.P0;
import A.q1;
import A.r1;
import Zd.l;
import android.annotation.SuppressLint;
import android.os.Build;
import app.notifee.core.event.NotificationEvent;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import p354x.K0;
import p354x.r0;

/* JADX INFO: compiled from: PreviewGreenTintQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/camera/core/internal/compat/quirk/PreviewGreenTintQuirk;", "LA/P0;", "<init>", "()V", "", "h", "()Z", "", "cameraId", "", "Lx/K0;", "appUseCases", "i", "(Ljava/lang/String;Ljava/util/Collection;)Z", "j", "g", "isMotoE20", "camera-core_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class PreviewGreenTintQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PreviewGreenTintQuirk f15139a = new PreviewGreenTintQuirk();

    private PreviewGreenTintQuirk() {
    }

    private final boolean g() {
        return l.t("motorola", Build.BRAND, true) && l.t("moto e20", Build.MODEL, true);
    }

    public static final boolean h() {
        return f15139a.g();
    }

    public static final boolean i(String cameraId, Collection<? extends K0> appUseCases) {
        kotlin.jvm.internal.l.g(cameraId, "cameraId");
        kotlin.jvm.internal.l.g(appUseCases, "appUseCases");
        PreviewGreenTintQuirk previewGreenTintQuirk = f15139a;
        if (previewGreenTintQuirk.g()) {
            return previewGreenTintQuirk.j(cameraId, appUseCases);
        }
        return false;
    }

    private final boolean j(String cameraId, Collection<? extends K0> appUseCases) {
        boolean z10;
        boolean z11;
        if (!kotlin.jvm.internal.l.c(cameraId, "0") || appUseCases.size() != 2) {
            return false;
        }
        if (!appUseCases.isEmpty()) {
            Iterator<T> it = appUseCases.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((K0) it.next()) instanceof r0) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!appUseCases.isEmpty()) {
            Iterator<T> it2 = appUseCases.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z11 = false;
                    break;
                }
                K0 k10 = (K0) it2.next();
                if (k10.k().b(q1.f312C) && k10.k().F() == r1.b.VIDEO_CAPTURE) {
                    z11 = true;
                    break;
                }
            }
        } else {
            z11 = false;
            break;
        }
        return z10 && z11;
    }
}
