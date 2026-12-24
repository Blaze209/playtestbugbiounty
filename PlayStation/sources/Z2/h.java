package Z2;

import V2.r;
import V2.u;
import X2.EnumC1197f;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import p133i3.Options;
import p238p3.F;

/* JADX INFO: compiled from: DrawableFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LZ2/h;", "LZ2/j;", "Landroid/graphics/drawable/Drawable;", "data", "Li3/n;", "options", "<init>", "(Landroid/graphics/drawable/Drawable;Li3/n;)V", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "b", "Li3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Drawable data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: DrawableFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LZ2/h$a;", "LZ2/j$a;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "data", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "b", "(Landroid/graphics/drawable/Drawable;Li3/n;LV2/r;)LZ2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<Drawable> {
        @Override // Z2.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(Drawable data, Options options, r imageLoader) {
            return new h(data, options);
        }
    }

    public h(Drawable drawable, Options options) {
        this.data = drawable;
        this.options = options;
    }

    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) {
        Drawable bitmapDrawable;
        boolean zJ = F.j(this.data);
        if (zJ) {
            bitmapDrawable = new BitmapDrawable(this.options.getContext().getResources(), p238p3.g.f42393a.a(this.data, p133i3.h.h(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == p148j3.c.INEXACT));
        } else {
            bitmapDrawable = this.data;
        }
        return new ImageFetchResult(u.c(bitmapDrawable), zJ, EnumC1197f.MEMORY);
    }
}
