package p384z;

import L.A;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import androidx.camera.core.n;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p354x.X;
import p354x.Y;

/* JADX INFO: renamed from: z.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DngImage2Disk.java */
/* JADX INFO: loaded from: classes.dex */
public class C3346y implements A<a, X.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DngCreator f50374a;

    /* JADX INFO: renamed from: z.y$a */
    /* JADX INFO: compiled from: DngImage2Disk.java */
    static abstract class a {
        a() {
        }

        static a d(n nVar, int i10, X.g gVar) {
            return new C3325c(nVar, i10, gVar);
        }

        abstract n a();

        abstract X.g b();

        abstract int c();
    }

    public C3346y(CameraCharacteristics cameraCharacteristics, CaptureResult captureResult) {
        this(new DngCreator(cameraCharacteristics, captureResult));
    }

    static int b(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 90) {
            return 6;
        }
        if (i10 != 180) {
            return i10 != 270 ? 0 : 8;
        }
        return 3;
    }

    private void c(File file, n nVar, int i10) {
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.f50374a.setOrientation(b(i10));
                    this.f50374a.writeImage(fileOutputStream, nVar.i1());
                    fileOutputStream.close();
                    nVar.close();
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                throw new Y(1, "Failed to write to temp file", e10);
            } catch (IllegalArgumentException e11) {
                throw new Y(1, "Image with an unsupported format was used", e11);
            } catch (IllegalStateException e12) {
                throw new Y(1, "Not enough metadata information has been set to write a well-formatted DNG file", e12);
            }
        } catch (Throwable th3) {
            nVar.close();
            throw th3;
        }
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public X.h apply(a aVar) {
        X.g gVarB = aVar.b();
        File fileE = C3347z.e(gVarB);
        c(fileE, aVar.a(), aVar.c());
        return new X.h(C3347z.j(fileE, gVarB), 32);
    }

    C3346y(DngCreator dngCreator) {
        this.f50374a = dngCreator;
    }
}
