package p097fd;

import Id.InterfaceC0770w;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p323ud.f;
import p383yd.m;
import p383yd.o;

/* JADX INFO: compiled from: DescriptorResolverUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: fd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DescriptorResolverUtils.java */
    static class C0398a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0770w f33631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f33632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f33633c;

        /* JADX INFO: renamed from: fd.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorResolverUtils.java */
        class C0399a implements Function1<InterfaceC1163b, E> {
            C0399a() {
            }

            private static /* synthetic */ void a(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public E invoke(InterfaceC1163b interfaceC1163b) {
                if (interfaceC1163b == null) {
                    a(0);
                }
                C0398a.this.f33631a.b(interfaceC1163b);
                return E.f45250a;
            }
        }

        C0398a(InterfaceC0770w interfaceC0770w, Set set, boolean z10) {
            this.f33631a = interfaceC0770w;
            this.f33632b = set;
            this.f33633c = z10;
        }

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "fromSuper";
            } else if (i10 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i10 == 3) {
                objArr[0] = "member";
            } else if (i10 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p383yd.n
        public void a(InterfaceC1163b interfaceC1163b) {
            if (interfaceC1163b == null) {
                f(0);
            }
            o.K(interfaceC1163b, new C0399a());
            this.f33632b.add(interfaceC1163b);
        }

        @Override // p383yd.n
        public void d(InterfaceC1163b interfaceC1163b, Collection<? extends InterfaceC1163b> collection) {
            if (interfaceC1163b == null) {
                f(3);
            }
            if (collection == null) {
                f(4);
            }
            if (!this.f33633c || interfaceC1163b.i() == InterfaceC1163b.a.FAKE_OVERRIDE) {
                super.d(interfaceC1163b, collection);
            }
        }

        @Override // p383yd.m
        public void e(InterfaceC1163b interfaceC1163b, InterfaceC1163b interfaceC1163b2) {
            if (interfaceC1163b == null) {
                f(1);
            }
            if (interfaceC1163b2 == null) {
                f(2);
            }
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static u0 b(f fVar, InterfaceC1166e interfaceC1166e) {
        if (fVar == null) {
            a(19);
        }
        if (interfaceC1166e == null) {
            a(20);
        }
        Collection<InterfaceC1165d> collectionN = interfaceC1166e.n();
        if (collectionN.size() != 1) {
            return null;
        }
        for (u0 u0Var : collectionN.iterator().next().h()) {
            if (u0Var.getName().equals(fVar)) {
                return u0Var;
            }
        }
        return null;
    }

    private static <D extends InterfaceC1163b> Collection<D> c(f fVar, Collection<D> collection, Collection<D> collection2, InterfaceC1166e interfaceC1166e, InterfaceC0770w interfaceC0770w, o oVar, boolean z10) {
        if (fVar == null) {
            a(12);
        }
        if (collection == null) {
            a(13);
        }
        if (collection2 == null) {
            a(14);
        }
        if (interfaceC1166e == null) {
            a(15);
        }
        if (interfaceC0770w == null) {
            a(16);
        }
        if (oVar == null) {
            a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        oVar.v(fVar, collection, collection2, interfaceC1166e, new C0398a(interfaceC0770w, linkedHashSet, z10));
        return linkedHashSet;
    }

    public static <D extends InterfaceC1163b> Collection<D> d(f fVar, Collection<D> collection, Collection<D> collection2, InterfaceC1166e interfaceC1166e, InterfaceC0770w interfaceC0770w, o oVar) {
        if (fVar == null) {
            a(0);
        }
        if (collection == null) {
            a(1);
        }
        if (collection2 == null) {
            a(2);
        }
        if (interfaceC1166e == null) {
            a(3);
        }
        if (interfaceC0770w == null) {
            a(4);
        }
        if (oVar == null) {
            a(5);
        }
        return c(fVar, collection, collection2, interfaceC1166e, interfaceC0770w, oVar, false);
    }

    public static <D extends InterfaceC1163b> Collection<D> e(f fVar, Collection<D> collection, Collection<D> collection2, InterfaceC1166e interfaceC1166e, InterfaceC0770w interfaceC0770w, o oVar) {
        if (fVar == null) {
            a(6);
        }
        if (collection == null) {
            a(7);
        }
        if (collection2 == null) {
            a(8);
        }
        if (interfaceC1166e == null) {
            a(9);
        }
        if (interfaceC0770w == null) {
            a(10);
        }
        if (oVar == null) {
            a(11);
        }
        return c(fVar, collection, collection2, interfaceC1166e, interfaceC0770w, oVar, true);
    }
}
