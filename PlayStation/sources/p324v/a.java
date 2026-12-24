package p324v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p249q.S0;
import p264r.C3151g;
import p264r.O;
import p339w.h;
import p354x.C3234f0;
import p354x.C3236g0;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: Camera2CameraCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements p369y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f47707a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f47712f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<String>> f47709c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<Set<String>> f47711e = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<p369y.a.InterfaceC0588a> f47708b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<InterfaceC3250o> f47710d = new ArrayList();

    public a(O o10) {
        this.f47707a = o10;
        e();
    }

    private void e() {
        Set<Set<String>> hashSet = new HashSet<>();
        try {
            hashSet = this.f47707a.e();
        } catch (C3151g unused) {
            C3236g0.c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator<Set<String>> it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList(it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (S0.a(this.f47707a, str) && S0.a(this.f47707a, str2)) {
                        this.f47711e.add(new HashSet(Arrays.asList(str, str2)));
                        if (!this.f47709c.containsKey(str)) {
                            this.f47709c.put(str, new ArrayList());
                        }
                        if (!this.f47709c.containsKey(str2)) {
                            this.f47709c.put(str2, new ArrayList());
                        }
                        this.f47709c.get(str).add((String) arrayList.get(1));
                        this.f47709c.get(str2).add((String) arrayList.get(0));
                    }
                } catch (C3234f0 unused2) {
                    C3236g0.a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str2 + ") is not backward compatible");
                }
            }
        }
    }

    @Override // p369y.a
    public int a() {
        return this.f47712f;
    }

    @Override // p369y.a
    public void b(p369y.a.InterfaceC0588a interfaceC0588a) {
        this.f47708b.add(interfaceC0588a);
    }

    @Override // p369y.a
    public String c(String str) {
        if (!this.f47709c.containsKey(str)) {
            return null;
        }
        for (String str2 : this.f47709c.get(str)) {
            Iterator<InterfaceC3250o> it = this.f47710d.iterator();
            while (it.hasNext()) {
                if (str2.equals(h.a(it.next()).b())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // p369y.a
    public void d(int i10) {
        if (i10 != this.f47712f) {
            Iterator<p369y.a.InterfaceC0588a> it = this.f47708b.iterator();
            while (it.hasNext()) {
                it.next().a(this.f47712f, i10);
            }
        }
        if (this.f47712f == 2 && i10 != 2) {
            this.f47710d.clear();
        }
        this.f47712f = i10;
    }

    @Override // p369y.a
    public void shutdown() {
        this.f47708b.clear();
        this.f47709c.clear();
        this.f47710d.clear();
        this.f47711e.clear();
        this.f47712f = 0;
    }
}
