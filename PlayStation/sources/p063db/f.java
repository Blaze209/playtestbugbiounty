package p063db;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: PushManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements PropertyChangeListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f31091e = "f";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static f f31092f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c> f31093a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f31094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f31095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31096d;

    /* JADX INFO: compiled from: PushManager.java */
    class a extends l {
        a() {
        }

        @Override // p063db.k
        public void a(g gVar, String str) {
            f.this.k(str);
        }

        @Override // p063db.k
        public void b(g gVar, byte[] bArr) {
            f.this.j(bArr);
        }

        @Override // p063db.k
        public void c(g gVar, int i10, String str, int i11) {
            if (f.this.f31095c != null) {
                f.this.f31095c.d(i10, str, i11);
            }
        }

        @Override // p063db.k
        public void d(g gVar, Throwable th) {
            if (f.this.f31095c != null) {
                f.this.f31095c.onConnectionFailed(th);
            }
        }

        @Override // p063db.k
        public void e(g gVar, int i10, String str, int i11) {
            if (f.this.f31095c != null) {
                f.this.f31095c.b(i10, str, i11);
            }
        }

        @Override // p063db.l, p063db.k
        public boolean f(g gVar, int i10, Throwable th) {
            return f.this.f31095c != null ? f.this.f31095c.a(i10, th) : super.f(gVar, i10, th);
        }

        @Override // p063db.k
        public void g(g gVar) {
            if (f.this.f31095c != null) {
                f.this.f31095c.onConnected();
            }
        }

        @Override // p063db.k
        public void h(g gVar, Throwable th) {
            if (f.this.f31095c != null) {
                f.this.f31095c.c(th);
            }
        }
    }

    /* JADX INFO: compiled from: PushManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31098a;

        static {
            int[] iArr = new int[o.values().length];
            f31098a = iArr;
            try {
                iArr[o.DISCONNECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31098a[o.CONNECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31098a[o.CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31098a[o.DISCONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: PushManager.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f31099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<String> f31100b;

        c(e eVar, List<String> list) {
            this.f31099a = eVar;
            this.f31100b = list;
        }
    }

    private f() {
    }

    private int g(o oVar) {
        int i10 = b.f31098a[this.f31094b.V().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 3) {
                return 3;
            }
            if (i10 == 4) {
                return 2;
            }
        }
        return 0;
    }

    private g h(h hVar) {
        g gVar = new g(hVar);
        gVar.g0(new a());
        return gVar;
    }

    private void i(int i10) {
        synchronized (this.f31093a) {
            try {
                Iterator<c> it = this.f31093a.iterator();
                while (it.hasNext()) {
                    it.next().f31099a.onConnectionStatusChanged(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(byte[] bArr) {
        synchronized (this.f31093a) {
            try {
                Iterator<c> it = this.f31093a.iterator();
                while (it.hasNext()) {
                    it.next().f31099a.onReceiveData(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        synchronized (this.f31093a) {
            try {
                String strM = m(str);
                if (strM == null) {
                    return;
                }
                for (c cVar : this.f31093a) {
                    if (cVar.f31100b.isEmpty()) {
                        cVar.f31099a.onReceiveMessage(str);
                    } else if (cVar.f31100b.contains(strM)) {
                        cVar.f31099a.onReceiveMessage(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String m(String str) {
        try {
            String string = new JSONObject(str).getString("dataType");
            p063db.b.a(f31091e, "dataType=" + string);
            return string;
        } catch (Exception e10) {
            p063db.b.c(f31091e, e10.getMessage());
            e10.printStackTrace();
            return null;
        }
    }

    public static f n() {
        if (f31092f == null) {
            f31092f = new f();
        }
        return f31092f;
    }

    public boolean d(List<String> list, e eVar) {
        return this.f31093a.add(new c(eVar, list));
    }

    public void e(j jVar, String str) throws i {
        if (this.f31094b == null) {
            throw new i(i.a.INVALID_PROXY_CLASS);
        }
        if (jVar == null) {
            throw new i(i.a.BAD_REQUEST);
        }
        if (jVar == j.INVALID) {
            throw new i(i.a.BAD_REQUEST);
        }
        if (str == null) {
            throw new i(i.a.BAD_REQUEST);
        }
        try {
            int length = str.getBytes("UTF-8").length;
            if (length < 1 || length > 60) {
                throw new i(i.a.BAD_REQUEST);
            }
            this.f31094b.F(jVar, str);
        } catch (Exception unused) {
            throw new i(i.a.BAD_REQUEST);
        }
    }

    public void f(String str, q qVar, String str2) throws i {
        if (this.f31094b == null) {
            throw new i(i.a.INVALID_PROXY_CLASS);
        }
        if (qVar == null) {
            throw new i(i.a.BAD_REQUEST);
        }
        if (qVar == q.INVALID) {
            throw new i(i.a.BAD_REQUEST);
        }
        if (str2 == null) {
            throw new i(i.a.BAD_REQUEST);
        }
        try {
            int length = str2.getBytes("UTF-8").length;
            if (length < 1 || length > 60) {
                throw new i(i.a.BAD_REQUEST);
            }
            this.f31094b.G(str, qVar, str2);
        } catch (Exception unused) {
            throw new i(i.a.BAD_REQUEST);
        }
    }

    public int l() {
        return this.f31096d;
    }

    public int o() {
        return this.f31094b.X();
    }

    public void p(h hVar) {
        if (this.f31094b != null) {
            throw new IllegalStateException("This instance is already initialized.");
        }
        g gVarH = h(hVar);
        this.f31094b = gVarH;
        gVarH.A(this);
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        String str = f31091e;
        p063db.b.a(str, "propertyChange: Property Changed:");
        if (propertyChangeEvent == null) {
            p063db.b.a(str, "propertyChange: propertyChangeEvent object is null.");
            return;
        }
        Object source = propertyChangeEvent.getSource();
        if (source == null) {
            p063db.b.a(str, "propertyChange: source is null.");
            return;
        }
        String propertyName = propertyChangeEvent.getPropertyName();
        if (propertyName == null) {
            p063db.b.a(str, "propertyChange: propertyName is null.");
            return;
        }
        p063db.b.a(str, "propertyChange: Property Changed: [" + source.toString() + "." + propertyName + "]");
        if ((source instanceof g) && "connectionState".equals(propertyName)) {
            int iG = g((o) propertyChangeEvent.getNewValue());
            this.f31096d = iG;
            i(iG);
            p063db.b.a(str, "propertyChange: Property Changed: newValue: " + this.f31096d);
        }
    }

    public boolean q(e eVar) {
        for (c cVar : this.f31093a) {
            if (cVar.f31099a == eVar) {
                return this.f31093a.remove(cVar);
            }
        }
        return false;
    }

    public void r(d dVar) throws i {
        g gVar = this.f31094b;
        if (gVar == null) {
            throw new IllegalStateException("This instance has not been initialized yet.");
        }
        this.f31095c = dVar;
        gVar.n0();
    }

    public void s() {
        g gVar = this.f31094b;
        if (gVar != null) {
            gVar.q0();
        }
    }
}
