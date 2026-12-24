package androidx.media3.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaUtils.java */
/* JADX INFO: loaded from: classes.dex */
final class K6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.media3.session.legacy.e.C0244e f18464a = new androidx.media3.session.legacy.e.C0244e("androidx.media3.session.MediaLibraryService", null);

    public static boolean a(androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.r rVar2) {
        boolean z10 = rVar != null && rVar.A() == 7;
        boolean z11 = rVar2 != null && rVar2.A() == 7;
        if (z10 && z11) {
            return ((androidx.media3.session.legacy.r) p037c1.S.l(rVar)).r() == ((androidx.media3.session.legacy.r) p037c1.S.l(rVar2)).r() && TextUtils.equals(((androidx.media3.session.legacy.r) p037c1.S.l(rVar)).s(), ((androidx.media3.session.legacy.r) p037c1.S.l(rVar2)).s());
        }
        return z10 == z11;
    }

    public static boolean b(Z6 z10, Z6 z11) {
        Z0.N.e eVar = z10.f19019a;
        int i10 = eVar.f11961c;
        Z0.N.e eVar2 = z11.f19019a;
        return i10 == eVar2.f11961c && eVar.f11964f == eVar2.f11964f && eVar.f11967i == eVar2.f11967i && eVar.f11968j == eVar2.f11968j;
    }

    public static int c(long j10, long j11) {
        if (j10 == -9223372036854775807L || j11 == -9223372036854775807L) {
            return 0;
        }
        if (j11 == 0) {
            return 100;
        }
        return p037c1.S.s((int) ((j10 * 100) / j11), 0, 100);
    }

    public static int[] d(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public static long e(PlayerInfo playerInfo, long j10, long j11, long j12) {
        boolean z10 = playerInfo.f18763c.equals(Z6.f19008l) || j11 < playerInfo.f18763c.f19021c;
        if (!playerInfo.f18782v) {
            return (z10 || j10 == -9223372036854775807L) ? playerInfo.f18763c.f19019a.f11965g : j10;
        }
        if (!z10 && j10 != -9223372036854775807L) {
            return j10;
        }
        if (j12 == -9223372036854775807L) {
            j12 = SystemClock.elapsedRealtime() - playerInfo.f18763c.f19021c;
        }
        Z6 z11 = playerInfo.f18763c;
        long j13 = z11.f19019a.f11965g + ((long) (j12 * playerInfo.f18767g.f11943a));
        long j14 = z11.f19022d;
        return j14 != -9223372036854775807L ? Math.min(j13, j14) : j13;
    }

    public static Z0.N.b f(Z0.N.b bVar, Z0.N.b bVar2) {
        if (bVar == null || bVar2 == null) {
            return Z0.N.b.f11946b;
        }
        Z0.N.b.a aVar = new Z0.N.b.a();
        for (int i10 = 0; i10 < bVar.g(); i10++) {
            if (bVar2.c(bVar.f(i10))) {
                aVar.a(bVar.f(i10));
            }
        }
        return aVar.f();
    }

    public static Pair<PlayerInfo, PlayerInfo.c> g(PlayerInfo playerInfo, PlayerInfo.c cVar, PlayerInfo playerInfo2, PlayerInfo.c cVar2, Z0.N.b bVar) {
        PlayerInfo.c cVar3;
        if (cVar2.f18822a && bVar.c(17) && !cVar.f18822a) {
            playerInfo2 = playerInfo2.u(playerInfo.f18770j);
            cVar3 = new PlayerInfo.c(false, cVar2.f18823b);
        } else {
            cVar3 = cVar2;
        }
        if (cVar2.f18823b && bVar.c(30) && !cVar.f18823b) {
            playerInfo2 = playerInfo2.b(playerInfo.f18759D);
            cVar3 = new PlayerInfo.c(cVar3.f18822a, false);
        }
        return new Pair<>(playerInfo2, cVar3);
    }

    public static <T> List<T> h(List<T> list) {
        ArrayList arrayList = new ArrayList();
        for (T t10 : list) {
            if (t10 != null) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static void i(Z0.N n10, C1575m3.i iVar) {
        if (iVar.f19669b == -1) {
            if (n10.S0(20)) {
                n10.L(iVar.f19668a, true);
                return;
            } else {
                if (iVar.f19668a.isEmpty()) {
                    return;
                }
                n10.b0(iVar.f19668a.get(0), true);
                return;
            }
        }
        if (n10.S0(20)) {
            n10.X(iVar.f19668a, iVar.f19669b, iVar.f19670c);
        } else {
            if (iVar.f19668a.isEmpty()) {
                return;
            }
            n10.V(iVar.f19668a.get(0), iVar.f19670c);
        }
    }

    public static <T extends Parcelable> List<T> j(List<T> list, int i10) {
        ArrayList arrayList = new ArrayList();
        Parcel parcelObtain = Parcel.obtain();
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                T t10 = list.get(i11);
                parcelObtain.writeParcelable(t10, 0);
                if (parcelObtain.dataSize() >= i10) {
                    break;
                }
                arrayList.add(t10);
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        parcelObtain.recycle();
        return arrayList;
    }
}
