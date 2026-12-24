package Z6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.github.penfeizhou.animation.decode.b;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: FrameAnimationDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<Decoder extends com.github.penfeizhou.animation.decode.b<?, ?>> extends Drawable implements Animatable, com.github.penfeizhou.animation.decode.b.j {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f12780E = "a";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Runnable f12781A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f12782B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Set<WeakReference<Drawable.Callback>> f12783C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f12784D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f12785q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Decoder f12786u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final DrawFilter f12787v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Matrix f12788w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Set<androidx.vectordrawable.graphics.drawable.b> f12789x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Bitmap f12790y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Handler f12791z;

    /* JADX INFO: renamed from: Z6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameAnimationDrawable.java */
    class HandlerC0175a extends Handler {
        HandlerC0175a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Iterator it = new ArrayList(a.this.f12789x).iterator();
                while (it.hasNext()) {
                    ((androidx.vectordrawable.graphics.drawable.b) it.next()).c(a.this);
                }
            } else {
                if (i10 != 2) {
                    return;
                }
                Iterator it2 = new ArrayList(a.this.f12789x).iterator();
                while (it2.hasNext()) {
                    ((androidx.vectordrawable.graphics.drawable.b) it2.next()).b(a.this);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FrameAnimationDrawable.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.invalidateSelf();
        }
    }

    public a(Decoder decoder) {
        Paint paint = new Paint();
        this.f12785q = paint;
        this.f12787v = new PaintFlagsDrawFilter(0, 3);
        this.f12788w = new Matrix();
        this.f12789x = new HashSet();
        this.f12791z = new HandlerC0175a(Looper.getMainLooper());
        this.f12781A = new b();
        this.f12782B = true;
        this.f12783C = new HashSet();
        this.f12784D = false;
        paint.setAntiAlias(true);
        this.f12786u = decoder;
    }

    private void e() {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = getCallback();
        boolean z10 = false;
        for (WeakReference weakReference : new HashSet(this.f12783C)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z10 = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f12783C.remove((WeakReference) it.next());
        }
        if (z10) {
            return;
        }
        this.f12783C.add(new WeakReference<>(callback));
    }

    private void f() {
        this.f12786u.p(this);
        if (this.f12782B) {
            this.f12786u.P();
        } else {
            if (this.f12786u.G()) {
                return;
            }
            this.f12786u.P();
        }
    }

    private void g() {
        this.f12786u.L(this);
        if (this.f12782B) {
            this.f12786u.R();
        } else {
            this.f12786u.S();
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void a(ByteBuffer byteBuffer) {
        if (isRunning()) {
            Bitmap bitmap = this.f12790y;
            if (bitmap == null || bitmap.isRecycled()) {
                this.f12790y = Bitmap.createBitmap(this.f12786u.s().width() / this.f12786u.B(), this.f12786u.s().height() / this.f12786u.B(), Bitmap.Config.ARGB_8888);
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() < this.f12790y.getByteCount()) {
                Log.e(f12780E, "onRender:Buffer not large enough for pixels");
            } else {
                this.f12790y.copyPixelsFromBuffer(byteBuffer);
                this.f12791z.post(this.f12781A);
            }
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void b() {
        Message.obtain(this.f12791z, 2).sendToTarget();
    }

    public int d() {
        int iY = this.f12786u.y();
        Bitmap bitmap = this.f12790y;
        if (bitmap != null && !bitmap.isRecycled()) {
            iY += this.f12790y.getAllocationByteCount();
        }
        return Math.max(1, iY);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f12790y;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f12787v);
        canvas.drawBitmap(this.f12790y, this.f12788w, this.f12785q);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return super.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f12784D) {
            return -1;
        }
        try {
            return this.f12786u.s().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f12784D) {
            return -1;
        }
        try {
            return this.f12786u.s().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h(boolean z10) {
        this.f12782B = z10;
    }

    public void i(boolean z10) {
        this.f12784D = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.f12783C).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f12786u.G();
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void onStart() {
        Message.obtain(this.f12791z, 1).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f12785q.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        int iB = this.f12786u.B();
        int iO = this.f12786u.O(getBounds().width(), getBounds().height());
        float f10 = iO;
        this.f12788w.setScale(((getBounds().width() * 1.0f) * f10) / this.f12786u.s().width(), ((getBounds().height() * 1.0f) * f10) / this.f12786u.s().height());
        if (iO != iB) {
            this.f12790y = Bitmap.createBitmap(this.f12786u.s().width() / iO, this.f12786u.s().height() / iO, Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12785q.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        e();
        if (this.f12782B) {
            if (z10) {
                if (!isRunning()) {
                    f();
                }
            } else if (isRunning()) {
                g();
            }
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f12786u.G()) {
            this.f12786u.R();
        }
        this.f12786u.N();
        f();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        g();
    }
}
