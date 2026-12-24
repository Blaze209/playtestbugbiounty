package U;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: renamed from: U.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1124s {

    /* JADX INFO: renamed from: U.s$a */
    /* JADX INFO: compiled from: MediaSpec.java */
    public static abstract class a {
        a() {
        }

        public abstract AbstractC1124s a();

        public a b(p340w0.a<K0.a> aVar) {
            K0.a aVarF = c().f();
            aVar.accept(aVarF);
            f(aVarF.a());
            return this;
        }

        @SuppressLint({"KotlinPropertyAccess"})
        abstract K0 c();

        public abstract a d(AbstractC1096a abstractC1096a);

        public abstract a e(int i10);

        public abstract a f(K0 k10);
    }

    AbstractC1124s() {
    }

    public static a a() {
        return new C1108g.b().e(-1).d(AbstractC1096a.a().a()).f(K0.a().a());
    }

    public static String e(int i10) {
        return i10 != 1 ? "audio/mp4a-latm" : "audio/vorbis";
    }

    public static int f(int i10) {
        return Objects.equals(e(i10), "audio/mp4a-latm") ? 2 : -1;
    }

    static int g(int i10) {
        return i10 != 1 ? 0 : 1;
    }

    public static String h(int i10) {
        return i10 != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
    }

    public abstract AbstractC1096a b();

    public abstract int c();

    public abstract K0 d();

    public abstract a i();
}
