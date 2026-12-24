package p279s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p340w0.f;

/* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
/* JADX INFO: loaded from: classes.dex */
class m extends l {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f45900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f45901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f45902c = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f45900a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f45900a, aVar.f45900a) && this.f45902c == aVar.f45902c && Objects.equals(this.f45901b, aVar.f45901b);
        }

        public int hashCode() {
            int iHashCode = this.f45900a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            String str = this.f45901b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return Long.hashCode(this.f45902c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    m(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    static m k(OutputConfiguration outputConfiguration) {
        return new m(new a(outputConfiguration));
    }

    @Override // p279s.p, s.k.a
    public void c(Surface surface) {
        ((OutputConfiguration) i()).addSurface(surface);
    }

    @Override // p279s.p, s.k.a
    public void d(long j10) {
        ((a) this.f45905a).f45902c = j10;
    }

    @Override // p279s.p, s.k.a
    public String e() {
        return ((a) this.f45905a).f45901b;
    }

    @Override // p279s.p, s.k.a
    public void f() {
        ((OutputConfiguration) i()).enableSurfaceSharing();
    }

    @Override // p279s.p, s.k.a
    public void g(String str) {
        ((a) this.f45905a).f45901b = str;
    }

    @Override // p279s.l, p279s.p, s.k.a
    public Object i() {
        f.a(this.f45905a instanceof a);
        return ((a) this.f45905a).f45900a;
    }

    @Override // p279s.p
    final boolean j() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    m(Object obj) {
        super(obj);
    }
}
