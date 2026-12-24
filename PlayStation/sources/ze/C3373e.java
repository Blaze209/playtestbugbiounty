package ze;

import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import p277rc.C3175i;

/* JADX INFO: renamed from: ze.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¹\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0011H\u0087\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u0010\"J\u000f\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b1\u0010.J\u000f\u00102\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010\"J\u000f\u00103\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u0010\"J\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u0010\"J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020,2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00112\u0006\u0010>\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020D2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020D2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020D2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020DH\u0016¢\u0006\u0004\bO\u0010FJ\u0017\u0010Q\u001a\u00020D2\u0006\u0010P\u001a\u00020\u0011H\u0016¢\u0006\u0004\bQ\u0010HJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020R2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00132\u0006\u0010>\u001a\u00020RH\u0016¢\u0006\u0004\bW\u0010XJ'\u0010Y\u001a\u00020,2\u0006\u0010>\u001a\u00020R2\u0006\u0010\u001e\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020,2\u0006\u0010>\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020\u0013¢\u0006\u0004\b^\u0010\u0006J\u0017\u0010_\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010\u0015J\u0017\u0010a\u001a\u00020\u00002\u0006\u0010`\u001a\u000205H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00002\u0006\u0010c\u001a\u00020DH\u0016¢\u0006\u0004\bd\u0010eJ'\u0010h\u001a\u00020\u00002\u0006\u0010c\u001a\u00020D2\u0006\u0010f\u001a\u00020,2\u0006\u0010g\u001a\u00020,H\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u00002\u0006\u0010j\u001a\u00020,H\u0016¢\u0006\u0004\bk\u0010lJ/\u0010m\u001a\u00020\u00002\u0006\u0010c\u001a\u00020D2\u0006\u0010f\u001a\u00020,2\u0006\u0010g\u001a\u00020,2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\u00002\u0006\u0010o\u001a\u00020RH\u0016¢\u0006\u0004\bp\u0010qJ'\u0010r\u001a\u00020\u00002\u0006\u0010o\u001a\u00020R2\u0006\u0010\u001e\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020,2\u0006\u0010o\u001a\u00020[H\u0016¢\u0006\u0004\bt\u0010]J\u0017\u0010v\u001a\u00020\u00112\u0006\u0010o\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u00002\u0006\u0010x\u001a\u00020,H\u0016¢\u0006\u0004\by\u0010lJ\u0017\u0010{\u001a\u00020\u00002\u0006\u0010z\u001a\u00020,H\u0016¢\u0006\u0004\b{\u0010lJ\u0017\u0010}\u001a\u00020\u00002\u0006\u0010|\u001a\u00020,H\u0016¢\u0006\u0004\b}\u0010lJ\u0018\u0010\u007f\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0080\u0001J\u001c\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0083\u0001\u001a\u00020,H\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J!\u0010\u0087\u0001\u001a\u00020\u00132\u0006\u0010o\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0087\u0001\u0010@J\"\u0010\u0088\u0001\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J,\u0010\u008c\u0001\u001a\u00020\u00112\u0006\u0010x\u001a\u00020#2\u0007\u0010\u008a\u0001\u001a\u00020\u00112\u0007\u0010\u008b\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001b\u0010\u008f\u0001\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u000205H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J$\u0010\u0091\u0001\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u0002052\u0007\u0010\u008a\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u00112\u0007\u0010\u0093\u0001\u001a\u000205H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0090\u0001J$\u0010\u0095\u0001\u001a\u00020\u00112\u0007\u0010\u0093\u0001\u001a\u0002052\u0007\u0010\u008a\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0092\u0001J#\u0010\u0096\u0001\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u000205H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J4\u0010\u0099\u0001\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u0002052\u0007\u0010\u0098\u0001\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0006J\u0011\u0010\u009c\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u0010J\u0011\u0010\u009d\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0006J\u0013\u0010\u009f\u0001\u001a\u00030\u009e\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001f\u0010£\u0001\u001a\u00020\u000e2\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0096\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b¥\u0001\u0010.J\u0011\u0010¦\u0001\u001a\u00020DH\u0016¢\u0006\u0005\b¦\u0001\u0010FJ\u000f\u0010§\u0001\u001a\u00020\u0000¢\u0006\u0005\b§\u0001\u0010\bJ\u0011\u0010¨\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b¨\u0001\u0010\bJ\u000f\u0010©\u0001\u001a\u000205¢\u0006\u0005\b©\u0001\u00107J\u0018\u0010ª\u0001\u001a\u0002052\u0006\u0010\u0012\u001a\u00020,¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001f\u0010®\u0001\u001a\u00030¬\u00012\n\b\u0002\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0007¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R/\u0010µ\u0001\u001a\u00020\u00112\u0007\u0010³\u0001\u001a\u00020\u00118G@@X\u0086\u000e¢\u0006\u0015\n\u0005\bG\u0010´\u0001\u001a\u0005\bµ\u0001\u0010\"\"\u0005\b¶\u0001\u0010\u0015R\u0016\u0010¸\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\b¨\u0006º\u0001"}, d2 = {"Lze/e;", "Lze/g;", "Lze/f;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "B", "()Lze/e;", "Ljava/io/OutputStream;", "D1", "()Ljava/io/OutputStream;", "j0", "i0", "", "X", "()Z", "", "byteCount", "Lqc/E;", "A1", "(J)V", "Q0", "(J)Z", "peek", "()Lze/g;", "Ljava/io/InputStream;", "H1", "()Ljava/io/InputStream;", "out", "offset", "e0", "(Lze/e;JJ)Lze/e;", "T", "()J", "", "readByte", "()B", "pos", "m0", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "readLong", "o1", "c1", "r1", "h0", "F1", "Lze/h;", "b1", "()Lze/h;", "C", "(J)Lze/h;", "Lze/A;", "options", "p1", "(Lze/A;)I", "sink", "N", "(Lze/e;J)V", "Lze/J;", "R0", "(Lze/J;)J", "", "n1", "()Ljava/lang/String;", "u", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "E0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "d1", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "a1", "limit", "l0", "", "W", "()[B", "e1", "(J)[B", "readFully", "([B)V", "T0", "([BII)I", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "I", "skip", "byteString", "K1", "(Lze/h;)Lze/e;", "string", "U1", "(Ljava/lang/String;)Lze/e;", "beginIndex", "endIndex", "V1", "(Ljava/lang/String;II)Lze/e;", "codePoint", "W1", "(I)Lze/e;", "T1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lze/e;", "source", "L1", "([B)Lze/e;", "M1", "([BII)Lze/e;", "write", "Lze/L;", "v1", "(Lze/L;)J", "b", "N1", "s", "S1", "i", "Q1", "v", "R1", "(J)Lze/e;", "O1", "P1", "minimumCapacity", "Lze/G;", "J1", "(I)Lze/G;", "F0", "x1", "(Lze/e;J)J", "fromIndex", "toIndex", "f0", "(BJJ)J", "bytes", "R", "(Lze/h;)J", "v0", "(Lze/h;J)J", "targetBytes", "c0", "B0", "W0", "(JLze/h;)Z", "bytesOffset", "L0", "(JLze/h;II)Z", "flush", "isOpen", "close", "Lze/M;", "h", "()Lze/M;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "b0", "S", "u1", "w1", "(I)Lze/h;", "Lze/e$a;", "unsafeCursor", "V0", "(Lze/e$a;)Lze/e$a;", "q", "Lze/G;", "head", "<set-?>", "J", "size", "t1", "e", "buffer", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3373e implements InterfaceC3375g, InterfaceC3374f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public G head;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: ze.e$a */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lze/e$a;", "Ljava/io/Closeable;", "<init>", "()V", "", "c", "()I", "", "offset", "t", "(J)I", "newSize", "p", "(J)J", "Lqc/E;", "close", "Lze/e;", "q", "Lze/e;", "buffer", "", "u", "Z", "readWrite", "Lze/G;", "v", "Lze/G;", "b", "()Lze/G;", "A", "(Lze/G;)V", "segment", "w", "J", "", "x", "[B", "data", "y", "I", "start", "z", "end", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        public C3373e buffer;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        public boolean readWrite;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private G segment;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        public byte[] data;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        public long offset = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        public int start = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        public int end = -1;

        public final void A(G g10) {
            this.segment = g10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final G getSegment() {
            return this.segment;
        }

        public final int c() {
            long j10 = this.offset;
            C3373e c3373e = this.buffer;
            kotlin.jvm.internal.l.d(c3373e);
            if (j10 == c3373e.getSize()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.offset;
            return t(j11 == -1 ? 0L : j11 + ((long) (this.end - this.start)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            A(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final long p(long newSize) {
            C3373e c3373e = this.buffer;
            if (c3373e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = c3373e.getSize();
            if (newSize <= size) {
                if (newSize < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + newSize).toString());
                }
                long j10 = size - newSize;
                while (j10 > 0) {
                    G g10 = c3373e.head;
                    kotlin.jvm.internal.l.d(g10);
                    G g11 = g10.prev;
                    kotlin.jvm.internal.l.d(g11);
                    int i10 = g11.limit;
                    long j11 = i10 - g11.pos;
                    if (j11 > j10) {
                        g11.limit = i10 - ((int) j10);
                        break;
                    }
                    c3373e.head = g11.b();
                    H.b(g11);
                    j10 -= j11;
                }
                A(null);
                this.offset = newSize;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (newSize > size) {
                long j12 = newSize - size;
                boolean z10 = true;
                while (j12 > 0) {
                    G gJ1 = c3373e.J1(1);
                    int iMin = (int) Math.min(j12, 8192 - gJ1.limit);
                    gJ1.limit += iMin;
                    j12 -= (long) iMin;
                    if (z10) {
                        A(gJ1);
                        this.offset = size;
                        this.data = gJ1.data;
                        int i11 = gJ1.limit;
                        this.start = i11 - iMin;
                        this.end = i11;
                        z10 = false;
                    }
                }
            }
            c3373e.t1(newSize);
            return size;
        }

        public final int t(long offset) {
            G gC;
            C3373e c3373e = this.buffer;
            if (c3373e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (offset < -1 || offset > c3373e.getSize()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + offset + " > size=" + c3373e.getSize());
            }
            if (offset == -1 || offset == c3373e.getSize()) {
                A(null);
                this.offset = offset;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            long size = c3373e.getSize();
            G segment = c3373e.head;
            long j10 = 0;
            if (getSegment() != null) {
                long j11 = this.offset;
                int i10 = this.start;
                G segment2 = getSegment();
                kotlin.jvm.internal.l.d(segment2);
                long j12 = j11 - ((long) (i10 - segment2.pos));
                if (j12 > offset) {
                    gC = segment;
                    segment = getSegment();
                    size = j12;
                } else {
                    gC = getSegment();
                    j10 = j12;
                }
            } else {
                gC = segment;
            }
            if (size - offset > offset - j10) {
                while (true) {
                    kotlin.jvm.internal.l.d(gC);
                    int i11 = gC.limit;
                    int i12 = gC.pos;
                    if (offset < ((long) (i11 - i12)) + j10) {
                        break;
                    }
                    j10 += (long) (i11 - i12);
                    gC = gC.next;
                }
            } else {
                while (size > offset) {
                    kotlin.jvm.internal.l.d(segment);
                    segment = segment.prev;
                    kotlin.jvm.internal.l.d(segment);
                    size -= (long) (segment.limit - segment.pos);
                }
                j10 = size;
                gC = segment;
            }
            if (this.readWrite) {
                kotlin.jvm.internal.l.d(gC);
                if (gC.shared) {
                    G gF = gC.f();
                    if (c3373e.head == gC) {
                        c3373e.head = gF;
                    }
                    gC = gC.c(gF);
                    G g10 = gC.prev;
                    kotlin.jvm.internal.l.d(g10);
                    g10.b();
                }
            }
            A(gC);
            this.offset = offset;
            kotlin.jvm.internal.l.d(gC);
            this.data = gC.data;
            int i13 = gC.pos + ((int) (offset - j10));
            this.start = i13;
            int i14 = gC.limit;
            this.end = i14;
            return i14 - i13;
        }
    }

    /* JADX INFO: renamed from: ze.e$c */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"ze/e$c", "Ljava/io/OutputStream;", "", "b", "Lqc/E;", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C3373e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b10) {
            C3373e.this.Y(b10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            kotlin.jvm.internal.l.g(data, "data");
            C3373e.this.j(data, offset, byteCount);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ a Y0(C3373e c3373e, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = C3370b.d();
        }
        return c3373e.V0(aVar);
    }

    @Override // ze.InterfaceC3375g
    public void A1(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    public long B0(C3376h targetBytes, long fromIndex) {
        int i10;
        int i11;
        kotlin.jvm.internal.l.g(targetBytes, "targetBytes");
        long size = 0;
        if (fromIndex < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex).toString());
        }
        G g10 = this.head;
        if (g10 == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                g10 = g10.prev;
                kotlin.jvm.internal.l.d(g10);
                size -= (long) (g10.limit - g10.pos);
            }
            if (targetBytes.I() == 2) {
                byte bK = targetBytes.k(0);
                byte bK2 = targetBytes.k(1);
                while (size < getSize()) {
                    byte[] bArr = g10.data;
                    i10 = (int) ((((long) g10.pos) + fromIndex) - size);
                    int i12 = g10.limit;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (g10.limit - g10.pos);
                            g10 = g10.next;
                            kotlin.jvm.internal.l.d(g10);
                            fromIndex = size;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bK || b10 == bK2) {
                                i11 = g10.pos;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrV = targetBytes.v();
            while (size < getSize()) {
                byte[] bArr2 = g10.data;
                i10 = (int) ((((long) g10.pos) + fromIndex) - size);
                int i13 = g10.limit;
                while (true) {
                    if (i10 < i13) {
                        byte b11 = bArr2[i10];
                        int length = bArrV.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                i10++;
                            } else if (b11 == bArrV[i14]) {
                                i11 = g10.pos;
                            } else {
                                i14++;
                            }
                        }
                    } else {
                        size += (long) (g10.limit - g10.pos);
                        g10 = g10.next;
                        kotlin.jvm.internal.l.d(g10);
                        fromIndex = size;
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (g10.limit - g10.pos)) + size;
            if (j10 > fromIndex) {
                break;
            }
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
            size = j10;
        }
        if (targetBytes.I() == 2) {
            byte bK3 = targetBytes.k(0);
            byte bK4 = targetBytes.k(1);
            while (size < getSize()) {
                byte[] bArr3 = g10.data;
                i10 = (int) ((((long) g10.pos) + fromIndex) - size);
                int i15 = g10.limit;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (g10.limit - g10.pos);
                        g10 = g10.next;
                        kotlin.jvm.internal.l.d(g10);
                        fromIndex = size;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bK3 || b12 == bK4) {
                            i11 = g10.pos;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrV2 = targetBytes.v();
        while (size < getSize()) {
            byte[] bArr4 = g10.data;
            i10 = (int) ((((long) g10.pos) + fromIndex) - size);
            int i16 = g10.limit;
            while (true) {
                if (i10 < i16) {
                    byte b13 = bArr4[i10];
                    int length2 = bArrV2.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length2) {
                            i10++;
                        } else if (b13 == bArrV2[i17]) {
                            i11 = g10.pos;
                        } else {
                            i17++;
                        }
                    }
                } else {
                    size += (long) (g10.limit - g10.pos);
                    g10 = g10.next;
                    kotlin.jvm.internal.l.d(g10);
                    fromIndex = size;
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    @Override // ze.InterfaceC3375g
    public C3376h C(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < 4096) {
            return new C3376h(e1(byteCount));
        }
        C3376h c3376hW1 = w1((int) byteCount);
        skip(byteCount);
        return c3376hW1;
    }

    @Override // ze.InterfaceC3374f
    public OutputStream D1() {
        return new c();
    }

    @Override // ze.InterfaceC3375g
    public String E0(Charset charset) {
        kotlin.jvm.internal.l.g(charset, "charset");
        return d1(this.size, charset);
    }

    @Override // ze.J
    public void F0(C3373e source, long byteCount) {
        G g10;
        kotlin.jvm.internal.l.g(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        C3370b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            G g11 = source.head;
            kotlin.jvm.internal.l.d(g11);
            int i10 = g11.limit;
            G g12 = source.head;
            kotlin.jvm.internal.l.d(g12);
            if (byteCount < i10 - g12.pos) {
                G g13 = this.head;
                if (g13 != null) {
                    kotlin.jvm.internal.l.d(g13);
                    g10 = g13.prev;
                } else {
                    g10 = null;
                }
                if (g10 != null && g10.owner) {
                    if ((((long) g10.limit) + byteCount) - ((long) (g10.shared ? 0 : g10.pos)) <= 8192) {
                        G g14 = source.head;
                        kotlin.jvm.internal.l.d(g14);
                        g14.g(g10, (int) byteCount);
                        source.t1(source.getSize() - byteCount);
                        t1(getSize() + byteCount);
                        return;
                    }
                }
                G g15 = source.head;
                kotlin.jvm.internal.l.d(g15);
                source.head = g15.e((int) byteCount);
            }
            G g16 = source.head;
            kotlin.jvm.internal.l.d(g16);
            long j10 = g16.limit - g16.pos;
            source.head = g16.b();
            G g17 = this.head;
            if (g17 == null) {
                this.head = g16;
                g16.prev = g16;
                g16.next = g16;
            } else {
                kotlin.jvm.internal.l.d(g17);
                G g18 = g17.prev;
                kotlin.jvm.internal.l.d(g18);
                g18.c(g16).a();
            }
            source.t1(source.getSize() - j10);
            t1(getSize() + j10);
            byteCount -= j10;
        }
    }

    @Override // ze.InterfaceC3375g
    public long F1() throws EOFException {
        int i10;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            G g10 = this.head;
            kotlin.jvm.internal.l.d(g10);
            byte[] bArr = g10.data;
            int i12 = g10.pos;
            int i13 = g10.limit;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C3370b.k(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new C3373e().M0(j10).Y(b10).n1());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.head = g10.b();
                H.b(g10);
            } else {
                g10.pos = i12;
            }
            if (z10) {
                break;
            }
        } while (this.head != null);
        t1(getSize() - ((long) i11));
        return j10;
    }

    @Override // ze.InterfaceC3375g
    public InputStream H1() {
        return new b();
    }

    public final void I() throws EOFException {
        skip(getSize());
    }

    public final G J1(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        G g10 = this.head;
        if (g10 != null) {
            kotlin.jvm.internal.l.d(g10);
            G g11 = g10.prev;
            kotlin.jvm.internal.l.d(g11);
            return (g11.limit + minimumCapacity > 8192 || !g11.owner) ? g11.c(H.c()) : g11;
        }
        G gC = H.c();
        this.head = gC;
        gC.prev = gC;
        gC.next = gC;
        return gC;
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public C3373e x(C3376h byteString) {
        kotlin.jvm.internal.l.g(byteString, "byteString");
        byteString.P(this, 0, byteString.I());
        return this;
    }

    public boolean L0(long offset, C3376h bytes, int bytesOffset, int byteCount) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || getSize() - offset < byteCount || bytes.I() - bytesOffset < byteCount) {
            return false;
        }
        for (int i10 = 0; i10 < byteCount; i10++) {
            if (m0(((long) i10) + offset) != bytes.k(bytesOffset + i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
    public C3373e k1(byte[] source) {
        kotlin.jvm.internal.l.g(source, "source");
        return j(source, 0, source.length);
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public C3373e j(byte[] source, int offset, int byteCount) {
        kotlin.jvm.internal.l.g(source, "source");
        long j10 = byteCount;
        C3370b.b(source.length, offset, j10);
        int i10 = byteCount + offset;
        while (offset < i10) {
            G gJ1 = J1(1);
            int iMin = Math.min(i10 - offset, 8192 - gJ1.limit);
            int i11 = offset + iMin;
            C3175i.f(source, gJ1.data, gJ1.limit, offset, i11);
            gJ1.limit += iMin;
            offset = i11;
        }
        t1(getSize() + j10);
        return this;
    }

    @Override // ze.InterfaceC3375g
    public void N(C3373e sink, long byteCount) throws EOFException {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (getSize() >= byteCount) {
            sink.F0(this, byteCount);
        } else {
            sink.F0(this, getSize());
            throw new EOFException();
        }
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] */
    public C3373e Y(int b10) {
        G gJ1 = J1(1);
        byte[] bArr = gJ1.data;
        int i10 = gJ1.limit;
        gJ1.limit = i10 + 1;
        bArr[i10] = (byte) b10;
        t1(getSize() + 1);
        return this;
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: O1, reason: merged with bridge method [inline-methods] */
    public C3373e B1(long v10) {
        boolean z10;
        if (v10 == 0) {
            return Y(48);
        }
        int i10 = 1;
        if (v10 < 0) {
            v10 = -v10;
            if (v10 < 0) {
                return A0("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (v10 < 100000000) {
            if (v10 < 10000) {
                if (v10 >= 100) {
                    i10 = v10 < 1000 ? 3 : 4;
                } else if (v10 >= 10) {
                    i10 = 2;
                }
            } else if (v10 < 1000000) {
                i10 = v10 < 100000 ? 5 : 6;
            } else {
                i10 = v10 < 10000000 ? 7 : 8;
            }
        } else if (v10 < 1000000000000L) {
            if (v10 < 10000000000L) {
                i10 = v10 < 1000000000 ? 9 : 10;
            } else {
                i10 = v10 < 100000000000L ? 11 : 12;
            }
        } else if (v10 < 1000000000000000L) {
            if (v10 < 10000000000000L) {
                i10 = 13;
            } else {
                i10 = v10 < 100000000000000L ? 14 : 15;
            }
        } else if (v10 < 100000000000000000L) {
            i10 = v10 < 10000000000000000L ? 16 : 17;
        } else {
            i10 = v10 < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i10++;
        }
        G gJ1 = J1(i10);
        byte[] bArr = gJ1.data;
        int i11 = gJ1.limit + i10;
        while (v10 != 0) {
            long j10 = 10;
            i11--;
            bArr[i11] = Ae.a.b()[(int) (v10 % j10)];
            v10 /= j10;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        gJ1.limit += i10;
        t1(getSize() + ((long) i10));
        return this;
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: P1, reason: merged with bridge method [inline-methods] */
    public C3373e M0(long v10) {
        if (v10 == 0) {
            return Y(48);
        }
        long j10 = (v10 >>> 1) | v10;
        long j11 = j10 | (j10 >>> 2);
        long j12 = j11 | (j11 >>> 4);
        long j13 = j12 | (j12 >>> 8);
        long j14 = j13 | (j13 >>> 16);
        long j15 = j14 | (j14 >>> 32);
        long j16 = j15 - ((j15 >>> 1) & 6148914691236517205L);
        long j17 = ((j16 >>> 2) & 3689348814741910323L) + (j16 & 3689348814741910323L);
        long j18 = ((j17 >>> 4) + j17) & 1085102592571150095L;
        long j19 = j18 + (j18 >>> 8);
        long j20 = j19 + (j19 >>> 16);
        int i10 = (int) ((((j20 & 63) + ((j20 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        G gJ1 = J1(i10);
        byte[] bArr = gJ1.data;
        int i11 = gJ1.limit;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = Ae.a.b()[(int) (15 & v10)];
            v10 >>>= 4;
        }
        gJ1.limit += i10;
        t1(getSize() + ((long) i10));
        return this;
    }

    @Override // ze.InterfaceC3375g
    public boolean Q0(long byteCount) {
        return this.size >= byteCount;
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: Q1, reason: merged with bridge method [inline-methods] */
    public C3373e Q(int i10) {
        G gJ1 = J1(4);
        byte[] bArr = gJ1.data;
        int i11 = gJ1.limit;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        gJ1.limit = i11 + 4;
        t1(getSize() + 4);
        return this;
    }

    @Override // ze.InterfaceC3375g
    public long R(C3376h bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        return v0(bytes, 0L);
    }

    @Override // ze.InterfaceC3375g
    public long R0(J sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.F0(this, size);
        }
        return size;
    }

    public C3373e R1(long v10) {
        G gJ1 = J1(8);
        byte[] bArr = gJ1.data;
        int i10 = gJ1.limit;
        bArr[i10] = (byte) ((v10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((v10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((v10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((v10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((v10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((v10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((v10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (v10 & 255);
        gJ1.limit = i10 + 8;
        t1(getSize() + 8);
        return this;
    }

    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public C3373e clone() {
        return b0();
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: S1, reason: merged with bridge method [inline-methods] */
    public C3373e L(int s10) {
        G gJ1 = J1(2);
        byte[] bArr = gJ1.data;
        int i10 = gJ1.limit;
        bArr[i10] = (byte) ((s10 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (s10 & 255);
        gJ1.limit = i10 + 2;
        t1(getSize() + 2);
        return this;
    }

    public final long T() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        G g10 = this.head;
        kotlin.jvm.internal.l.d(g10);
        G g11 = g10.prev;
        kotlin.jvm.internal.l.d(g11);
        int i10 = g11.limit;
        if (i10 < 8192 && g11.owner) {
            size -= (long) (i10 - g11.pos);
        }
        return size;
    }

    public int T0(byte[] sink, int offset, int byteCount) {
        kotlin.jvm.internal.l.g(sink, "sink");
        C3370b.b(sink.length, offset, byteCount);
        G g10 = this.head;
        if (g10 == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, g10.limit - g10.pos);
        byte[] bArr = g10.data;
        int i10 = g10.pos;
        C3175i.f(bArr, sink, offset, i10, i10 + iMin);
        g10.pos += iMin;
        t1(getSize() - ((long) iMin));
        if (g10.pos == g10.limit) {
            this.head = g10.b();
            H.b(g10);
        }
        return iMin;
    }

    public C3373e T1(String string, int beginIndex, int endIndex, Charset charset) {
        kotlin.jvm.internal.l.g(string, "string");
        kotlin.jvm.internal.l.g(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (kotlin.jvm.internal.l.c(charset, Zd.d.UTF_8)) {
            return K0(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        return j(bytes, 0, bytes.length);
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: U1, reason: merged with bridge method [inline-methods] */
    public C3373e A0(String string) {
        kotlin.jvm.internal.l.g(string, "string");
        return K0(string, 0, string.length());
    }

    public final a V0(a unsafeCursor) {
        kotlin.jvm.internal.l.g(unsafeCursor, "unsafeCursor");
        return Ae.a.a(this, unsafeCursor);
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: V1, reason: merged with bridge method [inline-methods] */
    public C3373e K0(String string, int beginIndex, int endIndex) {
        char cCharAt;
        kotlin.jvm.internal.l.g(string, "string");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        while (beginIndex < endIndex) {
            char cCharAt2 = string.charAt(beginIndex);
            if (cCharAt2 < 128) {
                G gJ1 = J1(1);
                byte[] bArr = gJ1.data;
                int i10 = gJ1.limit - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i10);
                int i11 = beginIndex + 1;
                bArr[beginIndex + i10] = (byte) cCharAt2;
                while (true) {
                    beginIndex = i11;
                    if (beginIndex >= iMin || (cCharAt = string.charAt(beginIndex)) >= 128) {
                        break;
                    }
                    i11 = beginIndex + 1;
                    bArr[beginIndex + i10] = (byte) cCharAt;
                }
                int i12 = gJ1.limit;
                int i13 = (i10 + beginIndex) - i12;
                gJ1.limit = i12 + i13;
                t1(getSize() + ((long) i13));
            } else {
                if (cCharAt2 < 2048) {
                    G gJ2 = J1(2);
                    byte[] bArr2 = gJ2.data;
                    int i14 = gJ2.limit;
                    bArr2[i14] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i14 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    gJ2.limit = i14 + 2;
                    t1(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    G gJ3 = J1(3);
                    byte[] bArr3 = gJ3.data;
                    int i15 = gJ3.limit;
                    bArr3[i15] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i15 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i15 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    gJ3.limit = i15 + 3;
                    t1(getSize() + 3);
                } else {
                    int i16 = beginIndex + 1;
                    char cCharAt3 = i16 < endIndex ? string.charAt(i16) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        Y(63);
                        beginIndex = i16;
                    } else {
                        int i17 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        G gJ4 = J1(4);
                        byte[] bArr4 = gJ4.data;
                        int i18 = gJ4.limit;
                        bArr4[i18] = (byte) ((i17 >> 18) | 240);
                        bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                        bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                        bArr4[i18 + 3] = (byte) ((i17 & 63) | 128);
                        gJ4.limit = i18 + 4;
                        t1(getSize() + 4);
                        beginIndex += 2;
                    }
                }
                beginIndex++;
            }
        }
        return this;
    }

    @Override // ze.InterfaceC3375g
    public byte[] W() {
        return e1(getSize());
    }

    @Override // ze.InterfaceC3375g
    public boolean W0(long offset, C3376h bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        return L0(offset, bytes, 0, bytes.I());
    }

    public C3373e W1(int codePoint) {
        if (codePoint < 128) {
            Y(codePoint);
        } else if (codePoint < 2048) {
            G gJ1 = J1(2);
            byte[] bArr = gJ1.data;
            int i10 = gJ1.limit;
            bArr[i10] = (byte) ((codePoint >> 6) | 192);
            bArr[i10 + 1] = (byte) ((codePoint & 63) | 128);
            gJ1.limit = i10 + 2;
            t1(getSize() + 2);
        } else if (55296 <= codePoint && codePoint < 57344) {
            Y(63);
        } else if (codePoint < 65536) {
            G gJ2 = J1(3);
            byte[] bArr2 = gJ2.data;
            int i11 = gJ2.limit;
            bArr2[i11] = (byte) ((codePoint >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr2[i11 + 2] = (byte) ((codePoint & 63) | 128);
            gJ2.limit = i11 + 3;
            t1(getSize() + 3);
        } else {
            if (codePoint > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + C3370b.l(codePoint));
            }
            G gJ3 = J1(4);
            byte[] bArr3 = gJ3.data;
            int i12 = gJ3.limit;
            bArr3[i12] = (byte) ((codePoint >> 18) | 240);
            bArr3[i12 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
            bArr3[i12 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr3[i12 + 3] = (byte) ((codePoint & 63) | 128);
            gJ3.limit = i12 + 4;
            t1(getSize() + 4);
        }
        return this;
    }

    @Override // ze.InterfaceC3375g
    public boolean X() {
        return this.size == 0;
    }

    @Override // ze.InterfaceC3375g
    public String a1() {
        return l0(Long.MAX_VALUE);
    }

    public final C3373e b0() {
        C3373e c3373e = new C3373e();
        if (getSize() != 0) {
            G g10 = this.head;
            kotlin.jvm.internal.l.d(g10);
            G gD = g10.d();
            c3373e.head = gD;
            gD.prev = gD;
            gD.next = gD;
            for (G g11 = g10.next; g11 != g10; g11 = g11.next) {
                G g12 = gD.prev;
                kotlin.jvm.internal.l.d(g12);
                kotlin.jvm.internal.l.d(g11);
                g12.c(g11.d());
            }
            c3373e.t1(getSize());
        }
        return c3373e;
    }

    public C3376h b1() {
        return C(getSize());
    }

    @Override // ze.InterfaceC3375g
    public long c0(C3376h targetBytes) {
        kotlin.jvm.internal.l.g(targetBytes, "targetBytes");
        return B0(targetBytes, 0L);
    }

    @Override // ze.InterfaceC3375g
    public int c1() {
        return C3370b.h(readInt());
    }

    public String d1(long byteCount, Charset charset) throws EOFException {
        kotlin.jvm.internal.l.g(charset, "charset");
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return "";
        }
        G g10 = this.head;
        kotlin.jvm.internal.l.d(g10);
        int i10 = g10.pos;
        if (((long) i10) + byteCount > g10.limit) {
            return new String(e1(byteCount), charset);
        }
        int i11 = (int) byteCount;
        String str = new String(g10.data, i10, i11, charset);
        int i12 = g10.pos + i11;
        g10.pos = i12;
        this.size -= byteCount;
        if (i12 == g10.limit) {
            this.head = g10.b();
            H.b(g10);
        }
        return str;
    }

    public final C3373e e0(C3373e out, long offset, long byteCount) {
        kotlin.jvm.internal.l.g(out, "out");
        C3370b.b(getSize(), offset, byteCount);
        if (byteCount != 0) {
            out.t1(out.getSize() + byteCount);
            G g10 = this.head;
            while (true) {
                kotlin.jvm.internal.l.d(g10);
                int i10 = g10.limit;
                int i11 = g10.pos;
                if (offset < i10 - i11) {
                    break;
                }
                offset -= (long) (i10 - i11);
                g10 = g10.next;
            }
            while (byteCount > 0) {
                kotlin.jvm.internal.l.d(g10);
                G gD = g10.d();
                int i12 = gD.pos + ((int) offset);
                gD.pos = i12;
                gD.limit = Math.min(i12 + ((int) byteCount), gD.limit);
                G g11 = out.head;
                if (g11 == null) {
                    gD.prev = gD;
                    gD.next = gD;
                    out.head = gD;
                } else {
                    kotlin.jvm.internal.l.d(g11);
                    G g12 = g11.prev;
                    kotlin.jvm.internal.l.d(g12);
                    g12.c(gD);
                }
                byteCount -= (long) (gD.limit - gD.pos);
                g10 = g10.next;
                offset = 0;
            }
        }
        return this;
    }

    @Override // ze.InterfaceC3375g
    public byte[] e1(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        readFully(bArr);
        return bArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C3373e) {
            C3373e c3373e = (C3373e) other;
            if (getSize() == c3373e.getSize()) {
                if (getSize() == 0) {
                    return true;
                }
                G g10 = this.head;
                kotlin.jvm.internal.l.d(g10);
                G g11 = c3373e.head;
                kotlin.jvm.internal.l.d(g11);
                int i10 = g10.pos;
                int i11 = g11.pos;
                long j10 = 0;
                while (j10 < getSize()) {
                    long jMin = Math.min(g10.limit - i10, g11.limit - i11);
                    long j11 = 0;
                    while (j11 < jMin) {
                        int i12 = i10 + 1;
                        int i13 = i11 + 1;
                        if (g10.data[i10] == g11.data[i11]) {
                            j11++;
                            i10 = i12;
                            i11 = i13;
                        }
                    }
                    if (i10 == g10.limit) {
                        g10 = g10.next;
                        kotlin.jvm.internal.l.d(g10);
                        i10 = g10.pos;
                    }
                    if (i11 == g11.limit) {
                        g11 = g11.next;
                        kotlin.jvm.internal.l.d(g11);
                        i11 = g11.pos;
                    }
                    j10 += jMin;
                }
                return true;
            }
        }
        return false;
    }

    @Override // ze.InterfaceC3375g
    public long f0(byte b10, long fromIndex, long toIndex) {
        G g10;
        int i10;
        long size = 0;
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("size=" + getSize() + " fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        if (toIndex > getSize()) {
            toIndex = getSize();
        }
        if (fromIndex == toIndex || (g10 = this.head) == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                g10 = g10.prev;
                kotlin.jvm.internal.l.d(g10);
                size -= (long) (g10.limit - g10.pos);
            }
            while (size < toIndex) {
                byte[] bArr = g10.data;
                int iMin = (int) Math.min(g10.limit, (((long) g10.pos) + toIndex) - size);
                i10 = (int) ((((long) g10.pos) + fromIndex) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (g10.limit - g10.pos);
                g10 = g10.next;
                kotlin.jvm.internal.l.d(g10);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (g10.limit - g10.pos)) + size;
            if (j10 > fromIndex) {
                break;
            }
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
            size = j10;
        }
        while (size < toIndex) {
            byte[] bArr2 = g10.data;
            int iMin2 = (int) Math.min(g10.limit, (((long) g10.pos) + toIndex) - size);
            i10 = (int) ((((long) g10.pos) + fromIndex) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (g10.limit - g10.pos);
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
            fromIndex = size;
        }
        return -1L;
        return ((long) (i10 - g10.pos)) + size;
    }

    @Override // ze.L
    public M h() {
        return M.f50823e;
    }

    @Override // ze.InterfaceC3375g
    public long h0() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j10 = 0;
        long j11 = -7;
        boolean z11 = false;
        do {
            G g10 = this.head;
            kotlin.jvm.internal.l.d(g10);
            byte[] bArr = g10.data;
            int i11 = g10.pos;
            int i12 = g10.limit;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j10 < -922337203685477580L || (j10 == -922337203685477580L && i13 < j11)) {
                        C3373e c3373eY = new C3373e().B1(j10).Y(b10);
                        if (!z10) {
                            c3373eY.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + c3373eY.n1());
                    }
                    j10 = (j10 * 10) + ((long) i13);
                } else {
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j11--;
                    z10 = true;
                }
                i11++;
                i10++;
            }
            if (i11 == i12) {
                this.head = g10.b();
                H.b(g10);
            } else {
                g10.pos = i11;
            }
            if (z11) {
                break;
            }
        } while (this.head != null);
        t1(getSize() - ((long) i10));
        if (i10 >= (z10 ? 2 : 1)) {
            return z10 ? j10 : -j10;
        }
        if (getSize() == 0) {
            throw new EOFException();
        }
        throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + C3370b.k(m0(0L)));
    }

    public int hashCode() {
        G g10 = this.head;
        if (g10 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = g10.limit;
            for (int i12 = g10.pos; i12 < i11; i12++) {
                i10 = (i10 * 31) + g10.data[i12];
            }
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
        } while (g10 != this.head);
        return i10;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // ze.InterfaceC3375g
    public String l0(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j10 = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jF0 = f0((byte) 10, 0L, j10);
        if (jF0 != -1) {
            return Ae.a.d(this, jF0);
        }
        if (j10 < getSize() && m0(j10 - 1) == 13 && m0(j10) == 10) {
            return Ae.a.d(this, j10);
        }
        C3373e c3373e = new C3373e();
        e0(c3373e, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + c3373e.b1().p() + (char) 8230);
    }

    public final byte m0(long pos) {
        C3370b.b(getSize(), pos, 1L);
        G g10 = this.head;
        if (g10 == null) {
            kotlin.jvm.internal.l.d(null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                g10 = g10.prev;
                kotlin.jvm.internal.l.d(g10);
                size -= (long) (g10.limit - g10.pos);
            }
            kotlin.jvm.internal.l.d(g10);
            return g10.data[(int) ((((long) g10.pos) + pos) - size)];
        }
        long j10 = 0;
        while (true) {
            long j11 = ((long) (g10.limit - g10.pos)) + j10;
            if (j11 > pos) {
                kotlin.jvm.internal.l.d(g10);
                return g10.data[(int) ((((long) g10.pos) + pos) - j10)];
            }
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
            j10 = j11;
        }
    }

    public String n1() {
        return d1(this.size, Zd.d.UTF_8);
    }

    @Override // ze.InterfaceC3375g
    public short o1() {
        return C3370b.j(readShort());
    }

    @Override // ze.InterfaceC3375g
    public int p1(A options) throws EOFException {
        kotlin.jvm.internal.l.g(options, "options");
        int iF = Ae.a.f(this, options, false, 2, null);
        if (iF == -1) {
            return -1;
        }
        skip(options.getByteStrings()[iF].I());
        return iF;
    }

    @Override // ze.InterfaceC3375g
    public InterfaceC3375g peek() {
        return w.d(new D(this));
    }

    @Override // ze.InterfaceC3375g
    public long r1() {
        return C3370b.i(readLong());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        G g10 = this.head;
        if (g10 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), g10.limit - g10.pos);
        sink.put(g10.data, g10.pos, iMin);
        int i10 = g10.pos + iMin;
        g10.pos = i10;
        this.size -= (long) iMin;
        if (i10 == g10.limit) {
            this.head = g10.b();
            H.b(g10);
        }
        return iMin;
    }

    @Override // ze.InterfaceC3375g
    public byte readByte() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        G g10 = this.head;
        kotlin.jvm.internal.l.d(g10);
        int i10 = g10.pos;
        int i11 = g10.limit;
        int i12 = i10 + 1;
        byte b10 = g10.data[i10];
        t1(getSize() - 1);
        if (i12 == i11) {
            this.head = g10.b();
            H.b(g10);
        } else {
            g10.pos = i12;
        }
        return b10;
    }

    @Override // ze.InterfaceC3375g
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.l.g(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int iT0 = T0(sink, i10, sink.length - i10);
            if (iT0 == -1) {
                throw new EOFException();
            }
            i10 += iT0;
        }
    }

    @Override // ze.InterfaceC3375g
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        G g10 = this.head;
        kotlin.jvm.internal.l.d(g10);
        int i10 = g10.pos;
        int i11 = g10.limit;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = g10.data;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        t1(getSize() - 4);
        if (i14 == i11) {
            this.head = g10.b();
            H.b(g10);
        } else {
            g10.pos = i14;
        }
        return i15;
    }

    @Override // ze.InterfaceC3375g
    public long readLong() throws EOFException {
        if (getSize() < 8) {
            throw new EOFException();
        }
        G g10 = this.head;
        kotlin.jvm.internal.l.d(g10);
        int i10 = g10.pos;
        int i11 = g10.limit;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = g10.data;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        t1(getSize() - 8);
        if (i13 == i11) {
            this.head = g10.b();
            H.b(g10);
        } else {
            g10.pos = i13;
        }
        return j11;
    }

    @Override // ze.InterfaceC3375g
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        G g10 = this.head;
        kotlin.jvm.internal.l.d(g10);
        int i10 = g10.pos;
        int i11 = g10.limit;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = g10.data;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        t1(getSize() - 2);
        if (i14 == i11) {
            this.head = g10.b();
            H.b(g10);
        } else {
            g10.pos = i14;
        }
        return (short) i15;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // ze.InterfaceC3375g
    public void skip(long byteCount) throws EOFException {
        while (byteCount > 0) {
            G g10 = this.head;
            if (g10 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, g10.limit - g10.pos);
            long j10 = iMin;
            t1(getSize() - j10);
            byteCount -= j10;
            int i10 = g10.pos + iMin;
            g10.pos = i10;
            if (i10 == g10.limit) {
                this.head = g10.b();
                H.b(g10);
            }
        }
    }

    public final void t1(long j10) {
        this.size = j10;
    }

    public String toString() {
        return u1().toString();
    }

    @Override // ze.InterfaceC3375g
    public String u(long byteCount) throws EOFException {
        return d1(byteCount, Zd.d.UTF_8);
    }

    public final C3376h u1() {
        if (getSize() <= 2147483647L) {
            return w1((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    public long v0(C3376h bytes, long fromIndex) {
        int i10;
        long j10 = fromIndex;
        kotlin.jvm.internal.l.g(bytes, "bytes");
        if (bytes.I() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        G g10 = this.head;
        if (g10 != null) {
            if (getSize() - j10 < j10) {
                size = getSize();
                while (size > j10) {
                    g10 = g10.prev;
                    kotlin.jvm.internal.l.d(g10);
                    size -= (long) (g10.limit - g10.pos);
                }
                byte[] bArrV = bytes.v();
                byte b10 = bArrV[0];
                int I10 = bytes.I();
                long size2 = (getSize() - ((long) I10)) + 1;
                while (size < size2) {
                    byte[] bArr = g10.data;
                    long j11 = size2;
                    int iMin = (int) Math.min(g10.limit, (((long) g10.pos) + size2) - size);
                    i10 = (int) ((((long) g10.pos) + j10) - size);
                    while (i10 < iMin) {
                        if (bArr[i10] == b10 && Ae.a.c(g10, i10 + 1, bArrV, 1, I10)) {
                            return ((long) (i10 - g10.pos)) + size;
                        }
                        i10++;
                    }
                    size += (long) (g10.limit - g10.pos);
                    g10 = g10.next;
                    kotlin.jvm.internal.l.d(g10);
                    j10 = size;
                    size2 = j11;
                }
            } else {
                while (true) {
                    long j12 = ((long) (g10.limit - g10.pos)) + size;
                    if (j12 > j10) {
                        break;
                    }
                    g10 = g10.next;
                    kotlin.jvm.internal.l.d(g10);
                    size = j12;
                }
                byte[] bArrV2 = bytes.v();
                byte b11 = bArrV2[0];
                int I11 = bytes.I();
                long size3 = (getSize() - ((long) I11)) + 1;
                while (size < size3) {
                    byte[] bArr2 = g10.data;
                    int iMin2 = (int) Math.min(g10.limit, (((long) g10.pos) + size3) - size);
                    i10 = (int) ((((long) g10.pos) + j10) - size);
                    while (i10 < iMin2) {
                        if (bArr2[i10] == b11 && Ae.a.c(g10, i10 + 1, bArrV2, 1, I11)) {
                            return ((long) (i10 - g10.pos)) + size;
                        }
                        i10++;
                    }
                    size += (long) (g10.limit - g10.pos);
                    g10 = g10.next;
                    kotlin.jvm.internal.l.d(g10);
                    j10 = size;
                }
            }
        }
        return -1L;
    }

    @Override // ze.InterfaceC3374f
    public long v1(L source) {
        kotlin.jvm.internal.l.g(source, "source");
        long j10 = 0;
        while (true) {
            long jX1 = source.x1(this, 8192L);
            if (jX1 == -1) {
                return j10;
            }
            j10 += jX1;
        }
    }

    public final C3376h w1(int byteCount) {
        if (byteCount == 0) {
            return C3376h.f50862x;
        }
        C3370b.b(getSize(), 0L, byteCount);
        G g10 = this.head;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < byteCount) {
            kotlin.jvm.internal.l.d(g10);
            int i13 = g10.limit;
            int i14 = g10.pos;
            if (i13 == i14) {
                throw new AssertionError("s.limit == s.pos");
            }
            i11 += i13 - i14;
            i12++;
            g10 = g10.next;
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        G g11 = this.head;
        int i15 = 0;
        while (i10 < byteCount) {
            kotlin.jvm.internal.l.d(g11);
            bArr[i15] = g11.data;
            i10 += g11.limit - g11.pos;
            iArr[i15] = Math.min(i10, byteCount);
            iArr[i15 + i12] = g11.pos;
            g11.shared = true;
            i15++;
            g11 = g11.next;
        }
        return new I(bArr, iArr);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.l.g(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            G gJ1 = J1(1);
            int iMin = Math.min(i10, 8192 - gJ1.limit);
            source.get(gJ1.data, gJ1.limit, iMin);
            i10 -= iMin;
            gJ1.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // ze.L
    public long x1(C3373e sink, long byteCount) {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (byteCount > getSize()) {
            byteCount = getSize();
        }
        sink.F0(this, byteCount);
        return byteCount;
    }

    /* JADX INFO: renamed from: ze.e$b */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"ze/e$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "Lqc/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C3373e.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C3373e.this.getSize() > 0) {
                return C3373e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C3373e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            kotlin.jvm.internal.l.g(sink, "sink");
            return C3373e.this.T0(sink, offset, byteCount);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // ze.InterfaceC3375g
    public C3373e B() {
        return this;
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // ze.InterfaceC3375g
    public C3373e e() {
        return this;
    }

    @Override // ze.InterfaceC3374f, ze.J, java.io.Flushable
    public void flush() {
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C3373e K() {
        return this;
    }

    @Override // ze.InterfaceC3374f
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public C3373e g0() {
        return this;
    }
}
