package androidx.media;

import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f17274a = aVar.p(audioAttributesImplBase.f17274a, 1);
        audioAttributesImplBase.f17275b = aVar.p(audioAttributesImplBase.f17275b, 2);
        audioAttributesImplBase.f17276c = aVar.p(audioAttributesImplBase.f17276c, 3);
        audioAttributesImplBase.f17277d = aVar.p(audioAttributesImplBase.f17277d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f17274a, 1);
        aVar.F(audioAttributesImplBase.f17275b, 2);
        aVar.F(audioAttributesImplBase.f17276c, 3);
        aVar.F(audioAttributesImplBase.f17277d, 4);
    }
}
