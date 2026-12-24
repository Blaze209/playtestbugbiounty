package A;

import android.hardware.camera2.CaptureResult;

/* JADX INFO: renamed from: A.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0652z {

    /* JADX INFO: renamed from: A.z$a */
    /* JADX INFO: compiled from: CameraCaptureResult.java */
    public static final class a implements InterfaceC0652z {
        public static InterfaceC0652z a() {
            return new a();
        }

        @Override // A.InterfaceC0652z
        public long b() {
            return -1L;
        }

        @Override // A.InterfaceC0652z
        public i1 c() {
            return i1.b();
        }

        @Override // A.InterfaceC0652z
        public EnumC0648x e() {
            return EnumC0648x.UNKNOWN;
        }

        @Override // A.InterfaceC0652z
        public EnumC0650y f() {
            return EnumC0650y.UNKNOWN;
        }

        @Override // A.InterfaceC0652z
        public EnumC0646w g() {
            return EnumC0646w.UNKNOWN;
        }

        @Override // A.InterfaceC0652z
        public EnumC0642u h() {
            return EnumC0642u.UNKNOWN;
        }

        @Override // A.InterfaceC0652z
        public EnumC0640t i() {
            return EnumC0640t.UNKNOWN;
        }

        @Override // A.InterfaceC0652z
        public CaptureResult j() {
            return null;
        }

        @Override // A.InterfaceC0652z
        public EnumC0638s k() {
            return EnumC0638s.UNKNOWN;
        }

        @Override // A.InterfaceC0652z
        public EnumC0644v l() {
            return EnumC0644v.UNKNOWN;
        }
    }

    long b();

    i1 c();

    default void d(D.i.b bVar) {
        bVar.g(f());
    }

    EnumC0648x e();

    EnumC0650y f();

    EnumC0646w g();

    EnumC0642u h();

    EnumC0640t i();

    default CaptureResult j() {
        return null;
    }

    EnumC0638s k();

    EnumC0644v l();
}
