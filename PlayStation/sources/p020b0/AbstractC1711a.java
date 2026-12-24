package p020b0;

import A.j1;
import android.media.MediaFormat;
import java.util.Objects;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioEncoderConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1711a implements InterfaceC1724n {

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioEncoderConfig.java */
    public static abstract class AbstractC0271a {
        AbstractC0271a() {
        }

        abstract AbstractC1711a a();

        public AbstractC1711a b() {
            AbstractC1711a abstractC1711aA = a();
            if (Objects.equals(abstractC1711aA.c(), "audio/mp4a-latm") && abstractC1711aA.g() == -1) {
                throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
            }
            return abstractC1711aA;
        }

        public abstract AbstractC0271a c(int i10);

        public abstract AbstractC0271a d(int i10);

        public abstract AbstractC0271a e(j1 j1Var);

        public abstract AbstractC0271a f(String str);

        public abstract AbstractC0271a g(int i10);

        public abstract AbstractC0271a h(int i10);
    }

    AbstractC1711a() {
    }

    public static AbstractC0271a d() {
        return new C1713c.b().g(-1);
    }

    @Override // p020b0.InterfaceC1724n
    public MediaFormat a() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(c(), h(), f());
        mediaFormatCreateAudioFormat.setInteger("bitrate", e());
        if (g() != -1) {
            if (c().equals("audio/mp4a-latm")) {
                mediaFormatCreateAudioFormat.setInteger("aac-profile", g());
            } else {
                mediaFormatCreateAudioFormat.setInteger("profile", g());
            }
        }
        return mediaFormatCreateAudioFormat;
    }

    @Override // p020b0.InterfaceC1724n
    public abstract j1 b();

    @Override // p020b0.InterfaceC1724n
    public abstract String c();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();
}
