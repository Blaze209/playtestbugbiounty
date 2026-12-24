package Z2;

import V2.r;
import V2.u;
import X2.EnumC1197f;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.Metadata;
import p133i3.Options;

/* JADX INFO: compiled from: BitmapFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LZ2/b;", "LZ2/j;", "Landroid/graphics/Bitmap;", "data", "Li3/n;", "options", "<init>", "(Landroid/graphics/Bitmap;Li3/n;)V", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "b", "Li3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Bitmap data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: BitmapFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LZ2/b$a;", "LZ2/j$a;", "Landroid/graphics/Bitmap;", "<init>", "()V", "data", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "b", "(Landroid/graphics/Bitmap;Li3/n;LV2/r;)LZ2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<Bitmap> {
        @Override // Z2.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(Bitmap data, Options options, r imageLoader) {
            return new b(data, options);
        }
    }

    public b(Bitmap bitmap, Options options) {
        this.data = bitmap;
        this.options = options;
    }

    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) {
        return new ImageFetchResult(u.c(new BitmapDrawable(this.options.getContext().getResources(), this.data)), false, EnumC1197f.MEMORY);
    }
}
