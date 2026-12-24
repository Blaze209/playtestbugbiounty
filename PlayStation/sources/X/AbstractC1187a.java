package X;

import android.annotation.SuppressLint;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: X.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioSettings.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1187a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Integer> f10495a = Collections.unmodifiableList(Arrays.asList(48000, 44100, 22050, 11025, 8000, 4800));

    /* JADX INFO: renamed from: X.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioSettings.java */
    public static abstract class AbstractC0152a {
        AbstractC0152a() {
        }

        abstract AbstractC1187a a();

        public final AbstractC1187a b() {
            AbstractC1187a abstractC1187aA = a();
            String str = "";
            if (abstractC1187aA.c() == -1) {
                str = " audioSource";
            }
            if (abstractC1187aA.f() <= 0) {
                str = str + " sampleRate";
            }
            if (abstractC1187aA.e() <= 0) {
                str = str + " channelCount";
            }
            if (abstractC1187aA.b() == -1) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return abstractC1187aA;
            }
            throw new IllegalArgumentException("Required settings missing or non-positive:" + str);
        }

        public abstract AbstractC0152a c(int i10);

        public abstract AbstractC0152a d(int i10);

        public abstract AbstractC0152a e(int i10);

        public abstract AbstractC0152a f(int i10);
    }

    AbstractC1187a() {
    }

    @SuppressLint({"Range"})
    public static AbstractC0152a a() {
        return new u.b().d(-1).f(-1).e(-1).c(-1);
    }

    public abstract int b();

    public abstract int c();

    public int d() {
        return t.f(b(), e());
    }

    public abstract int e();

    public abstract int f();
}
