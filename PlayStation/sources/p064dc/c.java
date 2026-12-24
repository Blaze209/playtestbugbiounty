package p064dc;

import androidx.fragment.app.x;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.swmansion.rnscreens.C2099q;
import com.swmansion.rnscreens.C2101t;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: FragmentTransactionKt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/fragment/app/x;", "Lcom/swmansion/rnscreens/t$d;", "stackAnimation", "", "shouldUseOpenAnimation", "Lqc/E;", "a", "(Landroidx/fragment/app/x;Lcom/swmansion/rnscreens/t$d;Z)V", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: compiled from: FragmentTransactionKt.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31197a;

        static {
            int[] iArr = new int[C2101t.d.values().length];
            try {
                iArr[C2101t.d.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2101t.d.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2101t.d.FADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2101t.d.SLIDE_FROM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C2101t.d.SLIDE_FROM_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C2101t.d.SLIDE_FROM_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C2101t.d.FADE_FROM_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C2101t.d.IOS_FROM_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C2101t.d.IOS_FROM_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f31197a = iArr;
        }
    }

    public static final void a(x xVar, C2101t.d stackAnimation, boolean z10) {
        l.g(xVar, "<this>");
        l.g(stackAnimation, "stackAnimation");
        if (z10) {
            switch (a.f31197a[stackAnimation.ordinal()]) {
                case 1:
                    xVar.q(C2099q.f30469a, C2099q.f30470b);
                    return;
                case 2:
                    int i10 = C2099q.f30485q;
                    xVar.q(i10, i10);
                    return;
                case 3:
                    xVar.q(C2099q.f30474f, C2099q.f30475g);
                    return;
                case 4:
                    xVar.q(C2099q.f30491w, C2099q.f30493y);
                    return;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    xVar.q(C2099q.f30490v, C2099q.f30494z);
                    return;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    xVar.q(C2099q.f30489u, C2099q.f30488t);
                    return;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    xVar.q(C2099q.f30473e, C2099q.f30487s);
                    return;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    xVar.q(C2099q.f30484p, C2099q.f30482n);
                    return;
                case 9:
                    xVar.q(C2099q.f30480l, C2099q.f30478j);
                    return;
                default:
                    throw new p262qc.l();
            }
        }
        switch (a.f31197a[stackAnimation.ordinal()]) {
            case 1:
                xVar.q(C2099q.f30471c, C2099q.f30472d);
                return;
            case 2:
                int i11 = C2099q.f30485q;
                xVar.q(i11, i11);
                return;
            case 3:
                xVar.q(C2099q.f30474f, C2099q.f30475g);
                return;
            case 4:
                xVar.q(C2099q.f30490v, C2099q.f30494z);
                return;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                xVar.q(C2099q.f30491w, C2099q.f30493y);
                return;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                xVar.q(C2099q.f30488t, C2099q.f30492x);
                return;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                xVar.q(C2099q.f30486r, C2099q.f30476h);
                return;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                xVar.q(C2099q.f30481m, C2099q.f30483o);
                return;
            case 9:
                xVar.q(C2099q.f30477i, C2099q.f30479k);
                return;
            default:
                throw new p262qc.l();
        }
    }
}
