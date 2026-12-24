package p097fd;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.a0;
import Vc.h0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import p188ld.g;
import p188ld.l;
import p188ld.n;
import p188ld.q;
import p323ud.c;

/* JADX INFO: compiled from: JavaResolverCache.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f33656a = new a();

    /* JADX INFO: compiled from: JavaResolverCache.java */
    static class a implements j {
        a() {
        }

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    objArr[0] = "field";
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[2] = "recordField";
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p097fd.j
        public InterfaceC1166e a(c cVar) {
            if (cVar != null) {
                return null;
            }
            f(0);
            return null;
        }

        @Override // p097fd.j
        public void b(l lVar, InterfaceC1173l interfaceC1173l) {
            if (lVar == null) {
                f(3);
            }
            if (interfaceC1173l == null) {
                f(4);
            }
        }

        @Override // p097fd.j
        public void c(n nVar, a0 a0Var) {
            if (nVar == null) {
                f(5);
            }
            if (a0Var == null) {
                f(6);
            }
        }

        @Override // p097fd.j
        public void d(g gVar, InterfaceC1166e interfaceC1166e) {
            if (gVar == null) {
                f(7);
            }
            if (interfaceC1166e == null) {
                f(8);
            }
        }

        @Override // p097fd.j
        public void e(q qVar, h0 h0Var) {
            if (qVar == null) {
                f(1);
            }
            if (h0Var == null) {
                f(2);
            }
        }
    }

    InterfaceC1166e a(c cVar);

    void b(l lVar, InterfaceC1173l interfaceC1173l);

    void c(n nVar, a0 a0Var);

    void d(g gVar, InterfaceC1166e interfaceC1166e);

    void e(q qVar, h0 h0Var);
}
