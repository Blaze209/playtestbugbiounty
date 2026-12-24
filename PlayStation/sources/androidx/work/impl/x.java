package androidx.work.impl;

import M2.RunnableC0849c;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends G2.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f21453j = G2.i.i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f21454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G2.d f21456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<? extends G2.u> f21457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f21458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f21459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<x> f21460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private G2.l f21462i;

    public x(E e10, List<? extends G2.u> list) {
        this(e10, null, G2.d.KEEP, list, null);
    }

    private static boolean i(x xVar, Set<String> set) {
        set.addAll(xVar.c());
        Set<String> setL = l(xVar);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setL.contains(it.next())) {
                return true;
            }
        }
        List<x> listE = xVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator<x> it2 = listE.iterator();
            while (it2.hasNext()) {
                if (i(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(xVar.c());
        return false;
    }

    public static Set<String> l(x xVar) {
        HashSet hashSet = new HashSet();
        List<x> listE = xVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator<x> it = listE.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().c());
            }
        }
        return hashSet;
    }

    public G2.l a() {
        if (this.f21461h) {
            G2.i.e().k(f21453j, "Already enqueued work ids (" + TextUtils.join(", ", this.f21458e) + ")");
        } else {
            RunnableC0849c runnableC0849c = new RunnableC0849c(this);
            this.f21454a.w().c(runnableC0849c);
            this.f21462i = runnableC0849c.d();
        }
        return this.f21462i;
    }

    public G2.d b() {
        return this.f21456c;
    }

    public List<String> c() {
        return this.f21458e;
    }

    public String d() {
        return this.f21455b;
    }

    public List<x> e() {
        return this.f21460g;
    }

    public List<? extends G2.u> f() {
        return this.f21457d;
    }

    public E g() {
        return this.f21454a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f21461h;
    }

    public void k() {
        this.f21461h = true;
    }

    public x(E e10, String str, G2.d dVar, List<? extends G2.u> list) {
        this(e10, str, dVar, list, null);
    }

    public x(E e10, String str, G2.d dVar, List<? extends G2.u> list, List<x> list2) {
        this.f21454a = e10;
        this.f21455b = str;
        this.f21456c = dVar;
        this.f21457d = list;
        this.f21460g = list2;
        this.f21458e = new ArrayList(list.size());
        this.f21459f = new ArrayList();
        if (list2 != null) {
            Iterator<x> it = list2.iterator();
            while (it.hasNext()) {
                this.f21459f.addAll(it.next().f21459f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String strB = list.get(i10).b();
            this.f21458e.add(strB);
            this.f21459f.add(strB);
        }
    }
}
