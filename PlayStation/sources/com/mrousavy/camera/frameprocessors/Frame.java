package com.mrousavy.camera.frameprocessors;

import V9.O;
import V9.Q;
import X9.i;
import X9.l;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.os.Build;
import androidx.camera.core.n;

/* JADX INFO: loaded from: classes2.dex */
public class Frame {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f29182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29183b = 0;

    public Frame(n nVar) {
        this.f29182a = nVar;
    }

    private void a() throws O {
        if (!e(this.f29182a)) {
            throw new O();
        }
    }

    private void b() {
        this.f29182a.close();
    }

    private synchronized boolean e(n nVar) {
        if (this.f29183b <= 0) {
            return false;
        }
        try {
            nVar.f();
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @p042c6.a
    private Object getHardwareBufferBoxed() {
        return c();
    }

    public HardwareBuffer c() throws Q, O {
        if (Build.VERSION.SDK_INT < 28) {
            throw new Q();
        }
        a();
        return d().getHardwareBuffer();
    }

    public Image d() throws O {
        a();
        Image imageI1 = this.f29182a.i1();
        if (imageI1 != null) {
            return imageI1;
        }
        throw new O();
    }

    @p042c6.a
    public synchronized void decrementRefCount() {
        int i10 = this.f29183b - 1;
        this.f29183b = i10;
        if (i10 <= 0) {
            b();
        }
    }

    @p042c6.a
    public int getBytesPerRow() throws O {
        a();
        return this.f29182a.v()[0].f();
    }

    @p042c6.a
    public int getHeight() throws O {
        a();
        return this.f29182a.getHeight();
    }

    @p042c6.a
    public boolean getIsMirrored() throws O {
        a();
        float[] fArr = new float[9];
        this.f29182a.l().e().getValues(fArr);
        return fArr[0] < 0.0f;
    }

    @p042c6.a
    public boolean getIsValid() {
        return e(this.f29182a);
    }

    @p042c6.a
    public i getOrientation() throws O {
        a();
        return i.INSTANCE.a(this.f29182a.l().a()).e();
    }

    @p042c6.a
    public l getPixelFormat() throws O {
        a();
        return l.INSTANCE.a(this.f29182a.f());
    }

    @p042c6.a
    public int getPlanesCount() throws O {
        a();
        return this.f29182a.v().length;
    }

    @p042c6.a
    public long getTimestamp() throws O {
        a();
        return this.f29182a.l().b();
    }

    @p042c6.a
    public int getWidth() throws O {
        a();
        return this.f29182a.getWidth();
    }

    @p042c6.a
    public synchronized void incrementRefCount() {
        this.f29183b++;
    }
}
