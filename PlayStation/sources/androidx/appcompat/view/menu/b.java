package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.V;
import androidx.appcompat.widget.W;
import androidx.core.view.C1416x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final int f14086U = p067e.g.f31385e;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private View f14094H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    View f14095I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f14097K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f14098L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f14099M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f14100N;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f14102P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private j.a f14103Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    ViewTreeObserver f14104R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private PopupWindow.OnDismissListener f14105S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    boolean f14106T;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Context f14107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f14108v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f14109w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f14110x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f14111y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final Handler f14112z;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final List<e> f14087A = new ArrayList();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final List<d> f14088B = new ArrayList();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f14089C = new a();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f14090D = new ViewOnAttachStateChangeListenerC0186b();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final V f14091E = new c();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f14092F = 0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f14093G = 0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f14101O = false;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f14096J = F();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.f14088B.size() <= 0 || b.this.f14088B.get(0).f14120a.B()) {
                return;
            }
            View view = b.this.f14095I;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.f14088B.iterator();
            while (it.hasNext()) {
                it.next().f14120a.b();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements V {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ d f14116q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ MenuItem f14117u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ e f14118v;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f14116q = dVar;
                this.f14117u = menuItem;
                this.f14118v = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f14116q;
                if (dVar != null) {
                    b.this.f14106T = true;
                    dVar.f14121b.e(false);
                    b.this.f14106T = false;
                }
                if (this.f14117u.isEnabled() && this.f14117u.hasSubMenu()) {
                    this.f14118v.O(this.f14117u, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.V
        public void e(e eVar, MenuItem menuItem) {
            b.this.f14112z.removeCallbacksAndMessages(null);
            int size = b.this.f14088B.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (eVar == b.this.f14088B.get(i10).f14121b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            b.this.f14112z.postAtTime(new a(i11 < b.this.f14088B.size() ? b.this.f14088B.get(i11) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.V
        public void h(e eVar, MenuItem menuItem) {
            b.this.f14112z.removeCallbacksAndMessages(eVar);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final W f14120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f14121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14122c;

        public d(W w10, e eVar, int i10) {
            this.f14120a = w10;
            this.f14121b = eVar;
            this.f14122c = i10;
        }

        public ListView a() {
            return this.f14120a.k();
        }
    }

    public b(Context context, View view, int i10, int i11, boolean z10) {
        this.f14107u = context;
        this.f14094H = view;
        this.f14109w = i10;
        this.f14110x = i11;
        this.f14111y = z10;
        Resources resources = context.getResources();
        this.f14108v = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(p067e.d.f31286d));
        this.f14112z = new Handler();
    }

    private W B() {
        W w10 = new W(this.f14107u, null, this.f14109w, this.f14110x);
        w10.U(this.f14091E);
        w10.L(this);
        w10.K(this);
        w10.D(this.f14094H);
        w10.G(this.f14093G);
        w10.J(true);
        w10.I(2);
        return w10;
    }

    private int C(e eVar) {
        int size = this.f14088B.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (eVar == this.f14088B.get(i10).f14121b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem D(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = eVar.getItem(i10);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View E(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemD = D(dVar.f14121b, eVar);
        if (menuItemD == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemD == dVar2.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int F() {
        return this.f14094H.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int G(int i10) {
        List<d> list = this.f14088B;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f14095I.getWindowVisibleDisplayFrame(rect);
        if (this.f14096J == 1) {
            return (iArr[0] + listViewA.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void H(e eVar) {
        d dVar;
        View viewE;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f14107u);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f14111y, f14086U);
        if (!a() && this.f14101O) {
            dVar2.d(true);
        } else if (a()) {
            dVar2.d(h.z(eVar));
        }
        int iQ = h.q(dVar2, null, this.f14107u, this.f14108v);
        W wB = B();
        wB.p(dVar2);
        wB.F(iQ);
        wB.G(this.f14093G);
        if (this.f14088B.size() > 0) {
            List<d> list = this.f14088B;
            dVar = list.get(list.size() - 1);
            viewE = E(dVar, eVar);
        } else {
            dVar = null;
            viewE = null;
        }
        if (viewE != null) {
            wB.V(false);
            wB.S(null);
            int iG = G(iQ);
            boolean z10 = iG == 1;
            this.f14096J = iG;
            wB.D(viewE);
            if ((this.f14093G & 5) != 5) {
                iQ = z10 ? viewE.getWidth() : 0 - iQ;
            } else if (!z10) {
                iQ = 0 - viewE.getWidth();
            }
            wB.f(iQ);
            wB.N(true);
            wB.l(0);
        } else {
            if (this.f14097K) {
                wB.f(this.f14099M);
            }
            if (this.f14098L) {
                wB.l(this.f14100N);
            }
            wB.H(p());
        }
        this.f14088B.add(new d(wB, eVar, this.f14096J));
        wB.b();
        ListView listViewK = wB.k();
        listViewK.setOnKeyListener(this);
        if (dVar == null && this.f14102P && eVar.z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(p067e.g.f31392l, (ViewGroup) listViewK, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.z());
            listViewK.addHeaderView(frameLayout, null, false);
            wB.b();
        }
    }

    @Override // p144j.e
    public boolean a() {
        return this.f14088B.size() > 0 && this.f14088B.get(0).f14120a.a();
    }

    @Override // p144j.e
    public void b() {
        if (a()) {
            return;
        }
        Iterator<e> it = this.f14087A.iterator();
        while (it.hasNext()) {
            H(it.next());
        }
        this.f14087A.clear();
        View view = this.f14094H;
        this.f14095I = view;
        if (view != null) {
            boolean z10 = this.f14104R == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f14104R = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f14089C);
            }
            this.f14095I.addOnAttachStateChangeListener(this.f14090D);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        int iC = C(eVar);
        if (iC < 0) {
            return;
        }
        int i10 = iC + 1;
        if (i10 < this.f14088B.size()) {
            this.f14088B.get(i10).f14121b.e(false);
        }
        d dVarRemove = this.f14088B.remove(iC);
        dVarRemove.f14121b.R(this);
        if (this.f14106T) {
            dVarRemove.f14120a.T(null);
            dVarRemove.f14120a.E(0);
        }
        dVarRemove.f14120a.dismiss();
        int size = this.f14088B.size();
        if (size > 0) {
            this.f14096J = this.f14088B.get(size - 1).f14122c;
        } else {
            this.f14096J = F();
        }
        if (size != 0) {
            if (z10) {
                this.f14088B.get(0).f14121b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f14103Q;
        if (aVar != null) {
            aVar.c(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f14104R;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f14104R.removeGlobalOnLayoutListener(this.f14089C);
            }
            this.f14104R = null;
        }
        this.f14095I.removeOnAttachStateChangeListener(this.f14090D);
        this.f14105S.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(boolean z10) {
        Iterator<d> it = this.f14088B.iterator();
        while (it.hasNext()) {
            h.A(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // p144j.e
    public void dismiss() {
        int size = this.f14088B.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f14088B.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f14120a.a()) {
                    dVar.f14120a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f14103Q = aVar;
    }

    @Override // p144j.e
    public ListView k() {
        if (this.f14088B.isEmpty()) {
            return null;
        }
        List<d> list = this.f14088B;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        for (d dVar : this.f14088B) {
            if (mVar == dVar.f14121b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        n(mVar);
        j.a aVar = this.f14103Q;
        if (aVar != null) {
            aVar.d(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(e eVar) {
        eVar.c(this, this.f14107u);
        if (a()) {
            H(eVar);
        } else {
            this.f14087A.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean o() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f14088B.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f14088B.get(i10);
            if (!dVar.f14120a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f14121b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(View view) {
        if (this.f14094H != view) {
            this.f14094H = view;
            this.f14093G = C1416x.b(this.f14092F, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z10) {
        this.f14101O = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i10) {
        if (this.f14092F != i10) {
            this.f14092F = i10;
            this.f14093G = C1416x.b(i10, this.f14094H.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i10) {
        this.f14097K = true;
        this.f14099M = i10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f14105S = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void x(boolean z10) {
        this.f14102P = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void y(int i10) {
        this.f14098L = true;
        this.f14100N = i10;
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class ViewOnAttachStateChangeListenerC0186b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0186b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f14104R;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f14104R = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f14104R.removeGlobalOnLayoutListener(bVar.f14089C);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
    }
}
