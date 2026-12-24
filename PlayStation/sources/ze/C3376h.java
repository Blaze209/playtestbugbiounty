package ze;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3175i;

/* JADX INFO: renamed from: ze.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0016\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001RB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\fJ#\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0014H\u0087\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H\u0010¢\u0006\u0004\b#\u0010\"J'\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H\u0010¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020-2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b.\u0010/J/\u00100\u001a\u00020-2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020-2\u0006\u00102\u001a\u00020\u0000¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020-2\u0006\u00105\u001a\u00020\u0000¢\u0006\u0004\b6\u00104J!\u00108\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00002\b\b\u0002\u00107\u001a\u00020\u0014H\u0007¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u0014H\u0017¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00002\b\b\u0002\u00107\u001a\u00020\u0014H\u0007¢\u0006\u0004\b<\u00109J!\u0010=\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u0014H\u0017¢\u0006\u0004\b=\u0010;J\u001a\u0010?\u001a\u00020-2\b\u0010+\u001a\u0004\u0018\u00010>H\u0096\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0014H\u0016¢\u0006\u0004\bA\u0010 J\u0018\u0010B\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010E\u001a\u0004\bF\u0010\"R\"\u0010A\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010KR$\u0010P\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010L\u001a\u0004\bM\u0010\t\"\u0004\bN\u0010OR\u0011\u0010Q\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\bH\u0010 ¨\u0006S"}, d2 = {"Lze/h;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "O", "()Ljava/lang/String;", "b", "A", "()Lze/h;", "G", "H", "algorithm", "f", "(Ljava/lang/String;)Lze/h;", "p", "M", "", "beginIndex", "endIndex", "K", "(II)Lze/h;", "pos", "", "w", "(I)B", "index", "k", "n", "()I", "N", "()[B", "v", "Lze/e;", "buffer", "offset", "byteCount", "Lqc/E;", "P", "(Lze/e;II)V", "other", "otherOffset", "", "C", "(ILze/h;II)Z", "D", "(I[BII)Z", "prefix", "J", "(Lze/h;)Z", "suffix", "j", "fromIndex", "q", "(Lze/h;I)I", "t", "([BI)I", "x", "y", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "d", "(Lze/h;)I", "toString", "[B", "l", "u", "I", "m", "E", "(I)V", "Ljava/lang/String;", "o", "F", "(Ljava/lang/String;)V", "utf8", "size", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class C3376h implements Serializable, Comparable<C3376h> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C3376h f50862x = new C3376h(new byte[0]);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final byte[] data;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private transient int hashCode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private transient String utf8;

    /* JADX INFO: renamed from: ze.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u0007*\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J\u0013\u0010\u0017\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lze/h$a;", "", "<init>", "()V", "", "", "data", "Lze/h;", "e", "([B)Lze/h;", "", "offset", "byteCount", "f", "([BII)Lze/h;", "", "d", "(Ljava/lang/String;)Lze/h;", "Ljava/nio/charset/Charset;", "charset", "c", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lze/h;", "a", "b", "EMPTY", "Lze/h;", "", "serialVersionUID", "J", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C3376h g(Companion companion, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = C3370b.c();
            }
            return companion.f(bArr, i10, i11);
        }

        public final C3376h a(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            byte[] bArrA = C3369a.a(str);
            if (bArrA != null) {
                return new C3376h(bArrA);
            }
            return null;
        }

        public final C3376h b(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((Ae.b.e(str.charAt(i11)) << 4) + Ae.b.e(str.charAt(i11 + 1)));
            }
            return new C3376h(bArr);
        }

        public final C3376h c(String str, Charset charset) {
            kotlin.jvm.internal.l.g(str, "<this>");
            kotlin.jvm.internal.l.g(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            return new C3376h(bytes);
        }

        public final C3376h d(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            C3376h c3376h = new C3376h(P.a(str));
            c3376h.F(str);
            return c3376h;
        }

        public final C3376h e(byte... data) {
            kotlin.jvm.internal.l.g(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
            return new C3376h(bArrCopyOf);
        }

        public final C3376h f(byte[] bArr, int i10, int i11) {
            kotlin.jvm.internal.l.g(bArr, "<this>");
            int iF = C3370b.f(bArr, i11);
            C3370b.b(bArr.length, i10, iF);
            return new C3376h(C3175i.m(bArr, i10, iF + i10));
        }

        private Companion() {
        }
    }

    public C3376h(byte[] data) {
        kotlin.jvm.internal.l.g(data, "data");
        this.data = data;
    }

    public static final C3376h B(byte... bArr) {
        return INSTANCE.e(bArr);
    }

    public static /* synthetic */ C3376h L(C3376h c3376h, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = C3370b.c();
        }
        return c3376h.K(i10, i11);
    }

    public static final C3376h e(String str) {
        return INSTANCE.a(str);
    }

    public static final C3376h h(String str) {
        return INSTANCE.d(str);
    }

    public static /* synthetic */ int u(C3376h c3376h, C3376h c3376h2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c3376h.q(c3376h2, i10);
    }

    public static /* synthetic */ int z(C3376h c3376h, C3376h c3376h2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = C3370b.c();
        }
        return c3376h.x(c3376h2, i10);
    }

    public final C3376h A() {
        return f("MD5");
    }

    public boolean C(int offset, C3376h other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.l.g(other, "other");
        return other.D(otherOffset, getData(), offset, byteCount);
    }

    public boolean D(int offset, byte[] other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.l.g(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && C3370b.a(getData(), offset, other, otherOffset, byteCount);
    }

    public final void E(int i10) {
        this.hashCode = i10;
    }

    public final void F(String str) {
        this.utf8 = str;
    }

    public final C3376h G() {
        return f("SHA-1");
    }

    public final C3376h H() {
        return f("SHA-256");
    }

    public final int I() {
        return n();
    }

    public final boolean J(C3376h prefix) {
        kotlin.jvm.internal.l.g(prefix, "prefix");
        return C(0, prefix, 0, prefix.I());
    }

    public C3376h K(int beginIndex, int endIndex) {
        int iE = C3370b.e(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iE <= getData().length) {
            if (iE - beginIndex >= 0) {
                return (beginIndex == 0 && iE == getData().length) ? this : new C3376h(C3175i.m(getData(), beginIndex, iE));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
    }

    public C3376h M() {
        for (int i10 = 0; i10 < getData().length; i10++) {
            byte b10 = getData()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new C3376h(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] N() {
        byte[] data = getData();
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public String O() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strC = P.c(v());
        F(strC);
        return strC;
    }

    public void P(C3373e buffer, int offset, int byteCount) {
        kotlin.jvm.internal.l.g(buffer, "buffer");
        Ae.b.d(this, buffer, offset, byteCount);
    }

    public String b() {
        return C3369a.c(getData(), null, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(ze.C3376h r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r9.I()
            int r1 = r10.I()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.k(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.k(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.C3376h.compareTo(ze.h):int");
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof C3376h) {
            C3376h c3376h = (C3376h) other;
            if (c3376h.I() == getData().length && c3376h.D(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    public C3376h f(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.l.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, I());
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.l.d(bArrDigest);
        return new C3376h(bArrDigest);
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        E(iHashCode);
        return iHashCode;
    }

    public final boolean j(C3376h suffix) {
        kotlin.jvm.internal.l.g(suffix, "suffix");
        return C(I() - suffix.I(), suffix, 0, suffix.I());
    }

    public final byte k(int index) {
        return w(index);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    public int n() {
        return getData().length;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    public String p() {
        char[] cArr = new char[getData().length * 2];
        int i10 = 0;
        for (byte b10 : getData()) {
            int i11 = i10 + 1;
            cArr[i10] = Ae.b.f()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = Ae.b.f()[b10 & 15];
        }
        return Zd.l.n(cArr);
    }

    public final int q(C3376h other, int fromIndex) {
        kotlin.jvm.internal.l.g(other, "other");
        return t(other.v(), fromIndex);
    }

    public int t(byte[] other, int fromIndex) {
        kotlin.jvm.internal.l.g(other, "other");
        int length = getData().length - other.length;
        int iMax = Math.max(fromIndex, 0);
        if (iMax <= length) {
            while (!C3370b.a(getData(), iMax, other, 0, other.length)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    public String toString() {
        String str;
        if (getData().length == 0) {
            str = "[size=0]";
        } else {
            int iC = Ae.b.c(getData(), 64);
            if (iC != -1) {
                String strO = O();
                String strSubstring = strO.substring(0, iC);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                String strB = Zd.l.B(Zd.l.B(Zd.l.B(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
                if (iC >= strO.length()) {
                    return "[text=" + strB + ']';
                }
                return "[size=" + getData().length + " text=" + strB + "…]";
            }
            if (getData().length > 64) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[size=");
                sb2.append(getData().length);
                sb2.append(" hex=");
                int iE = C3370b.e(this, 64);
                if (iE <= getData().length) {
                    if (iE < 0) {
                        throw new IllegalArgumentException("endIndex < beginIndex");
                    }
                    sb2.append((iE == getData().length ? this : new C3376h(C3175i.m(getData(), 0, iE))).p());
                    sb2.append("…]");
                    return sb2.toString();
                }
                throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
            }
            str = "[hex=" + p() + ']';
        }
        return str;
    }

    public byte[] v() {
        return getData();
    }

    public byte w(int pos) {
        return getData()[pos];
    }

    public final int x(C3376h other, int fromIndex) {
        kotlin.jvm.internal.l.g(other, "other");
        return y(other.v(), fromIndex);
    }

    public int y(byte[] other, int fromIndex) {
        kotlin.jvm.internal.l.g(other, "other");
        for (int iMin = Math.min(C3370b.e(this, fromIndex), getData().length - other.length); -1 < iMin; iMin--) {
            if (C3370b.a(getData(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }
}
