package Z2;

import V2.C;
import V2.D;
import V2.r;
import X2.C1192a;
import X2.EnumC1197f;
import X2.t;
import kotlin.Metadata;
import p133i3.Options;
import p238p3.F;
import p238p3.u;
import p277rc.C3181o;
import ze.w;

/* JADX INFO: compiled from: AssetUriFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LZ2/a;", "LZ2/j;", "LV2/C;", "data", "Li3/n;", "options", "<init>", "(LV2/C;Li3/n;)V", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "LV2/C;", "b", "Li3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: Z2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LZ2/a$a;", "LZ2/j$a;", "LV2/C;", "<init>", "()V", "data", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "b", "(LV2/C;Li3/n;LV2/r;)LZ2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0170a implements j.a<C> {
        @Override // Z2.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C data, Options options, r imageLoader) {
            if (F.h(data)) {
                return new a(data, options);
            }
            return null;
        }
    }

    public a(C c10, Options options) {
        this.data = c10;
        this.options = options;
    }

    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) {
        String strP0 = C3181o.p0(C3181o.a0(D.f(this.data), 1), "/", null, null, 0, null, null, 62, null);
        return new SourceFetchResult(t.a(w.d(w.l(this.options.getContext().getAssets().open(strP0))), this.options.getFileSystem(), new C1192a(strP0)), u.f42417a.b(strP0), EnumC1197f.DISK);
    }
}
