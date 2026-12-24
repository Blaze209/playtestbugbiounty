package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f17271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17272b;

    static class a implements AudioAttributesImpl.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AudioAttributes.Builder f17273a = new AudioAttributes.Builder();

        a() {
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a c(int i10) {
            this.f17273a.setLegacyStreamType(i10);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f17272b = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f17271a.equals(((AudioAttributesImplApi21) obj).f17271a);
        }
        return false;
    }

    public int hashCode() {
        return this.f17271a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f17271a;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f17271a = audioAttributes;
        this.f17272b = i10;
    }
}
