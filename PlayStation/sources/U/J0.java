package U;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: VideoRecordEvent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1126u f9026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1113i0 f9027b;

    /* JADX INFO: compiled from: VideoRecordEvent.java */
    public static final class a extends J0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AbstractC1127v f9028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Throwable f9030e;

        a(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0, AbstractC1127v abstractC1127v, int i10, Throwable th) {
            super(abstractC1126u, abstractC1113i0);
            this.f9028c = abstractC1127v;
            this.f9029d = i10;
            this.f9030e = th;
        }

        static String i(int i10) {
            switch (i10) {
                case 0:
                    return "ERROR_NONE";
                case 1:
                    return "ERROR_UNKNOWN";
                case 2:
                    return "ERROR_FILE_SIZE_LIMIT_REACHED";
                case 3:
                    return "ERROR_INSUFFICIENT_STORAGE";
                case 4:
                    return "ERROR_SOURCE_INACTIVE";
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return "ERROR_INVALID_OUTPUT_OPTIONS";
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return "ERROR_ENCODING_FAILED";
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return "ERROR_RECORDER_ERROR";
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return "ERROR_NO_VALID_DATA";
                case 9:
                    return "ERROR_DURATION_LIMIT_REACHED";
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return "ERROR_RECORDING_GARBAGE_COLLECTED";
                default:
                    return "Unknown(" + i10 + ")";
            }
        }

        public Throwable j() {
            return this.f9030e;
        }

        public int k() {
            return this.f9029d;
        }

        public AbstractC1127v l() {
            return this.f9028c;
        }

        public boolean m() {
            return this.f9029d != 0;
        }
    }

    /* JADX INFO: compiled from: VideoRecordEvent.java */
    public static final class b extends J0 {
        b(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
            super(abstractC1126u, abstractC1113i0);
        }
    }

    /* JADX INFO: compiled from: VideoRecordEvent.java */
    public static final class c extends J0 {
        c(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
            super(abstractC1126u, abstractC1113i0);
        }
    }

    /* JADX INFO: compiled from: VideoRecordEvent.java */
    public static final class d extends J0 {
        d(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
            super(abstractC1126u, abstractC1113i0);
        }
    }

    /* JADX INFO: compiled from: VideoRecordEvent.java */
    public static final class e extends J0 {
        e(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
            super(abstractC1126u, abstractC1113i0);
        }
    }

    J0(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
        this.f9026a = (AbstractC1126u) p340w0.f.g(abstractC1126u);
        this.f9027b = (AbstractC1113i0) p340w0.f.g(abstractC1113i0);
    }

    static a a(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0, AbstractC1127v abstractC1127v) {
        return new a(abstractC1126u, abstractC1113i0, abstractC1127v, 0, null);
    }

    static a b(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0, AbstractC1127v abstractC1127v, int i10, Throwable th) {
        p340w0.f.b(i10 != 0, "An error type is required.");
        return new a(abstractC1126u, abstractC1113i0, abstractC1127v, i10, th);
    }

    static b e(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
        return new b(abstractC1126u, abstractC1113i0);
    }

    static c f(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
        return new c(abstractC1126u, abstractC1113i0);
    }

    static d g(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
        return new d(abstractC1126u, abstractC1113i0);
    }

    static e h(AbstractC1126u abstractC1126u, AbstractC1113i0 abstractC1113i0) {
        return new e(abstractC1126u, abstractC1113i0);
    }

    public AbstractC1126u c() {
        return this.f9026a;
    }

    public AbstractC1113i0 d() {
        return this.f9027b;
    }
}
