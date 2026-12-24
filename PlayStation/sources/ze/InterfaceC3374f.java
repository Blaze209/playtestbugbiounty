package ze;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u000bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000bH&¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u000bH&¢\u0006\u0004\b\"\u0010\u001eJ\u0017\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0011H&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0011H&¢\u0006\u0004\b&\u0010%J\u000f\u0010(\u001a\u00020'H&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0000H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0000H&¢\u0006\u0004\b,\u0010+J\u000f\u0010.\u001a\u00020-H&¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\u0082\u0001\u000204ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00065À\u0006\u0001"}, d2 = {"Lze/f;", "Lze/J;", "Ljava/nio/channels/WritableByteChannel;", "Lze/h;", "byteString", "x", "(Lze/h;)Lze/f;", "", "source", "k1", "([B)Lze/f;", "", "offset", "byteCount", "j", "([BII)Lze/f;", "Lze/L;", "", "v1", "(Lze/L;)J", "", "string", "A0", "(Ljava/lang/String;)Lze/f;", "beginIndex", "endIndex", "K0", "(Ljava/lang/String;II)Lze/f;", "b", "Y", "(I)Lze/f;", "s", "L", "i", "Q", "v", "B1", "(J)Lze/f;", "M0", "Lqc/E;", "flush", "()V", "K", "()Lze/f;", "g0", "Ljava/io/OutputStream;", "D1", "()Ljava/io/OutputStream;", "Lze/e;", "e", "()Lze/e;", "buffer", "Lze/E;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface InterfaceC3374f extends J, WritableByteChannel {
    InterfaceC3374f A0(String string);

    InterfaceC3374f B1(long v10);

    OutputStream D1();

    InterfaceC3374f K();

    InterfaceC3374f K0(String string, int beginIndex, int endIndex);

    InterfaceC3374f L(int s10);

    InterfaceC3374f M0(long v10);

    InterfaceC3374f Q(int i10);

    InterfaceC3374f Y(int b10);

    C3373e e();

    @Override // ze.J, java.io.Flushable
    void flush();

    InterfaceC3374f g0();

    InterfaceC3374f j(byte[] source, int offset, int byteCount);

    InterfaceC3374f k1(byte[] source);

    long v1(L source);

    InterfaceC3374f x(C3376h byteString);
}
