package p063db;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: WebSocketStateMachine.java */
/* JADX INFO: loaded from: classes2.dex */
class p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f31180g = "p";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f31181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f31182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<c, d> f31183c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f31184d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f31185e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PropertyChangeSupport f31186f = new PropertyChangeSupport(this);

    /* JADX INFO: compiled from: WebSocketStateMachine.java */
    class a implements d {
        a() {
        }

        @Override // db.p.d
        public void a(p pVar, o oVar, o oVar2) {
            p063db.b.a(p.f31180g, String.format("State Change: from=%s, to=%s", oVar.name(), oVar2.name()));
        }
    }

    /* JADX INFO: compiled from: WebSocketStateMachine.java */
    class b implements d {
        b() {
        }

        @Override // db.p.d
        public void a(p pVar, o oVar, o oVar2) {
            p063db.b.d(p.f31180g, String.format("Invalid State Update: from=%s, to=%s", oVar.name(), oVar2.name()));
            pVar.i(o.DISCONNECT);
        }
    }

    /* JADX INFO: compiled from: WebSocketStateMachine.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        o f31189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        o f31190b;

        c(o oVar, o oVar2) {
            this.f31189a = oVar;
            this.f31190b = oVar2;
        }
    }

    /* JADX INFO: compiled from: WebSocketStateMachine.java */
    interface d {
        void a(p pVar, o oVar, o oVar2);
    }

    p(g gVar) {
        this.f31181a = gVar;
        i(o.DISCONNECT);
        j();
    }

    private void j() {
        Map<c, d> map = this.f31183c;
        o oVar = o.DISCONNECT;
        map.put(new c(oVar, oVar), this.f31184d);
        Map<c, d> map2 = this.f31183c;
        o oVar2 = o.CONNECTING;
        map2.put(new c(oVar, oVar2), this.f31184d);
        this.f31183c.put(new c(oVar2, oVar), this.f31184d);
        Map<c, d> map3 = this.f31183c;
        o oVar3 = o.CONNECT;
        map3.put(new c(oVar2, oVar3), this.f31184d);
        Map<c, d> map4 = this.f31183c;
        o oVar4 = o.DISCONNECTING;
        map4.put(new c(oVar2, oVar4), this.f31184d);
        this.f31183c.put(new c(oVar3, oVar), this.f31184d);
        this.f31183c.put(new c(oVar3, oVar4), this.f31184d);
        this.f31183c.put(new c(oVar4, oVar), this.f31184d);
    }

    public void b(PropertyChangeListener propertyChangeListener) {
        this.f31186f.addPropertyChangeListener(propertyChangeListener);
    }

    o c() {
        return this.f31182b;
    }

    boolean d() {
        return this.f31182b == o.CONNECT;
    }

    boolean e() {
        return this.f31182b == o.CONNECTING;
    }

    boolean f() {
        return this.f31182b == o.DISCONNECT;
    }

    boolean g() {
        return this.f31182b == o.DISCONNECTING;
    }

    boolean h(o oVar) {
        boolean z10;
        p063db.b.d(f31180g, "moveToState: From: '" + this.f31182b.name() + "' to '" + oVar.name() + "'");
        Iterator<c> it = this.f31183c.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            c next = it.next();
            if (next.f31189a == this.f31182b && next.f31190b == oVar) {
                this.f31183c.get(next).a(this, this.f31182b, oVar);
                i(oVar);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            this.f31185e.a(this, this.f31182b, oVar);
        }
        return z10;
    }

    void i(o oVar) {
        o oVar2 = this.f31182b;
        this.f31182b = oVar;
        this.f31186f.firePropertyChange("currentState", oVar2, oVar);
    }
}
