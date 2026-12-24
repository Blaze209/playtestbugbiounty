package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* JADX INFO: compiled from: PointerIconCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointerIcon f16358a;

    /* JADX INFO: compiled from: PointerIconCompat.java */
    static class a {
        static PointerIcon a(Bitmap bitmap, float f10, float f11) {
            return PointerIcon.create(bitmap, f10, f11);
        }

        static PointerIcon b(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }

        static PointerIcon c(Resources resources, int i10) {
            return PointerIcon.load(resources, i10);
        }
    }

    private Q(PointerIcon pointerIcon) {
        this.f16358a = pointerIcon;
    }

    public static Q b(Context context, int i10) {
        return new Q(a.b(context, i10));
    }

    public Object a() {
        return this.f16358a;
    }
}
