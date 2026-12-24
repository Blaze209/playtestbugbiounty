package p104g4;

import X3.f;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import p007a4.d;

/* JADX INFO: compiled from: CircleCrop.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f33832b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(f.f10682a);

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f33832b);
    }

    @Override // p104g4.f
    protected Bitmap c(d dVar, Bitmap bitmap, int i10, int i11) {
        return A.d(dVar, bitmap, i10, i11);
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        return obj instanceof k;
    }

    @Override // X3.f
    public int hashCode() {
        return 1101716364;
    }
}
