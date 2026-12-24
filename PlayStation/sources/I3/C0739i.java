package I3;

import android.graphics.PointF;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: renamed from: I3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0739i implements N<D3.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0739i f3663a = new C0739i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3664b = J3.c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private C0739i() {
    }

    @Override // I3.N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public D3.b a(J3.c cVar, float f10) {
        D3.b.a aVar = D3.b.a.CENTER;
        cVar.p();
        D3.b.a aVar2 = aVar;
        String strE0 = null;
        String strE1 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        int iT = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zI = true;
        while (cVar.D()) {
            switch (cVar.v0(f3664b)) {
                case 0:
                    strE0 = cVar.e0();
                    break;
                case 1:
                    strE1 = cVar.e0();
                    break;
                case 2:
                    fS = (float) cVar.S();
                    break;
                case 3:
                    int iT2 = cVar.T();
                    aVar2 = D3.b.a.CENTER;
                    if (iT2 <= aVar2.ordinal() && iT2 >= 0) {
                        aVar2 = D3.b.a.values()[iT2];
                    }
                    break;
                case 4:
                    iT = cVar.T();
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    fS2 = (float) cVar.S();
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    fS3 = (float) cVar.S();
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    iD = s.d(cVar);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    iD2 = s.d(cVar);
                    break;
                case 9:
                    fS4 = (float) cVar.S();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    zI = cVar.I();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    cVar.c();
                    PointF pointF3 = new PointF(((float) cVar.S()) * f10, ((float) cVar.S()) * f10);
                    cVar.t();
                    pointF = pointF3;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    cVar.c();
                    PointF pointF4 = new PointF(((float) cVar.S()) * f10, ((float) cVar.S()) * f10);
                    cVar.t();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.B0();
                    cVar.L0();
                    break;
            }
        }
        cVar.A();
        return new D3.b(strE0, strE1, fS, aVar2, iT, fS2, fS3, iD, iD2, fS4, zI, pointF, pointF2);
    }
}
