package p269r4;

import X3.f;
import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p284s4.k;

/* JADX INFO: compiled from: AndroidResourceSignature.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f45602c;

    private a(int i10, f fVar) {
        this.f45601b = i10;
        this.f45602c = fVar;
    }

    public static f c(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        this.f45602c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f45601b).array());
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45601b == aVar.f45601b && this.f45602c.equals(aVar.f45602c);
    }

    @Override // X3.f
    public int hashCode() {
        return k.o(this.f45602c, this.f45601b);
    }
}
