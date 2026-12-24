package X2;

import Z2.SourceFetchResult;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.util.Size;
import app.notifee.core.event.LogEvent;
import kotlin.Metadata;
import p133i3.Options;
import p238p3.C3056b;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LX2/E;", "LX2/i;", "Landroid/graphics/ImageDecoder$Source;", "source", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Li3/n;", "options", "Lie/h;", "parallelismLock", "<init>", "(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Li3/n;Lie/h;)V", "Landroid/graphics/ImageDecoder;", "Lqc/E;", "e", "(Landroid/graphics/ImageDecoder;)V", "LX2/g;", "a", "(Lwc/d;)Ljava/lang/Object;", "Landroid/graphics/ImageDecoder$Source;", "b", "Ljava/lang/AutoCloseable;", "c", "Li3/n;", "d", "Lie/h;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class E implements InterfaceC1200i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageDecoder.Source source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AutoCloseable closeable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ie.h parallelismLock;

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LX2/E$a;", "LX2/i$a;", "Lie/h;", "parallelismLock", "<init>", "(Lie/h;)V", "Li3/n;", "options", "", "b", "(Li3/n;)Z", "LZ2/o;", "result", "LV2/r;", "imageLoader", "LX2/i;", "a", "(LZ2/o;Li3/n;LV2/r;)LX2/i;", "Lie/h;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements InterfaceC1200i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ie.h parallelismLock;

        public a(ie.h hVar) {
            this.parallelismLock = hVar;
        }

        private final boolean b(Options options) {
            Bitmap.Config configH = p133i3.h.h(options);
            return configH == Bitmap.Config.ARGB_8888 || configH == Bitmap.Config.HARDWARE;
        }

        @Override // X2.InterfaceC1200i.a
        public InterfaceC1200i a(SourceFetchResult result, Options options, V2.r imageLoader) {
            ImageDecoder.Source sourceB;
            if (b(options) && (sourceB = N.b(result.getSource(), options, false)) != null) {
                return new E(sourceB, result.getSource(), options, this.parallelismLock);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.decode.StaticImageDecoder", f = "StaticImageDecoder.kt", l = {168}, m = "decode")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10601q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10602u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10603v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f10605x;

        b(p352wc.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f10603v = obj;
            this.f10605x |= Integer.MIN_VALUE;
            return E.this.a(this);
        }
    }

    /* JADX INFO: compiled from: ImageDecoder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", LogEvent.LEVEL_INFO, "Landroid/graphics/ImageDecoder$Source;", "source", "Lqc/E;", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.z f10607b;

        public c(kotlin.jvm.internal.z zVar) {
            this.f10607b = zVar;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jB = C1199h.b(width, height, E.this.options.getSize(), E.this.options.getScale(), p133i3.g.c(E.this.options));
            int iC = p238p3.p.c(jB);
            int iD = p238p3.p.d(jB);
            if (width > 0 && height > 0 && (width != iC || height != iD)) {
                double d10 = C1199h.d(width, height, iC, iD, E.this.options.getScale());
                kotlin.jvm.internal.z zVar = this.f10607b;
                boolean z10 = d10 < 1.0d;
                zVar.f38662q = z10;
                if (z10 || E.this.options.getPrecision() == p148j3.c.EXACT) {
                    imageDecoder.setTargetSize(Hc.a.b(((double) width) * d10), Hc.a.b(d10 * ((double) height)));
                }
            }
            E.this.e(imageDecoder);
        }
    }

    public E(ImageDecoder.Source source, AutoCloseable autoCloseable, Options options, ie.h hVar) {
        this.source = source;
        this.closeable = autoCloseable;
        this.options = options;
        this.parallelismLock = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder$OnPartialImageListener() { // from class: X2.D
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return E.f(decodeException);
            }
        });
        imageDecoder.setAllocator(C3056b.d(p133i3.h.h(this.options)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!p133i3.h.e(this.options) ? 1 : 0);
        if (p133i3.h.i(this.options) != null) {
            imageDecoder.setTargetColorSpace(p133i3.h.i(this.options));
        }
        imageDecoder.setUnpremultipliedRequired(!p133i3.h.k(this.options));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // X2.InterfaceC1200i
    public Object a(p352wc.d<? super DecodeResult> dVar) {
        b bVar;
        E e10;
        ie.h hVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f10605x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f10605x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f10603v;
        Object objE = p367xc.b.e();
        int i11 = bVar.f10605x;
        if (i11 == 0) {
            p262qc.p.b(obj);
            ie.h hVar2 = this.parallelismLock;
            bVar.f10601q = this;
            bVar.f10602u = hVar2;
            bVar.f10605x = 1;
            if (hVar2.a(bVar) == objE) {
                return objE;
            }
            e10 = this;
            hVar = hVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (ie.h) bVar.f10602u;
            e10 = (E) bVar.f10601q;
            p262qc.p.b(obj);
        }
        try {
            AutoCloseable autoCloseable = e10.closeable;
            try {
                kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
                DecodeResult decodeResult = new DecodeResult(V2.u.d(ImageDecoder.decodeBitmap(e10.source, w.a(e10.new c(zVar))), false, 1, null), zVar.f38662q);
                Dc.a.a(autoCloseable, null);
                hVar.release();
                return decodeResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Dc.a.a(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            hVar.release();
            throw th3;
        }
    }
}
