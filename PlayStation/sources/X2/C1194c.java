package X2;

import Z2.SourceFetchResult;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.reactnativecommunity.clipboard.ClipboardModule;
import kotlin.Metadata;
import p017ae.C1335u0;
import p133i3.Options;
import p238p3.C3056b;
import ze.AbstractC3383o;
import ze.C3373e;
import ze.InterfaceC3375g;

/* JADX INFO: renamed from: X2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0003\u0013\u0019\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, d2 = {"LX2/c;", "LX2/i;", "LX2/s;", "source", "Li3/n;", "options", "Lie/h;", "parallelismLock", "LX2/o;", "exifOrientationStrategy", "<init>", "(LX2/s;Li3/n;Lie/h;LX2/o;)V", "Landroid/graphics/BitmapFactory$Options;", "LX2/g;", "e", "(Landroid/graphics/BitmapFactory$Options;)LX2/g;", "LX2/j;", "exifData", "Lqc/E;", "c", "(Landroid/graphics/BitmapFactory$Options;LX2/j;)V", "d", "a", "(Lwc/d;)Ljava/lang/Object;", "LX2/s;", "b", "Li3/n;", "Lie/h;", "LX2/o;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1194c implements InterfaceC1200i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ie.h parallelismLock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o exifOrientationStrategy;

    /* JADX INFO: renamed from: X2.c$b */
    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0013\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LX2/c$b;", "Lze/o;", "Lze/L;", "delegate", "<init>", "(Lze/L;)V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "u", "Ljava/lang/Exception;", "c", "()Ljava/lang/Exception;", "exception", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends AbstractC3383o {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private Exception exception;

        public b(ze.L l10) {
            super(l10);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @Override // ze.AbstractC3383o, ze.L
        public long x1(C3373e sink, long byteCount) throws Exception {
            try {
                return super.x1(sink, byteCount);
            } catch (Exception e10) {
                this.exception = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: X2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LX2/c$c;", "LX2/i$a;", "Lie/h;", "parallelismLock", "LX2/o;", "exifOrientationStrategy", "<init>", "(Lie/h;LX2/o;)V", "LZ2/o;", "result", "Li3/n;", "options", "LV2/r;", "imageLoader", "LX2/i;", "a", "(LZ2/o;Li3/n;LV2/r;)LX2/i;", "Lie/h;", "b", "LX2/o;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0155c implements InterfaceC1200i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ie.h parallelismLock;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final o exifOrientationStrategy;

        public C0155c(ie.h hVar, o oVar) {
            this.parallelismLock = hVar;
            this.exifOrientationStrategy = oVar;
        }

        @Override // X2.InterfaceC1200i.a
        public InterfaceC1200i a(SourceFetchResult result, Options options, V2.r imageLoader) {
            return new C1194c(result.getSource(), options, this.parallelismLock, this.exifOrientationStrategy);
        }
    }

    /* JADX INFO: renamed from: X2.c$d */
    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", l = {212, 40}, m = "decode")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10619q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10620u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10621v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f10623x;

        d(p352wc.d<? super d> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f10621v = obj;
            this.f10623x |= Integer.MIN_VALUE;
            return C1194c.this.a(this);
        }
    }

    public C1194c(s sVar, Options options, ie.h hVar, o oVar) {
        this.source = sVar;
        this.options = options;
        this.parallelismLock = hVar;
        this.exifOrientationStrategy = oVar;
    }

    private final void c(BitmapFactory.Options options, C1201j c1201j) {
        Bitmap.Config configH = p133i3.h.h(this.options);
        if (c1201j.getIsFlipped() || q.a(c1201j)) {
            configH = C3056b.e(configH);
        }
        if (p133i3.h.e(this.options) && configH == Bitmap.Config.ARGB_8888 && kotlin.jvm.internal.l.c(options.outMimeType, ClipboardModule.MIMETYPE_JPEG)) {
            configH = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config = options.outConfig;
        Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
        if (config == config2 && configH != Bitmap.Config.HARDWARE) {
            configH = config2;
        }
        options.inPreferredConfig = configH;
    }

    private final void d(BitmapFactory.Options options, C1201j c1201j) {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = q.b(c1201j) ? options.outHeight : options.outWidth;
        int i11 = q.b(c1201j) ? options.outWidth : options.outHeight;
        long jB = C1199h.b(i10, i11, this.options.getSize(), this.options.getScale(), p133i3.g.c(this.options));
        int iC = p238p3.p.c(jB);
        int iD = p238p3.p.d(jB);
        int iA = C1199h.a(i10, i11, iC, iD, this.options.getScale());
        options.inSampleSize = iA;
        double dC = C1199h.c(((double) i10) / ((double) iA), ((double) i11) / ((double) iA), iC, iD, this.options.getScale());
        if (this.options.getPrecision() == p148j3.c.INEXACT) {
            dC = Lc.g.f(dC, 1.0d);
        }
        boolean z10 = dC == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dC > 1.0d) {
            options.inDensity = Hc.a.b(((double) Integer.MAX_VALUE) / dC);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = Hc.a.b(((double) Integer.MAX_VALUE) * dC);
        }
    }

    private final DecodeResult e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.source.z1());
        InterfaceC3375g interfaceC3375gD = ze.w.d(bVar);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(interfaceC3375gD.peek().H1(), null, options);
        Exception exception = bVar.getException();
        if (exception != null) {
            throw exception;
        }
        options.inJustDecodeBounds = false;
        p pVar = p.f10648a;
        C1201j c1201jA = pVar.a(options.outMimeType, interfaceC3375gD, this.exifOrientationStrategy);
        Exception exception2 = bVar.getException();
        if (exception2 != null) {
            throw exception2;
        }
        options.inMutable = false;
        if (p133i3.h.i(this.options) != null) {
            options.inPreferredColorSpace = p133i3.h.i(this.options);
        }
        options.inPremultiplied = p133i3.h.k(this.options);
        c(options, c1201jA);
        d(options, c1201jA);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(interfaceC3375gD.H1(), null, options);
            Cc.a.a(interfaceC3375gD, null);
            Exception exception3 = bVar.getException();
            if (exception3 != null) {
                throw exception3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.options.getContext().getResources().getDisplayMetrics().densityDpi);
            V2.n nVarC = V2.u.c(new BitmapDrawable(this.options.getContext().getResources(), pVar.b(bitmapDecodeStream, c1201jA)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new DecodeResult(nVarC, z10);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(interfaceC3375gD, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult f(C1194c c1194c) {
        return c1194c.e(new BitmapFactory.Options());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // X2.InterfaceC1200i
    public Object a(p352wc.d<? super DecodeResult> dVar) throws Throwable {
        d dVar2;
        ie.h hVar;
        final C1194c c1194c;
        ie.h hVar2;
        Throwable th;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f10623x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar2.f10623x = i10 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f10621v;
        Object objE = p367xc.b.e();
        int i11 = dVar2.f10623x;
        try {
            if (i11 == 0) {
                p262qc.p.b(obj);
                hVar = this.parallelismLock;
                dVar2.f10619q = this;
                dVar2.f10620u = hVar;
                dVar2.f10623x = 1;
                if (hVar.a(dVar2) == objE) {
                    return objE;
                }
                c1194c = this;
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hVar2 = (ie.h) dVar2.f10619q;
                    try {
                        p262qc.p.b(obj);
                        DecodeResult decodeResult = (DecodeResult) obj;
                        hVar2.release();
                        return decodeResult;
                    } catch (Throwable th2) {
                        th = th2;
                        hVar2.release();
                        throw th;
                    }
                }
                ie.h hVar3 = (ie.h) dVar2.f10620u;
                c1194c = (C1194c) dVar2.f10619q;
                p262qc.p.b(obj);
                hVar = hVar3;
            }
            Fc.a aVar = new Fc.a() { // from class: X2.b
                @Override // Fc.a
                public final Object invoke() {
                    return C1194c.f(this.f10610q);
                }
            };
            dVar2.f10619q = hVar;
            dVar2.f10620u = null;
            dVar2.f10623x = 2;
            Object objC = C1335u0.c(null, aVar, dVar2, 1, null);
            if (objC == objE) {
                return objE;
            }
            hVar2 = hVar;
            obj = objC;
            DecodeResult decodeResult2 = (DecodeResult) obj;
            hVar2.release();
            return decodeResult2;
        } catch (Throwable th3) {
            hVar2 = hVar;
            th = th3;
            hVar2.release();
            throw th;
        }
    }
}
