package J6;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.facebook.react.uimanager.O;

/* JADX INFO: compiled from: BaseLayoutAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c extends J6.a {

    /* JADX INFO: compiled from: BaseLayoutAnimation.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4255a;

        static {
            int[] iArr = new int[b.values().length];
            f4255a = iArr;
            try {
                iArr[b.OPACITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4255a[b.SCALE_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4255a[b.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4255a[b.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    c() {
    }

    @Override // J6.a
    Animation b(View view, int i10, int i11, int i12, int i13) {
        b bVar = this.f4246c;
        if (bVar == null) {
            throw new O("Missing animated property from animation config");
        }
        int i14 = a.f4255a[bVar.ordinal()];
        if (i14 == 1) {
            return new l(view, g() ? view.getAlpha() : 0.0f, g() ? 0.0f : view.getAlpha());
        }
        if (i14 == 2) {
            float f10 = g() ? 1.0f : 0.0f;
            float f11 = g() ? 0.0f : 1.0f;
            return new ScaleAnimation(f10, f11, f10, f11, 1, 0.5f, 1, 0.5f);
        }
        if (i14 == 3) {
            return new ScaleAnimation(g() ? 1.0f : 0.0f, g() ? 0.0f : 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 0.0f);
        }
        if (i14 == 4) {
            return new ScaleAnimation(1.0f, 1.0f, g() ? 1.0f : 0.0f, g() ? 0.0f : 1.0f, 1, 0.0f, 1, 0.5f);
        }
        throw new O("Missing animation for property : " + this.f4246c);
    }

    @Override // J6.a
    boolean e() {
        return this.f4247d > 0 && this.f4246c != null;
    }

    abstract boolean g();
}
