package p104g4;

import X3.f;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import p007a4.d;

/* JADX INFO: compiled from: CenterInside.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f33831b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(f.f10682a);

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f33831b);
    }

    @Override // p104g4.f
    protected Bitmap c(d dVar, Bitmap bitmap, int i10, int i11) {
        return A.c(dVar, bitmap, i10, i11);
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // X3.f
    public int hashCode() {
        return -670243078;
    }
}
