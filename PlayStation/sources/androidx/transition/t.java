package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends AbstractC1698k {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    int f21012h0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    ArrayList<AbstractC1698k> f21010f0 = new ArrayList<>();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f21011g0 = true;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    boolean f21013i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f21014j0 = 0;

    /* JADX INFO: compiled from: TransitionSet.java */
    class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC1698k f21015a;

        a(AbstractC1698k abstractC1698k) {
            this.f21015a = abstractC1698k;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            this.f21015a.b0();
            abstractC1698k.X(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    static class b extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        t f21017a;

        b(t tVar) {
            this.f21017a = tVar;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
            t tVar = this.f21017a;
            if (tVar.f21013i0) {
                return;
            }
            tVar.i0();
            this.f21017a.f21013i0 = true;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            t tVar = this.f21017a;
            int i10 = tVar.f21012h0 - 1;
            tVar.f21012h0 = i10;
            if (i10 == 0) {
                tVar.f21013i0 = false;
                tVar.r();
            }
            abstractC1698k.X(this);
        }
    }

    private void n0(AbstractC1698k abstractC1698k) {
        this.f21010f0.add(abstractC1698k);
        abstractC1698k.f20965K = this;
    }

    private void w0() {
        b bVar = new b(this);
        Iterator<AbstractC1698k> it = this.f21010f0.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.f21012h0 = this.f21010f0.size();
    }

    @Override // androidx.transition.AbstractC1698k
    public void V(View view) {
        super.V(view);
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21010f0.get(i10).V(view);
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public void Z(View view) {
        super.Z(view);
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21010f0.get(i10).Z(view);
        }
    }

    @Override // androidx.transition.AbstractC1698k
    protected void b0() {
        if (this.f21010f0.isEmpty()) {
            i0();
            r();
            return;
        }
        w0();
        if (this.f21011g0) {
            Iterator<AbstractC1698k> it = this.f21010f0.iterator();
            while (it.hasNext()) {
                it.next().b0();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f21010f0.size(); i10++) {
            this.f21010f0.get(i10 - 1).a(new a(this.f21010f0.get(i10)));
        }
        AbstractC1698k abstractC1698k = this.f21010f0.get(0);
        if (abstractC1698k != null) {
            abstractC1698k.b0();
        }
    }

    @Override // androidx.transition.AbstractC1698k
    protected void cancel() {
        super.cancel();
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21010f0.get(i10).cancel();
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public void d0(AbstractC1698k.e eVar) {
        super.d0(eVar);
        this.f21014j0 |= 8;
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21010f0.get(i10).d0(eVar);
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public void f0(AbstractC1694g abstractC1694g) {
        super.f0(abstractC1694g);
        this.f21014j0 |= 4;
        if (this.f21010f0 != null) {
            for (int i10 = 0; i10 < this.f21010f0.size(); i10++) {
                this.f21010f0.get(i10).f0(abstractC1694g);
            }
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public void g0(s sVar) {
        super.g0(sVar);
        this.f21014j0 |= 2;
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21010f0.get(i10).g0(sVar);
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public void h(v vVar) {
        if (M(vVar.f21020b)) {
            for (AbstractC1698k abstractC1698k : this.f21010f0) {
                if (abstractC1698k.M(vVar.f21020b)) {
                    abstractC1698k.h(vVar);
                    vVar.f21021c.add(abstractC1698k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC1698k
    void j(v vVar) {
        super.j(vVar);
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21010f0.get(i10).j(vVar);
        }
    }

    @Override // androidx.transition.AbstractC1698k
    String j0(String str) {
        String strJ0 = super.j0(str);
        for (int i10 = 0; i10 < this.f21010f0.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strJ0);
            sb2.append("\n");
            sb2.append(this.f21010f0.get(i10).j0(str + "  "));
            strJ0 = sb2.toString();
        }
        return strJ0;
    }

    @Override // androidx.transition.AbstractC1698k
    public void k(v vVar) {
        if (M(vVar.f21020b)) {
            for (AbstractC1698k abstractC1698k : this.f21010f0) {
                if (abstractC1698k.M(vVar.f21020b)) {
                    abstractC1698k.k(vVar);
                    vVar.f21021c.add(abstractC1698k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public t a(AbstractC1698k.f fVar) {
        return (t) super.a(fVar);
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public t d(View view) {
        for (int i10 = 0; i10 < this.f21010f0.size(); i10++) {
            this.f21010f0.get(i10).d(view);
        }
        return (t) super.d(view);
    }

    public t m0(AbstractC1698k abstractC1698k) {
        n0(abstractC1698k);
        long j10 = this.f20984v;
        if (j10 >= 0) {
            abstractC1698k.c0(j10);
        }
        if ((this.f21014j0 & 1) != 0) {
            abstractC1698k.e0(v());
        }
        if ((this.f21014j0 & 2) != 0) {
            z();
            abstractC1698k.g0(null);
        }
        if ((this.f21014j0 & 4) != 0) {
            abstractC1698k.f0(y());
        }
        if ((this.f21014j0 & 8) != 0) {
            abstractC1698k.d0(u());
        }
        return this;
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: n */
    public AbstractC1698k clone() {
        t tVar = (t) super.clone();
        tVar.f21010f0 = new ArrayList<>();
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            tVar.n0(this.f21010f0.get(i10).clone());
        }
        return tVar;
    }

    public AbstractC1698k o0(int i10) {
        if (i10 < 0 || i10 >= this.f21010f0.size()) {
            return null;
        }
        return this.f21010f0.get(i10);
    }

    public int p0() {
        return this.f21010f0.size();
    }

    @Override // androidx.transition.AbstractC1698k
    void q(ViewGroup viewGroup, w wVar, w wVar2, ArrayList<v> arrayList, ArrayList<v> arrayList2) {
        long jE = E();
        int size = this.f21010f0.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1698k abstractC1698k = this.f21010f0.get(i10);
            if (jE > 0 && (this.f21011g0 || i10 == 0)) {
                long jE2 = abstractC1698k.E();
                if (jE2 > 0) {
                    abstractC1698k.h0(jE2 + jE);
                } else {
                    abstractC1698k.h0(jE);
                }
            }
            abstractC1698k.q(viewGroup, wVar, wVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public t X(AbstractC1698k.f fVar) {
        return (t) super.X(fVar);
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public t Y(View view) {
        for (int i10 = 0; i10 < this.f21010f0.size(); i10++) {
            this.f21010f0.get(i10).Y(view);
        }
        return (t) super.Y(view);
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public t c0(long j10) {
        ArrayList<AbstractC1698k> arrayList;
        super.c0(j10);
        if (this.f20984v >= 0 && (arrayList = this.f21010f0) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f21010f0.get(i10).c0(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public t e0(TimeInterpolator timeInterpolator) {
        this.f21014j0 |= 1;
        ArrayList<AbstractC1698k> arrayList = this.f21010f0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f21010f0.get(i10).e0(timeInterpolator);
            }
        }
        return (t) super.e0(timeInterpolator);
    }

    public t u0(int i10) {
        if (i10 == 0) {
            this.f21011g0 = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
            }
            this.f21011g0 = false;
        }
        return this;
    }

    @Override // androidx.transition.AbstractC1698k
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public t h0(long j10) {
        return (t) super.h0(j10);
    }
}
