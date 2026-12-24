package p354x;

import A.J;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface y0 extends Closeable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class a {
        public static a f(Size size, Rect rect, J j10, int i10, boolean z10) {
            return new C3231e(size, rect, j10, i10, z10);
        }

        public abstract J a();

        public abstract Rect b();

        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class b {
        b() {
        }

        public static b c(int i10, y0 y0Var) {
            return new C3233f(i10, y0Var);
        }

        public abstract int a();

        public abstract y0 b();
    }

    void J(float[] fArr, float[] fArr2);

    Size a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    default int f() {
        return 34;
    }

    Surface l1(Executor executor, p340w0.a<b> aVar);

    default void H(float[] fArr, float[] fArr2, boolean z10) {
    }
}
