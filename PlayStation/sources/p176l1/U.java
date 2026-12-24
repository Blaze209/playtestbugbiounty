package p176l1;

import V8.d;
import W8.f;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.math.RoundingMode;
import p037c1.S;

/* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class U implements M.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f38839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f38840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f38841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f38842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f38843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f38844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38845h;

    /* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f38846a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38847b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f38848c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f38849d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f38850e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f38851f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f38852g = 4;

        public U h() {
            return new U(this);
        }
    }

    protected U(a aVar) {
        this.f38839b = aVar.f38846a;
        this.f38840c = aVar.f38847b;
        this.f38841d = aVar.f38848c;
        this.f38842e = aVar.f38849d;
        this.f38843f = aVar.f38850e;
        this.f38844g = aVar.f38851f;
        this.f38845h = aVar.f38852g;
    }

    protected static int b(int i10, int i11, int i12) {
        return f.d(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    protected static int d(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 80000;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 768000;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 192000;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 2250000;
            case 9:
                return 40000;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 100000;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 16000;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    @Override // l1.M.e
    public int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) c(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }

    protected int c(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return g(i10, i14, i13);
        }
        if (i12 == 1) {
            return e(i11);
        }
        if (i12 == 2) {
            return f(i11, i15);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i10) {
        return f.d((((long) this.f38843f) * ((long) d(i10))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    protected int f(int i10, int i11) {
        int i12;
        int iD;
        int i13 = this.f38842e;
        if (i10 != 5) {
            if (i10 == 8) {
                i12 = this.f38845h;
            }
            if (i11 != -1) {
                iD = d.b(i11, 8, RoundingMode.CEILING);
            } else {
                iD = d(i10);
            }
            return f.d((((long) i13) * ((long) iD)) / 1000000);
        }
        i12 = this.f38844g;
        i13 *= i12;
        if (i11 != -1) {
            iD = d.b(i11, 8, RoundingMode.CEILING);
        } else {
            iD = d(i10);
        }
        return f.d((((long) i13) * ((long) iD)) / 1000000);
    }

    protected int g(int i10, int i11, int i12) {
        return S.s(i10 * this.f38841d, b(this.f38839b, i11, i12), b(this.f38840c, i11, i12));
    }
}
