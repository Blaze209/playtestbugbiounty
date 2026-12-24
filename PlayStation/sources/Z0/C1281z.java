package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: renamed from: Z0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: classes.dex */
public class C1281z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12406c = p037c1.S.L0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12407d = p037c1.S.L0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12409b;

    public C1281z(String str, String str2) {
        this.f12408a = p037c1.S.e1(str);
        this.f12409b = str2;
    }

    public static C1281z a(Bundle bundle) {
        return new C1281z(bundle.getString(f12406c), (String) C1774a.f(bundle.getString(f12407d)));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f12408a;
        if (str != null) {
            bundle.putString(f12406c, str);
        }
        bundle.putString(f12407d, this.f12409b);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1281z c1281z = (C1281z) obj;
        return p037c1.S.f(this.f12408a, c1281z.f12408a) && p037c1.S.f(this.f12409b, c1281z.f12409b);
    }

    public int hashCode() {
        int iHashCode = this.f12409b.hashCode() * 31;
        String str = this.f12408a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
