package p133i3;

import V2.Extras;
import V2.m;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.p018lifecycle.AbstractC1440j;
import java.util.List;
import kotlin.Metadata;
import p208n3.Transformation;
import p223o3.b;
import p238p3.F;
import p277rc.C3181o;

/* JADX INFO: compiled from: imageRequests.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\" \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0004\"\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0004\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004\"\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004\"\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010!\u001a\u00020\u0006*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0015\u0010#\u001a\u00020\t*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\"\"\u0015\u0010#\u001a\u00020\t*\u00020$8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010%\"\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u0000*\u00020&8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010'\"\u0017\u0010)\u001a\u0004\u0018\u00010\f*\u00020$8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010(\"\u0015\u0010,\u001a\u00020\u000f*\u00020$8F¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0017\u0010/\u001a\u0004\u0018\u00010\u0012*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0015\u00101\u001a\u00020\u000f*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0003\u00100\"\u0015\u00102\u001a\u00020\u000f*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0007\u00100\"\u0015\u00103\u001a\u00020\u000f*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\r\u00100\"\u0015\u00103\u001a\u00020\u000f*\u00020$8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010+\"\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0000*\u00020&8F¢\u0006\u0006\u001a\u0004\b\n\u0010'¨\u00064"}, d2 = {"LV2/l$c;", "", "Ln3/a;", "a", "LV2/l$c;", "transformationsKey", "Lo3/b$a;", "b", "transitionFactoryKey", "Landroid/graphics/Bitmap$Config;", "c", "bitmapConfigKey", "Landroid/graphics/ColorSpace;", "d", "colorSpaceKey", "", "e", "premultipliedAlphaKey", "Landroidx/lifecycle/j;", "f", "lifecycleKey", "g", "allowConversionToBitmapKey", "h", "allowHardwareKey", "i", "allowRgb565Key", "Li3/f;", "l", "(Li3/f;)Ljava/util/List;", "transformations", "m", "(Li3/f;)Lo3/b$a;", "transitionFactory", "(Li3/f;)Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Li3/n;", "(Li3/n;)Landroid/graphics/Bitmap$Config;", "LV2/l$c$a;", "(LV2/l$c$a;)LV2/l$c;", "(Li3/n;)Landroid/graphics/ColorSpace;", "colorSpace", "k", "(Li3/n;)Z", "premultipliedAlpha", "j", "(Li3/f;)Landroidx/lifecycle/j;", "lifecycle", "(Li3/f;)Z", "allowConversionToBitmap", "allowHardware", "allowRgb565", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<List<Transformation>> f36942a = new Extras.c<>(C3181o.l());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<b.a> f36943b = new Extras.c<>(b.a.f41646b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Extras.c<Bitmap.Config> f36944c = new Extras.c<>(F.a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Extras.c<ColorSpace> f36945d = new Extras.c<>(F.c());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Extras.c<Boolean> f36946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Extras.c<AbstractC1440j> f36947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Extras.c<Boolean> f36948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Extras.c<Boolean> f36949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Extras.c<Boolean> f36950i;

    static {
        Boolean bool = Boolean.TRUE;
        f36946e = new Extras.c<>(bool);
        f36947f = new Extras.c<>(null);
        f36948g = new Extras.c<>(bool);
        f36949h = new Extras.c<>(bool);
        f36950i = new Extras.c<>(Boolean.FALSE);
    }

    public static final boolean a(ImageRequest imageRequest) {
        return ((Boolean) m.a(imageRequest, f36948g)).booleanValue();
    }

    public static final boolean b(ImageRequest imageRequest) {
        return ((Boolean) m.a(imageRequest, f36949h)).booleanValue();
    }

    public static final Extras.c<Boolean> c(Extras.c.Companion companion) {
        return f36950i;
    }

    public static final boolean d(ImageRequest imageRequest) {
        return ((Boolean) m.a(imageRequest, f36950i)).booleanValue();
    }

    public static final boolean e(Options options) {
        return ((Boolean) m.b(options, f36950i)).booleanValue();
    }

    public static final Extras.c<Bitmap.Config> f(Extras.c.Companion companion) {
        return f36944c;
    }

    public static final Bitmap.Config g(ImageRequest imageRequest) {
        return (Bitmap.Config) m.a(imageRequest, f36944c);
    }

    public static final Bitmap.Config h(Options options) {
        return (Bitmap.Config) m.b(options, f36944c);
    }

    public static final ColorSpace i(Options options) {
        return (ColorSpace) m.b(options, f36945d);
    }

    public static final AbstractC1440j j(ImageRequest imageRequest) {
        return (AbstractC1440j) m.a(imageRequest, f36947f);
    }

    public static final boolean k(Options options) {
        return ((Boolean) m.b(options, f36946e)).booleanValue();
    }

    public static final List<Transformation> l(ImageRequest imageRequest) {
        return (List) m.a(imageRequest, f36942a);
    }

    public static final b.a m(ImageRequest imageRequest) {
        return (b.a) m.a(imageRequest, f36943b);
    }
}
