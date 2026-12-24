package De;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: SubscriberMethod.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f1736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f1737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f1738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f1739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f1740f;

    public o(Method method, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f1735a = method;
        this.f1736b = threadMode;
        this.f1737c = cls;
        this.f1738d = i10;
        this.f1739e = z10;
    }

    private synchronized void a() {
        if (this.f1740f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f1735a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f1735a.getName());
            sb2.append('(');
            sb2.append(this.f1737c.getName());
            this.f1740f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        a();
        o oVar = (o) obj;
        oVar.a();
        return this.f1740f.equals(oVar.f1740f);
    }

    public int hashCode() {
        return this.f1735a.hashCode();
    }
}
