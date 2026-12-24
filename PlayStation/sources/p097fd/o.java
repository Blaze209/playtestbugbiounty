package p097fd;

import Md.U;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.n0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.Collections;
import java.util.List;
import p188ld.r;

/* JADX INFO: compiled from: SignaturePropagator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f33663a = new a();

    /* JADX INFO: compiled from: SignaturePropagator.java */
    static class a implements o {
        a() {
        }

        private static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    objArr[0] = "descriptor";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i10 == 5 || i10 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p097fd.o
        public void a(InterfaceC1163b interfaceC1163b, List<String> list) {
            if (interfaceC1163b == null) {
                c(5);
            }
            if (list == null) {
                c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // p097fd.o
        public b b(r rVar, InterfaceC1166e interfaceC1166e, U u10, U u11, List<u0> list, List<n0> list2) {
            if (rVar == null) {
                c(0);
            }
            if (interfaceC1166e == null) {
                c(1);
            }
            if (u10 == null) {
                c(2);
            }
            if (list == null) {
                c(3);
            }
            if (list2 == null) {
                c(4);
            }
            return new b(u10, u11, list, list2, Collections.emptyList(), false);
        }
    }

    /* JADX INFO: compiled from: SignaturePropagator.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final U f33664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final U f33665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<u0> f33666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<n0> f33667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<String> f33668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f33669f;

        public b(U u10, U u11, List<u0> list, List<n0> list2, List<String> list3, boolean z10) {
            if (u10 == null) {
                a(0);
            }
            if (list == null) {
                a(1);
            }
            if (list2 == null) {
                a(2);
            }
            if (list3 == null) {
                a(3);
            }
            this.f33664a = u10;
            this.f33665b = u11;
            this.f33666c = list;
            this.f33667d = list2;
            this.f33668e = list3;
            this.f33669f = z10;
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
            switch (i10) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i10 == 4) {
                objArr[1] = "getReturnType";
            } else if (i10 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i10 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i10 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public List<String> b() {
            List<String> list = this.f33668e;
            if (list == null) {
                a(7);
            }
            return list;
        }

        public U c() {
            return this.f33665b;
        }

        public U d() {
            U u10 = this.f33664a;
            if (u10 == null) {
                a(4);
            }
            return u10;
        }

        public List<n0> e() {
            List<n0> list = this.f33667d;
            if (list == null) {
                a(6);
            }
            return list;
        }

        public List<u0> f() {
            List<u0> list = this.f33666c;
            if (list == null) {
                a(5);
            }
            return list;
        }

        public boolean g() {
            return this.f33669f;
        }
    }

    void a(InterfaceC1163b interfaceC1163b, List<String> list);

    b b(r rVar, InterfaceC1166e interfaceC1166e, U u10, U u11, List<u0> list, List<n0> list2);
}
