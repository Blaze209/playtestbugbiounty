package Z2;

import V2.C;
import V2.r;
import X2.EnumC1197f;
import X2.t;
import kotlin.Metadata;
import p133i3.Options;
import p238p3.u;
import ze.w;

/* JADX INFO: compiled from: JarFileFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LZ2/m;", "LZ2/j;", "LV2/C;", "uri", "Li3/n;", "options", "<init>", "(LV2/C;Li3/n;)V", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "LV2/C;", "b", "Li3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C uri;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: JarFileFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LZ2/m$a;", "LZ2/j$a;", "LV2/C;", "<init>", "()V", "data", "", "c", "(LV2/C;)Z", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "b", "(LV2/C;Li3/n;LV2/r;)LZ2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<C> {
        private final boolean c(C data) {
            return kotlin.jvm.internal.l.c(data.getScheme(), "jar:file");
        }

        @Override // Z2.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C data, Options options, r imageLoader) {
            if (c(data)) {
                return new m(data, options);
            }
            return null;
        }
    }

    public m(C c10, Options options) {
        this.uri = c10;
        this.options = options;
    }

    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) {
        String path = this.uri.getPath();
        if (path == null) {
            path = "";
        }
        int iY = Zd.l.Y(path, '!', 0, false, 6, null);
        if (iY == -1) {
            throw new IllegalStateException(("Invalid jar:file URI: " + this.uri).toString());
        }
        ze.C.Companion companion = ze.C.INSTANCE;
        String strSubstring = path.substring(0, iY);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        ze.C cE = ze.C.Companion.e(companion, strSubstring, false, 1, null);
        String strSubstring2 = path.substring(iY + 1, path.length());
        kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
        ze.C cE2 = ze.C.Companion.e(companion, strSubstring2, false, 1, null);
        return new SourceFetchResult(t.d(cE2, w.f(this.options.getFileSystem(), cE), null, null, null, 28, null), u.f42417a.a(p238p3.j.d(cE2)), EnumC1197f.DISK);
    }
}
