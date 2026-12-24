package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC1373b;
import androidx.core.view.C1390j0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements p280s0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f14141A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f14143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f14146e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f14154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f14155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f14156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f14157p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g f14165x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14167z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14153l = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14158q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14159r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f14160s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f14161t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f14162u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<g> f14163v = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<j>> f14164w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f14166y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<g> f14147f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<g> f14148g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14149h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<g> f14150i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<g> f14151j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14152k = true;

    /* JADX INFO: compiled from: MenuBuilder.java */
    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    /* JADX INFO: compiled from: MenuBuilder.java */
    public interface b {
        boolean a(g gVar);
    }

    public e(Context context) {
        this.f14142a = context;
        this.f14143b = context.getResources();
        g0(true);
    }

    private static int D(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = f14141A;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void Q(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f14147f.size()) {
            return;
        }
        this.f14147f.remove(i10);
        if (z10) {
            N(true);
        }
    }

    private void b0(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesE = E();
        if (view != null) {
            this.f14157p = view;
            this.f14155n = null;
            this.f14156o = null;
        } else {
            if (i10 > 0) {
                this.f14155n = resourcesE.getText(i10);
            } else if (charSequence != null) {
                this.f14155n = charSequence;
            }
            if (i11 > 0) {
                this.f14156o = androidx.core.content.b.e(w(), i11);
            } else if (drawable != null) {
                this.f14156o = drawable;
            }
            this.f14157p = null;
        }
        N(false);
    }

    private g g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new g(this, i10, i11, i12, i13, charSequence, i14);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    private void g0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f14143b.getConfiguration().keyboard != 1 && C1390j0.j(ViewConfiguration.get(this.f14142a), this.f14142a);
        }
        this.f14145d = z11;
    }

    private void i(boolean z10) {
        if (this.f14164w.isEmpty()) {
            return;
        }
        i0();
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.f14164w.remove(weakReference);
            } else {
                jVar.d(z10);
            }
        }
        h0();
    }

    private void j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f14164w.isEmpty()) {
            return;
        }
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.f14164w.remove(weakReference);
            } else {
                int id2 = jVar.getId();
                if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                    jVar.j(parcelable);
                }
            }
        }
    }

    private void k(Bundle bundle) {
        Parcelable parcelableM;
        if (this.f14164w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.f14164w.remove(weakReference);
            } else {
                int id2 = jVar.getId();
                if (id2 > 0 && (parcelableM = jVar.m()) != null) {
                    sparseArray.put(id2, parcelableM);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    private boolean l(m mVar, j jVar) {
        if (this.f14164w.isEmpty()) {
            return false;
        }
        boolean zL = jVar != null ? jVar.l(mVar) : false;
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar2 = weakReference.get();
            if (jVar2 == null) {
                this.f14164w.remove(weakReference);
            } else if (!zL) {
                zL = jVar2.l(mVar);
            }
        }
        return zL;
    }

    private static int p(ArrayList<g> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    public View A() {
        return this.f14157p;
    }

    public ArrayList<g> B() {
        t();
        return this.f14151j;
    }

    boolean C() {
        return this.f14161t;
    }

    Resources E() {
        return this.f14143b;
    }

    public ArrayList<g> G() {
        if (!this.f14149h) {
            return this.f14148g;
        }
        this.f14148g.clear();
        int size = this.f14147f.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = this.f14147f.get(i10);
            if (gVar.isVisible()) {
                this.f14148g.add(gVar);
            }
        }
        this.f14149h = false;
        this.f14152k = true;
        return this.f14148g;
    }

    public boolean H() {
        return !this.f14158q;
    }

    public boolean I() {
        return this.f14166y;
    }

    boolean J() {
        return this.f14144c;
    }

    public boolean K() {
        return this.f14145d;
    }

    void L(g gVar) {
        this.f14152k = true;
        N(true);
    }

    void M(g gVar) {
        this.f14149h = true;
        N(true);
    }

    public void N(boolean z10) {
        if (this.f14158q) {
            this.f14159r = true;
            if (z10) {
                this.f14160s = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f14149h = true;
            this.f14152k = true;
        }
        i(z10);
    }

    public boolean O(MenuItem menuItem, int i10) {
        return P(menuItem, null, i10);
    }

    public boolean P(MenuItem menuItem, j jVar, int i10) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean zK = gVar.k();
        AbstractC1373b abstractC1373bB = gVar.b();
        boolean z10 = abstractC1373bB != null && abstractC1373bB.a();
        if (gVar.j()) {
            zK |= gVar.expandActionView();
            if (zK) {
                e(true);
            }
        } else if (gVar.hasSubMenu() || z10) {
            if ((i10 & 4) == 0) {
                e(false);
            }
            if (!gVar.hasSubMenu()) {
                gVar.x(new m(w(), this, gVar));
            }
            m mVar = (m) gVar.getSubMenu();
            if (z10) {
                abstractC1373bB.f(mVar);
            }
            zK |= l(mVar, jVar);
            if (!zK) {
                e(true);
            }
        } else if ((i10 & 1) == 0) {
            e(true);
        }
        return zK;
    }

    public void R(j jVar) {
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar2 = weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f14164w.remove(weakReference);
            }
        }
    }

    public void S(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(v());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).S(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void T(Bundle bundle) {
        j(bundle);
    }

    public void U(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).U(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(v(), sparseArray);
        }
    }

    public void V(Bundle bundle) {
        k(bundle);
    }

    public void W(a aVar) {
        this.f14146e = aVar;
    }

    public e X(int i10) {
        this.f14153l = i10;
        return this;
    }

    void Y(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f14147f.size();
        i0();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = this.f14147f.get(i10);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        h0();
    }

    protected e Z(int i10) {
        b0(0, null, i10, null, null);
        return this;
    }

    protected MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int iD = D(i12);
        g gVarG = g(i10, i11, i12, iD, charSequence, this.f14153l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f14154m;
        if (contextMenuInfo != null) {
            gVarG.v(contextMenuInfo);
        }
        ArrayList<g> arrayList = this.f14147f;
        arrayList.add(p(arrayList, iD), gVarG);
        N(true);
        return gVarG;
    }

    protected e a0(Drawable drawable) {
        b0(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f14142a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.f14142a);
    }

    public void c(j jVar, Context context) {
        this.f14164w.add(new WeakReference<>(jVar));
        jVar.i(context, this);
        this.f14152k = true;
    }

    protected e c0(int i10) {
        b0(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f14165x;
        if (gVar != null) {
            f(gVar);
        }
        this.f14147f.clear();
        N(true);
    }

    public void clearHeader() {
        this.f14156o = null;
        this.f14155n = null;
        this.f14157p = null;
        N(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f14146e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    protected e d0(CharSequence charSequence) {
        b0(0, charSequence, 0, null, null);
        return this;
    }

    public final void e(boolean z10) {
        if (this.f14162u) {
            return;
        }
        this.f14162u = true;
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.f14164w.remove(weakReference);
            } else {
                jVar.c(this, z10);
            }
        }
        this.f14162u = false;
    }

    protected e e0(View view) {
        b0(0, null, 0, null, view);
        return this;
    }

    public boolean f(g gVar) {
        boolean zF = false;
        if (!this.f14164w.isEmpty() && this.f14165x == gVar) {
            i0();
            for (WeakReference<j> weakReference : this.f14164w) {
                j jVar = weakReference.get();
                if (jVar != null) {
                    zF = jVar.f(this, gVar);
                    if (zF) {
                        break;
                    }
                } else {
                    this.f14164w.remove(weakReference);
                }
            }
            h0();
            if (zF) {
                this.f14165x = null;
            }
        }
        return zF;
    }

    public void f0(boolean z10) {
        this.f14167z = z10;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f14147f.get(i11);
            if (gVar.getItemId() == i10) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f14147f.get(i10);
    }

    boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.f14146e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    public void h0() {
        this.f14158q = false;
        if (this.f14159r) {
            this.f14159r = false;
            N(this.f14160s);
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f14167z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f14147f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i0() {
        if (this.f14158q) {
            return;
        }
        this.f14158q = true;
        this.f14159r = false;
        this.f14160s = false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return r(i10, keyEvent) != null;
    }

    public boolean m(g gVar) {
        boolean zG = false;
        if (this.f14164w.isEmpty()) {
            return false;
        }
        i0();
        for (WeakReference<j> weakReference : this.f14164w) {
            j jVar = weakReference.get();
            if (jVar != null) {
                zG = jVar.g(this, gVar);
                if (zG) {
                    break;
                }
            } else {
                this.f14164w.remove(weakReference);
            }
        }
        h0();
        if (zG) {
            this.f14165x = gVar;
        }
        return zG;
    }

    public int n(int i10) {
        return o(i10, 0);
    }

    public int o(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f14147f.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return O(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        g gVarR = r(i10, keyEvent);
        boolean zO = gVarR != null ? O(gVarR, i11) : false;
        if ((i11 & 2) != 0) {
            e(true);
        }
        return zO;
    }

    public int q(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f14147f.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    g r(int i10, KeyEvent keyEvent) {
        ArrayList<g> arrayList = this.f14163v;
        arrayList.clear();
        s(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zJ = J();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = arrayList.get(i11);
            char alphabeticShortcut = zJ ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zJ && alphabeticShortcut == '\b' && i10 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iN = n(i10);
        if (iN >= 0) {
            int size = this.f14147f.size() - iN;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f14147f.get(iN).getGroupId() != i10) {
                    break;
                }
                Q(iN, false);
                i11 = i12;
            }
            N(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        Q(q(i10), true);
    }

    void s(List<g> list, int i10, KeyEvent keyEvent) {
        boolean zJ = J();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f14147f.size();
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = this.f14147f.get(i11);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).s(list, i10, keyEvent);
                }
                char alphabeticShortcut = zJ ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zJ ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zJ && alphabeticShortcut == '\b' && i10 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f14147f.size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f14147f.get(i11);
            if (gVar.getGroupId() == i10) {
                gVar.t(z11);
                gVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f14166y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f14147f.size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f14147f.get(i11);
            if (gVar.getGroupId() == i10) {
                gVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f14147f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f14147f.get(i11);
            if (gVar.getGroupId() == i10 && gVar.y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            N(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f14144c = z10;
        N(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f14147f.size();
    }

    public void t() {
        ArrayList<g> arrayListG = G();
        if (this.f14152k) {
            boolean zE = false;
            for (WeakReference<j> weakReference : this.f14164w) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    this.f14164w.remove(weakReference);
                } else {
                    zE |= jVar.e();
                }
            }
            if (zE) {
                this.f14150i.clear();
                this.f14151j.clear();
                int size = arrayListG.size();
                for (int i10 = 0; i10 < size; i10++) {
                    g gVar = arrayListG.get(i10);
                    if (gVar.l()) {
                        this.f14150i.add(gVar);
                    } else {
                        this.f14151j.add(gVar);
                    }
                }
            } else {
                this.f14150i.clear();
                this.f14151j.clear();
                this.f14151j.addAll(G());
            }
            this.f14152k = false;
        }
    }

    public ArrayList<g> u() {
        t();
        return this.f14150i;
    }

    protected String v() {
        return "android:menu:actionviewstates";
    }

    public Context w() {
        return this.f14142a;
    }

    public g x() {
        return this.f14165x;
    }

    public Drawable y() {
        return this.f14156o;
    }

    public CharSequence z() {
        return this.f14155n;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f14143b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f14143b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        g gVar = (g) a(i10, i11, i12, charSequence);
        m mVar = new m(this.f14142a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f14143b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f14143b.getString(i13));
    }

    public e F() {
        return this;
    }
}
