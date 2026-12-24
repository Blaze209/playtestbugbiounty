package Yc;

import Md.AbstractC0880f0;
import Md.C0907v;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.EnumC1167f;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import Vc.i0;
import Vc.n0;
import Vc.s0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Yc.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class C1249q extends AbstractC1242j {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final y0 f11521B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Fd.k f11522C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Ld.i<Set<p323ud.f>> f11523D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Wc.h f11524E;

    /* JADX INFO: renamed from: Yc.q$a */
    /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
    private class a extends Fd.l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Ld.g<p323ud.f, Collection<? extends h0>> f11525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Ld.g<p323ud.f, Collection<? extends a0>> f11526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Ld.i<Collection<InterfaceC1174m>> f11527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C1249q f11528e;

        /* JADX INFO: renamed from: Yc.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class C0167a implements Function1<p323ud.f, Collection<? extends h0>> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C1249q f11529q;

            C0167a(C1249q c1249q) {
                this.f11529q = c1249q;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends h0> invoke(p323ud.f fVar) {
                return a.this.m(fVar);
            }
        }

        /* JADX INFO: renamed from: Yc.q$a$b */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class b implements Function1<p323ud.f, Collection<? extends a0>> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C1249q f11531q;

            b(C1249q c1249q) {
                this.f11531q = c1249q;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends a0> invoke(p323ud.f fVar) {
                return a.this.n(fVar);
            }
        }

        /* JADX INFO: renamed from: Yc.q$a$c */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class c implements Fc.a<Collection<InterfaceC1174m>> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C1249q f11533q;

            c(C1249q c1249q) {
                this.f11533q = c1249q;
            }

            @Override // Fc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<InterfaceC1174m> invoke() {
                return a.this.l();
            }
        }

        /* JADX INFO: renamed from: Yc.q$a$d */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class d extends p383yd.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f11535a;

            d(Set set) {
                this.f11535a = set;
            }

            private static /* synthetic */ void f(int i10) {
                Object[] objArr = new Object[3];
                if (i10 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i10 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i10 == 1 || i10 == 2) {
                    objArr[2] = "conflict";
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
                p383yd.o.K(interfaceC1163b, null);
                this.f11535a.add(interfaceC1163b);
            }

            @Override // p383yd.m
            protected void e(InterfaceC1163b interfaceC1163b, InterfaceC1163b interfaceC1163b2) {
                if (interfaceC1163b == null) {
                    f(1);
                }
                if (interfaceC1163b2 == null) {
                    f(2);
                }
            }
        }

        public a(C1249q c1249q, Ld.n nVar) {
            if (nVar == null) {
                h(0);
            }
            this.f11528e = c1249q;
            this.f11525b = nVar.h(new C0167a(c1249q));
            this.f11526c = nVar.h(new b(c1249q));
            this.f11527d = nVar.f(new c(c1249q));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        private static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        str = "@NotNull method %s.%s must not return null";
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        i11 = 2;
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            } else {
                i11 = 2;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    objArr[0] = "name";
                    break;
                case 2:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[0] = "location";
                    break;
                case 3:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[2] = "getContributedFunctions";
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[2] = "computeFunctions";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection<InterfaceC1174m> l() {
            HashSet hashSet = new HashSet();
            for (p323ud.f fVar : (Set) this.f11528e.f11523D.invoke()) {
                p065dd.d dVar = p065dd.d.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(a(fVar, dVar));
                hashSet.addAll(c(fVar, dVar));
            }
            return hashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection<? extends h0> m(p323ud.f fVar) {
            if (fVar == null) {
                h(8);
            }
            return p(fVar, o().a(fVar, p065dd.d.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection<? extends a0> n(p323ud.f fVar) {
            if (fVar == null) {
                h(4);
            }
            return p(fVar, o().c(fVar, p065dd.d.FOR_NON_TRACKED_SCOPE));
        }

        private Fd.k o() {
            Fd.k kVarR = this.f11528e.l().r().iterator().next().r();
            if (kVarR == null) {
                h(9);
            }
            return kVarR;
        }

        private <D extends InterfaceC1163b> Collection<? extends D> p(p323ud.f fVar, Collection<? extends D> collection) {
            if (fVar == null) {
                h(10);
            }
            if (collection == null) {
                h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            p383yd.o.f50089f.v(fVar, collection, Collections.emptySet(), this.f11528e, new d(linkedHashSet));
            return linkedHashSet;
        }

        @Override // Fd.l, Fd.k
        public Collection<? extends h0> a(p323ud.f fVar, p065dd.b bVar) {
            if (fVar == null) {
                h(5);
            }
            if (bVar == null) {
                h(6);
            }
            Collection<? extends h0> collectionInvoke = this.f11525b.invoke(fVar);
            if (collectionInvoke == null) {
                h(7);
            }
            return collectionInvoke;
        }

        @Override // Fd.l, Fd.k
        public Set<p323ud.f> b() {
            Set<p323ud.f> set = (Set) this.f11528e.f11523D.invoke();
            if (set == null) {
                h(17);
            }
            return set;
        }

        @Override // Fd.l, Fd.k
        public Collection<? extends a0> c(p323ud.f fVar, p065dd.b bVar) {
            if (fVar == null) {
                h(1);
            }
            if (bVar == null) {
                h(2);
            }
            Collection<? extends a0> collectionInvoke = this.f11526c.invoke(fVar);
            if (collectionInvoke == null) {
                h(3);
            }
            return collectionInvoke;
        }

        @Override // Fd.l, Fd.k
        public Set<p323ud.f> d() {
            Set<p323ud.f> set = (Set) this.f11528e.f11523D.invoke();
            if (set == null) {
                h(19);
            }
            return set;
        }

        @Override // Fd.l, Fd.n
        public Collection<InterfaceC1174m> e(Fd.d dVar, Function1<? super p323ud.f, Boolean> function1) {
            if (dVar == null) {
                h(13);
            }
            if (function1 == null) {
                h(14);
            }
            Collection<InterfaceC1174m> collectionInvoke = this.f11527d.invoke();
            if (collectionInvoke == null) {
                h(15);
            }
            return collectionInvoke;
        }

        @Override // Fd.l, Fd.k
        public Set<p323ud.f> f() {
            Set<p323ud.f> setEmptySet = Collections.emptySet();
            if (setEmptySet == null) {
                h(18);
            }
            return setEmptySet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C1249q(Ld.n nVar, InterfaceC1166e interfaceC1166e, Md.U u10, p323ud.f fVar, Ld.i<Set<p323ud.f>> iVar, Wc.h hVar, i0 i0Var) {
        super(nVar, interfaceC1166e, fVar, i0Var, false);
        if (nVar == null) {
            A0(6);
        }
        if (interfaceC1166e == null) {
            A0(7);
        }
        if (u10 == null) {
            A0(8);
        }
        if (fVar == null) {
            A0(9);
        }
        if (iVar == null) {
            A0(10);
        }
        if (hVar == null) {
            A0(11);
        }
        if (i0Var == null) {
            A0(12);
        }
        this.f11524E = hVar;
        this.f11521B = new C0907v(this, Collections.emptyList(), Collections.singleton(u10), nVar);
        this.f11522C = new a(this, nVar);
        this.f11523D = iVar;
    }

    private static /* synthetic */ void A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "annotations";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            default:
                objArr[0] = "storageManager";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "containingClass";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static C1249q L0(Ld.n nVar, InterfaceC1166e interfaceC1166e, p323ud.f fVar, Ld.i<Set<p323ud.f>> iVar, Wc.h hVar, i0 i0Var) {
        if (nVar == null) {
            A0(0);
        }
        if (interfaceC1166e == null) {
            A0(1);
        }
        if (fVar == null) {
            A0(2);
        }
        if (iVar == null) {
            A0(3);
        }
        if (hVar == null) {
            A0(4);
        }
        if (i0Var == null) {
            A0(5);
        }
        return new C1249q(nVar, interfaceC1166e, interfaceC1166e.t(), fVar, iVar, hVar, i0Var);
    }

    @Override // Vc.InterfaceC1166e
    public boolean C() {
        return false;
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1166e> I() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(23);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1166e
    public boolean I0() {
        return false;
    }

    @Override // Vc.E
    public boolean J() {
        return false;
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1165d N() {
        return null;
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k O() {
        Fd.k.b bVar = Fd.k.b.f2600b;
        if (bVar == null) {
            A0(15);
        }
        return bVar;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1166e Q() {
        return null;
    }

    @Override // Yc.z
    public Fd.k Y(Nd.g gVar) {
        if (gVar == null) {
            A0(13);
        }
        Fd.k kVar = this.f11522C;
        if (kVar == null) {
            A0(14);
        }
        return kVar;
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        Wc.h hVar = this.f11524E;
        if (hVar == null) {
            A0(21);
        }
        return hVar;
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = C1180t.f10136e;
        if (abstractC1181u == null) {
            A0(20);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        EnumC1167f enumC1167f = EnumC1167f.ENUM_ENTRY;
        if (enumC1167f == null) {
            A0(18);
        }
        return enumC1167f;
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return false;
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        y0 y0Var = this.f11521B;
        if (y0Var == null) {
            A0(17);
        }
        return y0Var;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public Vc.F m() {
        Vc.F f10 = Vc.F.FINAL;
        if (f10 == null) {
            A0(19);
        }
        return f10;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1165d> n() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(16);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return false;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        List<n0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(22);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1166e
    public boolean x() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public s0<AbstractC0880f0> z0() {
        return null;
    }
}
