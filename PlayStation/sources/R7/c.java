package R7;

import M7.C0860j;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c extends b {
    public static final Parcelable.Creator<c> CREATOR = new k();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f7822q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Parcel f7823u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f7824v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final h f7825w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f7826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f7827y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f7828z;

    c(int i10, Parcel parcel, h hVar) {
        this.f7822q = i10;
        this.f7823u = (Parcel) C0860j.l(parcel);
        this.f7825w = hVar;
        this.f7826x = hVar == null ? null : hVar.i();
        this.f7827y = 2;
    }

    private final void t(StringBuilder sb2, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((a.C0109a) entry.getValue()).x(), entry);
        }
        sb2.append('{');
        int iK = N7.b.K(parcel);
        boolean z10 = false;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(N7.b.v(iB));
            if (entry2 != null) {
                if (z10) {
                    sb2.append(",");
                }
                String str = (String) entry2.getKey();
                a.C0109a c0109a = (a.C0109a) entry2.getValue();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (c0109a.E()) {
                    int i10 = c0109a.f7818w;
                    switch (i10) {
                        case 0:
                            x(sb2, c0109a, a.p(c0109a, Integer.valueOf(N7.b.D(parcel, iB))));
                            break;
                        case 1:
                            x(sb2, c0109a, a.p(c0109a, N7.b.c(parcel, iB)));
                            break;
                        case 2:
                            x(sb2, c0109a, a.p(c0109a, Long.valueOf(N7.b.F(parcel, iB))));
                            break;
                        case 3:
                            x(sb2, c0109a, a.p(c0109a, Float.valueOf(N7.b.A(parcel, iB))));
                            break;
                        case 4:
                            x(sb2, c0109a, a.p(c0109a, Double.valueOf(N7.b.y(parcel, iB))));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            x(sb2, c0109a, a.p(c0109a, N7.b.a(parcel, iB)));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            x(sb2, c0109a, a.p(c0109a, Boolean.valueOf(N7.b.w(parcel, iB))));
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            x(sb2, c0109a, a.p(c0109a, N7.b.p(parcel, iB)));
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        case 9:
                            x(sb2, c0109a, a.p(c0109a, N7.b.g(parcel, iB)));
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            Bundle bundleF = N7.b.f(parcel, iB);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleF.keySet()) {
                                map2.put(str2, (String) C0860j.l(bundleF.getString(str2)));
                            }
                            x(sb2, c0109a, a.p(c0109a, map2));
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i10);
                    }
                } else if (c0109a.f7819x) {
                    sb2.append("[");
                    switch (c0109a.f7818w) {
                        case 0:
                            T7.b.e(sb2, N7.b.k(parcel, iB));
                            break;
                        case 1:
                            T7.b.g(sb2, N7.b.d(parcel, iB));
                            break;
                        case 2:
                            T7.b.f(sb2, N7.b.l(parcel, iB));
                            break;
                        case 3:
                            T7.b.d(sb2, N7.b.j(parcel, iB));
                            break;
                        case 4:
                            T7.b.c(sb2, N7.b.i(parcel, iB));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            T7.b.g(sb2, N7.b.b(parcel, iB));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            T7.b.h(sb2, N7.b.e(parcel, iB));
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            T7.b.i(sb2, N7.b.q(parcel, iB));
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        case 9:
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            Parcel[] parcelArrN = N7.b.n(parcel, iB);
                            int length = parcelArrN.length;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    sb2.append(",");
                                }
                                parcelArrN[i11].setDataPosition(0);
                                t(sb2, c0109a.C(), parcelArrN[i11]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb2.append("]");
                } else {
                    switch (c0109a.f7818w) {
                        case 0:
                            sb2.append(N7.b.D(parcel, iB));
                            break;
                        case 1:
                            sb2.append(N7.b.c(parcel, iB));
                            break;
                        case 2:
                            sb2.append(N7.b.F(parcel, iB));
                            break;
                        case 3:
                            sb2.append(N7.b.A(parcel, iB));
                            break;
                        case 4:
                            sb2.append(N7.b.y(parcel, iB));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            sb2.append(N7.b.a(parcel, iB));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            sb2.append(N7.b.w(parcel, iB));
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            String strP = N7.b.p(parcel, iB);
                            sb2.append("\"");
                            sb2.append(T7.j.a(strP));
                            sb2.append("\"");
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            byte[] bArrG = N7.b.g(parcel, iB);
                            sb2.append("\"");
                            sb2.append(T7.c.a(bArrG));
                            sb2.append("\"");
                            break;
                        case 9:
                            byte[] bArrG2 = N7.b.g(parcel, iB);
                            sb2.append("\"");
                            sb2.append(T7.c.b(bArrG2));
                            sb2.append("\"");
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            Bundle bundleF2 = N7.b.f(parcel, iB);
                            Set<String> setKeySet = bundleF2.keySet();
                            sb2.append("{");
                            boolean z11 = true;
                            for (String str3 : setKeySet) {
                                if (!z11) {
                                    sb2.append(",");
                                }
                                sb2.append("\"");
                                sb2.append(str3);
                                sb2.append("\":\"");
                                sb2.append(T7.j.a(bundleF2.getString(str3)));
                                sb2.append("\"");
                                z11 = false;
                            }
                            sb2.append("}");
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            Parcel parcelM = N7.b.m(parcel, iB);
                            parcelM.setDataPosition(0);
                            t(sb2, c0109a.C(), parcelM);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z10 = true;
            }
        }
        if (parcel.dataPosition() == iK) {
            sb2.append('}');
            return;
        }
        throw new N7.b.a("Overread allowed size end=" + iK, parcel);
    }

    private static final void w(StringBuilder sb2, int i10, Object obj) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                sb2.append(obj);
                return;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                sb2.append("\"");
                sb2.append(T7.j.a(C0860j.l(obj).toString()));
                sb2.append("\"");
                return;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                sb2.append("\"");
                sb2.append(T7.c.a((byte[]) obj));
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                sb2.append(T7.c.b((byte[]) obj));
                sb2.append("\"");
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                T7.k.a(sb2, (HashMap) C0860j.l(obj));
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i10);
        }
    }

    private static final void x(StringBuilder sb2, a.C0109a c0109a, Object obj) {
        if (!c0109a.f7817v) {
            w(sb2, c0109a.f7816u, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb2.append("[");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 != 0) {
                sb2.append(",");
            }
            w(sb2, c0109a.f7816u, arrayList.get(i10));
        }
        sb2.append("]");
    }

    @Override // R7.a
    public final Map<String, a.C0109a<?, ?>> a() {
        h hVar = this.f7825w;
        if (hVar == null) {
            return null;
        }
        return hVar.p((String) C0860j.l(this.f7826x));
    }

    @Override // R7.b, R7.a
    public final Object c(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // R7.b, R7.a
    public final boolean i(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel s() {
        int i10 = this.f7827y;
        if (i10 == 0) {
            int iA = N7.c.a(this.f7823u);
            this.f7828z = iA;
            N7.c.b(this.f7823u, iA);
            this.f7827y = 2;
        } else if (i10 == 1) {
            N7.c.b(this.f7823u, this.f7828z);
            this.f7827y = 2;
        }
        return this.f7823u;
    }

    @Override // R7.a
    public final String toString() {
        C0860j.m(this.f7825w, "Cannot convert to JSON on client side.");
        Parcel parcelS = s();
        parcelS.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        t(sb2, (Map) C0860j.l(this.f7825w.p((String) C0860j.l(this.f7826x))), parcelS);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        h hVar;
        int i11 = this.f7822q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.p(parcel, 2, s(), false);
        int i12 = this.f7824v;
        if (i12 != 0) {
            hVar = i12 != 1 ? this.f7825w : this.f7825w;
        } else {
            hVar = null;
        }
        N7.c.q(parcel, 3, hVar, i10, false);
        N7.c.b(parcel, iA);
    }
}
