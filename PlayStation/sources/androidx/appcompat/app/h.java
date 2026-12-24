package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C1356k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.o0;
import androidx.core.view.C1382f0;
import androidx.core.view.C1402p0;
import androidx.core.view.C1405r0;
import androidx.core.view.C1418y;
import androidx.core.view.C1420z;
import androidx.core.view.H0;
import androidx.core.view.M;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1444n;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class h extends androidx.appcompat.app.f implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final p145j0.k<String, Integer> f13790C0 = new p145j0.k<>();

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private static final boolean f13791D0 = false;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private static final int[] f13792E0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private static final boolean f13793F0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private OnBackInvokedDispatcher f13794A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private OnBackInvokedCallback f13795B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final Object f13796C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final Context f13797D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    Window f13798E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private m f13799F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final androidx.appcompat.app.d f13800G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    androidx.appcompat.app.a f13801H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    MenuInflater f13802I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private CharSequence f13803J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private I f13804K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private g f13805L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private s f13806M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    androidx.appcompat.view.b f13807N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    ActionBarContextView f13808O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    PopupWindow f13809P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    Runnable f13810Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    C1402p0 f13811R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f13812S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f13813T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    ViewGroup f13814U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private TextView f13815V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private View f13816W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f13817X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f13818Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    boolean f13819Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    boolean f13820a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    boolean f13821b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    boolean f13822c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f13823d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f13824e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private r[] f13825f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private r f13826g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f13827h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f13828i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f13829j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    boolean f13830k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Configuration f13831l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f13832m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f13833n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f13834o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f13835p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private o f13836q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private o f13837r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    boolean f13838s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    int f13839t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Runnable f13840u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f13841v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private Rect f13842w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Rect f13843x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private androidx.appcompat.app.q f13844y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private androidx.appcompat.app.s f13845z0;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if ((hVar.f13839t0 & 1) != 0) {
                hVar.j0(0);
            }
            h hVar2 = h.this;
            if ((hVar2.f13839t0 & 4096) != 0) {
                hVar2.j0(108);
            }
            h hVar3 = h.this;
            hVar3.f13838s0 = false;
            hVar3.f13839t0 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class b implements M {
        b() {
        }

        @Override // androidx.core.view.M
        public H0 a(View view, H0 h10) {
            int iM = h10.m();
            int iG1 = h.this.g1(h10, null);
            if (iM != iG1) {
                h10 = h10.r(h10.k(), iG1, h10.l(), h10.j());
            }
            return C1382f0.Z(view, h10);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class d implements Runnable {

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends C1405r0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC1404q0
            public void b(View view) {
                h.this.f13808O.setAlpha(1.0f);
                h.this.f13811R.h(null);
                h.this.f13811R = null;
            }

            @Override // androidx.core.view.C1405r0, androidx.core.view.InterfaceC1404q0
            public void c(View view) {
                h.this.f13808O.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f13809P.showAtLocation(hVar.f13808O, 55, 0, 0);
            h.this.k0();
            if (!h.this.V0()) {
                h.this.f13808O.setAlpha(1.0f);
                h.this.f13808O.setVisibility(0);
            } else {
                h.this.f13808O.setAlpha(0.0f);
                h hVar2 = h.this;
                hVar2.f13811R = C1382f0.e(hVar2.f13808O).b(1.0f);
                h.this.f13811R.h(new a());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class e extends C1405r0 {
        e() {
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void b(View view) {
            h.this.f13808O.setAlpha(1.0f);
            h.this.f13811R.h(null);
            h.this.f13811R = null;
        }

        @Override // androidx.core.view.C1405r0, androidx.core.view.InterfaceC1404q0
        public void c(View view) {
            h.this.f13808O.setVisibility(0);
            if (h.this.f13808O.getParent() instanceof View) {
                C1382f0.k0((View) h.this.f13808O.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    interface f {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class g implements androidx.appcompat.view.menu.j.a {
        g() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            h.this.a0(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackW0 = h.this.w0();
            if (callbackW0 == null) {
                return true;
            }
            callbackW0.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class C0185h implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f13853a;

        /* JADX INFO: renamed from: androidx.appcompat.app.h$h$a */
        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends C1405r0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC1404q0
            public void b(View view) {
                h.this.f13808O.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f13809P;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f13808O.getParent() instanceof View) {
                    C1382f0.k0((View) h.this.f13808O.getParent());
                }
                h.this.f13808O.k();
                h.this.f13811R.h(null);
                h hVar2 = h.this;
                hVar2.f13811R = null;
                C1382f0.k0(hVar2.f13814U);
            }
        }

        public C0185h(androidx.appcompat.view.b.a aVar) {
            this.f13853a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f13853a.a(bVar);
            h hVar = h.this;
            if (hVar.f13809P != null) {
                hVar.f13798E.getDecorView().removeCallbacks(h.this.f13810Q);
            }
            h hVar2 = h.this;
            if (hVar2.f13808O != null) {
                hVar2.k0();
                h hVar3 = h.this;
                hVar3.f13811R = C1382f0.e(hVar3.f13808O).b(0.0f);
                h.this.f13811R.h(new a());
            }
            h hVar4 = h.this;
            androidx.appcompat.app.d dVar = hVar4.f13800G;
            if (dVar != null) {
                dVar.j(hVar4.f13807N);
            }
            h hVar5 = h.this;
            hVar5.f13807N = null;
            C1382f0.k0(hVar5.f13814U);
            h.this.e1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f13853a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            C1382f0.k0(h.this.f13814U);
            return this.f13853a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f13853a.d(bVar, menuItem);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class i {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static androidx.core.os.h b(Configuration configuration) {
            return androidx.core.os.h.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(androidx.core.os.h hVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(hVar.g()));
        }

        static void d(Configuration configuration, androidx.core.os.h hVar) {
            configuration.setLocales(LocaleList.forLanguageTags(hVar.g()));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class k {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class l {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final h hVar) {
            Objects.requireNonNull(hVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    hVar.E0();
                }
            };
            androidx.appcompat.app.j.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.j.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.i.a(obj2));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class m extends androidx.appcompat.view.i {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private f f13856u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f13857v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f13858w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f13859x;

        m(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f13858w = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f13858w = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f13857v = true;
                callback.onContentChanged();
            } finally {
                this.f13857v = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f13859x = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f13859x = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f13858w) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return h.this.i0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || h.this.H0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(f fVar) {
            this.f13856u = fVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(h.this.f13797D, callback);
            androidx.appcompat.view.b bVarY0 = h.this.Y0(aVar);
            if (bVarY0 != null) {
                return aVar.e(bVarY0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f13857v) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            f fVar = this.f13856u;
            return (fVar == null || (viewOnCreatePanelView = fVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            h.this.K0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f13859x) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                h.this.L0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i10 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.f0(true);
            }
            f fVar = this.f13856u;
            boolean zOnPreparePanel = fVar != null && fVar.a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (eVar != null) {
                eVar.f0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.e eVar;
            r rVarU0 = h.this.u0(0, true);
            if (rVarU0 == null || (eVar = rVarU0.f13878j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (h.this.C0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class n extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f13861c;

        n(Context context) {
            super();
            this.f13861c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.h.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.o
        public int c() {
            return i.a(this.f13861c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.o
        public void d() {
            h.this.f();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f13863a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.this.d();
            }
        }

        o() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f13863a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f13797D.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f13863a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f13863a == null) {
                this.f13863a = new a();
            }
            h.this.f13797D.registerReceiver(this.f13863a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class p extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w f13866c;

        p(w wVar) {
            super();
            this.f13866c = wVar;
        }

        @Override // androidx.appcompat.app.h.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.o
        public int c() {
            return this.f13866c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.o
        public void d() {
            h.this.f();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class q extends ContentFrameLayout {
        public q(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.i0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            h.this.c0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(p083f.a.b(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    protected static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f13871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f13872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f13873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f13874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f13875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f13876h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f13877i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f13878j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f13879k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f13880l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f13881m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f13882n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f13883o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13884p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f13885q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f13886r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f13887s;

        r(int i10) {
            this.f13869a = i10;
        }

        androidx.appcompat.view.menu.k a(androidx.appcompat.view.menu.j.a aVar) {
            if (this.f13878j == null) {
                return null;
            }
            if (this.f13879k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f13880l, p067e.g.f31390j);
                this.f13879k = cVar;
                cVar.h(aVar);
                this.f13878j.b(this.f13879k);
            }
            return this.f13879k.b(this.f13875g);
        }

        public boolean b() {
            if (this.f13876h == null) {
                return false;
            }
            return this.f13877i != null || this.f13879k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f13878j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.R(this.f13879k);
            }
            this.f13878j = eVar;
            if (eVar == null || (cVar = this.f13879k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(p067e.a.f31248a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(p067e.a.f31238G, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(p067e.i.f31414a, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f13880l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(p067e.j.f31660y0);
            this.f13870b = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31423B0, 0);
            this.f13874f = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31418A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class s implements androidx.appcompat.view.menu.j.a {
        s() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            androidx.appcompat.view.menu.e eVarF = eVar.F();
            boolean z11 = eVarF != eVar;
            h hVar = h.this;
            if (z11) {
                eVar = eVarF;
            }
            r rVarN0 = hVar.n0(eVar);
            if (rVarN0 != null) {
                if (!z11) {
                    h.this.d0(rVarN0, z10);
                } else {
                    h.this.Z(rVarN0.f13869a, rVarN0, eVarF);
                    h.this.d0(rVarN0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackW0;
            if (eVar != eVar.F()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.f13819Z || (callbackW0 = hVar.w0()) == null || h.this.f13830k0) {
                return true;
            }
            callbackW0.onMenuOpened(108, eVar);
            return true;
        }
    }

    h(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean A0(r rVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f13797D;
        int i10 = rVar.f13869a;
        if ((i10 == 0 || i10 == 108) && this.f13804K != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(p067e.a.f31253f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(p067e.a.f31254g, typedValue, true);
            } else {
                theme.resolveAttribute(p067e.a.f31254g, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.W(this);
        rVar.c(eVar);
        return true;
    }

    private void B0(int i10) {
        this.f13839t0 = (1 << i10) | this.f13839t0;
        if (this.f13838s0) {
            return;
        }
        C1382f0.f0(this.f13798E.getDecorView(), this.f13840u0);
        this.f13838s0 = true;
    }

    private boolean G0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        r rVarU0 = u0(i10, true);
        if (rVarU0.f13883o) {
            return false;
        }
        return Q0(rVarU0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean J0(int i10, KeyEvent keyEvent) {
        boolean zQ0;
        I i11;
        if (this.f13807N != null) {
            return false;
        }
        boolean zF = true;
        r rVarU0 = u0(i10, true);
        if (i10 != 0 || (i11 = this.f13804K) == null || !i11.d() || ViewConfiguration.get(this.f13797D).hasPermanentMenuKey()) {
            boolean z10 = rVarU0.f13883o;
            if (z10 || rVarU0.f13882n) {
                d0(rVarU0, true);
                zF = z10;
            } else if (rVarU0.f13881m) {
                if (rVarU0.f13886r) {
                    rVarU0.f13881m = false;
                    zQ0 = Q0(rVarU0, keyEvent);
                } else {
                    zQ0 = true;
                }
                if (zQ0) {
                    N0(rVarU0, keyEvent);
                } else {
                    zF = false;
                }
            } else {
                zF = false;
            }
        } else if (this.f13804K.b()) {
            zF = this.f13804K.f();
        } else if (this.f13830k0 || !Q0(rVarU0, keyEvent)) {
            zF = false;
        } else {
            zF = this.f13804K.g();
        }
        if (zF) {
            AudioManager audioManager = (AudioManager) this.f13797D.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zF;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    private void N0(r rVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (rVar.f13883o || this.f13830k0) {
            return;
        }
        if (rVar.f13869a == 0 && (this.f13797D.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackW0 = w0();
        if (callbackW0 != null && !callbackW0.onMenuOpened(rVar.f13869a, rVar.f13878j)) {
            d0(rVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f13797D.getSystemService("window");
        if (windowManager != null && Q0(rVar, keyEvent)) {
            ViewGroup viewGroup = rVar.f13875g;
            if (viewGroup != null && !rVar.f13885q) {
                View view = rVar.f13877i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                rVar.f13882n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, rVar.f13872d, rVar.f13873e, 1002, 8519680, -3);
                layoutParams2.gravity = rVar.f13871c;
                layoutParams2.windowAnimations = rVar.f13874f;
                windowManager.addView(rVar.f13875g, layoutParams2);
                rVar.f13883o = true;
                if (rVar.f13869a == 0) {
                    e1();
                }
            }
            if (viewGroup == null) {
                if (!z0(rVar) || rVar.f13875g == null) {
                    return;
                }
            } else if (rVar.f13885q && viewGroup.getChildCount() > 0) {
                rVar.f13875g.removeAllViews();
            }
            if (!y0(rVar) || !rVar.b()) {
                rVar.f13885q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = rVar.f13876h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            rVar.f13875g.setBackgroundResource(rVar.f13870b);
            ViewParent parent = rVar.f13876h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(rVar.f13876h);
            }
            rVar.f13875g.addView(rVar.f13876h, layoutParams3);
            if (!rVar.f13876h.hasFocus()) {
                rVar.f13876h.requestFocus();
            }
            i10 = -2;
            rVar.f13882n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, rVar.f13872d, rVar.f13873e, 1002, 8519680, -3);
            layoutParams4.gravity = rVar.f13871c;
            layoutParams4.windowAnimations = rVar.f13874f;
            windowManager.addView(rVar.f13875g, layoutParams4);
            rVar.f13883o = true;
            if (rVar.f13869a == 0) {
                e1();
            }
        }
    }

    private boolean P0(r rVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((rVar.f13881m || Q0(rVar, keyEvent)) && (eVar = rVar.f13878j) != null) {
            zPerformShortcut = eVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f13804K == null) {
            d0(rVar, true);
        }
        return zPerformShortcut;
    }

    private boolean Q0(r rVar, KeyEvent keyEvent) {
        I i10;
        I i11;
        I i12;
        if (this.f13830k0) {
            return false;
        }
        if (rVar.f13881m) {
            return true;
        }
        r rVar2 = this.f13826g0;
        if (rVar2 != null && rVar2 != rVar) {
            d0(rVar2, false);
        }
        Window.Callback callbackW0 = w0();
        if (callbackW0 != null) {
            rVar.f13877i = callbackW0.onCreatePanelView(rVar.f13869a);
        }
        int i13 = rVar.f13869a;
        boolean z10 = i13 == 0 || i13 == 108;
        if (z10 && (i12 = this.f13804K) != null) {
            i12.c();
        }
        if (rVar.f13877i == null && (!z10 || !(O0() instanceof u))) {
            androidx.appcompat.view.menu.e eVar = rVar.f13878j;
            if (eVar == null || rVar.f13886r) {
                if (eVar == null && (!A0(rVar) || rVar.f13878j == null)) {
                    return false;
                }
                if (z10 && this.f13804K != null) {
                    if (this.f13805L == null) {
                        this.f13805L = new g();
                    }
                    this.f13804K.a(rVar.f13878j, this.f13805L);
                }
                rVar.f13878j.i0();
                if (!callbackW0.onCreatePanelMenu(rVar.f13869a, rVar.f13878j)) {
                    rVar.c(null);
                    if (z10 && (i10 = this.f13804K) != null) {
                        i10.a(null, this.f13805L);
                    }
                    return false;
                }
                rVar.f13886r = false;
            }
            rVar.f13878j.i0();
            Bundle bundle = rVar.f13887s;
            if (bundle != null) {
                rVar.f13878j.S(bundle);
                rVar.f13887s = null;
            }
            if (!callbackW0.onPreparePanel(0, rVar.f13877i, rVar.f13878j)) {
                if (z10 && (i11 = this.f13804K) != null) {
                    i11.a(null, this.f13805L);
                }
                rVar.f13878j.h0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            rVar.f13884p = z11;
            rVar.f13878j.setQwertyMode(z11);
            rVar.f13878j.h0();
        }
        rVar.f13881m = true;
        rVar.f13882n = false;
        this.f13826g0 = rVar;
        return true;
    }

    private void R0(boolean z10) {
        I i10 = this.f13804K;
        if (i10 == null || !i10.d() || (ViewConfiguration.get(this.f13797D).hasPermanentMenuKey() && !this.f13804K.e())) {
            r rVarU0 = u0(0, true);
            rVarU0.f13885q = true;
            d0(rVarU0, false);
            N0(rVarU0, null);
            return;
        }
        Window.Callback callbackW0 = w0();
        if (this.f13804K.b() && z10) {
            this.f13804K.f();
            if (this.f13830k0) {
                return;
            }
            callbackW0.onPanelClosed(108, u0(0, true).f13878j);
            return;
        }
        if (callbackW0 == null || this.f13830k0) {
            return;
        }
        if (this.f13838s0 && (this.f13839t0 & 1) != 0) {
            this.f13798E.getDecorView().removeCallbacks(this.f13840u0);
            this.f13840u0.run();
        }
        r rVarU1 = u0(0, true);
        androidx.appcompat.view.menu.e eVar = rVarU1.f13878j;
        if (eVar == null || rVarU1.f13886r || !callbackW0.onPreparePanel(0, rVarU1.f13877i, eVar)) {
            return;
        }
        callbackW0.onMenuOpened(108, rVarU1.f13878j);
        this.f13804K.g();
    }

    private int S0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean T(boolean z10) {
        return U(z10, true);
    }

    private boolean U(boolean z10, boolean z11) {
        if (this.f13830k0) {
            return false;
        }
        int iY = Y();
        int iD0 = D0(this.f13797D, iY);
        androidx.core.os.h hVarX = Build.VERSION.SDK_INT < 33 ? X(this.f13797D) : null;
        if (!z11 && hVarX != null) {
            hVarX = t0(this.f13797D.getResources().getConfiguration());
        }
        boolean zD1 = d1(iD0, hVarX, z10);
        if (iY == 0) {
            s0(this.f13797D).e();
        } else {
            o oVar = this.f13836q0;
            if (oVar != null) {
                oVar.a();
            }
        }
        if (iY == 3) {
            r0(this.f13797D).e();
        } else {
            o oVar2 = this.f13837r0;
            if (oVar2 != null) {
                oVar2.a();
            }
        }
        return zD1;
    }

    private void V() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f13814U.findViewById(R.id.content);
        View decorView = this.f13798E.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f13797D.obtainStyledAttributes(p067e.j.f31660y0);
        typedArrayObtainStyledAttributes.getValue(p067e.j.f31468K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(p067e.j.f31473L0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(p067e.j.f31458I0)) {
            typedArrayObtainStyledAttributes.getValue(p067e.j.f31458I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p067e.j.f31463J0)) {
            typedArrayObtainStyledAttributes.getValue(p067e.j.f31463J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p067e.j.f31448G0)) {
            typedArrayObtainStyledAttributes.getValue(p067e.j.f31448G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p067e.j.f31453H0)) {
            typedArrayObtainStyledAttributes.getValue(p067e.j.f31453H0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void W(Window window) {
        if (this.f13798E != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof m) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        m mVar = new m(callback);
        this.f13799F = mVar;
        window.setCallback(mVar);
        h0 h0VarU = h0.u(this.f13797D, null, f13792E0);
        Drawable drawableH = h0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        h0VarU.x();
        this.f13798E = window;
        if (Build.VERSION.SDK_INT < 33 || this.f13794A0 != null) {
            return;
        }
        N(null);
    }

    private boolean W0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f13798E.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int Y() {
        int i10 = this.f13832m0;
        return i10 != -100 ? i10 : androidx.appcompat.app.f.o();
    }

    private void a1() {
        if (this.f13813T) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void b0() {
        o oVar = this.f13836q0;
        if (oVar != null) {
            oVar.a();
        }
        o oVar2 = this.f13837r0;
        if (oVar2 != null) {
            oVar2.a();
        }
    }

    private androidx.appcompat.app.c b1() {
        for (Context baseContext = this.f13797D; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c1(Configuration configuration) {
        Activity activity = (Activity) this.f13796C;
        if (activity instanceof InterfaceC1444n) {
            if (((InterfaceC1444n) activity).p().getState().d(AbstractC1440j.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f13829j0 || this.f13830k0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    private boolean d1(int i10, androidx.core.os.h hVar, boolean z10) {
        boolean z11;
        Configuration configurationE0 = e0(this.f13797D, i10, hVar, null, false);
        int iQ0 = q0(this.f13797D);
        Configuration configuration = this.f13831l0;
        if (configuration == null) {
            configuration = this.f13797D.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationE0.uiMode & 48;
        androidx.core.os.h hVarT0 = t0(configuration);
        androidx.core.os.h hVarT1 = hVar == null ? null : t0(configurationE0);
        int i13 = i11 != i12 ? 512 : 0;
        if (hVarT1 != null && !hVarT0.equals(hVarT1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iQ0) & i13) != 0 && z10 && this.f13828i0 && (f13793F0 || this.f13829j0)) {
            Object obj = this.f13796C;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.f13796C).getWindow().getDecorView().setLayoutDirection(configurationE0.getLayoutDirection());
                }
                androidx.core.app.b.u((Activity) this.f13796C);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            f1(i12, hVarT1, (i13 & iQ0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f13796C;
            if (obj2 instanceof androidx.appcompat.app.c) {
                if ((i13 & 512) != 0) {
                    ((androidx.appcompat.app.c) obj2).z0(i10);
                }
                if ((i13 & 4) != 0) {
                    ((androidx.appcompat.app.c) this.f13796C).y0(hVar);
                }
            }
        }
        if (hVarT1 != null) {
            U0(t0(this.f13797D.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration e0(Context context, int i10, androidx.core.os.h hVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (hVar != null) {
            T0(configuration2, hVar);
        }
        return configuration2;
    }

    private ViewGroup f0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f13797D.obtainStyledAttributes(p067e.j.f31660y0);
        if (!typedArrayObtainStyledAttributes.hasValue(p067e.j.f31433D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31478M0, false)) {
            I(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31433D0, false)) {
            I(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31438E0, false)) {
            I(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31443F0, false)) {
            I(10);
        }
        this.f13822c0 = typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31665z0, false);
        typedArrayObtainStyledAttributes.recycle();
        m0();
        this.f13798E.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f13797D);
        if (this.f13823d0) {
            viewGroup = this.f13821b0 ? (ViewGroup) layoutInflaterFrom.inflate(p067e.g.f31395o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(p067e.g.f31394n, (ViewGroup) null);
        } else if (this.f13822c0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(p067e.g.f31386f, (ViewGroup) null);
            this.f13820a0 = false;
            this.f13819Z = false;
        } else if (this.f13819Z) {
            TypedValue typedValue = new TypedValue();
            this.f13797D.getTheme().resolveAttribute(p067e.a.f31253f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f13797D, typedValue.resourceId) : this.f13797D).inflate(p067e.g.f31396p, (ViewGroup) null);
            I i10 = (I) viewGroup.findViewById(p067e.f.f31371q);
            this.f13804K = i10;
            i10.setWindowCallback(w0());
            if (this.f13820a0) {
                this.f13804K.h(109);
            }
            if (this.f13817X) {
                this.f13804K.h(2);
            }
            if (this.f13818Y) {
                this.f13804K.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f13819Z + ", windowActionBarOverlay: " + this.f13820a0 + ", android:windowIsFloating: " + this.f13822c0 + ", windowActionModeOverlay: " + this.f13821b0 + ", windowNoTitle: " + this.f13823d0 + " }");
        }
        C1382f0.B0(viewGroup, new b());
        if (this.f13804K == null) {
            this.f13815V = (TextView) viewGroup.findViewById(p067e.f.f31351M);
        }
        o0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(p067e.f.f31356b);
        ViewGroup viewGroup2 = (ViewGroup) this.f13798E.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f13798E.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void f1(int i10, androidx.core.os.h hVar, boolean z10, Configuration configuration) {
        Resources resources = this.f13797D.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (hVar != null) {
            T0(configuration2, hVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.f13833n0;
        if (i11 != 0) {
            this.f13797D.setTheme(i11);
            this.f13797D.getTheme().applyStyle(this.f13833n0, true);
        }
        if (z10 && (this.f13796C instanceof Activity)) {
            c1(configuration2);
        }
    }

    private void h1(View view) {
        view.setBackgroundColor((C1382f0.K(view) & 8192) != 0 ? androidx.core.content.b.c(this.f13797D, p067e.c.f31276b) : androidx.core.content.b.c(this.f13797D, p067e.c.f31275a));
    }

    private void l0() {
        if (this.f13813T) {
            return;
        }
        this.f13814U = f0();
        CharSequence charSequenceV0 = v0();
        if (!TextUtils.isEmpty(charSequenceV0)) {
            I i10 = this.f13804K;
            if (i10 != null) {
                i10.setWindowTitle(charSequenceV0);
            } else if (O0() != null) {
                O0().w(charSequenceV0);
            } else {
                TextView textView = this.f13815V;
                if (textView != null) {
                    textView.setText(charSequenceV0);
                }
            }
        }
        V();
        M0(this.f13814U);
        this.f13813T = true;
        r rVarU0 = u0(0, false);
        if (this.f13830k0) {
            return;
        }
        if (rVarU0 == null || rVarU0.f13878j == null) {
            B0(108);
        }
    }

    private void m0() {
        if (this.f13798E == null) {
            Object obj = this.f13796C;
            if (obj instanceof Activity) {
                W(((Activity) obj).getWindow());
            }
        }
        if (this.f13798E == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration o0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            j.a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & 192;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 192)) {
                configuration3.screenLayout |= i29 & 192;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & 768;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 768)) {
                configuration3.screenLayout |= i33 & 768;
            }
            k.a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            int i44 = configuration.densityDpi;
            int i45 = configuration2.densityDpi;
            if (i44 != i45) {
                configuration3.densityDpi = i45;
            }
        }
        return configuration3;
    }

    private int q0(Context context) {
        if (!this.f13835p0 && (this.f13796C instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f13796C.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f13834o0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f13834o0 = 0;
            }
        }
        this.f13835p0 = true;
        return this.f13834o0;
    }

    private o r0(Context context) {
        if (this.f13837r0 == null) {
            this.f13837r0 = new n(context);
        }
        return this.f13837r0;
    }

    private o s0(Context context) {
        if (this.f13836q0 == null) {
            this.f13836q0 = new p(w.a(context));
        }
        return this.f13836q0;
    }

    private void x0() {
        l0();
        if (this.f13819Z && this.f13801H == null) {
            Object obj = this.f13796C;
            if (obj instanceof Activity) {
                this.f13801H = new x((Activity) this.f13796C, this.f13820a0);
            } else if (obj instanceof Dialog) {
                this.f13801H = new x((Dialog) this.f13796C);
            }
            androidx.appcompat.app.a aVar = this.f13801H;
            if (aVar != null) {
                aVar.r(this.f13841v0);
            }
        }
    }

    private boolean y0(r rVar) {
        View view = rVar.f13877i;
        if (view != null) {
            rVar.f13876h = view;
            return true;
        }
        if (rVar.f13878j == null) {
            return false;
        }
        if (this.f13806M == null) {
            this.f13806M = new s();
        }
        View view2 = (View) rVar.a(this.f13806M);
        rVar.f13876h = view2;
        return view2 != null;
    }

    private boolean z0(r rVar) {
        rVar.d(p0());
        rVar.f13875g = new q(rVar.f13880l);
        rVar.f13871c = 81;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    public void A() {
        if (this.f13796C instanceof Activity) {
            androidx.appcompat.app.f.G(this);
        }
        if (this.f13838s0) {
            this.f13798E.getDecorView().removeCallbacks(this.f13840u0);
        }
        this.f13830k0 = true;
        if (this.f13832m0 != -100) {
            Object obj = this.f13796C;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f13790C0.put(this.f13796C.getClass().getName(), Integer.valueOf(this.f13832m0));
            } else {
                f13790C0.remove(this.f13796C.getClass().getName());
            }
        } else {
            f13790C0.remove(this.f13796C.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f13801H;
        if (aVar != null) {
            aVar.n();
        }
        b0();
    }

    @Override // androidx.appcompat.app.f
    public void B(Bundle bundle) {
        l0();
    }

    @Override // androidx.appcompat.app.f
    public void C() {
        androidx.appcompat.app.a aVarT = t();
        if (aVarT != null) {
            aVarT.u(true);
        }
    }

    public boolean C0() {
        return this.f13812S;
    }

    int D0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return s0(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return r0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    @Override // androidx.appcompat.app.f
    public void E() {
        U(true, false);
    }

    boolean E0() {
        boolean z10 = this.f13827h0;
        this.f13827h0 = false;
        r rVarU0 = u0(0, false);
        if (rVarU0 != null && rVarU0.f13883o) {
            if (!z10) {
                d0(rVarU0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f13807N;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarT = t();
        return aVarT != null && aVarT.h();
    }

    @Override // androidx.appcompat.app.f
    public void F() {
        androidx.appcompat.app.a aVarT = t();
        if (aVarT != null) {
            aVarT.u(false);
        }
    }

    boolean F0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f13827h0 = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            G0(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean H0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarT = t();
        if (aVarT != null && aVarT.o(i10, keyEvent)) {
            return true;
        }
        r rVar = this.f13826g0;
        if (rVar != null && P0(rVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            r rVar2 = this.f13826g0;
            if (rVar2 != null) {
                rVar2.f13882n = true;
            }
            return true;
        }
        if (this.f13826g0 == null) {
            r rVarU0 = u0(0, true);
            Q0(rVarU0, keyEvent);
            boolean zP0 = P0(rVarU0, keyEvent.getKeyCode(), keyEvent, 1);
            rVarU0.f13881m = false;
            if (zP0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean I(int i10) {
        int iS0 = S0(i10);
        if (this.f13823d0 && iS0 == 108) {
            return false;
        }
        if (this.f13819Z && iS0 == 1) {
            this.f13819Z = false;
        }
        if (iS0 == 1) {
            a1();
            this.f13823d0 = true;
            return true;
        }
        if (iS0 == 2) {
            a1();
            this.f13817X = true;
            return true;
        }
        if (iS0 == 5) {
            a1();
            this.f13818Y = true;
            return true;
        }
        if (iS0 == 10) {
            a1();
            this.f13821b0 = true;
            return true;
        }
        if (iS0 == 108) {
            a1();
            this.f13819Z = true;
            return true;
        }
        if (iS0 != 109) {
            return this.f13798E.requestFeature(iS0);
        }
        a1();
        this.f13820a0 = true;
        return true;
    }

    boolean I0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                J0(0, keyEvent);
                return true;
            }
        } else if (E0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void J(int i10) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.f13814U.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f13797D).inflate(i10, viewGroup);
        this.f13799F.c(this.f13798E.getCallback());
    }

    @Override // androidx.appcompat.app.f
    public void K(View view) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.f13814U.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f13799F.c(this.f13798E.getCallback());
    }

    void K0(int i10) {
        androidx.appcompat.app.a aVarT;
        if (i10 != 108 || (aVarT = t()) == null) {
            return;
        }
        aVarT.i(true);
    }

    @Override // androidx.appcompat.app.f
    public void L(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.f13814U.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f13799F.c(this.f13798E.getCallback());
    }

    void L0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a aVarT = t();
            if (aVarT != null) {
                aVarT.i(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            r rVarU0 = u0(i10, true);
            if (rVarU0.f13883o) {
                d0(rVarU0, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    public void N(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.N(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f13794A0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f13795B0) != null) {
            l.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f13795B0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f13796C;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f13794A0 = onBackInvokedDispatcher;
            } else {
                this.f13794A0 = l.a((Activity) this.f13796C);
            }
        } else {
            this.f13794A0 = onBackInvokedDispatcher;
        }
        e1();
    }

    @Override // androidx.appcompat.app.f
    public void O(Toolbar toolbar) {
        if (this.f13796C instanceof Activity) {
            androidx.appcompat.app.a aVarT = t();
            if (aVarT instanceof x) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f13802I = null;
            if (aVarT != null) {
                aVarT.n();
            }
            this.f13801H = null;
            if (toolbar != null) {
                u uVar = new u(toolbar, v0(), this.f13799F);
                this.f13801H = uVar;
                this.f13799F.e(uVar.f13908c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f13799F.e(null);
            }
            v();
        }
    }

    final androidx.appcompat.app.a O0() {
        return this.f13801H;
    }

    @Override // androidx.appcompat.app.f
    public void P(int i10) {
        this.f13833n0 = i10;
    }

    @Override // androidx.appcompat.app.f
    public final void Q(CharSequence charSequence) {
        this.f13803J = charSequence;
        I i10 = this.f13804K;
        if (i10 != null) {
            i10.setWindowTitle(charSequence);
            return;
        }
        if (O0() != null) {
            O0().w(charSequence);
            return;
        }
        TextView textView = this.f13815V;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void T0(Configuration configuration, androidx.core.os.h hVar) {
        j.d(configuration, hVar);
    }

    void U0(androidx.core.os.h hVar) {
        j.c(hVar);
    }

    final boolean V0() {
        ViewGroup viewGroup;
        return this.f13813T && (viewGroup = this.f13814U) != null && viewGroup.isLaidOut();
    }

    androidx.core.os.h X(Context context) {
        androidx.core.os.h hVarS;
        if (Build.VERSION.SDK_INT >= 33 || (hVarS = androidx.appcompat.app.f.s()) == null) {
            return null;
        }
        androidx.core.os.h hVarT0 = t0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.h hVarB = t.b(hVarS, hVarT0);
        return hVarB.e() ? hVarT0 : hVarB;
    }

    boolean X0() {
        if (this.f13794A0 == null) {
            return false;
        }
        r rVarU0 = u0(0, false);
        return (rVarU0 != null && rVarU0.f13883o) || this.f13807N != null;
    }

    public androidx.appcompat.view.b Y0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f13807N;
        if (bVar != null) {
            bVar.c();
        }
        C0185h c0185h = new C0185h(aVar);
        androidx.appcompat.app.a aVarT = t();
        if (aVarT != null) {
            androidx.appcompat.view.b bVarX = aVarT.x(c0185h);
            this.f13807N = bVarX;
            if (bVarX != null && (dVar = this.f13800G) != null) {
                dVar.h(bVarX);
            }
        }
        if (this.f13807N == null) {
            this.f13807N = Z0(c0185h);
        }
        e1();
        return this.f13807N;
    }

    void Z(int i10, r rVar, Menu menu) {
        if (menu == null) {
            if (rVar == null && i10 >= 0) {
                r[] rVarArr = this.f13825f0;
                if (i10 < rVarArr.length) {
                    rVar = rVarArr[i10];
                }
            }
            if (rVar != null) {
                menu = rVar.f13878j;
            }
        }
        if ((rVar == null || rVar.f13883o) && !this.f13830k0) {
            this.f13799F.d(this.f13798E.getCallback(), i10, menu);
        }
    }

    androidx.appcompat.view.b Z0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarQ;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        k0();
        androidx.appcompat.view.b bVar = this.f13807N;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof C0185h)) {
            aVar = new C0185h(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f13800G;
        if (dVar3 == null || this.f13830k0) {
            bVarQ = null;
        } else {
            try {
                bVarQ = dVar3.q(aVar);
            } catch (AbstractMethodError unused) {
                bVarQ = null;
            }
        }
        if (bVarQ != null) {
            this.f13807N = bVarQ;
        } else {
            if (this.f13808O == null) {
                if (this.f13822c0) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f13797D.getTheme();
                    theme.resolveAttribute(p067e.a.f31253f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f13797D.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f13797D, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f13797D;
                    }
                    this.f13808O = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, p067e.a.f31256i);
                    this.f13809P = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f13809P.setContentView(this.f13808O);
                    this.f13809P.setWidth(-1);
                    dVar.getTheme().resolveAttribute(p067e.a.f31249b, typedValue, true);
                    this.f13808O.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f13809P.setHeight(-2);
                    this.f13810Q = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f13814U.findViewById(p067e.f.f31363i);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(p0()));
                        this.f13808O = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f13808O != null) {
                k0();
                this.f13808O.k();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.f13808O.getContext(), this.f13808O, aVar, this.f13809P == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f13808O.h(eVar);
                    this.f13807N = eVar;
                    if (V0()) {
                        this.f13808O.setAlpha(0.0f);
                        C1402p0 c1402p0B = C1382f0.e(this.f13808O).b(1.0f);
                        this.f13811R = c1402p0B;
                        c1402p0B.h(new e());
                    } else {
                        this.f13808O.setAlpha(1.0f);
                        this.f13808O.setVisibility(0);
                        if (this.f13808O.getParent() instanceof View) {
                            C1382f0.k0((View) this.f13808O.getParent());
                        }
                    }
                    if (this.f13809P != null) {
                        this.f13798E.getDecorView().post(this.f13810Q);
                    }
                } else {
                    this.f13807N = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f13807N;
        if (bVar2 != null && (dVar2 = this.f13800G) != null) {
            dVar2.h(bVar2);
        }
        e1();
        return this.f13807N;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        r rVarN0;
        Window.Callback callbackW0 = w0();
        if (callbackW0 == null || this.f13830k0 || (rVarN0 = n0(eVar.F())) == null) {
            return false;
        }
        return callbackW0.onMenuItemSelected(rVarN0.f13869a, menuItem);
    }

    void a0(androidx.appcompat.view.menu.e eVar) {
        if (this.f13824e0) {
            return;
        }
        this.f13824e0 = true;
        this.f13804K.i();
        Window.Callback callbackW0 = w0();
        if (callbackW0 != null && !this.f13830k0) {
            callbackW0.onPanelClosed(108, eVar);
        }
        this.f13824e0 = false;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        R0(true);
    }

    void c0(int i10) {
        d0(u0(i10, true), true);
    }

    void d0(r rVar, boolean z10) {
        ViewGroup viewGroup;
        I i10;
        if (z10 && rVar.f13869a == 0 && (i10 = this.f13804K) != null && i10.b()) {
            a0(rVar.f13878j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f13797D.getSystemService("window");
        if (windowManager != null && rVar.f13883o && (viewGroup = rVar.f13875g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                Z(rVar.f13869a, rVar, null);
            }
        }
        rVar.f13881m = false;
        rVar.f13882n = false;
        rVar.f13883o = false;
        rVar.f13876h = null;
        rVar.f13885q = true;
        if (this.f13826g0 == rVar) {
            this.f13826g0 = null;
        }
        if (rVar.f13869a == 0) {
            e1();
        }
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        ((ViewGroup) this.f13814U.findViewById(R.id.content)).addView(view, layoutParams);
        this.f13799F.c(this.f13798E.getCallback());
    }

    void e1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zX0 = X0();
            if (zX0 && this.f13795B0 == null) {
                this.f13795B0 = l.b(this.f13794A0, this);
            } else {
                if (zX0 || (onBackInvokedCallback = this.f13795B0) == null) {
                    return;
                }
                l.c(this.f13794A0, onBackInvokedCallback);
                this.f13795B0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public boolean f() {
        return T(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View g0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        boolean zW0 = false;
        if (this.f13844y0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f13797D.obtainStyledAttributes(p067e.j.f31660y0);
            String string = typedArrayObtainStyledAttributes.getString(p067e.j.f31428C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f13844y0 = new androidx.appcompat.app.q();
            } else {
                try {
                    this.f13844y0 = (androidx.appcompat.app.q) this.f13797D.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f13844y0 = new androidx.appcompat.app.q();
                }
            }
        }
        boolean z11 = f13791D0;
        if (z11) {
            if (this.f13845z0 == null) {
                this.f13845z0 = new androidx.appcompat.app.s();
            }
            if (this.f13845z0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zW0 = W0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zW0 = true;
                }
                z10 = zW0;
            }
        } else {
            z10 = zW0;
        }
        return this.f13844y0.r(view, str, context, attributeSet, z10, z11, true, n0.c());
    }

    final int g1(H0 h10, Rect rect) {
        int iM;
        boolean z10;
        boolean z11;
        if (h10 != null) {
            iM = h10.m();
        } else {
            iM = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f13808O;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13808O.getLayoutParams();
            boolean z12 = true;
            if (this.f13808O.isShown()) {
                if (this.f13842w0 == null) {
                    this.f13842w0 = new Rect();
                    this.f13843x0 = new Rect();
                }
                Rect rect2 = this.f13842w0;
                Rect rect3 = this.f13843x0;
                if (h10 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(h10.k(), h10.m(), h10.l(), h10.j());
                }
                o0.a(this.f13814U, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                H0 h0G = C1382f0.G(this.f13814U);
                int iK = h0G == null ? 0 : h0G.k();
                int iL = h0G == null ? 0 : h0G.l();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f13816W != null) {
                    View view = this.f13816W;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iK || marginLayoutParams2.rightMargin != iL) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iK;
                            marginLayoutParams2.rightMargin = iL;
                            this.f13816W.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f13797D);
                    this.f13816W = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iK;
                    layoutParams.rightMargin = iL;
                    this.f13814U.addView(this.f13816W, -1, layoutParams);
                }
                View view3 = this.f13816W;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    h1(this.f13816W);
                }
                if (!this.f13821b0 && z12) {
                    iM = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f13808O.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f13816W;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iM;
    }

    void h0() {
        androidx.appcompat.view.menu.e eVar;
        I i10 = this.f13804K;
        if (i10 != null) {
            i10.i();
        }
        if (this.f13809P != null) {
            this.f13798E.getDecorView().removeCallbacks(this.f13810Q);
            if (this.f13809P.isShowing()) {
                try {
                    this.f13809P.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f13809P = null;
        }
        k0();
        r rVarU0 = u0(0, false);
        if (rVarU0 == null || (eVar = rVarU0.f13878j) == null) {
            return;
        }
        eVar.close();
    }

    @Override // androidx.appcompat.app.f
    public Context i(Context context) {
        this.f13828i0 = true;
        int iD0 = D0(context, Y());
        if (androidx.appcompat.app.f.w(context)) {
            androidx.appcompat.app.f.S(context);
        }
        androidx.core.os.h hVarX = X(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(e0(context, iD0, hVarX, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(e0(context, iD0, hVarX, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f13793F0) {
            return super.i(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationE0 = e0(context, iD0, hVarX, !configuration2.equals(configuration3) ? o0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, p067e.i.f31415b);
        dVar.a(configurationE0);
        try {
            if (context.getTheme() != null) {
                androidx.core.content.res.h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(dVar);
    }

    boolean i0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f13796C;
        if (((obj instanceof C1418y.a) || (obj instanceof androidx.appcompat.app.p)) && (decorView = this.f13798E.getDecorView()) != null && C1418y.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f13799F.b(this.f13798E.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? F0(keyCode, keyEvent) : I0(keyCode, keyEvent);
    }

    void j0(int i10) {
        r rVarU0;
        r rVarU1 = u0(i10, true);
        if (rVarU1.f13878j != null) {
            Bundle bundle = new Bundle();
            rVarU1.f13878j.U(bundle);
            if (bundle.size() > 0) {
                rVarU1.f13887s = bundle;
            }
            rVarU1.f13878j.i0();
            rVarU1.f13878j.clear();
        }
        rVarU1.f13886r = true;
        rVarU1.f13885q = true;
        if ((i10 != 108 && i10 != 0) || this.f13804K == null || (rVarU0 = u0(0, false)) == null) {
            return;
        }
        rVarU0.f13881m = false;
        Q0(rVarU0, null);
    }

    void k0() {
        C1402p0 c1402p0 = this.f13811R;
        if (c1402p0 != null) {
            c1402p0.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public <T extends View> T l(int i10) {
        l0();
        return (T) this.f13798E.findViewById(i10);
    }

    @Override // androidx.appcompat.app.f
    public Context n() {
        return this.f13797D;
    }

    r n0(Menu menu) {
        r[] rVarArr = this.f13825f0;
        int length = rVarArr != null ? rVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            r rVar = rVarArr[i10];
            if (rVar != null && rVar.f13878j == menu) {
                return rVar;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return g0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public int p() {
        return this.f13832m0;
    }

    final Context p0() {
        androidx.appcompat.app.a aVarT = t();
        Context contextK = aVarT != null ? aVarT.k() : null;
        return contextK == null ? this.f13797D : contextK;
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater r() {
        if (this.f13802I == null) {
            x0();
            androidx.appcompat.app.a aVar = this.f13801H;
            this.f13802I = new androidx.appcompat.view.g(aVar != null ? aVar.k() : this.f13797D);
        }
        return this.f13802I;
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a t() {
        x0();
        return this.f13801H;
    }

    androidx.core.os.h t0(Configuration configuration) {
        return j.b(configuration);
    }

    @Override // androidx.appcompat.app.f
    public void u() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f13797D);
        if (layoutInflaterFrom.getFactory() == null) {
            C1420z.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof h) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    protected r u0(int i10, boolean z10) {
        r[] rVarArr = this.f13825f0;
        if (rVarArr == null || rVarArr.length <= i10) {
            r[] rVarArr2 = new r[i10 + 1];
            if (rVarArr != null) {
                System.arraycopy(rVarArr, 0, rVarArr2, 0, rVarArr.length);
            }
            this.f13825f0 = rVarArr2;
            rVarArr = rVarArr2;
        }
        r rVar = rVarArr[i10];
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(i10);
        rVarArr[i10] = rVar2;
        return rVar2;
    }

    @Override // androidx.appcompat.app.f
    public void v() {
        if (O0() == null || t().l()) {
            return;
        }
        B0(0);
    }

    final CharSequence v0() {
        Object obj = this.f13796C;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f13803J;
    }

    final Window.Callback w0() {
        return this.f13798E.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void y(Configuration configuration) {
        androidx.appcompat.app.a aVarT;
        if (this.f13819Z && this.f13813T && (aVarT = t()) != null) {
            aVarT.m(configuration);
        }
        C1356k.b().g(this.f13797D);
        this.f13831l0 = new Configuration(this.f13797D.getResources().getConfiguration());
        U(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void z(Bundle bundle) {
        String strC;
        this.f13828i0 = true;
        T(false);
        m0();
        Object obj = this.f13796C;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.k.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarO0 = O0();
                if (aVarO0 == null) {
                    this.f13841v0 = true;
                } else {
                    aVarO0.r(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f13831l0 = new Configuration(this.f13797D.getResources().getConfiguration());
        this.f13829j0 = true;
    }

    h(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private h(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        p145j0.k<String, Integer> kVar;
        Integer num;
        androidx.appcompat.app.c cVarB1;
        this.f13811R = null;
        this.f13812S = true;
        this.f13832m0 = -100;
        this.f13840u0 = new a();
        this.f13797D = context;
        this.f13800G = dVar;
        this.f13796C = obj;
        if (this.f13832m0 == -100 && (obj instanceof Dialog) && (cVarB1 = b1()) != null) {
            this.f13832m0 = cVarB1.t0().p();
        }
        if (this.f13832m0 == -100 && (num = (kVar = f13790C0).get(obj.getClass().getName())) != null) {
            this.f13832m0 = num.intValue();
            kVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            W(window);
        }
        C1356k.h();
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            h.this.h0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.f
    public void D(Bundle bundle) {
    }

    void M0(ViewGroup viewGroup) {
    }
}
