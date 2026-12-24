package A3;

import java.util.List;

/* JADX INFO: compiled from: ScaleKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends g<L3.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final L3.d f496i;

    public l(List<L3.a<L3.d>> list) {
        super(list);
        this.f496i = new L3.d();
    }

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
    public L3.d i(L3.a<L3.d> aVar, float f10) {
        L3.d dVar;
        L3.d dVar2;
        L3.d dVar3 = aVar.f5562b;
        if (dVar3 == null || (dVar = aVar.f5563c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        L3.d dVar4 = dVar3;
        L3.d dVar5 = dVar;
        L3.c<A> cVar = this.f460e;
        if (cVar != 0 && (dVar2 = (L3.d) cVar.b(aVar.f5567g, aVar.f5568h.floatValue(), dVar4, dVar5, f10, e(), f())) != null) {
            return dVar2;
        }
        this.f496i.d(K3.i.i(dVar4.b(), dVar5.b(), f10), K3.i.i(dVar4.c(), dVar5.c(), f10));
        return this.f496i;
    }
}
