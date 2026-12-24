package p163k3;

import V2.n;
import V2.r;
import V2.u;
import X2.C1199h;
import X2.DecodeResult;
import X2.InterfaceC1200i;
import X2.s;
import Z2.SourceFetchResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p017ae.C1335u0;
import p133i3.Options;
import p133i3.g;
import p148j3.h;
import p178l3.b;
import p178l3.f;
import p238p3.p;
import p262qc.C3138a;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: SvgDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\rB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lk3/d;", "LX2/i;", "LX2/s;", "source", "Li3/n;", "options", "", "useViewBoundsAsIntrinsicSize", "renderToBitmap", "scaleToDensity", "<init>", "(LX2/s;Li3/n;ZZZ)V", "LX2/g;", "a", "(Lwc/d;)Ljava/lang/Object;", "LX2/s;", "b", "Li3/n;", "c", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "d", "getRenderToBitmap", "e", "getScaleToDensity", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements InterfaceC1200i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean useViewBoundsAsIntrinsicSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean renderToBitmap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean scaleToDensity;

    public d(s sVar, Options options, boolean z10, boolean z11, boolean z12) {
        this.source = sVar;
        this.options = options;
        this.useViewBoundsAsIntrinsicSize = z10;
        this.renderToBitmap = z11;
        this.scaleToDensity = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult c(d dVar) throws Throwable {
        Throwable th;
        b bVarA;
        float width;
        float height;
        InterfaceC3375g interfaceC3375gZ1 = dVar.source.z1();
        try {
            bVarA = p178l3.d.a(interfaceC3375gZ1);
            if (interfaceC3375gZ1 != null) {
                try {
                    interfaceC3375gZ1.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = null;
        } catch (Throwable th3) {
            if (interfaceC3375gZ1 != null) {
                try {
                    interfaceC3375gZ1.close();
                } catch (Throwable th4) {
                    C3138a.a(th3, th4);
                }
            }
            th = th3;
            bVarA = null;
        }
        if (th != null) {
            throw th;
        }
        float[] fArrB = bVarA.b();
        if (!dVar.useViewBoundsAsIntrinsicSize || fArrB == null) {
            width = bVarA.getWidth();
            height = bVarA.getHeight();
        } else {
            width = fArrB[2] - fArrB[0];
            height = fArrB[3] - fArrB[1];
        }
        if (dVar.scaleToDensity && h.b(dVar.options.getSize())) {
            float fA = f.a(dVar.options.getContext());
            if (width > 0.0f) {
                width *= fA;
            }
            if (height > 0.0f) {
                height *= fA;
            }
        }
        long jB = C1199h.b(width > 0.0f ? Hc.a.c(width) : 512, height > 0.0f ? Hc.a.c(height) : 512, dVar.options.getSize(), dVar.options.getScale(), g.c(dVar.options));
        int iC = p.c(jB);
        int iD = p.d(jB);
        if (width > 0.0f && height > 0.0f) {
            float fE = C1199h.e(width, height, iC, iD, dVar.options.getScale());
            int i10 = (int) (fE * width);
            int i11 = (int) (fE * height);
            if (fArrB == null) {
                bVarA.a(new float[]{0.0f, 0.0f, width, height});
            }
            iD = i11;
            iC = i10;
        }
        bVarA.c("100%");
        bVarA.d("100%");
        bVarA.e(dVar.options);
        n nVarF = bVarA.f(iC, iD);
        if (dVar.renderToBitmap) {
            nVarF = u.d(u.g(nVarF, 0, 0, 3, null), false, 1, null);
        }
        return new DecodeResult(nVarF, dVar.renderToBitmap);
    }

    @Override // X2.InterfaceC1200i
    public Object a(p352wc.d<? super DecodeResult> dVar) {
        return C1335u0.b(p352wc.h.f48253q, new Fc.a() { // from class: k3.c
            @Override // Fc.a
            public final Object invoke() {
                return d.c(this.f38034q);
            }
        }, dVar);
    }

    /* JADX INFO: compiled from: SvgDecoder.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lk3/d$a;", "LX2/i$a;", "", "useViewBoundsAsIntrinsicSize", "renderToBitmap", "scaleToDensity", "<init>", "(ZZZ)V", "LZ2/o;", "result", "b", "(LZ2/o;)Z", "Li3/n;", "options", "LV2/r;", "imageLoader", "LX2/i;", "a", "(LZ2/o;Li3/n;LV2/r;)LX2/i;", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "getRenderToBitmap", "c", "getScaleToDensity", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements InterfaceC1200i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean useViewBoundsAsIntrinsicSize;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean renderToBitmap;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean scaleToDensity;

        public a(boolean z10, boolean z11, boolean z12) {
            this.useViewBoundsAsIntrinsicSize = z10;
            this.renderToBitmap = z11;
            this.scaleToDensity = z12;
        }

        private final boolean b(SourceFetchResult result) {
            return l.c(result.getMimeType(), "image/svg+xml") || p163k3.a.a(C1199h.f10635a, result.getSource().z1());
        }

        @Override // X2.InterfaceC1200i.a
        public InterfaceC1200i a(SourceFetchResult result, Options options, r imageLoader) {
            if (b(result)) {
                return new d(result.getSource(), options, this.useViewBoundsAsIntrinsicSize, this.renderToBitmap, this.scaleToDensity);
            }
            return null;
        }

        public /* synthetic */ a(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? false : z12);
        }
    }
}
