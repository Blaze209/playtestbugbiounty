package K6;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LogicalEdge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"LK6/m;", "", "<init>", "(Ljava/lang/String;I)V", "", "d", "()I", "q", "f", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum m {
    ALL { // from class: K6.m.a
        @Override // K6.m
        public int d() {
            return 8;
        }
    },
    LEFT { // from class: K6.m.i
        @Override // K6.m
        public int d() {
            return 0;
        }
    },
    RIGHT { // from class: K6.m.j
        @Override // K6.m
        public int d() {
            return 2;
        }
    },
    TOP { // from class: K6.m.l
        @Override // K6.m
        public int d() {
            return 1;
        }
    },
    BOTTOM { // from class: K6.m.e
        @Override // K6.m
        public int d() {
            return 3;
        }
    },
    START { // from class: K6.m.k
        @Override // K6.m
        public int d() {
            return 4;
        }
    },
    END { // from class: K6.m.g
        @Override // K6.m
        public int d() {
            return 5;
        }
    },
    HORIZONTAL { // from class: K6.m.h
        @Override // K6.m
        public int d() {
            return 6;
        }
    },
    VERTICAL { // from class: K6.m.m
        @Override // K6.m
        public int d() {
            return 7;
        }
    },
    BLOCK_START { // from class: K6.m.d
        @Override // K6.m
        public int d() {
            return 11;
        }
    },
    BLOCK_END { // from class: K6.m.c
        @Override // K6.m
        public int d() {
            return 10;
        }
    },
    BLOCK { // from class: K6.m.b
        @Override // K6.m
        public int d() {
            return 9;
        }
    };


    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f4980H = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: K6.m$f, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LogicalEdge.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LK6/m$f;", "", "<init>", "()V", "", "spacingType", "LK6/m;", "a", "(I)LK6/m;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a(int spacingType) {
            switch (spacingType) {
                case 0:
                    return m.LEFT;
                case 1:
                    return m.TOP;
                case 2:
                    return m.RIGHT;
                case 3:
                    return m.BOTTOM;
                case 4:
                    return m.START;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return m.END;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return m.HORIZONTAL;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return m.VERTICAL;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return m.ALL;
                case 9:
                    return m.BLOCK;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return m.BLOCK_END;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    return m.BLOCK_START;
                default:
                    throw new IllegalArgumentException("Unknown spacing type: " + spacingType);
            }
        }

        private Companion() {
        }
    }

    /* synthetic */ m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int d();
}
