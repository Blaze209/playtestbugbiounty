package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p284s4.j;

/* JADX INFO: renamed from: g4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class C2334a<DataType> implements k<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k<DataType, Bitmap> f33818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f33819b;

    public C2334a(Resources resources, k<DataType, Bitmap> kVar) {
        this.f33819b = (Resources) j.d(resources);
        this.f33818a = (k) j.d(kVar);
    }

    @Override // X3.k
    public v<BitmapDrawable> a(DataType datatype, int i10, int i11, i iVar) {
        return v.d(this.f33819b, this.f33818a.a(datatype, i10, i11, iVar));
    }

    @Override // X3.k
    public boolean b(DataType datatype, i iVar) {
        return this.f33818a.b(datatype, iVar);
    }
}
