package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.InputStream;
import p284s4.a;

/* JADX INFO: compiled from: InputStreamBitmapImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2337d f33885a = new C2337d();

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<Bitmap> a(InputStream inputStream, int i10, int i11, i iVar) {
        return this.f33885a.c(ImageDecoder.createSource(a.b(inputStream)), i10, i11, iVar);
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, i iVar) {
        return true;
    }
}
