package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.p018lifecycle.AbstractC1440j;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f17073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f17074b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f17077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f17078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f17080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17081i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f17083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f17084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f17085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f17086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f17087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f17088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f17089q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f17091s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f17075c = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f17082j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f17090r = false;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i f17093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f17094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f17095d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f17096e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f17097f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f17098g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        AbstractC1440j.b f17099h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        AbstractC1440j.b f17100i;

        a() {
        }

        a(int i10, i iVar) {
            this.f17092a = i10;
            this.f17093b = iVar;
            this.f17094c = false;
            AbstractC1440j.b bVar = AbstractC1440j.b.RESUMED;
            this.f17099h = bVar;
            this.f17100i = bVar;
        }

        a(int i10, i iVar, boolean z10) {
            this.f17092a = i10;
            this.f17093b = iVar;
            this.f17094c = z10;
            AbstractC1440j.b bVar = AbstractC1440j.b.RESUMED;
            this.f17099h = bVar;
            this.f17100i = bVar;
        }
    }

    x(m mVar, ClassLoader classLoader) {
        this.f17073a = mVar;
        this.f17074b = classLoader;
    }

    public x b(int i10, i iVar) {
        l(i10, iVar, null, 1);
        return this;
    }

    public x c(int i10, i iVar, String str) {
        l(i10, iVar, str, 1);
        return this;
    }

    x d(ViewGroup viewGroup, i iVar, String str) {
        iVar.f16886a0 = viewGroup;
        return c(viewGroup.getId(), iVar, str);
    }

    public x e(i iVar, String str) {
        l(0, iVar, str, 1);
        return this;
    }

    void f(a aVar) {
        this.f17075c.add(aVar);
        aVar.f17095d = this.f17076d;
        aVar.f17096e = this.f17077e;
        aVar.f17097f = this.f17078f;
        aVar.f17098g = this.f17079g;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public x k() {
        if (this.f17081i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f17082j = false;
        return this;
    }

    void l(int i10, i iVar, String str, int i11) {
        String str2 = iVar.f16896k0;
        if (str2 != null) {
            R0.c.f(iVar, str2);
        }
        Class<?> cls = iVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = iVar.f16878S;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + iVar + ": was " + iVar.f16878S + " now " + str);
            }
            iVar.f16878S = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + iVar + " with tag " + str + " to container view with no id");
            }
            int i12 = iVar.f16876Q;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + iVar + ": was " + iVar.f16876Q + " now " + i10);
            }
            iVar.f16876Q = i10;
            iVar.f16877R = i10;
        }
        f(new a(i11, iVar));
    }

    public x m(i iVar) {
        f(new a(3, iVar));
        return this;
    }

    public x n(int i10, i iVar) {
        return o(i10, iVar, null);
    }

    public x o(int i10, i iVar, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        l(i10, iVar, str, 2);
        return this;
    }

    public x p(Runnable runnable) {
        k();
        if (this.f17091s == null) {
            this.f17091s = new ArrayList<>();
        }
        this.f17091s.add(runnable);
        return this;
    }

    public x q(int i10, int i11) {
        return r(i10, i11, 0, 0);
    }

    public x r(int i10, int i11, int i12, int i13) {
        this.f17076d = i10;
        this.f17077e = i11;
        this.f17078f = i12;
        this.f17079g = i13;
        return this;
    }

    public x s(boolean z10) {
        this.f17090r = z10;
        return this;
    }
}
