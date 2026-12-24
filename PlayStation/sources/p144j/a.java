package p144j;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC1373b;
import p280s0.b;

/* JADX INFO: compiled from: ActionMenuItem.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f37396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f37397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f37398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f37399g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f37401i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f37403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f37404l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f37405m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f37406n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f37407o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f37400h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37402j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f37408p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f37409q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f37410r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f37411s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f37412t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f37404l = context;
        this.f37393a = i11;
        this.f37394b = i10;
        this.f37395c = i13;
        this.f37396d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f37403k;
        if (drawable != null) {
            if (this.f37410r || this.f37411s) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(drawable);
                this.f37403k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f37403k = drawableMutate;
                if (this.f37410r) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f37408p);
                }
                if (this.f37411s) {
                    androidx.core.graphics.drawable.a.p(this.f37403k, this.f37409q);
                }
            }
        }
    }

    @Override // p280s0.b
    public b a(AbstractC1373b abstractC1373b) {
        throw new UnsupportedOperationException();
    }

    @Override // p280s0.b
    public AbstractC1373b b() {
        return null;
    }

    @Override // p280s0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p280s0.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p280s0.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p280s0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p280s0.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p280s0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p280s0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f37402j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f37401i;
    }

    @Override // p280s0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f37406n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f37394b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f37403k;
    }

    @Override // p280s0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f37408p;
    }

    @Override // p280s0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f37409q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f37398f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f37393a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p280s0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f37400h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f37399g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f37395c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f37396d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f37397e;
        return charSequence != null ? charSequence : this.f37396d;
    }

    @Override // p280s0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f37407o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p280s0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f37412t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f37412t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f37412t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f37412t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f37401i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f37412t = (z10 ? 1 : 0) | (this.f37412t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f37412t = (z10 ? 2 : 0) | (this.f37412t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f37412t = (z10 ? 16 : 0) | (this.f37412t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f37403k = drawable;
        c();
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f37408p = colorStateList;
        this.f37410r = true;
        c();
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f37409q = mode;
        this.f37411s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f37398f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f37399g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f37405m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f37399g = c10;
        this.f37401i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f37396d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f37397e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f37412t = (this.f37412t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f37401i = Character.toLowerCase(c10);
        this.f37402j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public b setContentDescription(CharSequence charSequence) {
        this.f37406n = charSequence;
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f37399g = c10;
        this.f37400h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f37396d = this.f37404l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public b setTooltipText(CharSequence charSequence) {
        this.f37407o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f37403k = androidx.core.content.b.e(this.f37404l, i10);
        c();
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f37399g = c10;
        this.f37400h = KeyEvent.normalizeMetaState(i10);
        this.f37401i = Character.toLowerCase(c11);
        this.f37402j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // p280s0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
