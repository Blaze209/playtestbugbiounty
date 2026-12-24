package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC1373b;

/* JADX INFO: compiled from: MenuItemImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p280s0.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private View f14172A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC1373b f14173B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f14174C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f14176E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f14181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f14182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f14183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f14184h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f14186j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f14188l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f14190n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f14191o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f14192p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f14193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f14194r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f14195s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f14202z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14185i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14187k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f14189m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f14196t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f14197u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f14198v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14199w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14200x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14201y = 16;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f14175D = false;

    /* JADX INFO: compiled from: MenuItemImpl.java */
    class a implements AbstractC1373b.InterfaceC0210b {
        a() {
        }

        @Override // androidx.core.view.AbstractC1373b.InterfaceC0210b
        public void onActionProviderVisibilityChanged(boolean z10) {
            g gVar = g.this;
            gVar.f14190n.M(gVar);
        }
    }

    g(e eVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f14190n = eVar;
        this.f14177a = i11;
        this.f14178b = i10;
        this.f14179c = i12;
        this.f14180d = i13;
        this.f14181e = charSequence;
        this.f14202z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f14200x && (this.f14198v || this.f14199w)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (this.f14198v) {
                androidx.core.graphics.drawable.a.o(drawable, this.f14196t);
            }
            if (this.f14199w) {
                androidx.core.graphics.drawable.a.p(drawable, this.f14197u);
            }
            this.f14200x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f14190n.K() && g() != 0;
    }

    public boolean B() {
        return (this.f14202z & 4) == 4;
    }

    @Override // p280s0.b
    public p280s0.b a(AbstractC1373b abstractC1373b) {
        AbstractC1373b abstractC1373b2 = this.f14173B;
        if (abstractC1373b2 != null) {
            abstractC1373b2.h();
        }
        this.f14172A = null;
        this.f14173B = abstractC1373b;
        this.f14190n.N(true);
        AbstractC1373b abstractC1373b3 = this.f14173B;
        if (abstractC1373b3 != null) {
            abstractC1373b3.j(new a());
        }
        return this;
    }

    @Override // p280s0.b
    public AbstractC1373b b() {
        return this.f14173B;
    }

    public void c() {
        this.f14190n.L(this);
    }

    @Override // p280s0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f14202z & 8) == 0) {
            return false;
        }
        if (this.f14172A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f14174C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f14190n.f(this);
        }
        return false;
    }

    @Override // p280s0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f14174C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f14190n.m(this);
        }
        return false;
    }

    public int f() {
        return this.f14180d;
    }

    char g() {
        return this.f14190n.J() ? this.f14186j : this.f14184h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p280s0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f14172A;
        if (view != null) {
            return view;
        }
        AbstractC1373b abstractC1373b = this.f14173B;
        if (abstractC1373b == null) {
            return null;
        }
        View viewD = abstractC1373b.d(this);
        this.f14172A = viewD;
        return viewD;
    }

    @Override // p280s0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f14187k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f14186j;
    }

    @Override // p280s0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f14194r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f14178b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f14188l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f14189m == 0) {
            return null;
        }
        Drawable drawableB = p083f.a.b(this.f14190n.w(), this.f14189m);
        this.f14189m = 0;
        this.f14188l = drawableB;
        return e(drawableB);
    }

    @Override // p280s0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f14196t;
    }

    @Override // p280s0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f14197u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f14183g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f14177a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f14176E;
    }

    @Override // p280s0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f14185i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f14184h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f14179c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f14191o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f14181e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f14182f;
        return charSequence != null ? charSequence : this.f14181e;
    }

    @Override // p280s0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f14195s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f14190n.w().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f14190n.w()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(p067e.h.f31412m));
        }
        int i10 = this.f14190n.J() ? this.f14187k : this.f14185i;
        d(sb2, i10, 65536, resources.getString(p067e.h.f31408i));
        d(sb2, i10, 4096, resources.getString(p067e.h.f31404e));
        d(sb2, i10, 2, resources.getString(p067e.h.f31403d));
        d(sb2, i10, 1, resources.getString(p067e.h.f31409j));
        d(sb2, i10, 4, resources.getString(p067e.h.f31411l));
        d(sb2, i10, 8, resources.getString(p067e.h.f31407h));
        if (cG == '\b') {
            sb2.append(resources.getString(p067e.h.f31405f));
        } else if (cG == '\n') {
            sb2.append(resources.getString(p067e.h.f31406g));
        } else if (cG != ' ') {
            sb2.append(cG);
        } else {
            sb2.append(resources.getString(p067e.h.f31410k));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f14191o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // p280s0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f14175D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f14201y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f14201y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f14201y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1373b abstractC1373b = this.f14173B;
        if (abstractC1373b == null || !abstractC1373b.g()) {
            return (this.f14201y & 8) == 0;
        }
        return (this.f14201y & 8) == 0 && this.f14173B.b();
    }

    public boolean j() {
        AbstractC1373b abstractC1373b;
        if ((this.f14202z & 8) == 0) {
            return false;
        }
        if (this.f14172A == null && (abstractC1373b = this.f14173B) != null) {
            this.f14172A = abstractC1373b.d(this);
        }
        return this.f14172A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f14193q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f14190n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f14192p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f14183g != null) {
            try {
                this.f14190n.w().startActivity(this.f14183g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC1373b abstractC1373b = this.f14173B;
        return abstractC1373b != null && abstractC1373b.e();
    }

    public boolean l() {
        return (this.f14201y & 32) == 32;
    }

    public boolean m() {
        return (this.f14201y & 4) != 0;
    }

    public boolean n() {
        return (this.f14202z & 1) == 1;
    }

    public boolean o() {
        return (this.f14202z & 2) == 2;
    }

    @Override // p280s0.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public p280s0.b setActionView(int i10) {
        Context contextW = this.f14190n.w();
        setActionView(LayoutInflater.from(contextW).inflate(i10, (ViewGroup) new LinearLayout(contextW), false));
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public p280s0.b setActionView(View view) {
        int i10;
        this.f14172A = view;
        this.f14173B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f14177a) > 0) {
            view.setId(i10);
        }
        this.f14190n.L(this);
        return this;
    }

    public void r(boolean z10) {
        this.f14175D = z10;
        this.f14190n.N(false);
    }

    void s(boolean z10) {
        int i10 = this.f14201y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f14201y = i11;
        if (i10 != i11) {
            this.f14190n.N(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f14186j == c10) {
            return this;
        }
        this.f14186j = Character.toLowerCase(c10);
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f14201y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f14201y = i11;
        if (i10 != i11) {
            this.f14190n.N(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f14201y & 4) != 0) {
            this.f14190n.Y(this);
        } else {
            s(z10);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f14201y |= 16;
        } else {
            this.f14201y &= -17;
        }
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f14189m = 0;
        this.f14188l = drawable;
        this.f14200x = true;
        this.f14190n.N(false);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f14196t = colorStateList;
        this.f14198v = true;
        this.f14200x = true;
        this.f14190n.N(false);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f14197u = mode;
        this.f14199w = true;
        this.f14200x = true;
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f14183g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f14184h == c10) {
            return this;
        }
        this.f14184h = c10;
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f14174C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f14193q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f14184h = c10;
        this.f14186j = Character.toLowerCase(c11);
        this.f14190n.N(false);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f14202z = i10;
        this.f14190n.L(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f14181e = charSequence;
        this.f14190n.N(false);
        m mVar = this.f14191o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f14182f = charSequence;
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f14190n.M(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f14201y = (z10 ? 4 : 0) | (this.f14201y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f14181e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f14201y |= 32;
        } else {
            this.f14201y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f14176E = contextMenuInfo;
    }

    @Override // p280s0.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public p280s0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(m mVar) {
        this.f14191o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f14201y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f14201y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f14190n.C();
    }

    @Override // android.view.MenuItem
    public p280s0.b setContentDescription(CharSequence charSequence) {
        this.f14194r = charSequence;
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public p280s0.b setTooltipText(CharSequence charSequence) {
        this.f14195s = charSequence;
        this.f14190n.N(false);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f14186j == c10 && this.f14187k == i10) {
            return this;
        }
        this.f14186j = Character.toLowerCase(c10);
        this.f14187k = KeyEvent.normalizeMetaState(i10);
        this.f14190n.N(false);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f14184h == c10 && this.f14185i == i10) {
            return this;
        }
        this.f14184h = c10;
        this.f14185i = KeyEvent.normalizeMetaState(i10);
        this.f14190n.N(false);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f14184h = c10;
        this.f14185i = KeyEvent.normalizeMetaState(i10);
        this.f14186j = Character.toLowerCase(c11);
        this.f14187k = KeyEvent.normalizeMetaState(i11);
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f14188l = null;
        this.f14189m = i10;
        this.f14200x = true;
        this.f14190n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f14190n.w().getString(i10));
    }
}
