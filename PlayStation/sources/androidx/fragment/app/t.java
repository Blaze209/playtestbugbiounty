package androidx.fragment.app;

import android.util.Log;
import androidx.p018lifecycle.P;
import androidx.p018lifecycle.Q;
import androidx.p018lifecycle.S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: classes.dex */
final class t extends P {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Q.c f17039i = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f17043e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, i> f17040b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, t> f17041c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, S> f17042d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17044f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17045g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17046h = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    class a implements Q.c {
        a() {
        }

        @Override // androidx.lifecycle.Q.c
        public <T extends P> T a(Class<T> cls) {
            return new t(true);
        }
    }

    t(boolean z10) {
        this.f17043e = z10;
    }

    private void h(String str) {
        t tVar = this.f17041c.get(str);
        if (tVar != null) {
            tVar.d();
            this.f17041c.remove(str);
        }
        S s10 = this.f17042d.get(str);
        if (s10 != null) {
            s10.a();
            this.f17042d.remove(str);
        }
    }

    static t k(S s10) {
        return (t) new Q(s10, f17039i).b(t.class);
    }

    @Override // androidx.p018lifecycle.P
    protected void d() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f17044f = true;
    }

    void e(i iVar) {
        if (this.f17046h) {
            if (q.I0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f17040b.containsKey(iVar.f16912y)) {
                return;
            }
            this.f17040b.put(iVar.f16912y, iVar);
            if (q.I0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + iVar);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return this.f17040b.equals(tVar.f17040b) && this.f17041c.equals(tVar.f17041c) && this.f17042d.equals(tVar.f17042d);
    }

    void f(i iVar) {
        if (q.I0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + iVar);
        }
        h(iVar.f16912y);
    }

    void g(String str) {
        if (q.I0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        h(str);
    }

    public int hashCode() {
        return (((this.f17040b.hashCode() * 31) + this.f17041c.hashCode()) * 31) + this.f17042d.hashCode();
    }

    i i(String str) {
        return this.f17040b.get(str);
    }

    t j(i iVar) {
        t tVar = this.f17041c.get(iVar.f16912y);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this.f17043e);
        this.f17041c.put(iVar.f16912y, tVar2);
        return tVar2;
    }

    Collection<i> l() {
        return new ArrayList(this.f17040b.values());
    }

    S m(i iVar) {
        S s10 = this.f17042d.get(iVar.f16912y);
        if (s10 != null) {
            return s10;
        }
        S s11 = new S();
        this.f17042d.put(iVar.f16912y, s11);
        return s11;
    }

    boolean n() {
        return this.f17044f;
    }

    void o(i iVar) {
        if (this.f17046h) {
            if (q.I0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f17040b.remove(iVar.f16912y) == null || !q.I0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + iVar);
        }
    }

    void p(boolean z10) {
        this.f17046h = z10;
    }

    boolean q(i iVar) {
        if (this.f17040b.containsKey(iVar.f16912y)) {
            return this.f17043e ? this.f17044f : !this.f17045g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<i> it = this.f17040b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f17041c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f17042d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
