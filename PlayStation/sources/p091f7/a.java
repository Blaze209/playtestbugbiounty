package p091f7;

import com.github.penfeizhou.animation.io.Reader;
import com.github.penfeizhou.animation.io.c;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AVIFReader.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f32563q;

    public a(Reader reader) {
        super(reader);
        this.f32563q = null;
    }

    public ByteBuffer a() {
        if (this.f32563q == null) {
            int iAvailable = available();
            byte[] bArr = new byte[iAvailable];
            read(bArr, 0, iAvailable);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iAvailable);
            this.f32563q = byteBufferAllocateDirect;
            byteBufferAllocateDirect.put(bArr);
        }
        this.f32563q.flip();
        return this.f32563q;
    }
}
