package p104g4;

import X3.m;
import Z3.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.c;
import java.security.MessageDigest;
import p007a4.d;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements m<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<Bitmap> f33865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33866c;

    public p(m<Bitmap> mVar, boolean z10) {
        this.f33865b = mVar;
        this.f33866c = z10;
    }

    private v<Drawable> d(Context context, v<Bitmap> vVar) {
        return v.d(context.getResources(), vVar);
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        this.f33865b.a(messageDigest);
    }

    @Override // X3.m
    public v<Drawable> b(Context context, v<Drawable> vVar, int i10, int i11) {
        d dVarH = c.e(context).h();
        Drawable drawable = vVar.get();
        v<Bitmap> vVarA = o.a(dVarH, drawable, i10, i11);
        if (vVarA != null) {
            v<Bitmap> vVarB = this.f33865b.b(context, vVarA, i10, i11);
            if (!vVarB.equals(vVarA)) {
                return d(context, vVarB);
            }
            vVarB.recycle();
            return vVar;
        }
        if (!this.f33866c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f33865b.equals(((p) obj).f33865b);
        }
        return false;
    }

    @Override // X3.f
    public int hashCode() {
        return this.f33865b.hashCode();
    }

    public m<BitmapDrawable> c() {
        return this;
    }
}
