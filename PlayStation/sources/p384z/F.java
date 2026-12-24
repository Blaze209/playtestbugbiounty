package p384z;

import D.g;
import J.c;
import L.A;
import L.B;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p354x.X;
import p354x.Y;

/* JADX INFO: compiled from: JpegBytes2Disk.java */
/* JADX INFO: loaded from: classes.dex */
public class F implements A<a, X.h> {

    /* JADX INFO: compiled from: JpegBytes2Disk.java */
    public static abstract class a {
        public static a c(B<byte[]> b10, X.g gVar) {
            return new C3327e(b10, gVar);
        }

        abstract X.g a();

        abstract B<byte[]> b();
    }

    static void b(File file, byte[] bArr) throws Y {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new c().b(bArr));
                fileOutputStream.close();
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
        }
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public X.h apply(a aVar) throws Y {
        B<byte[]> b10 = aVar.b();
        X.g gVarA = aVar.a();
        File fileE = C3347z.e(gVarA);
        b(fileE, b10.c());
        g gVarD = b10.d();
        Objects.requireNonNull(gVarD);
        C3347z.l(fileE, gVarD, gVarA, b10.f());
        return new X.h(C3347z.j(fileE, gVarA), 256);
    }
}
