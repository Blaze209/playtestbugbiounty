package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f14076A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected k f14077B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f14078C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Context f14079q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected Context f14080u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected e f14081v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected LayoutInflater f14082w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected LayoutInflater f14083x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private j.a f14084y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f14085z;

    public a(Context context, int i10, int i11) {
        this.f14079q = context;
        this.f14082w = LayoutInflater.from(context);
        this.f14085z = i10;
        this.f14076A = i11;
    }

    protected void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f14077B).addView(view, i10);
    }

    public abstract void b(g gVar, k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        j.a aVar = this.f14084y;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void d(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f14077B;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f14081v;
        int i10 = 0;
        if (eVar != null) {
            eVar.t();
            ArrayList<g> arrayListG = this.f14081v.G();
            int size = arrayListG.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                g gVar = arrayListG.get(i12);
                if (s(i11, gVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewP = p(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewP.setPressed(false);
                        viewP.jumpDrawablesToCurrentState();
                    }
                    if (viewP != childAt) {
                        a(viewP, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!n(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.f14078C;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f14084y = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        this.f14080u = context;
        this.f14083x = LayoutInflater.from(context);
        this.f14081v = eVar;
    }

    public k.a k(ViewGroup viewGroup) {
        return (k.a) this.f14082w.inflate(this.f14076A, viewGroup, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        j.a aVar = this.f14084y;
        e eVar = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            eVar = this.f14081v;
        }
        return aVar.d(eVar);
    }

    protected boolean n(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public j.a o() {
        return this.f14084y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View p(g gVar, View view, ViewGroup viewGroup) {
        k.a aVarK = view instanceof k.a ? (k.a) view : k(viewGroup);
        b(gVar, aVarK);
        return (View) aVarK;
    }

    public k q(ViewGroup viewGroup) {
        if (this.f14077B == null) {
            k kVar = (k) this.f14082w.inflate(this.f14085z, viewGroup, false);
            this.f14077B = kVar;
            kVar.b(this.f14081v);
            d(true);
        }
        return this.f14077B;
    }

    public void r(int i10) {
        this.f14078C = i10;
    }

    public abstract boolean s(int i10, g gVar);
}
