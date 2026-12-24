package B5;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3175i;

/* JADX INFO: compiled from: DefaultImageFormatChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"LB5/a;", "LB5/c$b;", "<init>", "()V", "", "headerBytes", "", "headerSize", "LB5/c;", "b", "([BI)LB5/c;", "a", "I", "()I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements c.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f937f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte[] f942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[][] f945n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f946o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f947p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f951t;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int headerSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f938g = f.a("GIF87a");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f939h = f.a("GIF89a");

    /* JADX INFO: renamed from: B5.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: DefaultImageFormatChecker.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001eR\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001bR\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001eR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001bR\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001eR\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001eR\u0014\u00100\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u001bR\u0014\u00101\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001eR\u0014\u00102\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u001bR\u0014\u00103\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001eR\u0014\u00104\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001eR\u0014\u00105\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u001b¨\u00066"}, d2 = {"LB5/a$a;", "", "<init>", "()V", "", "imageHeaderBytes", "", "headerSize", "LB5/c;", "l", "([BI)LB5/c;", "", "t", "([BI)Z", "u", "q", "o", "s", "r", "p", "headerBytes", "n", "m", "bytes", "k", "([B)I", "SIMPLE_WEBP_HEADER_LENGTH", "I", "EXTENDED_WEBP_HEADER_LENGTH", "JPEG_HEADER", "[B", "JPEG_HEADER_LENGTH", "PNG_HEADER", "PNG_HEADER_LENGTH", "GIF_HEADER_87A", "GIF_HEADER_89A", "GIF_HEADER_LENGTH", "BMP_HEADER", "BMP_HEADER_LENGTH", "ICO_HEADER", "ICO_HEADER_LENGTH", "HEIF_HEADER_PREFIX", "", "HEIF_HEADER_SUFFIXES", "[[B", "HEIF_HEADER_LENGTH", "DNG_HEADER_II", "DNG_HEADER_MM", "DNG_HEADER_LENGTH", "BINARY_XML_HEADER", "BINARY_XML_HEADER_LENGTH", "AVIF_HEADER_PREFIX", "AVIF_HEADER_SUFFIX", "AVIF_HEADER_LENGTH", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int k(byte[] bytes) {
            if (bytes.length < 4) {
                return -1;
            }
            return (bytes[3] & 255) | ((bytes[0] & 255) << 24) | ((bytes[1] & 255) << 16) | ((bytes[2] & 255) << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final c l(byte[] imageHeaderBytes, int headerSize) {
            if (!U4.c.h(imageHeaderBytes, 0, headerSize)) {
                throw new IllegalStateException("Check failed.");
            }
            if (U4.c.g(imageHeaderBytes, 0)) {
                return b.WEBP_SIMPLE;
            }
            if (U4.c.f(imageHeaderBytes, 0)) {
                return b.WEBP_LOSSLESS;
            }
            if (!U4.c.c(imageHeaderBytes, 0, headerSize)) {
                return c.f970d;
            }
            if (U4.c.b(imageHeaderBytes, 0)) {
                return b.WEBP_ANIMATED;
            }
            return U4.c.d(imageHeaderBytes, 0) ? b.WEBP_EXTENDED_WITH_ALPHA : b.WEBP_EXTENDED;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize >= 12 && k(imageHeaderBytes) >= 8 && f.b(imageHeaderBytes, a.f950s, 4)) {
                return f.b(imageHeaderBytes, a.f951t, 8);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean n(byte[] headerBytes, int headerSize) {
            return headerSize >= 4 && f.c(headerBytes, a.f949r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean o(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < a.f940i.length) {
                return false;
            }
            return f.c(imageHeaderBytes, a.f940i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean p(byte[] imageHeaderBytes, int headerSize) {
            return headerSize >= a.f948q && (f.c(imageHeaderBytes, a.f946o) || f.c(imageHeaderBytes, a.f947p));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean q(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < 6) {
                return false;
            }
            return f.c(imageHeaderBytes, a.f938g) || f.c(imageHeaderBytes, a.f939h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean r(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < 12 || imageHeaderBytes[3] < 8 || !f.b(imageHeaderBytes, a.f944m, 4)) {
                return false;
            }
            for (byte[] bArr : a.f945n) {
                if (f.b(imageHeaderBytes, bArr, 8)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean s(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < a.f942k.length) {
                return false;
            }
            return f.c(imageHeaderBytes, a.f942k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean t(byte[] imageHeaderBytes, int headerSize) {
            return headerSize >= a.f934c.length && f.c(imageHeaderBytes, a.f934c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean u(byte[] imageHeaderBytes, int headerSize) {
            return headerSize >= a.f936e.length && f.c(imageHeaderBytes, a.f936e);
        }

        private Companion() {
        }
    }

    static {
        byte[] bArr = {-1, -40, -1};
        f934c = bArr;
        f935d = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f936e = bArr2;
        f937f = bArr2.length;
        byte[] bArrA = f.a("BM");
        f940i = bArrA;
        f941j = bArrA.length;
        byte[] bArr3 = {0, 0, 1, 0};
        f942k = bArr3;
        f943l = bArr3.length;
        f944m = f.a("ftyp");
        f945n = new byte[][]{f.a("heic"), f.a("heix"), f.a("hevc"), f.a("hevx"), f.a("mif1"), f.a("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        f946o = bArr4;
        f947p = new byte[]{77, 77, 0, 42};
        f948q = bArr4.length;
        f949r = new byte[]{3, 0, 8, 0};
        f950s = f.a("ftyp");
        f951t = f.a("avif");
    }

    public a() {
        Object objA0 = C3175i.a0(new Integer[]{21, 20, Integer.valueOf(f935d), Integer.valueOf(f937f), 6, Integer.valueOf(f941j), Integer.valueOf(f943l), 12, 4, 12});
        if (objA0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.headerSize = ((Number) objA0).intValue();
    }

    @Override // B5.c.b
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getHeaderSize() {
        return this.headerSize;
    }

    @Override // B5.c.b
    public c b(byte[] headerBytes, int headerSize) {
        l.g(headerBytes, "headerBytes");
        if (U4.c.h(headerBytes, 0, headerSize)) {
            return INSTANCE.l(headerBytes, headerSize);
        }
        Companion companion = INSTANCE;
        if (companion.t(headerBytes, headerSize)) {
            return b.JPEG;
        }
        if (companion.u(headerBytes, headerSize)) {
            return b.PNG;
        }
        if (companion.q(headerBytes, headerSize)) {
            return b.GIF;
        }
        if (companion.o(headerBytes, headerSize)) {
            return b.BMP;
        }
        if (companion.s(headerBytes, headerSize)) {
            return b.ICO;
        }
        if (companion.m(headerBytes, headerSize)) {
            return b.AVIF;
        }
        if (companion.r(headerBytes, headerSize)) {
            return b.HEIF;
        }
        if (companion.n(headerBytes, headerSize)) {
            return b.BINARY_XML;
        }
        return companion.p(headerBytes, headerSize) ? b.DNG : c.f970d;
    }
}
