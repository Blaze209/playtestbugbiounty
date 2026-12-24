package p055d3;

import V2.BitmapImage;
import V2.j;
import V2.r;
import X2.EnumC1197f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p133i3.ImageRequest;
import p133i3.Options;
import p133i3.SuccessResult;
import p133i3.g;
import p133i3.p;
import p148j3.Size;
import p148j3.a;
import p148j3.c;
import p148j3.f;
import p148j3.h;
import p238p3.E;
import p238p3.s;
import p277rc.I;

/* JADX INFO: compiled from: MemoryCacheService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010\u0016J'\u0010#\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u00020\u0014*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\u0004\u0018\u000100*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00101¨\u00063"}, d2 = {"Ld3/e;", "", "LV2/r;", "imageLoader", "Li3/p;", "requestService", "Lp3/s;", "logger", "<init>", "(LV2/r;Li3/p;Lp3/s;)V", "Li3/f;", "request", "Ld3/d$b;", "cacheKey", "Ld3/d$c;", "cacheValue", "Lj3/g;", "size", "Lj3/f;", "scale", "", "d", "(Li3/f;Ld3/d$b;Ld3/d$c;Lj3/g;Lj3/f;)Z", "mappedData", "Li3/n;", "options", "LV2/j;", "eventListener", "f", "(Li3/f;Ljava/lang/Object;Li3/n;LV2/j;)Ld3/d$b;", "a", "(Li3/f;Ld3/d$b;Lj3/g;Lj3/f;)Ld3/d$c;", "c", "La3/a$b;", "result", "h", "(Ld3/d$b;Li3/f;La3/a$b;)Z", "La3/c$a;", "chain", "Li3/r;", "g", "(La3/c$a;Li3/f;Ld3/d$b;Ld3/d$c;)Li3/r;", "LV2/r;", "b", "Li3/p;", "e", "(Ld3/d$c;)Z", "isSampled", "", "(Ld3/d$c;)Ljava/lang/String;", "diskCacheKey", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r imageLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p requestService;

    /* JADX INFO: compiled from: MemoryCacheService.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30839b;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30838a = iArr;
            int[] iArr2 = new int[c.values().length];
            try {
                iArr2[c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f30839b = iArr2;
        }
    }

    public e(r rVar, p pVar, s sVar) {
        this.imageLoader = rVar;
        this.requestService = pVar;
    }

    private final String b(d.Value value) {
        Object obj = value.a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean d(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, f scale) {
        int iAbs;
        String str = cacheKey.a().get("coil#size");
        if (str != null) {
            return l.c(str, size.toString());
        }
        if (!e(cacheValue) && (h.b(size) || request.getPrecision() == c.INEXACT)) {
            return true;
        }
        int i10 = cacheValue.getImage().getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String();
        int i11 = cacheValue.getImage().getCom.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String();
        Size sizeB = cacheValue.getImage() instanceof BitmapImage ? g.b(request) : Size.f37611d;
        a width = size.getWidth();
        int px = width instanceof a.C0423a ? ((a.C0423a) width).getPx() : Integer.MAX_VALUE;
        a width2 = sizeB.getWidth();
        int iMin = Math.min(px, width2 instanceof a.C0423a ? ((a.C0423a) width2).getPx() : Integer.MAX_VALUE);
        a height = size.getHeight();
        int px2 = height instanceof a.C0423a ? ((a.C0423a) height).getPx() : Integer.MAX_VALUE;
        a height2 = sizeB.getHeight();
        int iMin2 = Math.min(px2, height2 instanceof a.C0423a ? ((a.C0423a) height2).getPx() : Integer.MAX_VALUE);
        double d10 = ((double) iMin) / ((double) i10);
        double d11 = ((double) iMin2) / ((double) i11);
        int i12 = b.f30838a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? f.FIT : scale).ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new p262qc.l();
            }
            if (d10 < d11) {
                iAbs = Math.abs(iMin - i10);
            } else {
                iAbs = Math.abs(iMin2 - i11);
                d10 = d11;
            }
        } else if (d10 > d11) {
            iAbs = Math.abs(iMin - i10);
        } else {
            iAbs = Math.abs(iMin2 - i11);
            d10 = d11;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i13 = b.f30839b[request.getPrecision().ordinal()];
        if (i13 == 1) {
            return d10 == 1.0d;
        }
        if (i13 == 2) {
            return d10 <= 1.0d;
        }
        throw new p262qc.l();
    }

    private final boolean e(d.Value value) {
        Object obj = value.a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final d.Value a(ImageRequest request, d.Key cacheKey, Size size, f scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        d dVarD = this.imageLoader.d();
        d.Value valueB = dVarD != null ? dVarD.b(cacheKey) : null;
        if (valueB == null || !c(request, cacheKey, valueB, size, scale)) {
            return null;
        }
        return valueB;
    }

    public final boolean c(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, f scale) {
        if (this.requestService.b(request, cacheValue)) {
            return d(request, cacheKey, cacheValue, size, scale);
        }
        return false;
    }

    public final d.Key f(ImageRequest request, Object mappedData, Options options, j eventListener) {
        if (request.getMemoryCacheKey() != null) {
            return new d.Key(request.getMemoryCacheKey(), request.r());
        }
        eventListener.j(request, mappedData);
        String strJ = this.imageLoader.getComponents().j(mappedData, options);
        eventListener.i(request, strJ);
        if (strJ == null) {
            return null;
        }
        Map mapW = I.w(request.r());
        if (f.a(request)) {
            mapW.put("coil#size", options.getSize().toString());
        }
        return new d.Key(strJ, mapW);
    }

    public final SuccessResult g(a3.c.a chain, ImageRequest request, d.Key cacheKey, d.Value cacheValue) {
        return new SuccessResult(cacheValue.getImage(), request, EnumC1197f.MEMORY_CACHE, cacheKey, b(cacheValue), e(cacheValue), E.n(chain));
    }

    public final boolean h(d.Key cacheKey, ImageRequest request, p006a3.a.ExecuteResult result) {
        d dVarD;
        if (cacheKey == null || !request.getMemoryCachePolicy().getWriteEnabled() || !result.getImage().getShareable() || (dVarD = this.imageLoader.d()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
        String diskCacheKey = result.getDiskCacheKey();
        if (diskCacheKey != null) {
            linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
        }
        dVarD.d(cacheKey, new d.Value(result.getImage(), linkedHashMap));
        return true;
    }
}
