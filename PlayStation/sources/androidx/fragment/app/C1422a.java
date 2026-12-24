package androidx.fragment.app;

import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: classes.dex */
final class C1422a extends x implements q.n {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final q f16790t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f16791u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f16792v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f16793w;

    C1422a(q qVar) {
        super(qVar.t0(), qVar.v0() != null ? qVar.v0().l().getClassLoader() : null);
        this.f16792v = -1;
        this.f16793w = false;
        this.f16790t = qVar;
    }

    public String A() {
        return this.f17083k;
    }

    public void B() {
        if (this.f17091s != null) {
            for (int i10 = 0; i10 < this.f17091s.size(); i10++) {
                this.f17091s.get(i10).run();
            }
            this.f17091s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    i C(ArrayList<i> arrayList, i iVar) {
        for (int size = this.f17075c.size() - 1; size >= 0; size--) {
            x.a aVar = this.f17075c.get(size);
            int i10 = aVar.f17092a;
            if (i10 == 1) {
                arrayList.remove(aVar.f17093b);
            } else if (i10 != 3) {
                switch (i10) {
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        arrayList.add(aVar.f17093b);
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        arrayList.remove(aVar.f17093b);
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        iVar = null;
                        break;
                    case 9:
                        iVar = aVar.f17093b;
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        aVar.f17100i = aVar.f17099h;
                        break;
                }
            } else {
                arrayList.add(aVar.f17093b);
            }
        }
        return iVar;
    }

    @Override // androidx.fragment.app.q.n
    public boolean a(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2) {
        if (q.I0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f17081i) {
            return true;
        }
        this.f16790t.g(this);
        return true;
    }

    @Override // androidx.fragment.app.x
    public int g() {
        return u(false);
    }

    @Override // androidx.fragment.app.x
    public int h() {
        return u(true);
    }

    @Override // androidx.fragment.app.x
    public void i() {
        k();
        this.f16790t.a0(this, false);
    }

    @Override // androidx.fragment.app.x
    public void j() {
        k();
        this.f16790t.a0(this, true);
    }

    @Override // androidx.fragment.app.x
    void l(int i10, i iVar, String str, int i11) {
        super.l(i10, iVar, str, i11);
        iVar.f16872M = this.f16790t;
    }

    @Override // androidx.fragment.app.x
    public x m(i iVar) {
        q qVar = iVar.f16872M;
        if (qVar == null || qVar == this.f16790t) {
            return super.m(iVar);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + iVar.toString() + " is already attached to a FragmentManager.");
    }

    void t(int i10) {
        if (this.f17081i) {
            if (q.I0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f17075c.size();
            for (int i11 = 0; i11 < size; i11++) {
                x.a aVar = this.f17075c.get(i11);
                i iVar = aVar.f17093b;
                if (iVar != null) {
                    iVar.f16871L += i10;
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f17093b + " to " + aVar.f17093b.f16871L);
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f16792v >= 0) {
            sb2.append(" #");
            sb2.append(this.f16792v);
        }
        if (this.f17083k != null) {
            sb2.append(" ");
            sb2.append(this.f17083k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    int u(boolean z10) {
        if (this.f16791u) {
            throw new IllegalStateException("commit already called");
        }
        if (q.I0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C("FragmentManager"));
            v("  ", printWriter);
            printWriter.close();
        }
        this.f16791u = true;
        if (this.f17081i) {
            this.f16792v = this.f16790t.k();
        } else {
            this.f16792v = -1;
        }
        this.f16790t.X(this, z10);
        return this.f16792v;
    }

    public void v(String str, PrintWriter printWriter) {
        w(str, printWriter, true);
    }

    public void w(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f17083k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f16792v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f16791u);
            if (this.f17080h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f17080h));
            }
            if (this.f17076d != 0 || this.f17077e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f17076d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f17077e));
            }
            if (this.f17078f != 0 || this.f17079g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f17078f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f17079g));
            }
            if (this.f17084l != 0 || this.f17085m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f17084l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f17085m);
            }
            if (this.f17086n != 0 || this.f17087o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f17086n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f17087o);
            }
        }
        if (this.f17075c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f17075c.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.a aVar = this.f17075c.get(i10);
            switch (aVar.f17092a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    str2 = "SHOW";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    str2 = "DETACH";
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    str2 = "ATTACH";
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f17092a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f17093b);
            if (z10) {
                if (aVar.f17095d != 0 || aVar.f17096e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f17095d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f17096e));
                }
                if (aVar.f17097f != 0 || aVar.f17098g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f17097f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f17098g));
                }
            }
        }
    }

    void x() {
        int size = this.f17075c.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.a aVar = this.f17075c.get(i10);
            i iVar = aVar.f17093b;
            if (iVar != null) {
                iVar.f16866G = this.f16793w;
                iVar.a2(false);
                iVar.Z1(this.f17080h);
                iVar.d2(this.f17088p, this.f17089q);
            }
            switch (aVar.f17092a) {
                case 1:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.o1(iVar, false);
                    this.f16790t.h(iVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f17092a);
                case 3:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.g1(iVar);
                    break;
                case 4:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.F0(iVar);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.o1(iVar, false);
                    this.f16790t.s1(iVar);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.v(iVar);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.o1(iVar, false);
                    this.f16790t.m(iVar);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    this.f16790t.q1(iVar);
                    break;
                case 9:
                    this.f16790t.q1(null);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    this.f16790t.p1(iVar, aVar.f17100i);
                    break;
            }
        }
    }

    void y() {
        for (int size = this.f17075c.size() - 1; size >= 0; size--) {
            x.a aVar = this.f17075c.get(size);
            i iVar = aVar.f17093b;
            if (iVar != null) {
                iVar.f16866G = this.f16793w;
                iVar.a2(true);
                iVar.Z1(q.l1(this.f17080h));
                iVar.d2(this.f17089q, this.f17088p);
            }
            switch (aVar.f17092a) {
                case 1:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.o1(iVar, true);
                    this.f16790t.g1(iVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f17092a);
                case 3:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.h(iVar);
                    break;
                case 4:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.s1(iVar);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.o1(iVar, true);
                    this.f16790t.F0(iVar);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.m(iVar);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    iVar.U1(aVar.f17095d, aVar.f17096e, aVar.f17097f, aVar.f17098g);
                    this.f16790t.o1(iVar, true);
                    this.f16790t.v(iVar);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    this.f16790t.q1(null);
                    break;
                case 9:
                    this.f16790t.q1(iVar);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    this.f16790t.p1(iVar, aVar.f17099h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    i z(ArrayList<i> arrayList, i iVar) {
        i iVar2 = iVar;
        int i10 = 0;
        while (i10 < this.f17075c.size()) {
            x.a aVar = this.f17075c.get(i10);
            int i11 = aVar.f17092a;
            if (i11 == 1) {
                arrayList.add(aVar.f17093b);
            } else if (i11 == 2) {
                i iVar3 = aVar.f17093b;
                int i12 = iVar3.f16877R;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    i iVar4 = arrayList.get(size);
                    if (iVar4.f16877R == i12) {
                        if (iVar4 == iVar3) {
                            z10 = true;
                        } else {
                            if (iVar4 == iVar2) {
                                this.f17075c.add(i10, new x.a(9, iVar4, true));
                                i10++;
                                iVar2 = null;
                            }
                            x.a aVar2 = new x.a(3, iVar4, true);
                            aVar2.f17095d = aVar.f17095d;
                            aVar2.f17097f = aVar.f17097f;
                            aVar2.f17096e = aVar.f17096e;
                            aVar2.f17098g = aVar.f17098g;
                            this.f17075c.add(i10, aVar2);
                            arrayList.remove(iVar4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f17075c.remove(i10);
                    i10--;
                } else {
                    aVar.f17092a = 1;
                    aVar.f17094c = true;
                    arrayList.add(iVar3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f17093b);
                i iVar5 = aVar.f17093b;
                if (iVar5 == iVar2) {
                    this.f17075c.add(i10, new x.a(9, iVar5));
                    i10++;
                    iVar2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f17093b);
            } else if (i11 == 8) {
                this.f17075c.add(i10, new x.a(9, iVar2, true));
                aVar.f17094c = true;
                i10++;
                iVar2 = aVar.f17093b;
            }
            i10++;
        }
        return iVar2;
    }
}
