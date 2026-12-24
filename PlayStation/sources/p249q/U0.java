package p249q;

import A.J;
import A.T;
import androidx.p018lifecycle.AbstractC1449t;
import androidx.p018lifecycle.w;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.Objects;
import p354x.C3236g0;
import p354x.r;

/* JADX INFO: compiled from: CameraStateMachine.java */
/* JADX INFO: loaded from: classes.dex */
class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f44207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<r> f44208b;

    /* JADX INFO: compiled from: CameraStateMachine.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44209a;

        static {
            int[] iArr = new int[J.a.values().length];
            f44209a = iArr;
            try {
                iArr[J.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44209a[J.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44209a[J.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44209a[J.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44209a[J.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44209a[J.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44209a[J.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44209a[J.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    U0(T t10) {
        this.f44207a = t10;
        w<r> wVar = new w<>();
        this.f44208b = wVar;
        wVar.m(r.a(r.b.CLOSED));
    }

    private r b() {
        return this.f44207a.c() ? r.a(r.b.OPENING) : r.a(r.b.PENDING_OPEN);
    }

    public AbstractC1449t<r> a() {
        return this.f44208b;
    }

    public void c(J.a aVar, r.a aVar2) {
        r rVarB;
        switch (a.f44209a[aVar.ordinal()]) {
            case 1:
                rVarB = b();
                break;
            case 2:
                rVarB = r.b(r.b.OPENING, aVar2);
                break;
            case 3:
            case 4:
                rVarB = r.b(r.b.OPEN, aVar2);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                rVarB = r.b(r.b.CLOSING, aVar2);
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                rVarB = r.b(r.b.CLOSED, aVar2);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        C3236g0.a("CameraStateMachine", "New public camera state " + rVarB + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f44208b.f(), rVarB)) {
            return;
        }
        C3236g0.a("CameraStateMachine", "Publishing new public camera state " + rVarB);
        this.f44208b.m(rVarB);
    }
}
