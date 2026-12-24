package S;

import A.InterfaceC0645v0;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import p354x.C3236g0;

/* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageWriter f7858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0645v0 f7859c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f7861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f7863g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7857a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7860d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f7864h = -1;

    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class a {
        static void a(Image image, long j10) {
            image.setTimestamp(j10);
        }
    }

    /* JADX INFO: renamed from: S.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class C0111b {
        static void a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        static ImageWriter b(Surface surface, int i10, int i11) {
            return ImageWriter.newInstance(surface, i10, i11);
        }

        static void c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public b(Surface surface, Size size, boolean z10) {
        this.f7863g = z10;
        boolean z11 = androidx.camera.extensions.internal.compat.quirk.a.b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z10;
        this.f7862f = z11;
        if (Build.VERSION.SDK_INT < 29 || !z11) {
            this.f7861e = surface;
            this.f7859c = null;
            this.f7858b = null;
        } else {
            C3236g0.a("CaptureOutputSurface", "Enabling intermediate surface");
            InterfaceC0645v0 interfaceC0645v0A = o.a(size.getWidth(), size.getHeight(), 35, 2);
            this.f7859c = interfaceC0645v0A;
            this.f7861e = interfaceC0645v0A.a();
            this.f7858b = C0111b.b(surface, 2, 35);
            interfaceC0645v0A.f(new InterfaceC0645v0.a() { // from class: S.a
                @Override // A.InterfaceC0645v0.a
                public final void a(InterfaceC0645v0 interfaceC0645v0) {
                    this.f7856a.d(interfaceC0645v0);
                }
            }, E.c.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(InterfaceC0645v0 interfaceC0645v0) {
        Image imageI1;
        synchronized (this.f7857a) {
            try {
                if (this.f7860d) {
                    return;
                }
                n nVarH = interfaceC0645v0.h();
                if (nVarH != null && (imageI1 = nVarH.i1()) != null) {
                    if (this.f7863g) {
                        long j10 = this.f7864h;
                        if (j10 != -1) {
                            a.a(imageI1, j10);
                        }
                    }
                    C0111b.c(this.f7858b, imageI1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.f7857a) {
            try {
                this.f7860d = true;
                if (Build.VERSION.SDK_INT >= 29 && this.f7862f) {
                    this.f7859c.e();
                    this.f7859c.close();
                    C0111b.a(this.f7858b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Surface c() {
        return this.f7861e;
    }

    public void e(long j10) {
        if (this.f7863g) {
            this.f7864h = j10;
        }
    }
}
