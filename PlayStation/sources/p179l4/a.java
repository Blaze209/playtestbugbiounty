package p179l4;

import X3.i;
import Z3.v;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p119h4.b;

/* JADX INFO: compiled from: BitmapBytesTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f39044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39045b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // p179l4.e
    public v<byte[]> a(v<Bitmap> vVar, i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        vVar.get().compress(this.f39044a, this.f39045b, byteArrayOutputStream);
        vVar.recycle();
        return new b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f39044a = compressFormat;
        this.f39045b = i10;
    }
}
