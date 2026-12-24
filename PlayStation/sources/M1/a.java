package M1;

import G1.C0700a;
import G1.O;
import Z0.C1276u;
import java.util.Collections;
import p037c1.C;

/* JADX INFO: compiled from: AudioTagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f5768e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5771d;

    public a(O o10) {
        super(o10);
    }

    @Override // M1.e
    protected boolean b(C c10) throws e.a {
        if (this.f5769b) {
            c10.V(1);
        } else {
            int iH = c10.H();
            int i10 = (iH >> 4) & 15;
            this.f5771d = i10;
            if (i10 == 2) {
                this.f5792a.f(new C1276u.b().o0("audio/mpeg").N(1).p0(f5768e[(iH >> 2) & 3]).K());
                this.f5770c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f5792a.f(new C1276u.b().o0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").N(1).p0(8000).K());
                this.f5770c = true;
            } else if (i10 != 10) {
                throw new e.a("Audio format not supported: " + this.f5771d);
            }
            this.f5769b = true;
        }
        return true;
    }

    @Override // M1.e
    protected boolean c(C c10, long j10) {
        if (this.f5771d == 2) {
            int iA = c10.a();
            this.f5792a.b(c10, iA);
            this.f5792a.a(j10, 1, iA, 0, null);
            return true;
        }
        int iH = c10.H();
        if (iH != 0 || this.f5770c) {
            if (this.f5771d == 10 && iH != 1) {
                return false;
            }
            int iA2 = c10.a();
            this.f5792a.b(c10, iA2);
            this.f5792a.a(j10, 1, iA2, 0, null);
            return true;
        }
        int iA3 = c10.a();
        byte[] bArr = new byte[iA3];
        c10.l(bArr, 0, iA3);
        C0700a.b bVarF = C0700a.f(bArr);
        this.f5792a.f(new C1276u.b().o0("audio/mp4a-latm").O(bVarF.f2775c).N(bVarF.f2774b).p0(bVarF.f2773a).b0(Collections.singletonList(bArr)).K());
        this.f5770c = true;
        return false;
    }
}
