package p194m4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.i;
import androidx.fragment.app.q;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: SupportRequestManagerFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends i {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private l f40221A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private i f40222B0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final p194m4.a f40223w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final q f40224x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Set<s> f40225y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private s f40226z0;

    /* JADX INFO: compiled from: SupportRequestManagerFragment.java */
    private class a implements q {
        a() {
        }

        @Override // p194m4.q
        public Set<l> a() {
            Set<s> setL2 = s.this.l2();
            HashSet hashSet = new HashSet(setL2.size());
            for (s sVar : setL2) {
                if (sVar.o2() != null) {
                    hashSet.add(sVar.o2());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + s.this + "}";
        }
    }

    public s() {
        this(new p194m4.a());
    }

    private void k2(s sVar) {
        this.f40225y0.add(sVar);
    }

    private i n2() {
        i iVarT = T();
        return iVarT != null ? iVarT : this.f40222B0;
    }

    private static q q2(i iVar) {
        while (iVar.T() != null) {
            iVar = iVar.T();
        }
        return iVar.N();
    }

    private boolean r2(i iVar) {
        i iVarN2 = n2();
        while (true) {
            i iVarT = iVar.T();
            if (iVarT == null) {
                return false;
            }
            if (iVarT.equals(iVarN2)) {
                return true;
            }
            iVar = iVar.T();
        }
    }

    private void s2(Context context, q qVar) {
        w2();
        s sVarR = c.e(context).o().r(qVar);
        this.f40226z0 = sVarR;
        if (equals(sVarR)) {
            return;
        }
        this.f40226z0.k2(this);
    }

    private void t2(s sVar) {
        this.f40225y0.remove(sVar);
    }

    private void w2() {
        s sVar = this.f40226z0;
        if (sVar != null) {
            sVar.t2(this);
            this.f40226z0 = null;
        }
    }

    @Override // androidx.fragment.app.i
    public void I0(Context context) {
        super.I0(context);
        q qVarQ2 = q2(this);
        if (qVarQ2 == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                s2(F(), qVarQ2);
            } catch (IllegalStateException e10) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e10);
                }
            }
        }
    }

    @Override // androidx.fragment.app.i
    public void Q0() {
        super.Q0();
        this.f40223w0.c();
        w2();
    }

    @Override // androidx.fragment.app.i
    public void T0() {
        super.T0();
        this.f40222B0 = null;
        w2();
    }

    @Override // androidx.fragment.app.i
    public void i1() {
        super.i1();
        this.f40223w0.d();
    }

    @Override // androidx.fragment.app.i
    public void j1() {
        super.j1();
        this.f40223w0.e();
    }

    Set<s> l2() {
        s sVar = this.f40226z0;
        if (sVar == null) {
            return Collections.emptySet();
        }
        if (equals(sVar)) {
            return Collections.unmodifiableSet(this.f40225y0);
        }
        HashSet hashSet = new HashSet();
        for (s sVar2 : this.f40226z0.l2()) {
            if (r2(sVar2.n2())) {
                hashSet.add(sVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    p194m4.a m2() {
        return this.f40223w0;
    }

    public l o2() {
        return this.f40221A0;
    }

    public q p2() {
        return this.f40224x0;
    }

    @Override // androidx.fragment.app.i
    public String toString() {
        return super.toString() + "{parent=" + n2() + "}";
    }

    void u2(i iVar) {
        q qVarQ2;
        this.f40222B0 = iVar;
        if (iVar == null || iVar.F() == null || (qVarQ2 = q2(iVar)) == null) {
            return;
        }
        s2(iVar.F(), qVarQ2);
    }

    public void v2(l lVar) {
        this.f40221A0 = lVar;
    }

    @SuppressLint({"ValidFragment"})
    public s(p194m4.a aVar) {
        this.f40224x0 = new a();
        this.f40225y0 = new HashSet();
        this.f40223w0 = aVar;
    }
}
