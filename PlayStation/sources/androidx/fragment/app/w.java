package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FragmentStore.java */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<i> f17069a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, v> f17070b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f17071c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f17072d;

    w() {
    }

    void A(t tVar) {
        this.f17072d = tVar;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? this.f17071c.put(str, bundle) : this.f17071c.remove(str);
    }

    void a(i iVar) {
        if (this.f17069a.contains(iVar)) {
            throw new IllegalStateException("Fragment already added: " + iVar);
        }
        synchronized (this.f17069a) {
            this.f17069a.add(iVar);
        }
        iVar.f16864E = true;
    }

    void b() {
        this.f17070b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f17070b.get(str) != null;
    }

    void d(int i10) {
        for (v vVar : this.f17070b.values()) {
            if (vVar != null) {
                vVar.s(i10);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f17070b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (v vVar : this.f17070b.values()) {
                printWriter.print(str);
                if (vVar != null) {
                    i iVarK = vVar.k();
                    printWriter.println(iVarK);
                    iVarK.v(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f17069a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = this.f17069a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(iVar.toString());
            }
        }
    }

    i f(String str) {
        v vVar = this.f17070b.get(str);
        if (vVar != null) {
            return vVar.k();
        }
        return null;
    }

    i g(int i10) {
        for (int size = this.f17069a.size() - 1; size >= 0; size--) {
            i iVar = this.f17069a.get(size);
            if (iVar != null && iVar.f16876Q == i10) {
                return iVar;
            }
        }
        for (v vVar : this.f17070b.values()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                if (iVarK.f16876Q == i10) {
                    return iVarK;
                }
            }
        }
        return null;
    }

    i h(String str) {
        if (str != null) {
            for (int size = this.f17069a.size() - 1; size >= 0; size--) {
                i iVar = this.f17069a.get(size);
                if (iVar != null && str.equals(iVar.f16878S)) {
                    return iVar;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (v vVar : this.f17070b.values()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                if (str.equals(iVarK.f16878S)) {
                    return iVarK;
                }
            }
        }
        return null;
    }

    i i(String str) {
        i iVarX;
        for (v vVar : this.f17070b.values()) {
            if (vVar != null && (iVarX = vVar.k().x(str)) != null) {
                return iVarX;
            }
        }
        return null;
    }

    int j(i iVar) {
        View view;
        View view2;
        ViewGroup viewGroup = iVar.f16886a0;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f17069a.indexOf(iVar);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            i iVar2 = this.f17069a.get(i10);
            if (iVar2.f16886a0 == viewGroup && (view2 = iVar2.f16887b0) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f17069a.size()) {
                return -1;
            }
            i iVar3 = this.f17069a.get(iIndexOf);
            if (iVar3.f16886a0 == viewGroup && (view = iVar3.f16887b0) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<v> k() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f17070b.values()) {
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    List<i> l() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f17070b.values()) {
            if (vVar != null) {
                arrayList.add(vVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap<String, Bundle> m() {
        return this.f17071c;
    }

    v n(String str) {
        return this.f17070b.get(str);
    }

    List<i> o() {
        ArrayList arrayList;
        if (this.f17069a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f17069a) {
            arrayList = new ArrayList(this.f17069a);
        }
        return arrayList;
    }

    t p() {
        return this.f17072d;
    }

    Bundle q(String str) {
        return this.f17071c.get(str);
    }

    void r(v vVar) {
        i iVarK = vVar.k();
        if (c(iVarK.f16912y)) {
            return;
        }
        this.f17070b.put(iVarK.f16912y, vVar);
        if (iVarK.f16882W) {
            if (iVarK.f16881V) {
                this.f17072d.e(iVarK);
            } else {
                this.f17072d.o(iVarK);
            }
            iVarK.f16882W = false;
        }
        if (q.I0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + iVarK);
        }
    }

    void s(v vVar) {
        i iVarK = vVar.k();
        if (iVarK.f16881V) {
            this.f17072d.o(iVarK);
        }
        if (this.f17070b.get(iVarK.f16912y) == vVar && this.f17070b.put(iVarK.f16912y, null) != null && q.I0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + iVarK);
        }
    }

    void t() {
        Iterator<i> it = this.f17069a.iterator();
        while (it.hasNext()) {
            v vVar = this.f17070b.get(it.next().f16912y);
            if (vVar != null) {
                vVar.m();
            }
        }
        for (v vVar2 : this.f17070b.values()) {
            if (vVar2 != null) {
                vVar2.m();
                i iVarK = vVar2.k();
                if (iVarK.f16865F && !iVarK.v0()) {
                    if (iVarK.f16866G && !this.f17071c.containsKey(iVarK.f16912y)) {
                        B(iVarK.f16912y, vVar2.q());
                    }
                    s(vVar2);
                }
            }
        }
    }

    void u(i iVar) {
        synchronized (this.f17069a) {
            this.f17069a.remove(iVar);
        }
        iVar.f16864E = false;
    }

    void v() {
        this.f17070b.clear();
    }

    void w(List<String> list) {
        this.f17069a.clear();
        if (list != null) {
            for (String str : list) {
                i iVarF = f(str);
                if (iVarF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (q.I0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + iVarF);
                }
                a(iVarF);
            }
        }
    }

    void x(HashMap<String, Bundle> map) {
        this.f17071c.clear();
        this.f17071c.putAll(map);
    }

    ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f17070b.size());
        for (v vVar : this.f17070b.values()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                B(iVarK.f16912y, vVar.q());
                arrayList.add(iVarK.f16912y);
                if (q.I0(2)) {
                    Log.v("FragmentManager", "Saved state of " + iVarK + ": " + iVarK.f16907u);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> z() {
        synchronized (this.f17069a) {
            try {
                if (this.f17069a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f17069a.size());
                for (i iVar : this.f17069a) {
                    arrayList.add(iVar.f16912y);
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + iVar.f16912y + "): " + iVar);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
