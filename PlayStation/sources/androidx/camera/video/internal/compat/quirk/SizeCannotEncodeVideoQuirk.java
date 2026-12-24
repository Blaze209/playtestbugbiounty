package androidx.camera.video.internal.compat.quirk;

import A.P0;
import D.t;
import android.graphics.Rect;
import android.os.Build;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p020b0.r0;

/* JADX INFO: loaded from: classes.dex */
public class SizeCannotEncodeVideoQuirk implements P0 {
    private static Set<Size> h() {
        return i() ? new HashSet(Collections.singletonList(new Size(720, 1280))) : Collections.emptySet();
    }

    private static boolean i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    static boolean k() {
        return i();
    }

    public Rect g(Rect rect, int i10, r0 r0Var) {
        Size sizeP = t.p(t.m(rect), i10);
        if (!j(sizeP)) {
            return rect;
        }
        int iG = r0Var != null ? r0Var.g() / 2 : 8;
        Rect rect2 = new Rect(rect);
        if (rect.width() == sizeP.getHeight()) {
            rect2.left += iG;
            rect2.right -= iG;
        } else {
            rect2.top += iG;
            rect2.bottom -= iG;
        }
        return rect2;
    }

    public boolean j(Size size) {
        return h().contains(size);
    }
}
