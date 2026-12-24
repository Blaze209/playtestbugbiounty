package O9;

import android.graphics.Point;
import android.graphics.Rect;
import p108g8.oa;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements N9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oa f6653a;

    public m(oa oaVar) {
        this.f6653a = oaVar;
    }

    @Override // N9.a
    public final int f() {
        return this.f6653a.i();
    }

    @Override // N9.a
    public final Rect g() {
        Point[] pointArrS = this.f6653a.s();
        if (pointArrS == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrS) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // N9.a
    public final String h() {
        return this.f6653a.r();
    }

    @Override // N9.a
    public final int i() {
        return this.f6653a.p();
    }

    @Override // N9.a
    public final Point[] j() {
        return this.f6653a.s();
    }
}
