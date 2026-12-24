package p104g4;

import X3.m;
import Z3.v;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.c;
import p007a4.d;
import p284s4.k;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements m<Bitmap> {
    @Override // X3.m
    public final v<Bitmap> b(Context context, v<Bitmap> vVar, int i10, int i11) {
        if (!k.t(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        d dVarH = c.e(context).h();
        Bitmap bitmap = vVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarH, bitmap, i10, i11);
        return bitmap.equals(bitmapC) ? vVar : e.d(bitmapC, dVarH);
    }

    protected abstract Bitmap c(d dVar, Bitmap bitmap, int i10, int i11);
}
