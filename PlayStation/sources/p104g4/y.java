package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import p007a4.d;
import p134i4.e;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements k<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f33895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f33896b;

    public y(e eVar, d dVar) {
        this.f33895a = eVar;
        this.f33896b = dVar;
    }

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<Bitmap> a(Uri uri, int i10, int i11, i iVar) {
        v<Drawable> vVarA = this.f33895a.a(uri, i10, i11, iVar);
        if (vVarA == null) {
            return null;
        }
        return o.a(this.f33896b, vVarA.get(), i10, i11);
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri, i iVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
