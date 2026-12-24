package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: OpReorderer.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f20712a;

    /* JADX INFO: compiled from: OpReorderer.java */
    interface a {
        void a(androidx.recyclerview.widget.a.b bVar);

        androidx.recyclerview.widget.a.b b(int i10, int i11, int i12, Object obj);
    }

    h(a aVar) {
        this.f20712a = aVar;
    }

    private int a(List<androidx.recyclerview.widget.a.b> list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f20584a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<androidx.recyclerview.widget.a.b> list, int i10, androidx.recyclerview.widget.a.b bVar, int i11, androidx.recyclerview.widget.a.b bVar2) {
        int i12 = bVar.f20587d;
        int i13 = bVar2.f20585b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f20585b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f20585b = i15 + bVar2.f20587d;
        }
        int i16 = bVar2.f20585b;
        if (i16 <= i12) {
            bVar.f20587d = i12 + bVar2.f20587d;
        }
        bVar2.f20585b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    private void d(List<androidx.recyclerview.widget.a.b> list, int i10, int i11) {
        androidx.recyclerview.widget.a.b bVar = list.get(i10);
        androidx.recyclerview.widget.a.b bVar2 = list.get(i11);
        int i12 = bVar2.f20584a;
        if (i12 == 1) {
            c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            f(list, i10, bVar, i11, bVar2);
        }
    }

    void b(List<androidx.recyclerview.widget.a.b> list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    void e(List<androidx.recyclerview.widget.a.b> list, int i10, androidx.recyclerview.widget.a.b bVar, int i11, androidx.recyclerview.widget.a.b bVar2) {
        boolean z10;
        int i12 = bVar.f20585b;
        int i13 = bVar.f20587d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f20585b == i12 && bVar2.f20587d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f20585b == i13 + 1 && bVar2.f20587d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f20585b;
        if (i13 < i14) {
            bVar2.f20585b = i14 - 1;
        } else {
            int i15 = bVar2.f20587d;
            if (i13 < i14 + i15) {
                bVar2.f20587d = i15 - 1;
                bVar.f20584a = 2;
                bVar.f20587d = 1;
                if (bVar2.f20587d == 0) {
                    list.remove(i11);
                    this.f20712a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f20585b;
        int i17 = bVar2.f20585b;
        androidx.recyclerview.widget.a.b bVarB = null;
        if (i16 <= i17) {
            bVar2.f20585b = i17 + 1;
        } else {
            int i18 = bVar2.f20587d;
            if (i16 < i17 + i18) {
                bVarB = this.f20712a.b(2, i16 + 1, (i17 + i18) - i16, null);
                bVar2.f20587d = bVar.f20585b - bVar2.f20585b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f20712a.a(bVar);
            return;
        }
        if (z10) {
            if (bVarB != null) {
                int i19 = bVar.f20585b;
                if (i19 > bVarB.f20585b) {
                    bVar.f20585b = i19 - bVarB.f20587d;
                }
                int i20 = bVar.f20587d;
                if (i20 > bVarB.f20585b) {
                    bVar.f20587d = i20 - bVarB.f20587d;
                }
            }
            int i21 = bVar.f20585b;
            if (i21 > bVar2.f20585b) {
                bVar.f20585b = i21 - bVar2.f20587d;
            }
            int i22 = bVar.f20587d;
            if (i22 > bVar2.f20585b) {
                bVar.f20587d = i22 - bVar2.f20587d;
            }
        } else {
            if (bVarB != null) {
                int i23 = bVar.f20585b;
                if (i23 >= bVarB.f20585b) {
                    bVar.f20585b = i23 - bVarB.f20587d;
                }
                int i24 = bVar.f20587d;
                if (i24 >= bVarB.f20585b) {
                    bVar.f20587d = i24 - bVarB.f20587d;
                }
            }
            int i25 = bVar.f20585b;
            if (i25 >= bVar2.f20585b) {
                bVar.f20585b = i25 - bVar2.f20587d;
            }
            int i26 = bVar.f20587d;
            if (i26 >= bVar2.f20585b) {
                bVar.f20587d = i26 - bVar2.f20587d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f20585b != bVar.f20587d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarB != null) {
            list.add(i10, bVarB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    void f(List<androidx.recyclerview.widget.a.b> list, int i10, androidx.recyclerview.widget.a.b bVar, int i11, androidx.recyclerview.widget.a.b bVar2) {
        androidx.recyclerview.widget.a.b bVarB;
        int i12;
        int i13;
        int i14;
        int i15 = bVar.f20587d;
        int i16 = bVar2.f20585b;
        androidx.recyclerview.widget.a.b bVarB2 = null;
        if (i15 >= i16) {
            int i17 = bVar2.f20587d;
            if (i15 < i16 + i17) {
                bVar2.f20587d = i17 - 1;
                bVarB = this.f20712a.b(4, bVar.f20585b, 1, bVar2.f20586c);
            }
            i12 = bVar.f20585b;
            i13 = bVar2.f20585b;
            if (i12 <= i13) {
                bVar2.f20585b = i13 + 1;
            } else {
                i14 = bVar2.f20587d;
                if (i12 < i13 + i14) {
                    int i18 = (i13 + i14) - i12;
                    bVarB2 = this.f20712a.b(4, i12 + 1, i18, bVar2.f20586c);
                    bVar2.f20587d -= i18;
                }
            }
            list.set(i11, bVar);
            if (bVar2.f20587d > 0) {
                list.set(i10, bVar2);
            } else {
                list.remove(i10);
                this.f20712a.a(bVar2);
            }
            if (bVarB != null) {
                list.add(i10, bVarB);
            }
            if (bVarB2 != null) {
                list.add(i10, bVarB2);
            }
        }
        bVar2.f20585b = i16 - 1;
        bVarB = null;
        i12 = bVar.f20585b;
        i13 = bVar2.f20585b;
        if (i12 <= i13) {
            bVar2.f20585b = i13 + 1;
        } else {
            i14 = bVar2.f20587d;
            if (i12 < i13 + i14) {
                int i19 = (i13 + i14) - i12;
                bVarB2 = this.f20712a.b(4, i12 + 1, i19, bVar2.f20586c);
                bVar2.f20587d -= i19;
            }
        }
        list.set(i11, bVar);
        if (bVar2.f20587d > 0) {
            list.set(i10, bVar2);
        } else {
            list.remove(i10);
            this.f20712a.a(bVar2);
        }
        if (bVarB != null) {
            list.add(i10, bVarB);
        }
        if (bVarB2 != null) {
            list.add(i10, bVarB2);
        }
    }
}
