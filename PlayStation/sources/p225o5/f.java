package p225o5;

import Lc.g;
import android.graphics.Bitmap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p180l5.d;
import p195m5.b;
import p195m5.c;
import p255q5.e;
import p255q5.i;
import p255q5.j;
import p255q5.k;
import p262qc.E;

/* JADX INFO: compiled from: FrameLoaderStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004*\u00019\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u000e*\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u001e\u00105\u001a\u0004\u0018\u0001008B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010,R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010:¨\u0006<"}, d2 = {"Lo5/f;", "Lo5/a;", "", "source", "Ll5/d;", "animationInformation", "Lm5/c;", "bitmapFrameRenderer", "Lq5/k;", "frameLoaderFactory", "", "downscaleFrameToDrawableDimensions", "<init>", "(Ljava/lang/String;Ll5/d;Lm5/c;Lq5/k;Z)V", "", "canvasWidth", "canvasHeight", "Lo5/g;", "j", "(II)Lo5/g;", "k", "(Ll5/d;)I", "Lkotlin/Function0;", "Lqc/E;", "onAnimationLoaded", "a", "(IILFc/a;)V", "frameNumber", "LP4/a;", "Landroid/graphics/Bitmap;", "b", "(III)LP4/a;", "onStop", "()V", "c", "Ll5/d;", "Lm5/c;", "Lq5/k;", "d", "Z", "e", "Ljava/lang/String;", "cacheKey", "f", "I", "animationWidth", "g", "animationHeight", "Lq5/j;", "h", "Lq5/j;", "l", "()Lq5/j;", "frameLoader", "i", "maxAnimationFps", "currentFps", "o5/f$a", "Lo5/f$a;", "dynamicFpsRender", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f implements p225o5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d animationInformation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c bitmapFrameRenderer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k frameLoaderFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean downscaleFrameToDrawableDimensions;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String cacheKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int animationWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int animationHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private j frameLoader;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int maxAnimationFps;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int currentFps;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final a dynamicFpsRender;

    /* JADX INFO: compiled from: FrameLoaderStrategy.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"o5/f$a", "Lq5/i;", "", "renderingFps", "Lqc/E;", "c", "(I)V", "a", "I", "()I", "animationFps", "b", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int animationFps;

        a() {
            this.animationFps = f.this.maxAnimationFps;
        }

        @Override // p255q5.i
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getAnimationFps() {
            return this.animationFps;
        }

        @Override // p255q5.i
        public int b() {
            return f.this.currentFps;
        }

        @Override // p255q5.i
        public void c(int renderingFps) {
            if (renderingFps != f.this.currentFps) {
                f fVar = f.this;
                fVar.currentFps = g.k(renderingFps, 1, fVar.maxAnimationFps);
                j jVarL = f.this.l();
                if (jVarL != null) {
                    jVarL.c(f.this.currentFps);
                }
            }
        }
    }

    public f(String str, d animationInformation, c bitmapFrameRenderer, k frameLoaderFactory, boolean z10) {
        l.g(animationInformation, "animationInformation");
        l.g(bitmapFrameRenderer, "bitmapFrameRenderer");
        l.g(frameLoaderFactory, "frameLoaderFactory");
        this.animationInformation = animationInformation;
        this.bitmapFrameRenderer = bitmapFrameRenderer;
        this.frameLoaderFactory = frameLoaderFactory;
        this.downscaleFrameToDrawableDimensions = z10;
        this.cacheKey = str == null ? String.valueOf(hashCode()) : str;
        this.animationWidth = animationInformation.m();
        this.animationHeight = animationInformation.i();
        int iK = k(animationInformation);
        this.maxAnimationFps = iK;
        this.currentFps = iK;
        this.dynamicFpsRender = new a();
    }

    private final g j(int canvasWidth, int canvasHeight) {
        if (!this.downscaleFrameToDrawableDimensions) {
            return new g(this.animationWidth, this.animationHeight);
        }
        int iH = this.animationWidth;
        int iH2 = this.animationHeight;
        if (canvasWidth < iH || canvasHeight < iH2) {
            double d10 = ((double) iH) / ((double) iH2);
            if (canvasHeight > canvasWidth) {
                iH2 = g.h(canvasHeight, iH2);
                iH = (int) (((double) iH2) * d10);
            } else {
                iH = g.h(canvasWidth, iH);
                iH2 = (int) (((double) iH) / d10);
            }
        }
        return new g(iH, iH2);
    }

    private final int k(d dVar) {
        return (int) g.e(TimeUnit.SECONDS.toMillis(1L) / ((long) (dVar.j() / dVar.a())), 1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j l() {
        if (this.frameLoader == null) {
            this.frameLoader = this.frameLoaderFactory.b(this.cacheKey, this.bitmapFrameRenderer, this.animationInformation);
        }
        return this.frameLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E m() {
        return E.f45250a;
    }

    @Override // p225o5.a
    public void a(int canvasWidth, int canvasHeight, Fc.a<E> onAnimationLoaded) {
        if (canvasWidth <= 0 || canvasHeight <= 0 || this.animationWidth <= 0 || this.animationHeight <= 0) {
            return;
        }
        g gVarJ = j(canvasWidth, canvasHeight);
        j jVarL = l();
        if (jVarL != null) {
            int i10 = gVarJ.getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String();
            int i11 = gVarJ.getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String();
            if (onAnimationLoaded == null) {
                onAnimationLoaded = new Fc.a() { // from class: o5.e
                    @Override // Fc.a
                    public final Object invoke() {
                        return f.m();
                    }
                };
            }
            jVarL.a(i10, i11, onAnimationLoaded);
        }
    }

    @Override // p225o5.a
    public P4.a<Bitmap> b(int frameNumber, int canvasWidth, int canvasHeight) {
        g gVarJ = j(canvasWidth, canvasHeight);
        j jVarL = l();
        p255q5.l lVarB = jVarL != null ? jVarL.b(frameNumber, gVarJ.getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String(), gVarJ.getCom.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String()) : null;
        if (lVarB != null) {
            e.f44951a.h(this.dynamicFpsRender, lVarB);
        }
        if (lVarB != null) {
            return lVarB.a();
        }
        return null;
    }

    @Override // p225o5.a
    public void c() {
        j jVarL = l();
        if (jVarL != null) {
            k.INSTANCE.b(this.cacheKey, jVarL);
        }
        this.frameLoader = null;
    }

    @Override // p225o5.a
    public void d(b bVar, b bVar2, p180l5.a aVar, int i10, Fc.a<E> aVar2) {
        p225o5.a.C0472a.e(this, bVar, bVar2, aVar, i10, aVar2);
    }

    @Override // p225o5.a
    public void onStop() {
        j jVarL = l();
        if (jVarL != null) {
            jVarL.onStop();
        }
        c();
    }
}
