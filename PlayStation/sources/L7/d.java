package L7;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static String a(int i10) {
        switch (i10) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                return "unknown status code: " + i10;
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "INVALID_ACCOUNT";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "RESOLUTION_REQUIRED";
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return "NETWORK_ERROR";
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return "INTERNAL_ERROR";
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }
}
