package p281s1;

import android.media.MediaCodec;
import p037c1.S;
import p131i1.e;

/* JADX INFO: compiled from: MediaCodecDecoderException.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final m f45993q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f45994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f45995v;

    public l(Throwable th, m mVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Decoder failed: ");
        sb2.append(mVar == null ? null : mVar.f45996a);
        super(sb2.toString(), th);
        this.f45993q = mVar;
        int i10 = S.f22447a;
        String strA = i10 >= 21 ? a(th) : null;
        this.f45994u = strA;
        this.f45995v = i10 >= 23 ? b(th) : S.h0(strA);
    }

    private static String a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }

    private static int b(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
