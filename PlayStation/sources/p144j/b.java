package p144j;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p145j0.k;
import p280s0.c;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f37413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k<p280s0.b, MenuItem> f37414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k<c, SubMenu> f37415c;

    b(Context context) {
        this.f37413a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof p280s0.b)) {
            return menuItem;
        }
        p280s0.b bVar = (p280s0.b) menuItem;
        if (this.f37414b == null) {
            this.f37414b = new k<>();
        }
        MenuItem menuItem2 = this.f37414b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f37413a, bVar);
        this.f37414b.put(bVar, cVar);
        return cVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof c)) {
            return subMenu;
        }
        c cVar = (c) subMenu;
        if (this.f37415c == null) {
            this.f37415c = new k<>();
        }
        SubMenu subMenu2 = this.f37415c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        f fVar = new f(this.f37413a, cVar);
        this.f37415c.put(cVar, fVar);
        return fVar;
    }

    final void e() {
        k<p280s0.b, MenuItem> kVar = this.f37414b;
        if (kVar != null) {
            kVar.clear();
        }
        k<c, SubMenu> kVar2 = this.f37415c;
        if (kVar2 != null) {
            kVar2.clear();
        }
    }

    final void f(int i10) {
        if (this.f37414b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f37414b.getSize()) {
            if (this.f37414b.g(i11).getGroupId() == i10) {
                this.f37414b.i(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f37414b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f37414b.getSize(); i11++) {
            if (this.f37414b.g(i11).getItemId() == i10) {
                this.f37414b.i(i11);
                return;
            }
        }
    }
}
