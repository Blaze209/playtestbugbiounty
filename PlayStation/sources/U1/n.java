package U1;

import T8.AbstractC1093y;
import Z0.G;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: TextInformationFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    public final String f9399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AbstractC1093y<String> f9400w;

    /* JADX INFO: compiled from: TextInformationFrame.java */
    class a implements Parcelable.Creator<n> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            return new n(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i10) {
            return new n[i10];
        }
    }

    /* synthetic */ n(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static List<Integer> a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Z0.H.b
    public void d(G.b bVar) {
        String str = this.f9386q;
        str.hashCode();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 22;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    bVar.O(this.f9400w.get(0));
                    break;
                case 1:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    bVar.T(this.f9400w.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = this.f9400w.get(0);
                    bVar.h0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).g0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.P(this.f9400w.get(0));
                    break;
                case 4:
                case 19:
                    bVar.N(this.f9400w.get(0));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case 20:
                    bVar.U(this.f9400w.get(0));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                case 21:
                    String[] strArrC1 = S.C1(this.f9400w.get(0), "/");
                    bVar.r0(Integer.valueOf(Integer.parseInt(strArrC1[0]))).q0(strArrC1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrC1[1])) : null);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case 17:
                    bVar.o0(this.f9400w.get(0));
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                case 16:
                    bVar.t0(this.f9400w.get(0));
                    break;
                case 9:
                case 22:
                    bVar.i0(Integer.valueOf(Integer.parseInt(this.f9400w.get(0))));
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    Integer numN = W8.f.n(this.f9400w.get(0));
                    if (numN != null) {
                        String strA = j.a(numN.intValue());
                        if (strA != null) {
                            bVar.b0(strA);
                        }
                    } else {
                        bVar.b0(this.f9400w.get(0));
                    }
                    break;
                case 14:
                    List<Integer> listA = a(this.f9400w.get(0));
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.g0(listA.get(2));
                            }
                        }
                        bVar.h0(listA.get(1));
                    }
                    bVar.i0(listA.get(0));
                    break;
                case 15:
                    List<Integer> listA2 = a(this.f9400w.get(0));
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.j0(listA2.get(2));
                            }
                        }
                        bVar.k0(listA2.get(1));
                    }
                    bVar.l0(listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return S.f(this.f9386q, nVar.f9386q) && S.f(this.f9398u, nVar.f9398u) && this.f9400w.equals(nVar.f9400w);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f9386q.hashCode()) * 31;
        String str = this.f9398u;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f9400w.hashCode();
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": description=" + this.f9398u + ": values=" + this.f9400w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9386q);
        parcel.writeString(this.f9398u);
        parcel.writeStringArray((String[]) this.f9400w.toArray(new String[0]));
    }

    public n(String str, String str2, List<String> list) {
        super(str);
        C1774a.a(!list.isEmpty());
        this.f9398u = str2;
        AbstractC1093y<String> abstractC1093yV = AbstractC1093y.v(list);
        this.f9400w = abstractC1093yV;
        this.f9399v = abstractC1093yV.get(0);
    }

    private n(Parcel parcel) {
        this((String) C1774a.f(parcel.readString()), parcel.readString(), AbstractC1093y.w((String[]) C1774a.f(parcel.createStringArray())));
    }
}
