package p179l4;

import X3.i;
import Z3.v;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p007a4.d;
import p104g4.e;

/* JADX INFO: compiled from: DrawableBytesTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f39047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f39048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<p164k4.c, byte[]> f39049c;

    public c(d dVar, e<Bitmap, byte[]> eVar, e<p164k4.c, byte[]> eVar2) {
        this.f39047a = dVar;
        this.f39048b = eVar;
        this.f39049c = eVar2;
    }

    @Override // p179l4.e
    public v<byte[]> a(v<Drawable> vVar, i iVar) {
        Drawable drawable = vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f39048b.a(e.d(((BitmapDrawable) drawable).getBitmap(), this.f39047a), iVar);
        }
        if (drawable instanceof p164k4.c) {
            return this.f39049c.a(b(vVar), iVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static v<p164k4.c> b(v<Drawable> vVar) {
        return vVar;
    }
}
