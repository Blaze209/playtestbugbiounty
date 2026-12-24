package O9;

import android.graphics.Point;
import android.graphics.Rect;
import p108g8.C2592v8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements N9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2592v8 f6662a;

    public o(C2592v8 c2592v8) {
        this.f6662a = c2592v8;
    }

    @Override // N9.a
    public final int f() {
        return this.f6662a.f35247q;
    }

    @Override // N9.a
    public final Rect g() {
        C2592v8 c2592v8 = this.f6662a;
        if (c2592v8.f35251x == null) {
            return null;
        }
        int i10 = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = c2592v8.f35251x;
            if (i10 >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i10];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i10++;
        }
    }

    @Override // N9.a
    public final String h() {
        return this.f6662a.f35248u;
    }

    @Override // N9.a
    public final int i() {
        return this.f6662a.f35250w;
    }

    @Override // N9.a
    public final Point[] j() {
        return this.f6662a.f35251x;
    }
}
