package p164k4;

import X3.m;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.b;
import java.nio.ByteBuffer;
import java.util.List;
import p284s4.j;

/* JADX INFO: compiled from: GifDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f38057A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Paint f38058B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Rect f38059C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List<b> f38060D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f38061q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f38062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f38063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f38064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f38065x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f38066y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f38067z;

    /* JADX INFO: compiled from: GifDrawable.java */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f38068a;

        a(g gVar) {
            this.f38068a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, V3.a aVar, m<Bitmap> mVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.e(context), aVar, i10, i11, mVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f38059C == null) {
            this.f38059C = new Rect();
        }
        return this.f38059C;
    }

    private Paint h() {
        if (this.f38058B == null) {
            this.f38058B = new Paint(2);
        }
        return this.f38058B;
    }

    private void j() {
        List<b> list = this.f38060D;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f38060D.get(i10).b(this);
            }
        }
    }

    private void l() {
        this.f38066y = 0;
    }

    private void n() {
        j.a(!this.f38064w, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f38061q.f38068a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f38062u) {
                return;
            }
            this.f38062u = true;
            this.f38061q.f38068a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f38062u = false;
        this.f38061q.f38068a.s(this);
    }

    @Override // k4.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f38066y++;
        }
        int i10 = this.f38067z;
        if (i10 == -1 || this.f38066y < i10) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f38061q.f38068a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f38064w) {
            return;
        }
        if (this.f38057A) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f38057A = false;
        }
        canvas.drawBitmap(this.f38061q.f38068a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f38061q.f38068a.e();
    }

    public int f() {
        return this.f38061q.f38068a.f();
    }

    public int g() {
        return this.f38061q.f38068a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f38061q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f38061q.f38068a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f38061q.f38068a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f38061q.f38068a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f38062u;
    }

    public void k() {
        this.f38064w = true;
        this.f38061q.f38068a.a();
    }

    public void m(m<Bitmap> mVar, Bitmap bitmap) {
        this.f38061q.f38068a.o(mVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f38057A = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        j.a(!this.f38064w, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f38065x = z10;
        if (!z10) {
            o();
        } else if (this.f38063v) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f38063v = true;
        l();
        if (this.f38065x) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f38063v = false;
        o();
    }

    c(a aVar) {
        this.f38065x = true;
        this.f38067z = -1;
        this.f38061q = (a) j.d(aVar);
    }
}
