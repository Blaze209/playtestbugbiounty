package p167k7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.j;
import com.github.penfeizhou.animation.decode.b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p209n4.c;

/* JADX INFO: compiled from: GlideAnimationModule.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends c {
    @Override // p209n4.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        super.registerComponents(context, cVar, jVar);
        b bVar = new b();
        jVar.o(InputStream.class, b.class, new f(bVar));
        jVar.o(ByteBuffer.class, b.class, bVar);
        jVar.s(b.class, Drawable.class, new d());
        jVar.s(b.class, Bitmap.class, new c(cVar.h()));
    }
}
