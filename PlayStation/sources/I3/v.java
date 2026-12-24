package I3;

import android.graphics.Color;
import android.graphics.Rect;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collections;
import p358x3.C3296k;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3695a = J3.c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3696b = J3.c.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final J3.c.a f3697c = J3.c.a.a("ty", "nm");

    /* JADX INFO: compiled from: LayerParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3698a;

        static {
            int[] iArr = new int[G3.e.b.values().length];
            f3698a = iArr;
            try {
                iArr[G3.e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3698a[G3.e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static G3.e a(J3.c cVar, C3296k c3296k) {
        float f10;
        G3.e.b bVar = G3.e.b.NONE;
        F3.h hVar = F3.h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.p();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        G3.e.b bVar2 = bVar;
        F3.h hVar2 = hVar;
        G3.e.a aVar = null;
        String strE0 = null;
        E3.j jVarD = null;
        E3.k kVarA = null;
        E3.b bVarF = null;
        F3.a aVarB = null;
        C0740j c0740jB = null;
        long jT = 0;
        boolean z10 = false;
        int iT = 0;
        int iT2 = 0;
        int color = 0;
        boolean zI = false;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float f11 = 0.0f;
        long jT2 = -1;
        float fS5 = 1.0f;
        String strE1 = "UNSET";
        String strE2 = null;
        E3.n nVar = null;
        while (cVar.D()) {
            switch (cVar.v0(f3695a)) {
                case 0:
                    strE1 = cVar.e0();
                    break;
                case 1:
                    jT = cVar.T();
                    break;
                case 2:
                    strE0 = cVar.e0();
                    break;
                case 3:
                    int iT3 = cVar.T();
                    aVar = G3.e.a.UNKNOWN;
                    if (iT3 < aVar.ordinal()) {
                        aVar = G3.e.a.values()[iT3];
                    }
                    break;
                case 4:
                    jT2 = cVar.T();
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iT = (int) (cVar.T() * K3.j.e());
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iT2 = (int) (cVar.T() * K3.j.e());
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    color = Color.parseColor(cVar.e0());
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    nVar = C0733c.g(cVar, c3296k);
                    break;
                case 9:
                    int iT4 = cVar.T();
                    if (iT4 < G3.e.b.values().length) {
                        bVar2 = G3.e.b.values()[iT4];
                        int i10 = a.f3698a[bVar2.ordinal()];
                        if (i10 == 1) {
                            c3296k.a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            c3296k.a("Unsupported matte type: Luma Inverted");
                        }
                        c3296k.r(1);
                    } else {
                        c3296k.a("Unsupported matte type: " + iT4);
                    }
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    cVar.c();
                    while (cVar.D()) {
                        arrayList.add(x.a(cVar, c3296k));
                    }
                    c3296k.r(arrayList.size());
                    cVar.t();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    cVar.c();
                    while (cVar.D()) {
                        F3.c cVarA = C0738h.a(cVar, c3296k);
                        if (cVarA != null) {
                            arrayList2.add(cVarA);
                        }
                    }
                    cVar.t();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    cVar.p();
                    while (cVar.D()) {
                        int iV0 = cVar.v0(f3696b);
                        if (iV0 == 0) {
                            jVarD = C0734d.d(cVar, c3296k);
                        } else if (iV0 != 1) {
                            cVar.B0();
                            cVar.L0();
                        } else {
                            cVar.c();
                            if (cVar.D()) {
                                kVarA = C0732b.a(cVar, c3296k);
                            }
                            while (cVar.D()) {
                                cVar.L0();
                            }
                            cVar.t();
                        }
                    }
                    cVar.A();
                    break;
                case 13:
                    cVar.c();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.D()) {
                        cVar.p();
                        while (cVar.D()) {
                            int iV1 = cVar.v0(f3697c);
                            if (iV1 == 0) {
                                int iT5 = cVar.T();
                                if (iT5 == 29) {
                                    aVarB = C0735e.b(cVar, c3296k);
                                } else if (iT5 == 25) {
                                    c0740jB = new C0741k().b(cVar, c3296k);
                                }
                            } else if (iV1 != 1) {
                                cVar.B0();
                                cVar.L0();
                            } else {
                                arrayList3.add(cVar.e0());
                            }
                        }
                        cVar.A();
                    }
                    cVar.t();
                    c3296k.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fS5 = (float) cVar.S();
                    break;
                case 15:
                    fS2 = (float) cVar.S();
                    break;
                case 16:
                    fS3 = (float) (cVar.S() * ((double) K3.j.e()));
                    break;
                case 17:
                    fS4 = (float) (cVar.S() * ((double) K3.j.e()));
                    break;
                case 18:
                    fS = (float) cVar.S();
                    break;
                case 19:
                    f11 = (float) cVar.S();
                    break;
                case 20:
                    bVarF = C0734d.f(cVar, c3296k, false);
                    break;
                case 21:
                    strE2 = cVar.e0();
                    break;
                case 22:
                    zI = cVar.I();
                    break;
                case 23:
                    z10 = cVar.T() == 1;
                    break;
                case 24:
                    int iT6 = cVar.T();
                    if (iT6 < F3.h.values().length) {
                        hVar2 = F3.h.values()[iT6];
                    } else {
                        c3296k.a("Unsupported Blend Mode: " + iT6);
                        hVar2 = F3.h.NORMAL;
                    }
                    break;
                default:
                    cVar.B0();
                    cVar.L0();
                    break;
            }
        }
        cVar.A();
        ArrayList arrayList4 = new ArrayList();
        if (fS > 0.0f) {
            arrayList4.add(new L3.a(c3296k, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fS)));
            f10 = 0.0f;
        } else {
            f10 = 0.0f;
        }
        if (f11 <= f10) {
            f11 = c3296k.f();
        }
        arrayList4.add(new L3.a(c3296k, fValueOf2, fValueOf2, null, fS, Float.valueOf(f11)));
        arrayList4.add(new L3.a(c3296k, fValueOf, fValueOf, null, f11, Float.valueOf(Float.MAX_VALUE)));
        if (strE1.endsWith(".ai") || "ai".equals(strE2)) {
            c3296k.a("Convert your Illustrator layers to shape layers.");
        }
        if (z10 != 0) {
            if (nVar == null) {
                nVar = new E3.n();
            }
            nVar.m(z10);
        }
        return new G3.e(arrayList2, c3296k, strE1, jT, aVar, jT2, strE0, arrayList, nVar, iT, iT2, color, fS5, fS2, fS3, fS4, jVarD, kVarA, arrayList4, bVar2, bVarF, zI, aVarB, c0740jB, hVar2);
    }

    public static G3.e b(C3296k c3296k) {
        Rect rectB = c3296k.b();
        return new G3.e(Collections.emptyList(), c3296k, "__container", -1L, G3.e.a.PRE_COMP, -1L, null, Collections.emptyList(), new E3.n(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, Collections.emptyList(), G3.e.b.NONE, null, false, null, null, F3.h.NORMAL);
    }
}
