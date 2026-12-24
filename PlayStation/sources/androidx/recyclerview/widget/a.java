package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p340w0.d<b> f20576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f20577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f20578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0251a f20579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f20580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f20581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final h f20582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f20583h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0251a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(int i10, int i11, Object obj);

        void d(b bVar);

        RecyclerView.F e(int i10);

        void f(int i10, int i11);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    /* JADX INFO: compiled from: AdapterHelper.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f20586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20587d;

        b(int i10, int i11, int i12, Object obj) {
            this.f20584a = i10;
            this.f20585b = i11;
            this.f20587d = i12;
            this.f20586c = obj;
        }

        String a() {
            int i10 = this.f20584a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f20584a;
            if (i10 != bVar.f20584a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f20587d - this.f20585b) == 1 && this.f20587d == bVar.f20585b && this.f20585b == bVar.f20587d) {
                return true;
            }
            if (this.f20587d != bVar.f20587d || this.f20585b != bVar.f20585b) {
                return false;
            }
            Object obj2 = this.f20586c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f20586c)) {
                    return false;
                }
            } else if (bVar.f20586c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f20584a * 31) + this.f20585b) * 31) + this.f20587d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f20585b + "c:" + this.f20587d + ",p:" + this.f20586c + "]";
        }
    }

    a(InterfaceC0251a interfaceC0251a) {
        this(interfaceC0251a, false);
    }

    private void c(b bVar) {
        r(bVar);
    }

    private void d(b bVar) {
        r(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f20585b;
        int i11 = bVar.f20587d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f20579d.e(i12) != null || h(i12)) {
                if (b11 == 0) {
                    k(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    r(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f20587d) {
            a(bVar);
            bVar = b(2, i10, i13, null);
        }
        if (b11 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f20585b;
        int i11 = bVar.f20587d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f20579d.e(i10) != null || h(i10)) {
                if (b10 == 0) {
                    k(b(4, i13, i12, bVar.f20586c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    r(b(4, i13, i12, bVar.f20586c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f20587d) {
            Object obj = bVar.f20586c;
            a(bVar);
            bVar = b(4, i13, i12, obj);
        }
        if (b10 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f20578c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f20578c.get(i11);
            int i12 = bVar.f20584a;
            if (i12 == 8) {
                if (n(bVar.f20587d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f20585b;
                int i14 = bVar.f20587d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f20584a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iV = v(bVar.f20585b, i11);
        int i12 = bVar.f20585b;
        int i13 = bVar.f20584a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f20587d; i15++) {
            int iV2 = v(bVar.f20585b + (i10 * i15), bVar.f20584a);
            int i16 = bVar.f20584a;
            if (i16 == 2 ? iV2 != iV : !(i16 == 4 && iV2 == iV + 1)) {
                b bVarB = b(i16, iV, i14, bVar.f20586c);
                l(bVarB, i12);
                a(bVarB);
                if (bVar.f20584a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iV = iV2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f20586c;
        a(bVar);
        if (i14 > 0) {
            b bVarB2 = b(bVar.f20584a, iV, i14, obj);
            l(bVarB2, i12);
            a(bVarB2);
        }
    }

    private void r(b bVar) {
        this.f20578c.add(bVar);
        int i10 = bVar.f20584a;
        if (i10 == 1) {
            this.f20579d.g(bVar.f20585b, bVar.f20587d);
            return;
        }
        if (i10 == 2) {
            this.f20579d.f(bVar.f20585b, bVar.f20587d);
            return;
        }
        if (i10 == 4) {
            this.f20579d.c(bVar.f20585b, bVar.f20587d, bVar.f20586c);
        } else {
            if (i10 == 8) {
                this.f20579d.a(bVar.f20585b, bVar.f20587d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int v(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f20578c.size() - 1; size >= 0; size--) {
            b bVar = this.f20578c.get(size);
            int i14 = bVar.f20584a;
            if (i14 == 8) {
                int i15 = bVar.f20585b;
                int i16 = bVar.f20587d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f20585b = i15 + 1;
                            bVar.f20587d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f20585b = i15 - 1;
                            bVar.f20587d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f20587d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f20587d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f20585b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f20585b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f20585b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f20587d;
                    } else if (i14 == 2) {
                        i10 += bVar.f20587d;
                    }
                } else if (i11 == 1) {
                    bVar.f20585b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f20585b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f20578c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f20578c.get(size2);
            if (bVar2.f20584a == 8) {
                int i18 = bVar2.f20587d;
                if (i18 == bVar2.f20585b || i18 < 0) {
                    this.f20578c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f20587d <= 0) {
                this.f20578c.remove(size2);
                a(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(b bVar) {
        if (this.f20581f) {
            return;
        }
        bVar.f20586c = null;
        this.f20576a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public b b(int i10, int i11, int i12, Object obj) {
        b bVarB = this.f20576a.b();
        if (bVarB == null) {
            return new b(i10, i11, i12, obj);
        }
        bVarB.f20584a = i10;
        bVarB.f20585b = i11;
        bVarB.f20587d = i12;
        bVarB.f20586c = obj;
        return bVarB;
    }

    public int e(int i10) {
        int size = this.f20577b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f20577b.get(i11);
            int i12 = bVar.f20584a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f20585b;
                    if (i13 <= i10) {
                        int i14 = bVar.f20587d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f20585b;
                    if (i15 == i10) {
                        i10 = bVar.f20587d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f20587d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f20585b <= i10) {
                i10 += bVar.f20587d;
            }
        }
        return i10;
    }

    void i() {
        int size = this.f20578c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f20579d.d(this.f20578c.get(i10));
        }
        t(this.f20578c);
        this.f20583h = 0;
    }

    void j() {
        i();
        int size = this.f20577b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f20577b.get(i10);
            int i11 = bVar.f20584a;
            if (i11 == 1) {
                this.f20579d.d(bVar);
                this.f20579d.g(bVar.f20585b, bVar.f20587d);
            } else if (i11 == 2) {
                this.f20579d.d(bVar);
                this.f20579d.h(bVar.f20585b, bVar.f20587d);
            } else if (i11 == 4) {
                this.f20579d.d(bVar);
                this.f20579d.c(bVar.f20585b, bVar.f20587d, bVar.f20586c);
            } else if (i11 == 8) {
                this.f20579d.d(bVar);
                this.f20579d.a(bVar.f20585b, bVar.f20587d);
            }
            Runnable runnable = this.f20580e;
            if (runnable != null) {
                runnable.run();
            }
        }
        t(this.f20577b);
        this.f20583h = 0;
    }

    void l(b bVar, int i10) {
        this.f20579d.b(bVar);
        int i11 = bVar.f20584a;
        if (i11 == 2) {
            this.f20579d.h(i10, bVar.f20587d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f20579d.c(i10, bVar.f20587d, bVar.f20586c);
        }
    }

    int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f20578c.size();
        while (i11 < size) {
            b bVar = this.f20578c.get(i11);
            int i12 = bVar.f20584a;
            if (i12 == 8) {
                int i13 = bVar.f20585b;
                if (i13 == i10) {
                    i10 = bVar.f20587d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f20587d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f20585b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f20587d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f20587d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean o(int i10) {
        return (i10 & this.f20583h) != 0;
    }

    boolean p() {
        return this.f20577b.size() > 0;
    }

    boolean q() {
        return (this.f20578c.isEmpty() || this.f20577b.isEmpty()) ? false : true;
    }

    void s() {
        this.f20582g.b(this.f20577b);
        int size = this.f20577b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f20577b.get(i10);
            int i11 = bVar.f20584a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f20580e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f20577b.clear();
    }

    void t(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(list.get(i10));
        }
        list.clear();
    }

    void u() {
        t(this.f20577b);
        t(this.f20578c);
        this.f20583h = 0;
    }

    a(InterfaceC0251a interfaceC0251a, boolean z10) {
        this.f20576a = new Pools$SimplePool(30);
        this.f20577b = new ArrayList<>();
        this.f20578c = new ArrayList<>();
        this.f20583h = 0;
        this.f20579d = interfaceC0251a;
        this.f20581f = z10;
        this.f20582g = new h(this);
    }
}
