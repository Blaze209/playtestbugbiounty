package p133i3;

import V2.BitmapImage;
import V2.Extras;
import V2.r;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.p018lifecycle.AbstractC1440j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p017ae.InterfaceC1341x0;
import p055d3.d;
import p148j3.Size;
import p148j3.c;
import p148j3.f;
import p148j3.i;
import p148j3.k;
import p193m3.b;
import p238p3.A;
import p238p3.C3056b;
import p238p3.C3058d;
import p238p3.F;
import p238p3.m;
import p238p3.n;
import p238p3.s;
import p277rc.C3175i;
import p277rc.I;

/* JADX INFO: compiled from: RequestService.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020 H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010:R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010<¨\u0006>"}, d2 = {"Li3/a;", "Li3/p;", "LV2/r;", "imageLoader", "Lp3/A;", "systemCallbacks", "Lp3/s;", "logger", "<init>", "(LV2/r;Lp3/A;Lp3/s;)V", "Li3/f;", "Landroidx/lifecycle/j;", "f", "(Li3/f;)Landroidx/lifecycle/j;", "Lj3/i;", "m", "(Li3/f;)Lj3/i;", "Lj3/f;", "l", "(Li3/f;)Lj3/f;", "sizeResolver", "Lj3/c;", "k", "(Li3/f;Lj3/i;)Lj3/c;", "Lj3/g;", "size", "LV2/l;", "j", "(Li3/f;Lj3/g;)LV2/l;", "request", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "", "i", "(Li3/f;Landroid/graphics/Bitmap$Config;)Z", "g", "(Li3/f;Lj3/g;)Z", "Li3/n;", "options", "h", "(Li3/n;)Z", "Lae/x0;", "job", "findLifecycle", "Li3/o;", "c", "(Li3/f;Lae/x0;Z)Li3/o;", "d", "(Li3/f;)Li3/f;", "a", "(Li3/f;Lj3/g;)Li3/n;", "e", "(Li3/n;)Li3/n;", "Ld3/d$c;", "cacheValue", "b", "(Li3/f;Ld3/d$c;)Z", "LV2/r;", "Lp3/A;", "Lp3/m;", "Lp3/m;", "hardwareBitmapService", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r imageLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final A systemCallbacks;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m hardwareBitmapService = n.a(null);

    public a(r rVar, A a10, s sVar) {
        this.imageLoader = rVar;
        this.systemCallbacks = a10;
    }

    private final AbstractC1440j f(ImageRequest imageRequest) {
        p193m3.a target = imageRequest.getTarget();
        return C3058d.e(target instanceof b ? ((b) target).b().getContext() : imageRequest.getContext());
    }

    private final boolean g(ImageRequest request, Size size) {
        return (h.l(request).isEmpty() || C3175i.y(F.f(), h.g(request))) && (!C3056b.d(h.g(request)) || (i(request, h.g(request)) && this.hardwareBitmapService.a(size)));
    }

    private final boolean h(Options options) {
        return !C3056b.d(h.h(options)) || this.hardwareBitmapService.getAllowHardware();
    }

    private final boolean i(ImageRequest request, Bitmap.Config requestedConfig) {
        if (!C3056b.d(requestedConfig)) {
            return true;
        }
        if (!h.b(request)) {
            return false;
        }
        p193m3.a target = request.getTarget();
        if (target instanceof b) {
            View viewB = ((b) target).b();
            if (viewB.isAttachedToWindow() && !viewB.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    private final Extras j(ImageRequest imageRequest, Size size) {
        Bitmap.Config configG = h.g(imageRequest);
        boolean zD = h.d(imageRequest);
        if (!g(imageRequest, size)) {
            configG = Bitmap.Config.ARGB_8888;
        }
        boolean z10 = zD && h.l(imageRequest).isEmpty() && configG != Bitmap.Config.ALPHA_8;
        Extras.a aVar = new Extras.a((Map<Extras.c<?>, ? extends Object>) I.o(imageRequest.getDefaults().getExtras().b(), imageRequest.getExtras().b()));
        if (configG != h.g(imageRequest)) {
            aVar = aVar.b(h.f(Extras.c.INSTANCE), configG);
        }
        if (z10 != h.d(imageRequest)) {
            aVar = aVar.b(h.c(Extras.c.INSTANCE), Boolean.valueOf(z10));
        }
        return aVar.a();
    }

    private final c k(ImageRequest imageRequest, i iVar) {
        if (imageRequest.getDefined().getSizeResolver() == null && l.c(iVar, i.f37615b)) {
            return c.INEXACT;
        }
        return ((imageRequest.getTarget() instanceof b) && (iVar instanceof k) && (((b) imageRequest.getTarget()).b() instanceof ImageView) && ((b) imageRequest.getTarget()).b() == ((k) iVar).b()) ? c.INEXACT : c.EXACT;
    }

    private final f l(ImageRequest imageRequest) {
        p193m3.a target = imageRequest.getTarget();
        b bVar = target instanceof b ? (b) target : null;
        View viewB = bVar != null ? bVar.b() : null;
        ImageView imageView = viewB instanceof ImageView ? (ImageView) viewB : null;
        return imageView != null ? F.e(imageView) : imageRequest.getScale();
    }

    private final i m(ImageRequest imageRequest) {
        ImageView.ScaleType scaleType;
        if (!(imageRequest.getTarget() instanceof b)) {
            return i.f37615b;
        }
        View viewB = ((b) imageRequest.getTarget()).b();
        return ((viewB instanceof ImageView) && ((scaleType = ((ImageView) viewB).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? i.f37615b : p148j3.l.b(viewB, false, 2, null);
    }

    @Override // p133i3.p
    public Options a(ImageRequest request, Size size) {
        return new Options(request.getContext(), size, request.getScale(), request.getPrecision(), request.getDiskCacheKey(), request.getFileSystem(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), request.getNetworkCachePolicy(), j(request, size));
    }

    @Override // p133i3.p
    public boolean b(ImageRequest request, d.Value cacheValue) {
        V2.n image = cacheValue.getImage();
        BitmapImage bitmapImage = image instanceof BitmapImage ? (BitmapImage) image : null;
        if (bitmapImage == null) {
            return true;
        }
        return i(request, C3056b.c(bitmapImage.getBitmap()));
    }

    @Override // p133i3.p
    public o c(ImageRequest request, InterfaceC1341x0 job, boolean findLifecycle) {
        p193m3.a target = request.getTarget();
        if (target instanceof b) {
            AbstractC1440j abstractC1440jJ = h.j(request);
            if (abstractC1440jJ == null) {
                abstractC1440jJ = f(request);
            }
            return new t(this.imageLoader, request, (b) target, abstractC1440jJ, job);
        }
        AbstractC1440j abstractC1440jJ2 = h.j(request);
        if (abstractC1440jJ2 == null) {
            abstractC1440jJ2 = findLifecycle ? f(request) : null;
        }
        return abstractC1440jJ2 != null ? new j(abstractC1440jJ2, job) : b.b(b.f(job));
    }

    @Override // p133i3.p
    public ImageRequest d(ImageRequest request) {
        ImageRequest.a aVarC = ImageRequest.A(request, null, 1, null).c(this.imageLoader.c());
        i sizeResolver = request.getDefined().getSizeResolver();
        if (sizeResolver == null) {
            sizeResolver = m(request);
            aVarC.g(sizeResolver);
        }
        if (request.getDefined().getScale() == null) {
            aVarC.f(l(request));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarC.e(k(request, sizeResolver));
        }
        return aVarC.a();
    }

    @Override // p133i3.p
    public Options e(Options options) {
        boolean z10;
        Extras extras = options.getExtras();
        if (h(options)) {
            z10 = false;
        } else {
            extras = extras.d().b(h.f(Extras.c.INSTANCE), Bitmap.Config.ARGB_8888).a();
            z10 = true;
        }
        return z10 ? options.a((511 & 1) != 0 ? options.context : null, (511 & 2) != 0 ? options.size : null, (511 & 4) != 0 ? options.scale : null, (511 & 8) != 0 ? options.precision : null, (511 & 16) != 0 ? options.diskCacheKey : null, (511 & 32) != 0 ? options.fileSystem : null, (511 & 64) != 0 ? options.memoryCachePolicy : null, (511 & 128) != 0 ? options.diskCachePolicy : null, (511 & 256) != 0 ? options.networkCachePolicy : null, (511 & 512) != 0 ? options.extras : extras) : options;
    }
}
