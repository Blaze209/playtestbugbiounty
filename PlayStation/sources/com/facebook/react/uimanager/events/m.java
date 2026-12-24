package com.facebook.react.uimanager.events;

import android.view.View;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.C1934n;

/* JADX INFO: compiled from: PointerEventHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: compiled from: PointerEventHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25397a;

        static {
            int[] iArr = new int[b.values().length];
            f25397a = iArr;
            try {
                iArr[b.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25397a[b.DOWN_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25397a[b.UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25397a[b.UP_CAPTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25397a[b.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25397a[b.CANCEL_CAPTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25397a[b.CLICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25397a[b.CLICK_CAPTURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: PointerEventHelper.java */
    public enum b {
        CANCEL,
        CANCEL_CAPTURE,
        CLICK,
        CLICK_CAPTURE,
        DOWN,
        DOWN_CAPTURE,
        ENTER,
        ENTER_CAPTURE,
        LEAVE,
        LEAVE_CAPTURE,
        MOVE,
        MOVE_CAPTURE,
        UP,
        UP_CAPTURE,
        OUT,
        OUT_CAPTURE,
        OVER,
        OVER_CAPTURE
    }

    public static int a(String str, int i10, int i11) {
        int i12 = 0;
        if ("touch".equals(str)) {
            return 0;
        }
        int i13 = i11 ^ i10;
        if (i13 == 0) {
            return -1;
        }
        if (i13 != 1) {
            i12 = 2;
            if (i13 != 2) {
                if (i13 == 4) {
                    return 1;
                }
                if (i13 != 8) {
                    return i13 != 16 ? -1 : 4;
                }
                return 3;
            }
        }
        return i12;
    }

    public static int b(String str, String str2, int i10) {
        if (g(str)) {
            return 0;
        }
        if ("touch".equals(str2)) {
            return 1;
        }
        return i10;
    }

    public static int c(String str) {
        if (str == null) {
            return 2;
        }
        switch (str) {
            case "topPointerEnter":
            case "topPointerLeave":
            case "topPointerMove":
            case "topPointerOver":
            case "topPointerOut":
                return 4;
            case "topPointerDown":
            case "topPointerUp":
            case "topPointerCancel":
                return 3;
            default:
                return 2;
        }
    }

    public static double d(int i10, String str) {
        return (g(str) || i10 == 0) ? 0.0d : 0.5d;
    }

    public static String e(int i10) {
        if (i10 == 1) {
            return "touch";
        }
        if (i10 != 2) {
            return i10 != 3 ? "" : "mouse";
        }
        return "pen";
    }

    public static boolean f(String str) {
        str.hashCode();
        switch (str) {
            case "topPointerDown":
            case "topPointerMove":
            case "topPointerOver":
            case "topPointerUp":
            case "topPointerCancel":
            case "topPointerOut":
                return true;
            default:
                return false;
        }
    }

    public static boolean g(String str) {
        str.hashCode();
        switch (str) {
            case "topPointerLeave":
            case "topPointerUp":
            case "topPointerOut":
                return true;
            default:
                return false;
        }
    }

    public static boolean h(View view, b bVar) {
        if (view == null) {
            return true;
        }
        switch (a.f25397a[bVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return true;
            default:
                Integer num = (Integer) view.getTag(C1934n.f24966q);
                return (num == null || (num.intValue() & (1 << bVar.ordinal())) == 0) ? false : true;
        }
    }
}
