package p167k7;

import X3.i;
import Z3.v;
import android.graphics.Bitmap;
import com.github.penfeizhou.animation.decode.b;
import java.io.IOException;
import p007a4.d;
import p179l4.e;

/* JADX INFO: compiled from: FrameBitmapTranscoder.java */
/* JADX INFO: loaded from: classes2.dex */
class c implements e<b, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38125a;

    c(d dVar) {
        this.f38125a = dVar;
    }

    @Override // p179l4.e
    public v<Bitmap> a(v<b> vVar, i iVar) {
        try {
            return p104g4.e.d(vVar.get().v(0), this.f38125a);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
