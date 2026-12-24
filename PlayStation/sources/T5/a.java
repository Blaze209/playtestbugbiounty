package T5;

import F4.d;
import F4.i;
import L4.k;
import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;

/* JADX INFO: compiled from: IterativeBoxBlurPostProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends U5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f8536e;

    public a(int i10, int i11) {
        k.b(Boolean.valueOf(i10 > 0));
        k.b(Boolean.valueOf(i11 > 0));
        this.f8534c = i10;
        this.f8535d = i11;
    }

    @Override // U5.a, U5.d
    public d c() {
        if (this.f8536e == null) {
            this.f8536e = new i(String.format(null, "i%dr%d", Integer.valueOf(this.f8534c), Integer.valueOf(this.f8535d)));
        }
        return this.f8536e;
    }

    @Override // U5.a
    public void e(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.f8534c, this.f8535d);
    }
}
