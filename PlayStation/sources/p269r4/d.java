package p269r4;

import X3.f;
import java.security.MessageDigest;
import p284s4.j;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f45605b;

    public d(Object obj) {
        this.f45605b = j.d(obj);
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f45605b.toString().getBytes(f.f10682a));
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f45605b.equals(((d) obj).f45605b);
        }
        return false;
    }

    @Override // X3.f
    public int hashCode() {
        return this.f45605b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f45605b + '}';
    }
}
