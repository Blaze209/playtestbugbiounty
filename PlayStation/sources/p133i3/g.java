package p133i3;

import V2.Extras;
import V2.m;
import kotlin.Metadata;
import p148j3.Size;
import p148j3.h;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u0015\u0010\n\u001a\u00020\u0001*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\"\u0015\u0010\n\u001a\u00020\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u000f\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"LV2/l$c;", "Lj3/g;", "a", "LV2/l$c;", "maxBitmapSizeKey", "", "b", "addLastModifiedToFileCacheKeyKey", "Li3/f;", "(Li3/f;)Lj3/g;", "maxBitmapSize", "Li3/n;", "c", "(Li3/n;)Lj3/g;", "(Li3/n;)Z", "addLastModifiedToFileCacheKey", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<Size> f36940a = new Extras.c<>(h.a(4096, 4096));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<Boolean> f36941b = new Extras.c<>(Boolean.FALSE);

    public static final boolean a(Options options) {
        return ((Boolean) m.b(options, f36941b)).booleanValue();
    }

    public static final Size b(ImageRequest imageRequest) {
        return (Size) m.a(imageRequest, f36940a);
    }

    public static final Size c(Options options) {
        return (Size) m.b(options, f36940a);
    }
}
