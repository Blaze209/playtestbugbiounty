package p239p4;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p284s4.j;

/* JADX INFO: compiled from: CustomViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends View, Z> implements j<Z> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f42425y = i.f23298a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f42426q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final T f42427u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnAttachStateChangeListener f42428v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f42429w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f42430x;

    /* JADX INFO: compiled from: CustomViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f42431e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f42432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f42433b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f42434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0482a f42435d;

        /* JADX INFO: renamed from: p4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CustomViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0482a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final WeakReference<a> f42436q;

            ViewTreeObserverOnPreDrawListenerC0482a(a aVar) {
                this.f42436q = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f42436q.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f42432a = view;
        }

        private static int c(Context context) {
            if (f42431e == null) {
                Display defaultDisplay = ((WindowManager) j.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f42431e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f42431e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f42434c && this.f42432a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f42432a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f42432a.getContext());
        }

        private int f() {
            int paddingTop = this.f42432a.getPaddingTop() + this.f42432a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f42432a.getLayoutParams();
            return e(this.f42432a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f42432a.getPaddingLeft() + this.f42432a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f42432a.getLayoutParams();
            return e(this.f42432a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f42433b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).f(i10, i11);
            }
        }

        void a() {
            if (this.f42433b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f42432a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f42435d);
            }
            this.f42435d = null;
            this.f42433b.clear();
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.f(iG, iF);
                return;
            }
            if (!this.f42433b.contains(iVar)) {
                this.f42433b.add(iVar);
            }
            if (this.f42435d == null) {
                ViewTreeObserver viewTreeObserver = this.f42432a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0482a viewTreeObserverOnPreDrawListenerC0482a = new ViewTreeObserverOnPreDrawListenerC0482a(this);
                this.f42435d = viewTreeObserverOnPreDrawListenerC0482a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0482a);
            }
        }

        void k(i iVar) {
            this.f42433b.remove(iVar);
        }
    }

    public d(T t10) {
        this.f42427u = (T) j.d(t10);
        this.f42426q = new a(t10);
    }

    private Object a() {
        return this.f42427u.getTag(f42425y);
    }

    private void d() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f42428v;
        if (onAttachStateChangeListener == null || this.f42430x) {
            return;
        }
        this.f42427u.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f42430x = true;
    }

    private void k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f42428v;
        if (onAttachStateChangeListener == null || !this.f42430x) {
            return;
        }
        this.f42427u.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f42430x = false;
    }

    private void n(Object obj) {
        this.f42427u.setTag(f42425y, obj);
    }

    @Override // p239p4.j
    public final com.bumptech.glide.request.d b() {
        Object objA = a();
        if (objA == null) {
            return null;
        }
        if (objA instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objA;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // p239p4.j
    public final void c(i iVar) {
        this.f42426q.k(iVar);
    }

    @Override // p239p4.j
    public final void e(com.bumptech.glide.request.d dVar) {
        n(dVar);
    }

    @Override // p239p4.j
    public final void f(i iVar) {
        this.f42426q.d(iVar);
    }

    @Override // p239p4.j
    public final void i(Drawable drawable) {
        d();
        m(drawable);
    }

    @Override // p239p4.j
    public final void j(Drawable drawable) {
        this.f42426q.b();
        l(drawable);
        if (this.f42429w) {
            return;
        }
        k();
    }

    protected abstract void l(Drawable drawable);

    public String toString() {
        return "Target for: " + this.f42427u;
    }

    @Override // p194m4.m
    public void onDestroy() {
    }

    @Override // p194m4.m
    public void onStart() {
    }

    @Override // p194m4.m
    public void onStop() {
    }

    protected void m(Drawable drawable) {
    }
}
