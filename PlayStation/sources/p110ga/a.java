package p110ga;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.view.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: IntersectionObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends g {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static Set<a> f35304D = new LinkedHashSet();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static Handler f35305E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static Runnable f35306F = new RunnableC0406a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f35307A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f35308B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f35309C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f35310q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<Double> f35311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f35312v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f35313w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f35314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f35315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f35316z;

    /* JADX INFO: renamed from: ga.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IntersectionObserver.java */
    class RunnableC0406a implements Runnable {
        RunnableC0406a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = a.f35304D.iterator();
            while (it.hasNext()) {
                ((a) it.next()).n();
            }
            a.f35305E.postDelayed(this, 100L);
        }
    }

    /* JADX INFO: compiled from: IntersectionObserver.java */
    public class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f35319c = 0.0d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f35317a = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f35322f = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f35320d = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35318b = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f35321e = 0.0d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f35323g = 0.0d;

        public b() {
        }
    }

    public a(Context context) {
        super(context);
        this.f35310q = new b();
        this.f35308B = 0L;
        this.f35309C = false;
    }

    private b getIntersectionStatus() {
        b bVar = new b();
        if (!m()) {
            return bVar;
        }
        Rect rect = new Rect();
        if (!l(rect)) {
            return bVar;
        }
        double dHeight = rect.height() * rect.width();
        double height = getHeight() * getWidth();
        double dMin = Math.min(dHeight / height, 1.0d);
        bVar.f35319c = dMin;
        bVar.f35323g = dMin;
        if (this.f35307A) {
            bVar.f35322f = true;
            Rect rect2 = new Rect();
            double dHeight2 = 0.0d;
            for (a aVar : f35304D) {
                if (aVar != this && aVar.m() && aVar.getGlobalVisibleRect(rect2) && aVar.f35314x > this.f35314x && Rect.intersects(rect, rect2) && rect2.intersect(rect)) {
                    bVar.f35322f = false;
                    dHeight2 += (double) (rect2.height() * rect2.width());
                }
            }
            dMin = Math.min((dHeight - dHeight2) / height, 1.0d);
            bVar.f35323g = dMin;
        }
        int size = this.f35311u.size() - 1;
        while (size >= 0 && dMin < this.f35311u.get(size).doubleValue()) {
            size--;
        }
        if (dMin == 0.0d) {
            size = -1;
        }
        bVar.f35317a = size > -1;
        bVar.f35318b = size;
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean k(View view, Rect rect, boolean z10, ViewParent viewParent) {
        if (!(viewParent instanceof ViewGroup)) {
            return viewParent.getChildVisibleRect(view, rect, null);
        }
        RectF rectF = new RectF();
        rectF.set(rect);
        view.getMatrix().mapRect(rectF);
        View view2 = (View) viewParent;
        rectF.offset(view.getLeft() - view2.getScrollX(), view.getTop() - view2.getScrollY());
        int right = view2.getRight() - view2.getLeft();
        int bottom = view2.getBottom() - view2.getTop();
        String overflow = viewParent instanceof g ? ((g) viewParent).getOverflow() : "N/A";
        ViewParent parent = viewParent.getParent();
        boolean zIntersect = ((overflow != null && overflow.equals("hidden")) || parent == null || ((parent instanceof ViewGroup) && ((ViewGroup) parent).getClipChildren())) ? rectF.intersect(0.0f, 0.0f, right, bottom) : true;
        if (z10 || zIntersect) {
            ViewGroup viewGroup = (ViewGroup) viewParent;
            if (viewGroup.getClipToPadding()) {
                zIntersect = rectF.intersect(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), right - viewGroup.getPaddingRight(), bottom - viewGroup.getPaddingBottom());
            }
        }
        Rect clipBounds = ((ViewGroup) viewParent).getClipBounds();
        if ((z10 || zIntersect) && clipBounds != null) {
            zIntersect = rectF.intersect(clipBounds.left, clipBounds.top, clipBounds.right, clipBounds.bottom);
        }
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        if ((z10 || zIntersect) && viewParent.getParent() != null) {
            return viewParent.getParent() instanceof ViewGroup ? k(view2, rect, z10, viewParent.getParent()) : k(view2, rect, false, viewParent.getParent());
        }
        return zIntersect;
    }

    private boolean m() {
        return isAttachedToWindow() && getVisibility() == 0 && getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.f35316z) {
            return;
        }
        if (this.f35315y && this.f35309C) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f35308B < this.f35312v) {
            return;
        }
        b intersectionStatus = getIntersectionStatus();
        boolean z10 = intersectionStatus.f35317a;
        b bVar = this.f35310q;
        if (z10 == bVar.f35317a && intersectionStatus.f35318b == bVar.f35318b) {
            return;
        }
        this.f35310q = intersectionStatus;
        o(intersectionStatus);
        this.f35308B = jElapsedRealtime;
    }

    @ViewDebug.ExportedProperty(category = "drawing")
    public int getOcclusionLayer() {
        return this.f35314x;
    }

    public boolean l(Rect rect) {
        int right = getRight() - getLeft();
        int bottom = getBottom() - getTop();
        if (right <= 0 || bottom <= 0) {
            return false;
        }
        rect.set(0, 0, right, bottom);
        ViewParent parent = getParent();
        return parent == null || k(this, rect, false, parent);
    }

    public void o(b bVar) {
        if (bVar.f35318b != -1) {
            this.f35309C = true;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putBoolean("isIntersecting", bVar.f35317a);
        writableMapCreateMap2.putDouble("intersectionRatio", bVar.f35319c);
        writableMapCreateMap2.putDouble("time", System.currentTimeMillis());
        writableMapCreateMap2.putInt("target", getId());
        writableMapCreateMap2.putBoolean("isVisible", bVar.f35322f);
        writableMapCreateMap2.putDouble("visibilityRatio", bVar.f35323g);
        writableMapCreateMap.putMap("entry", writableMapCreateMap2);
        writableMapCreateMap.putInt("target", getId());
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onIntersectionChange", writableMapCreateMap);
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (!f35304D.contains(this)) {
            f35304D.add(this);
        }
        if (f35305E == null) {
            Handler handler = new Handler();
            f35305E = handler;
            handler.postDelayed(f35306F, 100L);
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Handler handler;
        if (f35304D.contains(this)) {
            f35304D.remove(this);
        }
        if (f35304D.size() == 0 && (handler = f35305E) != null) {
            handler.removeCallbacks(f35306F);
            f35305E = null;
        }
        super.onDetachedFromWindow();
    }

    public void setDelay(int i10) {
        this.f35312v = i10;
    }

    public void setDisabled(boolean z10) {
        this.f35316z = z10;
    }

    public void setOcclusionLayer(int i10) {
        this.f35314x = i10;
    }

    public void setOnlyOnce(boolean z10) {
        this.f35315y = z10;
    }

    public void setRoot(int i10) {
        this.f35313w = i10;
    }

    public void setThreshold(ReadableArray readableArray) {
        this.f35311u = new ArrayList<>();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            this.f35311u.add(Double.valueOf(readableArray.getDouble(i10)));
        }
        Collections.sort(this.f35311u);
    }

    public void setTrackVisibility(boolean z10) {
        this.f35307A = z10;
    }
}
