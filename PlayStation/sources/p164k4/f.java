package p164k4;

import X3.m;
import Z3.v;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.c;
import java.security.MessageDigest;
import p104g4.e;
import p284s4.j;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements m<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<Bitmap> f38069b;

    public f(m<Bitmap> mVar) {
        this.f38069b = (m) j.d(mVar);
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        this.f38069b.a(messageDigest);
    }

    @Override // X3.m
    public v<c> b(Context context, v<c> vVar, int i10, int i11) {
        c cVar = vVar.get();
        v<Bitmap> eVar = new e(cVar.e(), c.e(context).h());
        v<Bitmap> vVarB = this.f38069b.b(context, eVar, i10, i11);
        if (!eVar.equals(vVarB)) {
            eVar.recycle();
        }
        cVar.m(this.f38069b, vVarB.get());
        return vVar;
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f38069b.equals(((f) obj).f38069b);
        }
        return false;
    }

    @Override // X3.f
    public int hashCode() {
        return this.f38069b.hashCode();
    }
}
