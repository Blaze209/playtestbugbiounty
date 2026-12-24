package V2;

import android.content.Context;
import kotlin.Lazy;
import kotlin.Metadata;
import p133i3.ImageRequest;
import p238p3.C3058d;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"LV2/r;", "", "Li3/f;", "request", "Li3/d;", "b", "(Li3/f;)Li3/d;", "Li3/f$b;", "c", "()Li3/f$b;", "defaults", "LV2/h;", "getComponents", "()LV2/h;", "components", "Ld3/d;", "d", "()Ld3/d;", "memoryCache", "LY2/a;", "a", "()LY2/a;", "diskCache", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface r {

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R \u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"LV2/r$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "LV2/h;", "components", "f", "(LV2/h;)LV2/r$a;", "LV2/r;", "c", "()LV2/r;", "a", "Landroid/content/Context;", "application", "Li3/f$b;", "b", "Li3/f$b;", "defaults", "Lkotlin/Lazy;", "Ld3/d;", "Lkotlin/Lazy;", "memoryCacheLazy", "LY2/a;", "d", "diskCacheLazy", "LV2/j$c;", "e", "LV2/j$c;", "eventListenerFactory", "LV2/h;", "componentRegistry", "LV2/l$a;", "g", "LV2/l$a;", "getExtras", "()LV2/l$a;", "extras", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context application;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ImageRequest.Defaults defaults = ImageRequest.Defaults.f36912p;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private Lazy<? extends p055d3.d> memoryCacheLazy = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private Lazy<? extends Y2.a> diskCacheLazy = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private j.c eventListenerFactory = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private h componentRegistry = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final Extras.a extras = new Extras.a();

        public a(Context context) {
            this.application = C3058d.b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p055d3.d d(a aVar) {
            return d3.d.a.d(new d3.d.a(), aVar.application, 0.0d, 2, null).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.a e() {
            return Y2.g.d();
        }

        public final r c() {
            Context context = this.application;
            ImageRequest.Defaults defaults = this.defaults;
            ImageRequest.Defaults defaultsA = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : null, (8191 & 32) != 0 ? defaults.diskCachePolicy : null, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & 1024) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : this.extras.a());
            Lazy<? extends p055d3.d> lazyA = this.memoryCacheLazy;
            if (lazyA == null) {
                lazyA = p262qc.h.a(new Fc.a() { // from class: V2.p
                    @Override // Fc.a
                    public final Object invoke() {
                        return r.a.d(this.f9726q);
                    }
                });
            }
            Lazy<? extends p055d3.d> lazy = lazyA;
            Lazy<? extends Y2.a> lazyA2 = this.diskCacheLazy;
            if (lazyA2 == null) {
                lazyA2 = p262qc.h.a(new Fc.a() { // from class: V2.q
                    @Override // Fc.a
                    public final Object invoke() {
                        return r.a.e();
                    }
                });
            }
            Lazy<? extends Y2.a> lazy2 = lazyA2;
            j.c cVar = this.eventListenerFactory;
            if (cVar == null) {
                cVar = j.c.f9717b;
            }
            j.c cVar2 = cVar;
            h hVar = this.componentRegistry;
            if (hVar == null) {
                hVar = new h();
            }
            return new v(new v.Options(context, defaultsA, lazy, lazy2, cVar2, hVar, null));
        }

        public final a f(h components) {
            this.componentRegistry = components;
            return this;
        }
    }

    Y2.a a();

    p133i3.d b(ImageRequest request);

    ImageRequest.Defaults c();

    p055d3.d d();

    h getComponents();
}
