package p279s;

import android.util.Size;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import p340w0.f;

/* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class p implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f45905a;

    /* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Surface> f45906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Size f45907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f45908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f45909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f45910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f45911f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f45912g;

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f45907b.equals(aVar.f45907b) || this.f45908c != aVar.f45908c || this.f45909d != aVar.f45909d || this.f45911f != aVar.f45911f || this.f45912g != aVar.f45912g || !Objects.equals(this.f45910e, aVar.f45910e)) {
                return false;
            }
            int iMin = Math.min(this.f45906a.size(), aVar.f45906a.size());
            for (int i10 = 0; i10 < iMin; i10++) {
                if (this.f45906a.get(i10) != aVar.f45906a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f45906a.hashCode() ^ 31;
            int i10 = this.f45909d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f45907b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f45908c ^ ((iHashCode2 << 5) - iHashCode2);
            int i12 = (this.f45911f ? 1 : 0) ^ ((i11 << 5) - i11);
            int i13 = (i12 << 5) - i12;
            String str = this.f45910e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i13;
            return Long.hashCode(this.f45912g) ^ ((iHashCode3 << 5) - iHashCode3);
        }
    }

    p(Object obj) {
        this.f45905a = obj;
    }

    @Override // s.k.a
    public Surface a() {
        List<Surface> list = ((a) this.f45905a).f45906a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    @Override // s.k.a
    public void c(Surface surface) {
        f.h(surface, "Surface must not be null");
        if (a() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!j()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // s.k.a
    public void d(long j10) {
        ((a) this.f45905a).f45912g = j10;
    }

    @Override // s.k.a
    public String e() {
        return ((a) this.f45905a).f45910e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return Objects.equals(this.f45905a, ((p) obj).f45905a);
        }
        return false;
    }

    @Override // s.k.a
    public void f() {
        ((a) this.f45905a).f45911f = true;
    }

    @Override // s.k.a
    public void g(String str) {
        ((a) this.f45905a).f45910e = str;
    }

    public int hashCode() {
        return this.f45905a.hashCode();
    }

    @Override // s.k.a
    public Object i() {
        return null;
    }

    boolean j() {
        return ((a) this.f45905a).f45911f;
    }

    @Override // s.k.a
    public void b(long j10) {
    }

    @Override // s.k.a
    public void h(int i10) {
    }
}
