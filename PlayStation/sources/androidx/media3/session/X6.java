package androidx.media3.session;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p037c1.C1774a;

/* JADX INFO: compiled from: SessionCommands.java */
/* JADX INFO: loaded from: classes.dex */
public final class X6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X6 f18972b = new b().e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18973c = p037c1.S.L0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T8.C<W6> f18974a;

    /* JADX INFO: compiled from: SessionCommands.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<W6> f18975a;

        private void d(List<Integer> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                a(new W6(list.get(i10).intValue()));
            }
        }

        public b a(W6 w10) {
            this.f18975a.add((W6) C1774a.f(w10));
            return this;
        }

        b b() {
            d(W6.f18952e);
            return this;
        }

        b c() {
            d(W6.f18951d);
            return this;
        }

        public X6 e() {
            return new X6(this.f18975a);
        }

        public b f(int i10) {
            C1774a.a(i10 != 0);
            for (W6 w10 : this.f18975a) {
                if (w10.f18956a == i10) {
                    this.f18975a.remove(w10);
                    break;
                }
            }
            return this;
        }

        public b() {
            this.f18975a = new HashSet();
        }

        private b(X6 x10) {
            this.f18975a = new HashSet(((X6) C1774a.f(x10)).f18974a);
        }
    }

    private static boolean d(Collection<W6> collection, int i10) {
        Iterator<W6> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next().f18956a == i10) {
                return true;
            }
        }
        return false;
    }

    public static X6 e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f18973c);
        if (parcelableArrayList == null) {
            p037c1.r.i("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return f18972b;
        }
        b bVar = new b();
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            bVar.a(W6.a((Bundle) parcelableArrayList.get(i10)));
        }
        return bVar.e();
    }

    public b a() {
        return new b();
    }

    public boolean b(int i10) {
        C1774a.b(i10 != 0, "Use contains(Command) for custom command");
        return d(this.f18974a, i10);
    }

    public boolean c(W6 w10) {
        return this.f18974a.contains(C1774a.f(w10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof X6) {
            return this.f18974a.equals(((X6) obj).f18974a);
        }
        return false;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        T8.e0<W6> it = this.f18974a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        bundle.putParcelableArrayList(f18973c, arrayList);
        return bundle;
    }

    public int hashCode() {
        return p340w0.b.b(this.f18974a);
    }

    private X6(Collection<W6> collection) {
        this.f18974a = T8.C.u(collection);
    }
}
