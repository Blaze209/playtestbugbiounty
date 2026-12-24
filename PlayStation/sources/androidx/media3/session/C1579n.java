package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1257a;
import Z0.C1259c;
import Z0.C1270n;
import Z0.C1279x;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LegacyConversions.java */
/* JADX INFO: loaded from: classes.dex */
class C1579n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.media3.session.legacy.e.C0244e f19681a = new androidx.media3.session.legacy.e.C0244e("androidx.media3.session.MediaLibraryService", null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T8.C<String> f19682b = T8.C.D("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");

    /* JADX INFO: renamed from: androidx.media3.session.n$b */
    /* JADX INFO: compiled from: LegacyConversions.java */
    public static class b extends Exception {
        private b(String str) {
            super(str);
        }
    }

    public static List<Z0.A> A(Z0.Y y10) {
        ArrayList arrayList = new ArrayList();
        Z0.Y.d dVar = new Z0.Y.d();
        for (int i10 = 0; i10 < y10.t(); i10++) {
            arrayList.add(y10.r(i10, dVar).f12029c);
        }
        return arrayList;
    }

    public static Z0.G B(androidx.media3.session.legacy.i iVar, int i10) {
        return C(iVar, i10, false, true);
    }

    private static Z0.G C(androidx.media3.session.legacy.i iVar, int i10, boolean z10, boolean z11) {
        byte[] bArrG;
        if (iVar == null) {
            return Z0.G.f11814J;
        }
        Z0.G.b bVar = new Z0.G.b();
        bVar.n0(iVar.t()).V(iVar.b()).R(iVar.i()).s0(S(androidx.media3.session.legacy.s.z(i10)));
        Bitmap bitmapG = iVar.g();
        if (bitmapG != null) {
            try {
                bArrG = g(bitmapG);
            } catch (IOException e10) {
                p037c1.r.j("LegacyConversions", "Failed to convert iconBitmap to artworkData", e10);
                bArrG = null;
            }
            bVar.Q(bArrG, 3);
        }
        Bundle bundleC = iVar.c();
        Bundle bundle = bundleC != null ? new Bundle(bundleC) : null;
        if (bundle != null && bundle.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            bVar.a0(Integer.valueOf(n(bundle.getLong("android.media.extra.BT_FOLDER_TYPE"))));
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        bVar.c0(Boolean.valueOf(z10));
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            bVar.e0(Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle == null || !bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            bVar.o0(iVar.w());
        } else {
            bVar.o0(bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title"));
            bVar.X(iVar.w());
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle != null && !bundle.isEmpty()) {
            bVar.Z(bundle);
        }
        bVar.d0(Boolean.valueOf(z11));
        return bVar.I();
    }

    public static Z0.G D(androidx.media3.session.legacy.j jVar, int i10) {
        if (jVar == null) {
            return Z0.G.f11814J;
        }
        Z0.G.b bVar = new Z0.G.b();
        CharSequence charSequenceT = jVar.t("android.media.metadata.TITLE");
        CharSequence charSequenceT2 = jVar.t("android.media.metadata.DISPLAY_TITLE");
        Z0.G.b bVarO0 = bVar.o0(charSequenceT != null ? charSequenceT : charSequenceT2);
        if (charSequenceT == null) {
            charSequenceT2 = null;
        }
        bVarO0.X(charSequenceT2).n0(jVar.t("android.media.metadata.DISPLAY_SUBTITLE")).V(jVar.t("android.media.metadata.DISPLAY_DESCRIPTION")).P(jVar.t("android.media.metadata.ARTIST")).O(jVar.t("android.media.metadata.ALBUM")).N(jVar.t("android.media.metadata.ALBUM_ARTIST")).f0(S(jVar.r("android.media.metadata.RATING")));
        if (jVar.a("android.media.metadata.DURATION")) {
            long jI = jVar.i("android.media.metadata.DURATION");
            if (jI >= 0) {
                bVar.Y(Long.valueOf(jI));
            }
        }
        Z0.Q qS = S(jVar.r("android.media.metadata.USER_RATING"));
        if (qS != null) {
            bVar.s0(qS);
        } else {
            bVar.s0(S(androidx.media3.session.legacy.s.z(i10)));
        }
        if (jVar.a("android.media.metadata.YEAR")) {
            bVar.i0(Integer.valueOf((int) jVar.i("android.media.metadata.YEAR")));
        }
        String strF0 = f0(jVar, "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI");
        if (strF0 != null) {
            bVar.R(Uri.parse(strF0));
        }
        Bitmap bitmapE0 = e0(jVar, "android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART");
        if (bitmapE0 != null) {
            try {
                bVar.Q(g(bitmapE0), 3);
            } catch (IOException e10) {
                p037c1.r.j("LegacyConversions", "Failed to convert artworkBitmap to artworkData", e10);
            }
        }
        boolean zA = jVar.a("android.media.metadata.BT_FOLDER_TYPE");
        bVar.c0(Boolean.valueOf(zA));
        if (zA) {
            bVar.a0(Integer.valueOf(n(jVar.i("android.media.metadata.BT_FOLDER_TYPE"))));
        }
        if (jVar.a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            bVar.e0(Integer.valueOf((int) jVar.i("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")));
        }
        bVar.d0(Boolean.TRUE);
        Bundle bundleG = jVar.g();
        T8.e0<String> it = f19682b.iterator();
        while (it.hasNext()) {
            bundleG.remove(it.next());
        }
        if (!bundleG.isEmpty()) {
            bVar.Z(bundleG);
        }
        return bVar.I();
    }

    public static Z0.G E(CharSequence charSequence) {
        return charSequence == null ? Z0.G.f11814J : new Z0.G.b().o0(charSequence).I();
    }

    public static androidx.media3.session.legacy.j F(Z0.G g10, String str, Uri uri, long j10, Bitmap bitmap) {
        Long l10;
        androidx.media3.session.legacy.j.b bVarE = new androidx.media3.session.legacy.j.b().e("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = g10.f11858a;
        if (charSequence != null) {
            bVarE.f("android.media.metadata.TITLE", charSequence);
        }
        CharSequence charSequence2 = g10.f11862e;
        if (charSequence2 != null) {
            bVarE.f("android.media.metadata.DISPLAY_TITLE", charSequence2);
        }
        CharSequence charSequence3 = g10.f11863f;
        if (charSequence3 != null) {
            bVarE.f("android.media.metadata.DISPLAY_SUBTITLE", charSequence3);
        }
        CharSequence charSequence4 = g10.f11864g;
        if (charSequence4 != null) {
            bVarE.f("android.media.metadata.DISPLAY_DESCRIPTION", charSequence4);
        }
        CharSequence charSequence5 = g10.f11859b;
        if (charSequence5 != null) {
            bVarE.f("android.media.metadata.ARTIST", charSequence5);
        }
        CharSequence charSequence6 = g10.f11860c;
        if (charSequence6 != null) {
            bVarE.f("android.media.metadata.ALBUM", charSequence6);
        }
        CharSequence charSequence7 = g10.f11861d;
        if (charSequence7 != null) {
            bVarE.f("android.media.metadata.ALBUM_ARTIST", charSequence7);
        }
        Integer num = g10.f11877t;
        if (num != null) {
            bVarE.c("android.media.metadata.YEAR", num.intValue());
        }
        if (uri != null) {
            bVarE.e("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = g10.f11870m;
        if (uri2 != null) {
            bVarE.e("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            bVarE.e("android.media.metadata.ALBUM_ART_URI", g10.f11870m.toString());
        }
        if (bitmap != null) {
            bVarE.b("android.media.metadata.DISPLAY_ICON", bitmap);
            bVarE.b("android.media.metadata.ALBUM_ART", bitmap);
        }
        Integer num2 = g10.f11873p;
        if (num2 != null && num2.intValue() != -1) {
            bVarE.c("android.media.metadata.BT_FOLDER_TYPE", m(g10.f11873p.intValue()));
        }
        if (j10 == -9223372036854775807L && (l10 = g10.f11865h) != null) {
            j10 = l10.longValue();
        }
        if (j10 != -9223372036854775807L) {
            bVarE.c("android.media.metadata.DURATION", j10);
        }
        androidx.media3.session.legacy.s sVarT = T(g10.f11866i);
        if (sVarT != null) {
            bVarE.d("android.media.metadata.USER_RATING", sVarT);
        }
        androidx.media3.session.legacy.s sVarT2 = T(g10.f11867j);
        if (sVarT2 != null) {
            bVarE.d("android.media.metadata.RATING", sVarT2);
        }
        Integer num3 = g10.f11856H;
        if (num3 != null) {
            bVarE.c("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num3.intValue());
        }
        Bundle bundle = g10.f11857I;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = g10.f11857I.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    bVarE.f(str2, (CharSequence) obj);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    bVarE.c(str2, ((Number) obj).longValue());
                }
            }
        }
        return bVarE.a();
    }

    public static Z0.Y.b G(int i10) {
        Z0.Y.b bVar = new Z0.Y.b();
        bVar.w(null, null, i10, -9223372036854775807L, 0L, C1257a.f12043g, true);
        return bVar;
    }

    public static boolean H(androidx.media3.session.legacy.r rVar) {
        if (rVar == null) {
            return false;
        }
        switch (rVar.A()) {
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return true;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            default:
                return false;
        }
    }

    public static Z0.L I(androidx.media3.session.legacy.r rVar) {
        if (rVar == null || rVar.A() != 7) {
            return null;
        }
        CharSequence charSequenceS = rVar.s();
        Bundle bundleT = rVar.t();
        String string = charSequenceS != null ? charSequenceS.toString() : null;
        int iJ = J(rVar.r());
        if (bundleT == null) {
            bundleT = Bundle.EMPTY;
        }
        return new Z0.L(string, null, iJ, bundleT);
    }

    private static int J(int i10) {
        int iZ = Z(i10);
        if (iZ == -5) {
            return 2000;
        }
        if (iZ != -1) {
            return iZ;
        }
        return 1000;
    }

    public static Z0.M K(androidx.media3.session.legacy.r rVar) {
        return rVar == null ? Z0.M.f11940d : new Z0.M(rVar.x());
    }

    public static int L(androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.j jVar, long j10) {
        if (rVar == null) {
            return 1;
        }
        switch (rVar.A()) {
            case 0:
            case 1:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 1;
            case 2:
                long jL = l(jVar);
                return (jL != -9223372036854775807L && h(rVar, jVar, j10) >= jL) ? 4 : 3;
            case 3:
                return 3;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 2;
            default:
                throw new b("Invalid state of PlaybackStateCompat: " + rVar.A());
        }
    }

    public static int M(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                p037c1.r.i("LegacyConversions", "Unrecognized RepeatMode: " + i10 + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i11;
    }

    public static int O(Z0.N n10, boolean z10) {
        if (n10.k() != null) {
            return 7;
        }
        int iB = n10.b();
        boolean zZ1 = p037c1.S.z1(n10, z10);
        if (iB == 1) {
            return 0;
        }
        if (iB == 2) {
            return zZ1 ? 2 : 6;
        }
        if (iB == 3) {
            return zZ1 ? 2 : 3;
        }
        if (iB == 4) {
            return 1;
        }
        throw new IllegalArgumentException("Unrecognized State: " + iB);
    }

    public static Z0.N.b P(androidx.media3.session.legacy.r rVar, int i10, long j10, boolean z10) {
        Z0.N.b.a aVar = new Z0.N.b.a();
        long jB = rVar == null ? 0L : rVar.b();
        if ((l0(jB, 4L) && l0(jB, 2L)) || l0(jB, 512L)) {
            aVar.a(1);
        }
        if (l0(jB, 16384L)) {
            aVar.a(2);
        }
        if ((l0(jB, 32768L) && l0(jB, 1024L)) || ((l0(jB, 65536L) && l0(jB, 2048L)) || (l0(jB, 131072L) && l0(jB, 8192L)))) {
            aVar.c(31, 2);
        }
        if (l0(jB, 8L)) {
            aVar.a(11);
        }
        if (l0(jB, 64L)) {
            aVar.a(12);
        }
        if (l0(jB, 256L)) {
            aVar.c(5, 4);
        }
        if (l0(jB, 32L)) {
            aVar.c(9, 8);
        }
        if (l0(jB, 16L)) {
            aVar.c(7, 6);
        }
        if (l0(jB, 4194304L)) {
            aVar.a(13);
        }
        if (l0(jB, 1L)) {
            aVar.a(3);
        }
        if (i10 == 1) {
            aVar.c(26, 34);
        } else if (i10 == 2) {
            aVar.c(26, 34, 25, 33);
        }
        aVar.c(23, 17, 18, 16, 21, 32);
        if ((j10 & 4) != 0) {
            aVar.a(20);
            if (l0(jB, 4096L)) {
                aVar.a(10);
            }
        }
        if (z10) {
            if (l0(jB, 262144L)) {
                aVar.a(15);
            }
            if (l0(jB, 2097152L)) {
                aVar.a(14);
            }
        }
        return aVar.f();
    }

    public static MediaSessionCompat.h Q(Z0.A a10, int i10, Bitmap bitmap) {
        return new MediaSessionCompat.h(u(a10, bitmap), R(i10));
    }

    public static long R(int i10) {
        if (i10 == -1) {
            return -1L;
        }
        return i10;
    }

    public static Z0.Q S(androidx.media3.session.legacy.s sVar) {
        if (sVar == null) {
            return null;
        }
        switch (sVar.g()) {
            case 1:
                return sVar.r() ? new C1279x(sVar.p()) : new C1279x();
            case 2:
                return sVar.r() ? new Z0.V(sVar.s()) : new Z0.V();
            case 3:
                return sVar.r() ? new Z0.S(3, sVar.i()) : new Z0.S(3);
            case 4:
                return sVar.r() ? new Z0.S(4, sVar.i()) : new Z0.S(4);
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return sVar.r() ? new Z0.S(5, sVar.i()) : new Z0.S(5);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return sVar.r() ? new Z0.K(sVar.b()) : new Z0.K();
            default:
                return null;
        }
    }

    @SuppressLint({"WrongConstant"})
    public static androidx.media3.session.legacy.s T(Z0.Q q10) {
        if (q10 == null) {
            return null;
        }
        int iI0 = i0(q10);
        if (!q10.b()) {
            return androidx.media3.session.legacy.s.z(iI0);
        }
        switch (iI0) {
            case 1:
                return androidx.media3.session.legacy.s.t(((C1279x) q10).e());
            case 2:
                return androidx.media3.session.legacy.s.y(((Z0.V) q10).e());
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return androidx.media3.session.legacy.s.x(iI0, ((Z0.S) q10).f());
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return androidx.media3.session.legacy.s.w(((Z0.K) q10).e());
            default:
                return null;
        }
    }

    public static int U(int i10) {
        if (i10 == -1 || i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                p037c1.r.i("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i10 + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i11;
    }

    public static Bundle V(J2 j10) {
        if (j10 == null) {
            return null;
        }
        Bundle bundle = new Bundle(j10.f18428a);
        if (j10.f18428a.containsKey("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY")) {
            boolean z10 = j10.f18428a.getBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", false);
            bundle.remove("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY");
            bundle.putInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", z10 ? 1 : 3);
        }
        bundle.putBoolean("android.service.media.extra.RECENT", j10.f18429b);
        bundle.putBoolean("android.service.media.extra.OFFLINE", j10.f18430c);
        bundle.putBoolean("android.service.media.extra.SUGGESTED", j10.f18431d);
        return bundle;
    }

    public static X6 W(androidx.media3.session.legacy.r rVar, boolean z10) {
        List<androidx.media3.session.legacy.r.e> listP;
        X6.b bVar = new X6.b();
        bVar.c();
        if (!z10) {
            bVar.f(40010);
        }
        if (rVar != null && (listP = rVar.p()) != null) {
            for (androidx.media3.session.legacy.r.e eVar : listP) {
                String strB = eVar.b();
                Bundle bundleG = eVar.g();
                if (bundleG == null) {
                    bundleG = Bundle.EMPTY;
                }
                bVar.a(new W6(strB, bundleG));
            }
        }
        return bVar.e();
    }

    static Y6 X(int i10, int i11, CharSequence charSequence, Bundle bundle, Context context) {
        if (i10 == 7 || i11 == 0) {
            return null;
        }
        int iZ = Z(i11);
        String string = charSequence != null ? charSequence.toString() : j0(iZ, context);
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new Y6(iZ, string, bundle);
    }

    public static Y6 Y(androidx.media3.session.legacy.r rVar, Context context) {
        if (rVar == null) {
            return null;
        }
        return X(rVar.A(), rVar.r(), rVar.s(), rVar.t(), context);
    }

    private static int Z(int i10) {
        switch (i10) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case 4:
                return -103;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return -104;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return -105;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return -106;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return -110;
            case 9:
                return -107;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 1;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return -109;
            default:
                return -1;
        }
    }

    @SuppressLint({"WrongConstant"})
    public static C1259c a(androidx.media3.session.legacy.a aVar) {
        return aVar == null ? C1259c.f12084g : new C1259c.e().c(aVar.a()).d(aVar.b()).f(aVar.d()).a();
    }

    public static boolean a0(int i10) {
        if (i10 == -1 || i10 == 0) {
            return false;
        }
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized ShuffleMode: " + i10);
    }

    public static C1259c b(MediaControllerCompat.c cVar) {
        return cVar == null ? C1259c.f12084g : a(cVar.a());
    }

    public static long b0(androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.j jVar, long j10) {
        return f(rVar, jVar, j10) - h(rVar, jVar, j10);
    }

    public static androidx.media3.session.legacy.a c(C1259c c1259c) {
        return new androidx.media3.session.legacy.a.e().b(c1259c.f12090a).c(c1259c.f12091b).e(c1259c.f12092c).a();
    }

    public static Z0.Y.d c0(Z0.A a10, int i10) {
        Z0.Y.d dVar = new Z0.Y.d();
        dVar.h(0, a10, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, i10, i10, 0L);
        return dVar;
    }

    public static androidx.media3.session.legacy.c.i d(Z0.A a10, Bitmap bitmap) {
        androidx.media3.session.legacy.i iVarU = u(a10, bitmap);
        Z0.G g10 = a10.f11676e;
        Boolean bool = g10.f11874q;
        int i10 = (bool == null || !bool.booleanValue()) ? 0 : 1;
        Boolean bool2 = g10.f11875r;
        if (bool2 != null && bool2.booleanValue()) {
            i10 |= 2;
        }
        return new androidx.media3.session.legacy.c.i(iVarU, i10);
    }

    private static long d0(androidx.media3.session.legacy.r rVar, long j10) {
        return rVar.i(j10 == -9223372036854775807L ? null : Long.valueOf(j10));
    }

    public static int e(androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.j jVar, long j10) {
        return K6.c(f(rVar, jVar, j10), l(jVar));
    }

    private static Bitmap e0(androidx.media3.session.legacy.j jVar, String... strArr) {
        for (String str : strArr) {
            if (jVar.a(str)) {
                return jVar.c(str);
            }
        }
        return null;
    }

    public static long f(androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.j jVar, long j10) {
        long jG = rVar == null ? 0L : rVar.g();
        long jH = h(rVar, jVar, j10);
        long jL = l(jVar);
        return jL == -9223372036854775807L ? Math.max(jH, jG) : p037c1.S.t(jG, jH, jL);
    }

    private static String f0(androidx.media3.session.legacy.j jVar, String... strArr) {
        for (String str : strArr) {
            if (jVar.a(str)) {
                return jVar.s(str);
            }
        }
        return null;
    }

    private static byte[] g(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static <T> T g0(Future<T> future, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = false;
        long j11 = j10;
        while (true) {
            try {
                try {
                    T t10 = future.get(j11, TimeUnit.MILLISECONDS);
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    return t10;
                } catch (InterruptedException unused) {
                    z10 = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= j10) {
                        throw new TimeoutException();
                    }
                    j11 = j10 - jElapsedRealtime2;
                }
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
    }

    public static long h(androidx.media3.session.legacy.r rVar, androidx.media3.session.legacy.j jVar, long j10) {
        if (rVar == null) {
            return 0L;
        }
        long jD0 = rVar.A() == 3 ? d0(rVar, j10) : rVar.z();
        long jL = l(jVar);
        return jL == -9223372036854775807L ? Math.max(0L, jD0) : p037c1.S.t(jD0, 0L, jL);
    }

    public static int h0(C1259c c1259c) {
        int iC = c(c1259c).c();
        if (iC == Integer.MIN_VALUE) {
            return 3;
        }
        return iC;
    }

    public static AbstractC1093y<C1483b> i(androidx.media3.session.legacy.r rVar) {
        if (rVar == null) {
            return AbstractC1093y.z();
        }
        List<androidx.media3.session.legacy.r.e> listP = rVar.p();
        if (listP == null) {
            return AbstractC1093y.z();
        }
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        for (androidx.media3.session.legacy.r.e eVar : listP) {
            String strB = eVar.b();
            Bundle bundleG = eVar.g();
            C1483b.C0236b c0236b = new C1483b.C0236b(bundleG != null ? bundleG.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0) : 0, eVar.i());
            if (bundleG == null) {
                bundleG = Bundle.EMPTY;
            }
            aVar.a(c0236b.i(new W6(strB, bundleG)).c(eVar.p()).d(true).a());
        }
        return aVar.k();
    }

    public static int i0(Z0.Q q10) {
        if (q10 instanceof C1279x) {
            return 1;
        }
        if (q10 instanceof Z0.V) {
            return 2;
        }
        if (!(q10 instanceof Z0.S)) {
            return q10 instanceof Z0.K ? 6 : 0;
        }
        int iE = ((Z0.S) q10).e();
        int i10 = 3;
        if (iE != 3) {
            i10 = 4;
            if (iE != 4) {
                i10 = 5;
                if (iE != 5) {
                    return 0;
                }
            }
        }
        return i10;
    }

    public static C1270n j(MediaControllerCompat.c cVar, String str) {
        if (cVar == null) {
            return C1270n.f12253e;
        }
        return new C1270n.b(cVar.d() == 2 ? 1 : 0).f(cVar.c()).h(str).e();
    }

    private static String j0(int i10, Context context) {
        if (i10 == -100) {
            return context.getString(T6.f18890f);
        }
        if (i10 == 1) {
            return context.getString(T6.f18893i);
        }
        if (i10 == -6) {
            return context.getString(T6.f18897m);
        }
        if (i10 == -5) {
            return context.getString(T6.f18895k);
        }
        if (i10 == -4) {
            return context.getString(T6.f18899o);
        }
        if (i10 == -3) {
            return context.getString(T6.f18887c);
        }
        if (i10 == -2) {
            return context.getString(T6.f18894j);
        }
        switch (i10) {
            case -110:
                return context.getString(T6.f18889e);
            case -109:
                return context.getString(T6.f18891g);
            case -108:
                return context.getString(T6.f18901q);
            case -107:
                return context.getString(T6.f18902r);
            case -106:
                return context.getString(T6.f18896l);
            case -105:
                return context.getString(T6.f18898n);
            case -104:
                return context.getString(T6.f18888d);
            case -103:
                return context.getString(T6.f18900p);
            case -102:
                return context.getString(T6.f18886b);
            default:
                return context.getString(T6.f18892h);
        }
    }

    public static int k(MediaControllerCompat.c cVar) {
        if (cVar == null) {
            return 0;
        }
        return cVar.b();
    }

    private static CharSequence k0(String str, Z0.G g10) {
        str.hashCode();
        switch (str) {
            case "android.media.metadata.ARTIST":
                return g10.f11859b;
            case "android.media.metadata.WRITER":
                return g10.f11883z;
            case "android.media.metadata.COMPOSER":
                return g10.f11849A;
            case "android.media.metadata.ALBUM":
                return g10.f11860c;
            case "android.media.metadata.TITLE":
                return g10.f11858a;
            case "android.media.metadata.ALBUM_ARTIST":
                return g10.f11861d;
            default:
                return null;
        }
    }

    public static long l(androidx.media3.session.legacy.j jVar) {
        if (jVar == null || !jVar.a("android.media.metadata.DURATION")) {
            return -9223372036854775807L;
        }
        long jI = jVar.i("android.media.metadata.DURATION");
        if (jI <= 0) {
            return -9223372036854775807L;
        }
        return jI;
    }

    private static boolean l0(long j10, long j11) {
        return (j10 & j11) != 0;
    }

    private static long m(int i10) {
        switch (i10) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 5L;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 6L;
            default:
                throw new IllegalArgumentException("Unrecognized FolderType: " + i10);
        }
    }

    private static int n(long j10) {
        if (j10 == 0) {
            return 0;
        }
        if (j10 == 1) {
            return 1;
        }
        if (j10 == 2) {
            return 2;
        }
        if (j10 == 3) {
            return 3;
        }
        if (j10 == 4) {
            return 4;
        }
        if (j10 == 5) {
            return 5;
        }
        return j10 == 6 ? 6 : 0;
    }

    public static boolean o(MediaControllerCompat.c cVar) {
        return cVar != null && cVar.b() == 0;
    }

    public static boolean p(androidx.media3.session.legacy.r rVar) {
        return rVar != null && rVar.A() == 3;
    }

    public static boolean q(androidx.media3.session.legacy.j jVar) {
        return (jVar == null || jVar.i("android.media.metadata.ADVERTISEMENT") == 0) ? false : true;
    }

    public static int r(int i10) {
        if (i10 == -110) {
            return 8;
        }
        if (i10 == -109) {
            return 11;
        }
        if (i10 == -6) {
            return 2;
        }
        if (i10 == -2) {
            return 1;
        }
        if (i10 == 1) {
            return 10;
        }
        switch (i10) {
            case -107:
                return 9;
            case -106:
                return 7;
            case -105:
                return 6;
            case -104:
                return 5;
            case -103:
                return 4;
            case -102:
                return 3;
            default:
                return 0;
        }
    }

    public static int s(Z0.L l10) {
        return r(l10.f11937q);
    }

    public static J2 t(Context context, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            bundle.setClassLoader(context.getClassLoader());
            int i10 = bundle.getInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", -1);
            if (i10 >= 0) {
                bundle.remove("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS");
                boolean z10 = true;
                if (i10 != 1) {
                    z10 = false;
                }
                bundle.putBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", z10);
            }
            return new J2.a().b(bundle).d(bundle.getBoolean("android.service.media.extra.RECENT")).c(bundle.getBoolean("android.service.media.extra.OFFLINE")).e(bundle.getBoolean("android.service.media.extra.SUGGESTED")).a();
        } catch (Exception unused) {
            return new J2.a().b(bundle).a();
        }
    }

    public static androidx.media3.session.legacy.i u(Z0.A a10, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        androidx.media3.session.legacy.i.d dVarF = new androidx.media3.session.legacy.i.d().f(a10.f11672a.equals("") ? null : a10.f11672a);
        Z0.G g10 = a10.f11676e;
        if (bitmap != null) {
            dVarF.d(bitmap);
        }
        Bundle bundle = g10.f11857I;
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        Integer num = g10.f11873p;
        boolean z10 = (num == null || num.intValue() == -1) ? false : true;
        boolean z11 = g10.f11856H != null;
        if (z10 || z11) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (z10) {
                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", m(((Integer) C1774a.f(g10.f11873p)).intValue()));
            }
            if (z11) {
                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", ((Integer) C1774a.f(g10.f11856H)).intValue());
            }
        }
        CharSequence charSequence3 = g10.f11862e;
        if (charSequence3 != null) {
            charSequence = g10.f11863f;
            charSequence2 = g10.f11864g;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", g10.f11858a);
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i10 = 0;
            int i11 = 0;
            while (i10 < 3) {
                String[] strArr = androidx.media3.session.legacy.j.f19564w;
                if (i11 >= strArr.length) {
                    break;
                }
                int i12 = i11 + 1;
                CharSequence charSequenceK0 = k0(strArr[i11], g10);
                if (!TextUtils.isEmpty(charSequenceK0)) {
                    charSequenceArr[i10] = charSequenceK0;
                    i10++;
                }
                i11 = i12;
            }
            charSequence3 = charSequenceArr[0];
            charSequence = charSequenceArr[1];
            charSequence2 = charSequenceArr[2];
        }
        return dVarF.i(charSequence3).h(charSequence).b(charSequence2).e(g10.f11870m).g(a10.f11679h.f11785a).c(bundle).a();
    }

    public static Z0.A v(androidx.media3.session.legacy.i iVar) {
        C1774a.f(iVar);
        return w(iVar, false, true);
    }

    private static Z0.A w(androidx.media3.session.legacy.i iVar, boolean z10, boolean z11) {
        String strR = iVar.r();
        Z0.A.c cVar = new Z0.A.c();
        if (strR == null) {
            strR = "";
        }
        return cVar.c(strR).e(new Z0.A.i.a().f(iVar.s()).d()).d(C(iVar, 0, z10, z11)).a();
    }

    public static Z0.A x(androidx.media3.session.legacy.j jVar, int i10) {
        return z(jVar.s("android.media.metadata.MEDIA_ID"), jVar, i10);
    }

    public static Z0.A y(MediaSessionCompat.h hVar) {
        return v(hVar.c());
    }

    public static Z0.A z(String str, androidx.media3.session.legacy.j jVar, int i10) {
        Z0.A.c cVar = new Z0.A.c();
        if (str != null) {
            cVar.c(str);
        }
        String strS = jVar.s("android.media.metadata.MEDIA_URI");
        if (strS != null) {
            cVar.e(new Z0.A.i.a().f(Uri.parse(strS)).d());
        }
        cVar.d(D(jVar, i10));
        return cVar.a();
    }

    public static int N(boolean z10) {
        return z10 ? 1 : 0;
    }
}
