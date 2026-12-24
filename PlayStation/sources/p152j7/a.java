package p152j7;

import com.github.penfeizhou.animation.io.e;
import java.nio.IntBuffer;

/* JADX INFO: compiled from: GifWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IntBuffer f37629a;

    public a() {
        c(10240);
    }

    public IntBuffer a() {
        return this.f37629a;
    }

    public int[] b() {
        return this.f37629a.array();
    }

    public void c(int i10) {
        IntBuffer intBuffer = this.f37629a;
        if (intBuffer == null || i10 > intBuffer.capacity()) {
            this.f37629a = IntBuffer.allocate(i10);
        }
        this.f37629a.clear();
        this.f37629a.limit(i10);
        this.f37629a.position(0);
    }

    @Override // com.github.penfeizhou.animation.io.e
    public void close() {
    }
}
