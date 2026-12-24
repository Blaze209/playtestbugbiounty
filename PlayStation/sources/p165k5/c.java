package p165k5;

import L4.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import p150j5.a;
import p150j5.b;

/* JADX INFO: compiled from: DraweeView.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class c<DH extends b> extends ImageView {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f38107z = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a.C0428a f38108q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f38109u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private b<DH> f38110v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f38111w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f38112x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Object f38113y;

    public c(Context context) {
        super(context);
        this.f38108q = new a.C0428a();
        this.f38109u = 0.0f;
        this.f38111w = false;
        this.f38112x = false;
        this.f38113y = null;
        c(context);
    }

    private void c(Context context) {
        boolean zD;
        try {
            if (V5.b.d()) {
                V5.b.a("DraweeView#init");
            }
            if (this.f38111w) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            boolean z10 = true;
            this.f38111w = true;
            this.f38110v = b.d(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!f38107z || context.getApplicationInfo().targetSdkVersion < 24) {
                z10 = false;
            }
            this.f38112x = z10;
        } finally {
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    private void d() {
        Drawable drawable;
        if (!this.f38112x || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z10) {
        f38107z = z10;
    }

    protected void a() {
        this.f38110v.j();
    }

    protected void b() {
        this.f38110v.k();
    }

    protected void e() {
        a();
    }

    protected void f() {
        b();
    }

    public float getAspectRatio() {
        return this.f38109u;
    }

    public a getController() {
        return this.f38110v.f();
    }

    public Object getExtraData() {
        return this.f38113y;
    }

    public DH getHierarchy() {
        return (DH) this.f38110v.g();
    }

    public Drawable getTopLevelDrawable() {
        return this.f38110v.h();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        f();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        d();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        a.C0428a c0428a = this.f38108q;
        c0428a.f38099a = i10;
        c0428a.f38100b = i11;
        a.b(c0428a, this.f38109u, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        a.C0428a c0428a2 = this.f38108q;
        super.onMeasure(c0428a2.f38099a, c0428a2.f38100b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        d();
        f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f38110v.l(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        d();
    }

    public void setAspectRatio(float f10) {
        if (f10 == this.f38109u) {
            return;
        }
        this.f38109u = f10;
        requestLayout();
    }

    public void setController(a aVar) {
        this.f38110v.o(aVar);
        super.setImageDrawable(this.f38110v.h());
    }

    public void setExtraData(Object obj) {
        this.f38113y = obj;
    }

    public void setHierarchy(DH dh) {
        this.f38110v.p(dh);
        super.setImageDrawable(this.f38110v.h());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        c(getContext());
        this.f38110v.n();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        c(getContext());
        this.f38110v.n();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i10) {
        c(getContext());
        this.f38110v.n();
        super.setImageResource(i10);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        c(getContext());
        this.f38110v.n();
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z10) {
        this.f38112x = z10;
    }

    @Override // android.view.View
    public String toString() {
        i.a aVarB = i.b(this);
        b<DH> bVar = this.f38110v;
        return aVarB.b("holder", bVar != null ? bVar.toString() : "<no holder set>").toString();
    }
}
