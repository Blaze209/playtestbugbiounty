package p085f1;

import S8.d;
import Z0.J;
import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: f1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataSchemeDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2174e extends AbstractC2171b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o f32389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f32390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f32392h;

    public C2174e() {
        super(false);
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws l, J {
        q(oVar);
        this.f32389e = oVar;
        Uri uriNormalizeScheme = oVar.f32408a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        C1774a.b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrC1 = S.C1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrC1.length != 2) {
            throw J.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrC1[1];
        if (strArrC1[0].contains(";base64")) {
            try {
                this.f32390f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw J.b("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f32390f = S.C0(URLDecoder.decode(str, d.f7949a.name()));
        }
        long j10 = oVar.f32414g;
        byte[] bArr = this.f32390f;
        if (j10 > bArr.length) {
            this.f32390f = null;
            throw new l(2008);
        }
        int i10 = (int) j10;
        this.f32391g = i10;
        int length = bArr.length - i10;
        this.f32392h = length;
        long j11 = oVar.f32415h;
        if (j11 != -1) {
            this.f32392h = (int) Math.min(length, j11);
        }
        r(oVar);
        long j12 = oVar.f32415h;
        return j12 != -1 ? j12 : this.f32392h;
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        if (this.f32390f != null) {
            this.f32390f = null;
            p();
        }
        this.f32389e = null;
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        o oVar = this.f32389e;
        if (oVar != null) {
            return oVar.f32408a;
        }
        return null;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f32392h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(S.l(this.f32390f), this.f32391g, bArr, i10, iMin);
        this.f32391g += iMin;
        this.f32392h -= iMin;
        o(iMin);
        return iMin;
    }
}
