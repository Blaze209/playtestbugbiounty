package p020b0;

import A.j1;
import android.media.MediaFormat;
import android.util.Size;

/* JADX INFO: compiled from: VideoEncoderConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 implements InterfaceC1724n {

    /* JADX INFO: compiled from: VideoEncoderConfig.java */
    public static abstract class a {
        a() {
        }

        public abstract p0 a();

        public abstract a b(int i10);

        public abstract a c(int i10);

        public abstract a d(q0 q0Var);

        public abstract a e(int i10);

        public abstract a f(int i10);

        public abstract a g(j1 j1Var);

        public abstract a h(String str);

        public abstract a i(int i10);

        public abstract a j(Size size);
    }

    p0() {
    }

    public static a d() {
        return new C1714d.b().i(-1).f(1).c(2130708361).d(q0.f21708a);
    }

    @Override // p020b0.InterfaceC1724n
    public MediaFormat a() {
        Size sizeK = k();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(c(), sizeK.getWidth(), sizeK.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", f());
        mediaFormatCreateVideoFormat.setInteger("bitrate", e());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", h());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i());
        if (j() != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", j());
        }
        q0 q0VarG = g();
        if (q0VarG.c() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", q0VarG.c());
        }
        if (q0VarG.d() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", q0VarG.d());
        }
        if (q0VarG.b() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", q0VarG.b());
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // p020b0.InterfaceC1724n
    public abstract j1 b();

    @Override // p020b0.InterfaceC1724n
    public abstract String c();

    public abstract int e();

    public abstract int f();

    public abstract q0 g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract Size k();
}
