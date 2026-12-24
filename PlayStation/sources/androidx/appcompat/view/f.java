package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import p145j0.k;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f13987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f13988b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f13989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f13990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f13991c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k<Menu, Menu> f13992d = new k<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f13990b = context;
            this.f13989a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f13992d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            p144j.d dVar = new p144j.d(this.f13990b, (p280s0.a) menu);
            this.f13992d.put(menu, dVar);
            return dVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f13989a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f13989a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f13989a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.f13989a.onActionItemClicked(e(bVar), new p144j.c(this.f13990b, (p280s0.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.f13991c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = this.f13991c.get(i10);
                if (fVar != null && fVar.f13988b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f13990b, bVar);
            this.f13991c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f13987a = context;
        this.f13988b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f13988b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f13988b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new p144j.d(this.f13987a, (p280s0.a) this.f13988b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f13988b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f13988b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f13988b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f13988b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f13988b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f13988b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f13988b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f13988b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f13988b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f13988b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f13988b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f13988b.s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f13988b.n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f13988b.q(i10);
    }
}
