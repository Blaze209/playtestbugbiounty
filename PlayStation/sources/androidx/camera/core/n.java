package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p354x.Z;

/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface n extends AutoCloseable {

    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        ByteBuffer e();

        int f();

        int g();
    }

    void N0(Rect rect);

    @Override // java.lang.AutoCloseable
    void close();

    int f();

    int getHeight();

    int getWidth();

    Image i1();

    Z l();

    @SuppressLint({"ArrayReturn"})
    a[] v();
}
