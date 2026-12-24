package p088f4;

import X3.b;
import X3.h;
import X3.i;
import X3.j;
import X3.k;
import Z3.v;
import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import p104g4.m;
import p104g4.n;
import p104g4.s;

/* JADX INFO: compiled from: ImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements k<ImageDecoder.Source, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s f32546a = s.b();

    /* JADX INFO: compiled from: ImageDecoderResourceDecoder.java */
    class a implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f32547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f32548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f32549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f32550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ m f32551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f32552f;

        /* JADX INFO: renamed from: f4.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageDecoderResourceDecoder.java */
        class C0396a implements ImageDecoder$OnPartialImageListener {
            C0396a() {
            }

            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        a(int i10, int i11, boolean z10, b bVar, m mVar, j jVar) {
            this.f32547a = i10;
            this.f32548b = i11;
            this.f32549c = z10;
            this.f32550d = bVar;
            this.f32551e = mVar;
            this.f32552f = jVar;
        }

        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            if (c.this.f32546a.e(this.f32547a, this.f32548b, this.f32549c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f32550d == b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C0396a());
            Size size = imageInfo.getSize();
            int width = this.f32547a;
            if (width == Integer.MIN_VALUE) {
                width = size.getWidth();
            }
            int height = this.f32548b;
            if (height == Integer.MIN_VALUE) {
                height = size.getHeight();
            }
            float fB = this.f32551e.b(size.getWidth(), size.getHeight(), width, height);
            int iRound = Math.round(size.getWidth() * fB);
            int iRound2 = Math.round(size.getHeight() * fB);
            if (Log.isLoggable("ImageDecoder", 2)) {
                Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
            }
            imageDecoder.setTargetSize(iRound, iRound2);
            if (Build.VERSION.SDK_INT >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((this.f32552f == j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    @Override // X3.k
    public /* bridge */ /* synthetic */ v a(ImageDecoder.Source source, int i10, int i11, i iVar) {
        return c(p088f4.a.a(source), i10, i11, iVar);
    }

    @Override // X3.k
    public /* bridge */ /* synthetic */ boolean b(ImageDecoder.Source source, i iVar) {
        return e(p088f4.a.a(source), iVar);
    }

    public final v<T> c(ImageDecoder.Source source, int i10, int i11, i iVar) {
        b bVar = (b) iVar.c(n.f33850f);
        m mVar = (m) iVar.c(m.f33845h);
        h<Boolean> hVar = n.f33854j;
        return d(source, i10, i11, new a(i10, i11, iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue(), bVar, mVar, (j) iVar.c(n.f33851g)));
    }

    protected abstract v<T> d(ImageDecoder.Source source, int i10, int i11, ImageDecoder$OnHeaderDecodedListener imageDecoder$OnHeaderDecodedListener);

    public final boolean e(ImageDecoder.Source source, i iVar) {
        return true;
    }
}
