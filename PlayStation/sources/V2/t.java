package V2;

import kotlin.Metadata;

/* JADX INFO: compiled from: imageLoaders.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u0018\u0010\n\u001a\u00020\u0001*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\"\u0018\u0010\f\u001a\u00020\u0005*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u000b¨\u0006\r"}, d2 = {"LV2/l$c;", "", "a", "LV2/l$c;", "bitmapFactoryMaxParallelismKey", "LX2/o;", "b", "bitmapFactoryExifOrientationStrategyKey", "LV2/v$a;", "(LV2/v$a;)I", "bitmapFactoryMaxParallelism", "(LV2/v$a;)LX2/o;", "bitmapFactoryExifOrientationStrategy", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<Integer> f9735a = new Extras.c<>(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<X2.o> f9736b = new Extras.c<>(X2.o.f10645c);

    public static final X2.o a(v.Options options) {
        return (X2.o) m.c(options.getDefaults().getExtras(), f9736b);
    }

    public static final int b(v.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), f9735a)).intValue();
    }
}
