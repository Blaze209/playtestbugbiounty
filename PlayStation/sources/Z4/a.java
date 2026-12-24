package Z4;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p105g5.i;

/* JADX INFO: compiled from: DefaultDrawableFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements N5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f12719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N5.a f12720b;

    public a(Resources resources, N5.a aVar) {
        this.f12719a = resources;
        this.f12720b = aVar;
    }

    private static boolean c(O5.f fVar) {
        return (fVar.I1() == 1 || fVar.I1() == 0) ? false : true;
    }

    private static boolean d(O5.f fVar) {
        return (fVar.Z() == 0 || fVar.Z() == -1) ? false : true;
    }

    @Override // N5.a
    public Drawable a(O5.e eVar) {
        try {
            if (V5.b.d()) {
                V5.b.a("DefaultDrawableFactory#createDrawable");
            }
            if (eVar instanceof O5.f) {
                O5.f fVar = (O5.f) eVar;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f12719a, fVar.S0());
                return (d(fVar) || c(fVar)) ? new i(bitmapDrawable, fVar.Z(), fVar.I1()) : bitmapDrawable;
            }
            N5.a aVar = this.f12720b;
            if (aVar == null || !aVar.b(eVar)) {
            }
            return this.f12720b.a(eVar);
        } finally {
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    @Override // N5.a
    public boolean b(O5.e eVar) {
        return true;
    }
}
