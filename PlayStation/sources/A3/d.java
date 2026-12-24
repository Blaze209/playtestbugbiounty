package A3;

import java.util.List;

/* JADX INFO: compiled from: FloatKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends g<Float> {
    public d(List<L3.a<Float>> list) {
        super(list);
    }

    public float q() {
        return r(b(), d());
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
    float r(L3.a<Float> aVar, float f10) {
        Float f11;
        if (aVar.f5562b == null || aVar.f5563c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        L3.c<A> cVar = this.f460e;
        return (cVar == 0 || (f11 = (Float) cVar.b(aVar.f5567g, aVar.f5568h.floatValue(), aVar.f5562b, aVar.f5563c, f10, e(), f())) == null) ? K3.i.i(aVar.g(), aVar.d(), f10) : f11.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // A3.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float i(L3.a<Float> aVar, float f10) {
        return Float.valueOf(r(aVar, f10));
    }
}
