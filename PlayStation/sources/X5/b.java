package X5;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: TransformationUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LX5/b;", "", "<init>", "()V", "LX5/a;", "transformation", "LP4/a;", "Landroid/graphics/Bitmap;", "bitmapReference", "", "a", "(LX5/a;LP4/a;)Z", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10703a = new b();

    private b() {
    }

    public static final boolean a(a transformation, P4.a<Bitmap> bitmapReference) {
        if (transformation == null || bitmapReference == null) {
            return false;
        }
        Bitmap bitmapM0 = bitmapReference.m0();
        l.f(bitmapM0, "get(...)");
        Bitmap bitmap = bitmapM0;
        if (transformation.a()) {
            bitmap.setHasAlpha(true);
        }
        transformation.b(bitmap);
        return true;
    }
}
