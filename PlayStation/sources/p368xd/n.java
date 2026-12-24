package p368xd;

import Md.E0;
import Md.U;
import Sc.j;
import Vc.EnumC1167f;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1174m;
import Vc.m0;
import Vc.u0;
import Wc.c;
import Wc.e;
import app.notifee.core.event.BlockStateEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.Q;
import p323ud.d;
import p323ud.f;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f49711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f49712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f49713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f49714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f49715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f49716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f49717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f49718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f49719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f49720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f49721l;

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {

        /* JADX INFO: renamed from: xd.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public /* synthetic */ class C0585a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49722a;

            static {
                int[] iArr = new int[EnumC1167f.values().length];
                try {
                    iArr[EnumC1167f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1167f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1167f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC1167f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC1167f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC1167f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f49722a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(InterfaceC1170i classifier) {
            l.g(classifier, "classifier");
            if (classifier instanceof m0) {
                return "typealias";
            }
            if (!(classifier instanceof InterfaceC1166e)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            InterfaceC1166e interfaceC1166e = (InterfaceC1166e) classifier;
            if (interfaceC1166e.x()) {
                return "companion object";
            }
            switch (C0585a.f49722a[interfaceC1166e.i().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return "annotation class";
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return "enum entry";
                default:
                    throw new p262qc.l();
            }
        }

        public final n b(Function1<? super w, E> changeOptions) {
            l.g(changeOptions, "changeOptions");
            z zVar = new z();
            changeOptions.invoke(zVar);
            zVar.q0();
            return new u(zVar);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public interface b {

        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f49723a = new a();

            private a() {
            }

            @Override // xd.n.b
            public void a(u0 parameter, int i10, int i11, StringBuilder builder) {
                l.g(parameter, "parameter");
                l.g(builder, "builder");
                if (i10 != i11 - 1) {
                    builder.append(", ");
                }
            }

            @Override // xd.n.b
            public void b(u0 parameter, int i10, int i11, StringBuilder builder) {
                l.g(parameter, "parameter");
                l.g(builder, "builder");
            }

            @Override // xd.n.b
            public void c(int i10, StringBuilder builder) {
                l.g(builder, "builder");
                builder.append("(");
            }

            @Override // xd.n.b
            public void d(int i10, StringBuilder builder) {
                l.g(builder, "builder");
                builder.append(")");
            }
        }

        void a(u0 u0Var, int i10, int i11, StringBuilder sb2);

        void b(u0 u0Var, int i10, int i11, StringBuilder sb2);

        void c(int i10, StringBuilder sb2);

        void d(int i10, StringBuilder sb2);
    }

    static {
        a aVar = new a(null);
        f49710a = aVar;
        f49711b = aVar.b(C3318c.f49699q);
        f49712c = aVar.b(C3320e.f49701q);
        f49713d = aVar.b(C3321f.f49702q);
        f49714e = aVar.b(C3322g.f49703q);
        f49715f = aVar.b(h.f49704q);
        f49716g = aVar.b(i.f49705q);
        f49717h = aVar.b(j.f49706q);
        f49718i = aVar.b(k.f49707q);
        f49719j = aVar.b(l.f49708q);
        f49720k = aVar.b(m.f49709q);
        f49721l = aVar.b(C3319d.f49700q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E A(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.f(false);
        withOptions.e(Q.d());
        withOptions.a(InterfaceC3317b.C0584b.f49697a);
        withOptions.r(true);
        withOptions.n(D.NONE);
        withOptions.l(true);
        withOptions.k(true);
        withOptions.h(true);
        withOptions.d(true);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E B(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.a(InterfaceC3317b.C0584b.f49697a);
        withOptions.n(D.ONLY_NON_SYNTHESIZED);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E C(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.e(Q.d());
        return E.f45250a;
    }

    public static /* synthetic */ String Q(n nVar, c cVar, e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        return nVar.P(cVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E s(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.f(false);
        withOptions.e(Q.d());
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E t(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.f(false);
        withOptions.e(Q.d());
        withOptions.h(true);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E u(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.f(false);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E v(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.e(Q.d());
        withOptions.a(InterfaceC3317b.C0584b.f49697a);
        withOptions.n(D.ONLY_NON_SYNTHESIZED);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E w(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.j(true);
        withOptions.a(InterfaceC3317b.a.f49696a);
        withOptions.e(v.f49751w);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E x(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.e(v.f49750v);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E y(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.e(v.f49751w);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E z(w withOptions) {
        l.g(withOptions, "$this$withOptions");
        withOptions.i(F.HTML);
        withOptions.e(v.f49751w);
        return E.f45250a;
    }

    public abstract String O(InterfaceC1174m interfaceC1174m);

    public abstract String P(c cVar, e eVar);

    public abstract String R(String str, String str2, j jVar);

    public abstract String S(d dVar);

    public abstract String T(f fVar, boolean z10);

    public abstract String U(U u10);

    public abstract String V(E0 e10);

    public final n W(Function1<? super w, E> changeOptions) {
        l.g(changeOptions, "changeOptions");
        l.e(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        z zVarU = ((u) this).K0().u();
        changeOptions.invoke(zVarU);
        zVarU.q0();
        return new u(zVarU);
    }
}
