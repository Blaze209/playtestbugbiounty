package W9;

import V9.AbstractC1139c;
import V9.C1141e;
import V9.C1142f;
import V9.E;
import V9.H;
import V9.V;
import V9.c0;
import V9.r0;
import V9.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import p354x.r;

/* JADX INFO: compiled from: StateError+toCameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/r$a;", "LV9/c;", "a", "(Lx/r$a;)LV9/c;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    public static final AbstractC1139c a(r.a aVar) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        switch (aVar.d()) {
            case 1:
                return new c0(aVar.c());
            case 2:
                return new C1141e(aVar.c());
            case 3:
                return new r0(aVar.c());
            case 4:
                return new V(aVar.c());
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return new C1142f(aVar.c());
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return new H(aVar.c());
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return new E(aVar.c());
            default:
                return new u0(aVar.c());
        }
    }
}
