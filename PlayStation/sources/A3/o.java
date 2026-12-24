package A3;

import java.util.List;

/* JADX INFO: compiled from: TextKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends g<D3.b> {

    /* JADX INFO: compiled from: TextKeyframeAnimation.java */
    class a extends L3.c<D3.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ L3.b f508d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ L3.c f509e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ D3.b f510f;

        a(L3.b bVar, L3.c cVar, D3.b bVar2) {
            this.f508d = bVar;
            this.f509e = cVar;
            this.f510f = bVar2;
        }

        @Override // L3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public D3.b a(L3.b<D3.b> bVar) {
            this.f508d.h(bVar.f(), bVar.a(), bVar.g().f1559a, bVar.b().f1559a, bVar.d(), bVar.c(), bVar.e());
            String str = (String) this.f509e.a(this.f508d);
            D3.b bVarB = bVar.c() == 1.0f ? bVar.b() : bVar.g();
            this.f510f.a(str, bVarB.f1560b, bVarB.f1561c, bVarB.f1562d, bVarB.f1563e, bVarB.f1564f, bVarB.f1565g, bVarB.f1566h, bVarB.f1567i, bVarB.f1568j, bVarB.f1569k, bVarB.f1570l, bVarB.f1571m);
            return this.f510f;
        }
    }

    public o(List<L3.a<D3.b>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // A3.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public D3.b i(L3.a<D3.b> aVar, float f10) {
        D3.b bVar;
        L3.c<A> cVar = this.f460e;
        if (cVar == 0) {
            return (f10 != 1.0f || (bVar = aVar.f5563c) == null) ? aVar.f5562b : bVar;
        }
        float f11 = aVar.f5567g;
        Float f12 = aVar.f5568h;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        D3.b bVar2 = aVar.f5562b;
        D3.b bVar3 = bVar2;
        D3.b bVar4 = aVar.f5563c;
        return (D3.b) cVar.b(f11, fFloatValue, bVar3, bVar4 == null ? bVar2 : bVar4, f10, d(), f());
    }

    public void r(L3.c<String> cVar) {
        super.o(new a(new L3.b(), cVar, new D3.b()));
    }
}
