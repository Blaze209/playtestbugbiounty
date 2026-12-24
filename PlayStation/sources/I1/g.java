package I1;

import T8.AbstractC1093y;
import Z0.C1276u;
import p037c1.C;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: StreamFormatChunk.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1276u f3627a;

    public g(C1276u c1276u) {
        this.f3627a = c1276u;
    }

    private static String a(int i10) {
        switch (i10) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    private static String b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(C c10) {
        c10.V(4);
        int iU = c10.u();
        int iU2 = c10.u();
        c10.V(4);
        int iU3 = c10.u();
        String strA = a(iU3);
        if (strA != null) {
            C1276u.b bVar = new C1276u.b();
            bVar.v0(iU).Y(iU2).o0(strA);
            return new g(bVar.K());
        }
        r.i("StreamFormatChunk", "Ignoring track with unsupported compression " + iU3);
        return null;
    }

    public static a d(int i10, C c10) {
        if (i10 == 2) {
            return c(c10);
        }
        if (i10 == 1) {
            return e(c10);
        }
        r.i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + S.A0(i10));
        return null;
    }

    private static a e(C c10) {
        int iZ = c10.z();
        String strB = b(iZ);
        if (strB == null) {
            r.i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iZ);
            return null;
        }
        int iZ2 = c10.z();
        int iU = c10.u();
        c10.V(6);
        int iO0 = S.o0(c10.z());
        int iZ3 = c10.a() > 0 ? c10.z() : 0;
        byte[] bArr = new byte[iZ3];
        c10.l(bArr, 0, iZ3);
        C1276u.b bVar = new C1276u.b();
        bVar.o0(strB).N(iZ2).p0(iU);
        if ("audio/raw".equals(strB) && iO0 != 0) {
            bVar.i0(iO0);
        }
        if ("audio/mp4a-latm".equals(strB) && iZ3 > 0) {
            bVar.b0(AbstractC1093y.A(bArr));
        }
        return new g(bVar.K());
    }

    @Override // I1.a
    public int getType() {
        return 1718776947;
    }
}
