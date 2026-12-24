package p104g4;

import X3.c;
import X3.i;
import X3.l;
import Z3.v;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import p007a4.d;

/* JADX INFO: renamed from: g4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class C2335b implements l<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f33820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l<Bitmap> f33821b;

    public C2335b(d dVar, l<Bitmap> lVar) {
        this.f33820a = dVar;
        this.f33821b = lVar;
    }

    @Override // X3.l
    public c a(i iVar) {
        return this.f33821b.a(iVar);
    }

    @Override // X3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(v<BitmapDrawable> vVar, File file, i iVar) {
        return this.f33821b.b((Bitmap) new e(vVar.get().getBitmap(), this.f33820a), file, iVar);
    }
}
