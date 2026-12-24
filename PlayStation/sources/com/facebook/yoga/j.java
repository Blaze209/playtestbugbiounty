package com.facebook.yoga;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: YogaEdge.java */
/* JADX INFO: loaded from: classes2.dex */
public enum j {
    LEFT(0),
    TOP(1),
    RIGHT(2),
    BOTTOM(3),
    START(4),
    END(5),
    HORIZONTAL(6),
    VERTICAL(7),
    ALL(8);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26240q;

    j(int i10) {
        this.f26240q = i10;
    }

    public static j d(int i10) {
        switch (i10) {
            case 0:
                return LEFT;
            case 1:
                return TOP;
            case 2:
                return RIGHT;
            case 3:
                return BOTTOM;
            case 4:
                return START;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return END;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return HORIZONTAL;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return VERTICAL;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return ALL;
            default:
                throw new IllegalArgumentException("Unknown enum value: " + i10);
        }
    }

    public int e() {
        return this.f26240q;
    }
}
