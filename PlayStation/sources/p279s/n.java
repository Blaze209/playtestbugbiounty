package p279s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p340w0.f;

/* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class n extends m {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f45903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f45904b = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f45903a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f45903a, aVar.f45903a) && this.f45904b == aVar.f45904b;
        }

        public int hashCode() {
            int iHashCode = this.f45903a.hashCode() ^ 31;
            return Long.hashCode(this.f45904b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    n(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    static n l(OutputConfiguration outputConfiguration) {
        return new n(new a(outputConfiguration));
    }

    @Override // p279s.m, p279s.p, s.k.a
    public void d(long j10) {
        ((a) this.f45905a).f45904b = j10;
    }

    @Override // p279s.m, p279s.p, s.k.a
    public String e() {
        return null;
    }

    @Override // p279s.m, p279s.p, s.k.a
    public void g(String str) {
        ((OutputConfiguration) i()).setPhysicalCameraId(str);
    }

    @Override // p279s.m, p279s.l, p279s.p, s.k.a
    public Object i() {
        f.a(this.f45905a instanceof a);
        return ((a) this.f45905a).f45903a;
    }

    n(Object obj) {
        super(obj);
    }
}
