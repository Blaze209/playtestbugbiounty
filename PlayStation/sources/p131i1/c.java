package p131i1;

import android.media.MediaCodec;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: CryptoInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f36802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f36803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f36807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f36808j;

    /* JADX INFO: compiled from: CryptoInfo.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f36809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f36810b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f36810b.set(i10, i11);
            this.f36809a.setPattern(this.f36810b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f36809a = cryptoInfo;
            this.f36810b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f36807i = cryptoInfo;
        this.f36808j = S.f22447a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f36807i;
    }

    public void b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f36802d == null) {
            int[] iArr = new int[1];
            this.f36802d = iArr;
            this.f36807i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f36802d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f36804f = i10;
        this.f36802d = iArr;
        this.f36803e = iArr2;
        this.f36800b = bArr;
        this.f36799a = bArr2;
        this.f36801c = i11;
        this.f36805g = i12;
        this.f36806h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f36807i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (S.f22447a >= 24) {
            ((b) C1774a.f(this.f36808j)).b(i12, i13);
        }
    }
}
