package p179l4;

import X3.i;
import Z3.v;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p284s4.j;

/* JADX INFO: compiled from: BitmapDrawableTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f39046a;

    public b(Resources resources) {
        this.f39046a = (Resources) j.d(resources);
    }

    @Override // p179l4.e
    public v<BitmapDrawable> a(v<Bitmap> vVar, i iVar) {
        return p104g4.v.d(this.f39046a, vVar);
    }
}
