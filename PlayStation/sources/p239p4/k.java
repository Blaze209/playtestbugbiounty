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
import com.bumptech.glide.request.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p284s4.j;

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class k<T extends View, Z> extends p239p4.a<Z> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f42440y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f42441z = i.f23298a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final T f42442q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f42443u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnAttachStateChangeListener f42444v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f42445w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f42446x;

    /* JADX INFO: compiled from: ViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f42447e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f42448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f42449b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f42450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0483a f42451d;

        /* JADX INFO: renamed from: p4.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0483a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final WeakReference<a> f42452q;

            ViewTreeObserverOnPreDrawListenerC0483a(a aVar) {
                this.f42452q = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f42452q.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f42448a = view;
        }

        private static int c(Context context) {
            if (f42447e == null) {
                Display defaultDisplay = ((WindowManager) j.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f42447e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f42447e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f42450c && this.f42448a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f42448a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f42448a.getContext());
        }

        private int f() {
            int paddingTop = this.f42448a.getPaddingTop() + this.f42448a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f42448a.getLayoutParams();
            return e(this.f42448a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f42448a.getPaddingLeft() + this.f42448a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f42448a.getLayoutParams();
            return e(this.f42448a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f42449b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).f(i10, i11);
            }
        }

        void a() {
            if (this.f42449b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f42448a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f42451d);
            }
            this.f42451d = null;
            this.f42449b.clear();
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.f(iG, iF);
                return;
            }
            if (!this.f42449b.contains(iVar)) {
                this.f42449b.add(iVar);
            }
            if (this.f42451d == null) {
                ViewTreeObserver viewTreeObserver = this.f42448a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0483a viewTreeObserverOnPreDrawListenerC0483a = new ViewTreeObserverOnPreDrawListenerC0483a(this);
                this.f42451d = viewTreeObserverOnPreDrawListenerC0483a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0483a);
            }
        }

        void k(i iVar) {
            this.f42449b.remove(iVar);
        }
    }

    public k(T t10) {
        this.f42442q = (T) j.d(t10);
        this.f42443u = new a(t10);
    }

    private Object k() {
        return this.f42442q.getTag(f42441z);
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f42444v;
        if (onAttachStateChangeListener == null || this.f42446x) {
            return;
        }
        this.f42442q.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f42446x = true;
    }

    private void n() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f42444v;
        if (onAttachStateChangeListener == null || !this.f42446x) {
            return;
        }
        this.f42442q.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f42446x = false;
    }

    private void o(Object obj) {
        f42440y = true;
        this.f42442q.setTag(f42441z, obj);
    }

    @Override // p239p4.j
    public d b() {
        Object objK = k();
        if (objK == null) {
            return null;
        }
        if (objK instanceof d) {
            return (d) objK;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p239p4.j
    public void c(i iVar) {
        this.f42443u.k(iVar);
    }

    @Override // p239p4.j
    public void e(d dVar) {
        o(dVar);
    }

    @Override // p239p4.j
    public void f(i iVar) {
        this.f42443u.d(iVar);
    }

    @Override // p239p4.a, p239p4.j
    public void i(Drawable drawable) {
        super.i(drawable);
        m();
    }

    @Override // p239p4.a, p239p4.j
    public void j(Drawable drawable) {
        super.j(drawable);
        this.f42443u.b();
        if (this.f42445w) {
            return;
        }
        n();
    }

    public T l() {
        return this.f42442q;
    }

    public String toString() {
        return "Target for: " + this.f42442q;
    }
}
