package p358x3;

import K3.h;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p340w0.c;

/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f49345a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f49346b = new p145j0.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, h> f49347c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<c<String, Float>> f49348d = new a();

    /* JADX INFO: compiled from: PerformanceTracker.java */
    class a implements Comparator<c<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c<String, Float> cVar, c<String, Float> cVar2) {
            float fFloatValue = cVar.f47943b.floatValue();
            float fFloatValue2 = cVar2.f47943b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface b {
        void a(float f10);
    }

    public void a(String str, float f10) {
        if (this.f49345a) {
            h hVar = this.f49347c.get(str);
            if (hVar == null) {
                hVar = new h();
                this.f49347c.put(str, hVar);
            }
            hVar.a(f10);
            if (str.equals("__container")) {
                Iterator<b> it = this.f49346b.iterator();
                while (it.hasNext()) {
                    it.next().a(f10);
                }
            }
        }
    }

    void b(boolean z10) {
        this.f49345a = z10;
    }
}
