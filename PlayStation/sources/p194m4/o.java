package p194m4;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RequestManagerFragment.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class o extends Fragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p194m4.a f40201q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final q f40202u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Set<o> f40203v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l f40204w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private o f40205x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Fragment f40206y;

    /* JADX INFO: compiled from: RequestManagerFragment.java */
    private class a implements q {
        a() {
        }

        @Override // p194m4.q
        public Set<l> a() {
            Set<o> setB = o.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (o oVar : setB) {
                if (oVar.e() != null) {
                    hashSet.add(oVar.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        this(new p194m4.a());
    }

    private void a(o oVar) {
        this.f40203v.add(oVar);
    }

    @TargetApi(17)
    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f40206y;
    }

    @TargetApi(17)
    private boolean g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(Activity activity) {
        l();
        o oVarP = c.e(activity).o().p(activity);
        this.f40205x = oVarP;
        if (equals(oVarP)) {
            return;
        }
        this.f40205x.a(this);
    }

    private void i(o oVar) {
        this.f40203v.remove(oVar);
    }

    private void l() {
        o oVar = this.f40205x;
        if (oVar != null) {
            oVar.i(this);
            this.f40205x = null;
        }
    }

    @TargetApi(17)
    Set<o> b() {
        if (equals(this.f40205x)) {
            return Collections.unmodifiableSet(this.f40203v);
        }
        if (this.f40205x == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (o oVar : this.f40205x.b()) {
            if (g(oVar.getParentFragment())) {
                hashSet.add(oVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    p194m4.a c() {
        return this.f40201q;
    }

    public l e() {
        return this.f40204w;
    }

    public q f() {
        return this.f40202u;
    }

    void j(Fragment fragment) {
        this.f40206y = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(l lVar) {
        this.f40204w = lVar;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e10);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f40201q.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f40201q.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f40201q.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    @SuppressLint({"ValidFragment"})
    o(p194m4.a aVar) {
        this.f40202u = new a();
        this.f40203v = new HashSet();
        this.f40201q = aVar;
    }
}
