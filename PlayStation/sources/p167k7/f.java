package p167k7;

import X3.i;
import X3.k;
import Z3.v;
import com.github.penfeizhou.animation.decode.b;
import com.github.penfeizhou.animation.io.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p075e7.c;
import p137i7.h;
import p212n7.m;

/* JADX INFO: compiled from: StreamAnimationDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements k<InputStream, b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k<ByteBuffer, b> f38134a;

    public f(k<ByteBuffer, b> kVar) {
        this.f38134a = kVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<b> a(InputStream inputStream, int i10, int i11, i iVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f38134a.a(ByteBuffer.wrap(bArrE), i10, i11, iVar);
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, i iVar) {
        return (!((Boolean) iVar.c(a.f38117b)).booleanValue() && m.a(new d(inputStream))) || (!((Boolean) iVar.c(a.f38118c)).booleanValue() && p027b7.d.a(new d(inputStream))) || ((!((Boolean) iVar.c(a.f38116a)).booleanValue() && h.b(new d(inputStream))) || (!((Boolean) iVar.c(a.f38120e)).booleanValue() && c.a(new d(inputStream))));
    }
}
