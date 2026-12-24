package androidx.camera.core;

import A.InterfaceC0645v0;
import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AndroidImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
class d implements InterfaceC0645v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageReader f15081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15082b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15083c = true;

    d(ImageReader imageReader) {
        this.f15081a = imageReader;
    }

    private boolean j(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(InterfaceC0645v0.a aVar) {
        aVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(Executor executor, final InterfaceC0645v0.a aVar, ImageReader imageReader) {
        synchronized (this.f15082b) {
            try {
                if (!this.f15083c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15079q.k(aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.InterfaceC0645v0
    public Surface a() {
        Surface surface;
        synchronized (this.f15082b) {
            surface = this.f15081a.getSurface();
        }
        return surface;
    }

    @Override // A.InterfaceC0645v0
    public n b() {
        Image imageAcquireLatestImage;
        synchronized (this.f15082b) {
            try {
                imageAcquireLatestImage = this.f15081a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!j(e10)) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new a(imageAcquireLatestImage);
        }
    }

    @Override // A.InterfaceC0645v0
    public void close() {
        synchronized (this.f15082b) {
            this.f15081a.close();
        }
    }

    @Override // A.InterfaceC0645v0
    public int d() {
        int imageFormat;
        synchronized (this.f15082b) {
            imageFormat = this.f15081a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // A.InterfaceC0645v0
    public void e() {
        synchronized (this.f15082b) {
            this.f15083c = true;
            this.f15081a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // A.InterfaceC0645v0
    public void f(final InterfaceC0645v0.a aVar, final Executor executor) {
        synchronized (this.f15082b) {
            this.f15083c = false;
            this.f15081a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    this.f15076a.l(executor, aVar, imageReader);
                }
            }, D.n.a());
        }
    }

    @Override // A.InterfaceC0645v0
    public int g() {
        int maxImages;
        synchronized (this.f15082b) {
            maxImages = this.f15081a.getMaxImages();
        }
        return maxImages;
    }

    @Override // A.InterfaceC0645v0
    public int getHeight() {
        int height;
        synchronized (this.f15082b) {
            height = this.f15081a.getHeight();
        }
        return height;
    }

    @Override // A.InterfaceC0645v0
    public int getWidth() {
        int width;
        synchronized (this.f15082b) {
            width = this.f15081a.getWidth();
        }
        return width;
    }

    @Override // A.InterfaceC0645v0
    public n h() {
        Image imageAcquireNextImage;
        synchronized (this.f15082b) {
            try {
                imageAcquireNextImage = this.f15081a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!j(e10)) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new a(imageAcquireNextImage);
        }
    }
}
