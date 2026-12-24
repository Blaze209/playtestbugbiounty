package Id;

import Vc.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProtoContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p278rd.c f3969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p278rd.g f3970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i0 f3971c;

    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class a extends N {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p248pd.c f3972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f3973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p323ud.b f3974f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p248pd.c.EnumC0491c f3975g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f3976h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f3977i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p248pd.c classProto, p278rd.c nameResolver, p278rd.g typeTable, i0 i0Var, a aVar) {
            super(nameResolver, typeTable, i0Var, null);
            kotlin.jvm.internal.l.g(classProto, "classProto");
            kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
            kotlin.jvm.internal.l.g(typeTable, "typeTable");
            this.f3972d = classProto;
            this.f3973e = aVar;
            this.f3974f = L.a(nameResolver, classProto.G0());
            p248pd.c.EnumC0491c enumC0491cD = p278rd.b.f45831f.d(classProto.F0());
            this.f3975g = enumC0491cD == null ? p248pd.c.EnumC0491c.CLASS : enumC0491cD;
            Boolean boolD = p278rd.b.f45832g.d(classProto.F0());
            kotlin.jvm.internal.l.f(boolD, "get(...)");
            this.f3976h = boolD.booleanValue();
            Boolean boolD2 = p278rd.b.f45833h.d(classProto.F0());
            kotlin.jvm.internal.l.f(boolD2, "get(...)");
            this.f3977i = boolD2.booleanValue();
        }

        @Override // Id.N
        public p323ud.c a() {
            return this.f3974f.a();
        }

        public final p323ud.b e() {
            return this.f3974f;
        }

        public final p248pd.c f() {
            return this.f3972d;
        }

        public final p248pd.c.EnumC0491c g() {
            return this.f3975g;
        }

        public final a h() {
            return this.f3973e;
        }

        public final boolean i() {
            return this.f3976h;
        }
    }

    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class b extends N {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p323ud.c f3978d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p323ud.c fqName, p278rd.c nameResolver, p278rd.g typeTable, i0 i0Var) {
            super(nameResolver, typeTable, i0Var, null);
            kotlin.jvm.internal.l.g(fqName, "fqName");
            kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
            kotlin.jvm.internal.l.g(typeTable, "typeTable");
            this.f3978d = fqName;
        }

        @Override // Id.N
        public p323ud.c a() {
            return this.f3978d;
        }
    }

    public /* synthetic */ N(p278rd.c cVar, p278rd.g gVar, i0 i0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, gVar, i0Var);
    }

    public abstract p323ud.c a();

    public final p278rd.c b() {
        return this.f3969a;
    }

    public final i0 c() {
        return this.f3971c;
    }

    public final p278rd.g d() {
        return this.f3970b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }

    private N(p278rd.c cVar, p278rd.g gVar, i0 i0Var) {
        this.f3969a = cVar;
        this.f3970b = gVar;
        this.f3971c = i0Var;
    }
}
