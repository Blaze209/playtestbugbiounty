package W9;

import U.J0;
import V9.F;
import V9.G;
import V9.J;
import V9.S;
import V9.X;
import V9.g0;
import V9.o0;
import V9.v0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoRecordEvent+toCameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LU/J0$a;", "LV9/o0;", "a", "(LU/J0$a;)LV9/o0;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n {
    public static final o0 a(J0.a aVar) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        if (!aVar.m()) {
            return null;
        }
        switch (aVar.k()) {
            case 0:
                return null;
            case 1:
                return new v0(false, aVar.j());
            case 2:
                return new J(aVar.j());
            case 3:
                return new S(aVar.j());
            case 4:
                return new g0(aVar.j());
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return new X(aVar.j());
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return new G(aVar.j());
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return new v0(false, aVar.j());
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return new g0(aVar.j());
            case 9:
                return new F(aVar.j());
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return new v0(true, aVar.j());
            default:
                return new v0(false, aVar.j());
        }
    }
}
