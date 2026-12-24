package R1;

import Z0.H;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: EventMessageDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends P1.c {
    @Override // P1.c
    protected H b(P1.b bVar, ByteBuffer byteBuffer) {
        return new H(c(new C(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(C c10) {
        return new a((String) C1774a.f(c10.B()), (String) C1774a.f(c10.B()), c10.A(), c10.A(), Arrays.copyOfRange(c10.e(), c10.f(), c10.g()));
    }
}
