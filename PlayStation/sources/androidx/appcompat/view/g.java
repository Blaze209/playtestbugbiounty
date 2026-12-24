package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.O;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1373b;
import androidx.core.view.D;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p067e.j;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f13993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f13994f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f13995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f13996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f13997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f13998d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f13999c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f14000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f14001b;

        public a(Object obj, String str) {
            this.f14000a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f14001b = cls.getMethod(str, f13999c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f14001b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f14001b.invoke(this.f14000a, menuItem)).booleanValue();
                }
                this.f14001b.invoke(this.f14000a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        AbstractC1373b f14002A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private CharSequence f14003B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private CharSequence f14004C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private ColorStateList f14005D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f14006E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f14008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f14014g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f14015h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f14016i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f14017j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f14018k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f14019l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f14020m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f14021n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f14022o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f14023p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f14024q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f14025r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f14026s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f14027t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f14028u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f14029v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f14030w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f14031x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f14032y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f14033z;

        public b(Menu menu) {
            this.f14008a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f13997c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f14026s).setVisible(this.f14027t).setEnabled(this.f14028u).setCheckable(this.f14025r >= 1).setTitleCondensed(this.f14019l).setIcon(this.f14020m);
            int i10 = this.f14029v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f14033z != null) {
                if (g.this.f13997c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f14033z));
            }
            if (this.f14025r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof p144j.c) {
                    ((p144j.c) menuItem).h(true);
                }
            }
            String str = this.f14031x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f13993e, g.this.f13995a));
                z10 = true;
            }
            int i11 = this.f14030w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC1373b abstractC1373b = this.f14002A;
            if (abstractC1373b != null) {
                D.a(menuItem, abstractC1373b);
            }
            D.c(menuItem, this.f14003B);
            D.g(menuItem, this.f14004C);
            D.b(menuItem, this.f14021n, this.f14022o);
            D.f(menuItem, this.f14023p, this.f14024q);
            PorterDuff.Mode mode = this.f14006E;
            if (mode != null) {
                D.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f14005D;
            if (colorStateList != null) {
                D.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f14015h = true;
            i(this.f14008a.add(this.f14009b, this.f14016i, this.f14017j, this.f14018k));
        }

        public SubMenu b() {
            this.f14015h = true;
            SubMenu subMenuAddSubMenu = this.f14008a.addSubMenu(this.f14009b, this.f14016i, this.f14017j, this.f14018k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f14015h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f13997c.obtainStyledAttributes(attributeSet, j.f31611o1);
            this.f14009b = typedArrayObtainStyledAttributes.getResourceId(j.f31621q1, 0);
            this.f14010c = typedArrayObtainStyledAttributes.getInt(j.f31631s1, 0);
            this.f14011d = typedArrayObtainStyledAttributes.getInt(j.f31636t1, 0);
            this.f14012e = typedArrayObtainStyledAttributes.getInt(j.f31641u1, 0);
            this.f14013f = typedArrayObtainStyledAttributes.getBoolean(j.f31626r1, true);
            this.f14014g = typedArrayObtainStyledAttributes.getBoolean(j.f31616p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            h0 h0VarU = h0.u(g.this.f13997c, attributeSet, j.f31646v1);
            this.f14016i = h0VarU.n(j.f31661y1, 0);
            this.f14017j = (h0VarU.k(j.f31424B1, this.f14010c) & (-65536)) | (h0VarU.k(j.f31429C1, this.f14011d) & 65535);
            this.f14018k = h0VarU.p(j.f31434D1);
            this.f14019l = h0VarU.p(j.f31439E1);
            this.f14020m = h0VarU.n(j.f31651w1, 0);
            this.f14021n = c(h0VarU.o(j.f31444F1));
            this.f14022o = h0VarU.k(j.f31479M1, 4096);
            this.f14023p = c(h0VarU.o(j.f31449G1));
            this.f14024q = h0VarU.k(j.f31499Q1, 4096);
            if (h0VarU.s(j.f31454H1)) {
                this.f14025r = h0VarU.a(j.f31454H1, false) ? 1 : 0;
            } else {
                this.f14025r = this.f14012e;
            }
            this.f14026s = h0VarU.a(j.f31666z1, false);
            this.f14027t = h0VarU.a(j.f31419A1, this.f14013f);
            this.f14028u = h0VarU.a(j.f31656x1, this.f14014g);
            this.f14029v = h0VarU.k(j.f31504R1, -1);
            this.f14033z = h0VarU.o(j.f31459I1);
            this.f14030w = h0VarU.n(j.f31464J1, 0);
            this.f14031x = h0VarU.o(j.f31474L1);
            String strO = h0VarU.o(j.f31469K1);
            this.f14032y = strO;
            boolean z10 = strO != null;
            if (z10 && this.f14030w == 0 && this.f14031x == null) {
                this.f14002A = (AbstractC1373b) e(strO, g.f13994f, g.this.f13996b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f14002A = null;
            }
            this.f14003B = h0VarU.p(j.f31484N1);
            this.f14004C = h0VarU.p(j.f31509S1);
            if (h0VarU.s(j.f31494P1)) {
                this.f14006E = O.e(h0VarU.k(j.f31494P1, -1), this.f14006E);
            } else {
                this.f14006E = null;
            }
            if (h0VarU.s(j.f31489O1)) {
                this.f14005D = h0VarU.c(j.f31489O1);
            } else {
                this.f14005D = null;
            }
            h0VarU.x();
            this.f14015h = false;
        }

        public void h() {
            this.f14009b = 0;
            this.f14010c = 0;
            this.f14011d = 0;
            this.f14012e = 0;
            this.f14013f = true;
            this.f14014g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f13993e = clsArr;
        f13994f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f13997c = context;
        Object[] objArr = {context};
        this.f13995a = objArr;
        this.f13996b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC1373b abstractC1373b = bVar.f14002A;
                            if (abstractC1373b == null || !abstractC1373b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f13998d == null) {
            this.f13998d = a(this.f13997c);
        }
        return this.f13998d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof p280s0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f13997c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.H()) {
                        eVar.i0();
                        z10 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((androidx.appcompat.view.menu.e) menu).h0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((androidx.appcompat.view.menu.e) menu).h0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
