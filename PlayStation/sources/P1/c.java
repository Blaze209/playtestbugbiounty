package P1;

import Z0.H;
import java.nio.ByteBuffer;
import p037c1.C1774a;

/* JADX INFO: compiled from: SimpleMetadataDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements a {
    @Override // P1.a
    public final H a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(bVar.f36815w);
        C1774a.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract H b(b bVar, ByteBuffer byteBuffer);
}
