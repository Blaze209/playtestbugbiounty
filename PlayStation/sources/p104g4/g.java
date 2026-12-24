package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p284s4.a;

/* JADX INFO: compiled from: ByteBufferBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements k<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f33828a;

    public g(n nVar) {
        this.f33828a = nVar;
    }

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<Bitmap> a(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        return this.f33828a.f(a.f(byteBuffer), i10, i11, iVar);
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, i iVar) {
        return this.f33828a.q(byteBuffer);
    }
}
