package ze;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010\rJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020(H&¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\t2\u0006\u0010-\u001a\u000202H&¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000205H&¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u0002052\u0006\u0010:\u001a\u00020\tH&¢\u0006\u0004\b;\u00107J\u0017\u0010>\u001a\u0002052\u0006\u0010=\u001a\u00020<H&¢\u0006\u0004\b>\u0010?J'\u0010C\u001a\u00020\t2\u0006\u0010@\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\tH&¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\t2\u0006\u0010E\u001a\u00020!H&¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020!H&¢\u0006\u0004\bI\u0010GJ\u001f\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\t2\u0006\u0010E\u001a\u00020!H&¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0000H&¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH&¢\u0006\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0005\u0082\u0001\u0002\u0003Tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006UÀ\u0006\u0001"}, d2 = {"Lze/g;", "Lze/L;", "Ljava/nio/channels/ReadableByteChannel;", "Lze/e;", "B", "()Lze/e;", "", "X", "()Z", "", "byteCount", "Lqc/E;", "A1", "(J)V", "Q0", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", "o1", "", "readInt", "()I", "c1", "readLong", "()J", "r1", "h0", "F1", "skip", "Lze/h;", "C", "(J)Lze/h;", "Lze/A;", "options", "p1", "(Lze/A;)I", "", "W", "()[B", "e1", "(J)[B", "sink", "readFully", "([B)V", "N", "(Lze/e;J)V", "Lze/J;", "R0", "(Lze/J;)J", "", "u", "(J)Ljava/lang/String;", "a1", "()Ljava/lang/String;", "limit", "l0", "Ljava/nio/charset/Charset;", "charset", "E0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "b", "fromIndex", "toIndex", "f0", "(BJJ)J", "bytes", "R", "(Lze/h;)J", "targetBytes", "c0", "offset", "W0", "(JLze/h;)Z", "peek", "()Lze/g;", "Ljava/io/InputStream;", "H1", "()Ljava/io/InputStream;", "e", "buffer", "Lze/F;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface InterfaceC3375g extends L, ReadableByteChannel {
    void A1(long byteCount);

    C3373e B();

    C3376h C(long byteCount);

    String E0(Charset charset);

    long F1();

    InputStream H1();

    void N(C3373e sink, long byteCount);

    boolean Q0(long byteCount);

    long R(C3376h bytes);

    long R0(J sink);

    byte[] W();

    boolean W0(long offset, C3376h bytes);

    boolean X();

    String a1();

    long c0(C3376h targetBytes);

    int c1();

    C3373e e();

    byte[] e1(long byteCount);

    long f0(byte b10, long fromIndex, long toIndex);

    long h0();

    String l0(long limit);

    short o1();

    int p1(A options);

    InterfaceC3375g peek();

    long r1();

    byte readByte();

    void readFully(byte[] sink);

    int readInt();

    long readLong();

    short readShort();

    void skip(long byteCount);

    String u(long byteCount);
}
