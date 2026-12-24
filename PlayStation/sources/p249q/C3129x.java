package p249q;

import A.H;
import A.J;
import A.T;
import A.U;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p264r.C3151g;
import p264r.O;
import p354x.C3236g0;
import p354x.C3252q;
import p354x.C3253s;
import p369y.a;

/* JADX INFO: renamed from: q.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3129x implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f44557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U f44558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T f44559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final O f44560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f44561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C3090j1 f44562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f44563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, Y> f44564i = new HashMap();

    public C3129x(Context context, U u10, C3252q c3252q, long j10) {
        this.f44556a = context;
        this.f44558c = u10;
        O oB = O.b(context, u10.c());
        this.f44560e = oB;
        this.f44562g = C3090j1.c(context);
        this.f44561f = e(T0.b(this, c3252q));
        p324v.a aVar = new p324v.a(oB);
        this.f44557b = aVar;
        T t10 = new T(aVar, 1);
        this.f44559d = t10;
        aVar.b(t10);
        this.f44563h = j10;
    }

    private List<String> e(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (S0.a(this.f44560e, str)) {
                arrayList.add(str);
            } else {
                C3236g0.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    @Override // A.H
    public Set<String> a() {
        return new LinkedHashSet(this.f44561f);
    }

    @Override // A.H
    public J b(String str) {
        if (this.f44561f.contains(str)) {
            return new Q(this.f44556a, this.f44560e, str, f(str), this.f44557b, this.f44559d, this.f44558c.b(), this.f44558c.c(), this.f44562g, this.f44563h);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // A.H
    public a d() {
        return this.f44557b;
    }

    Y f(String str) throws C3253s {
        try {
            Y y10 = this.f44564i.get(str);
            if (y10 != null) {
                return y10;
            }
            Y y11 = new Y(str, this.f44560e);
            this.f44564i.put(str, y11);
            return y11;
        } catch (C3151g e10) {
            throw V0.a(e10);
        }
    }

    @Override // A.H
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public O c() {
        return this.f44560e;
    }
}
