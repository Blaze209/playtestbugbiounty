package p279s;

import A.Z;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p234p.a;

/* JADX INFO: compiled from: CaptureRequestParameterCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ls/b;", "", "<init>", "()V", "Lp/a$a;", "options", "LA/Z$c;", "priority", "Lqc/E;", "a", "(Lp/a$a;LA/Z$c;)V", "camera-camera2_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45890a = new b();

    private b() {
    }

    public static final void a(a.C0479a options, Z.c priority) {
        l.g(options, "options");
        l.g(priority, "priority");
        if (Build.VERSION.SDK_INT >= 34) {
            options.g(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, priority);
        }
    }
}
