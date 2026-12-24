package Q9;

import M7.C0854d;
import M7.C0860j;
import android.graphics.Bitmap;
import android.media.Image;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0854d f7544a = new C0854d("MLKitImageUtils", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f7545b = new d();

    private d() {
    }

    public static d b() {
        return f7545b;
    }

    public IObjectWrapper a(P9.a aVar) throws C9.a {
        int iE = aVar.e();
        if (iE == -1) {
            return ObjectWrapper.E4((Bitmap) C0860j.l(aVar.b()));
        }
        if (iE != 17) {
            if (iE == 35) {
                return ObjectWrapper.E4(aVar.g());
            }
            if (iE != 842094169) {
                throw new C9.a("Unsupported image format: " + aVar.e(), 3);
            }
        }
        return ObjectWrapper.E4((ByteBuffer) C0860j.l(aVar.c()));
    }

    public int c(P9.a aVar) {
        if (aVar.e() == -1) {
            return ((Bitmap) C0860j.l(aVar.b())).getAllocationByteCount();
        }
        if (aVar.e() == 17 || aVar.e() == 842094169) {
            return ((ByteBuffer) C0860j.l(aVar.c())).limit();
        }
        if (aVar.e() != 35) {
            return 0;
        }
        return (((Image.Plane[]) C0860j.l(aVar.h()))[0].getBuffer().limit() * 3) / 2;
    }
}
