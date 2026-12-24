package A3;

import android.graphics.Path;
import java.util.List;
import p388z3.s;

/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends a<F3.o, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F3.o f497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Path f500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<s> f501m;

    public m(List<L3.a<F3.o>> list) {
        super(list);
        this.f497i = new F3.o();
        this.f498j = new Path();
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
    public Path i(L3.a<F3.o> aVar, float f10) {
        F3.o oVar = aVar.f5562b;
        F3.o oVar2 = aVar.f5563c;
        this.f497i.c(oVar, oVar2 == null ? oVar : oVar2, f10);
        F3.o oVarB = this.f497i;
        List<s> list = this.f501m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                oVarB = this.f501m.get(size).b(oVarB);
            }
        }
        K3.i.h(oVarB, this.f498j);
        if (this.f460e == null) {
            return this.f498j;
        }
        if (this.f499k == null) {
            this.f499k = new Path();
            this.f500l = new Path();
        }
        K3.i.h(oVar, this.f499k);
        if (oVar2 != null) {
            K3.i.h(oVar2, this.f500l);
        }
        L3.c<A> cVar = this.f460e;
        float f11 = aVar.f5567g;
        float fFloatValue = aVar.f5568h.floatValue();
        Path path = this.f499k;
        return (Path) cVar.b(f11, fFloatValue, path, oVar2 == null ? path : this.f500l, f10, e(), f());
    }

    public void r(List<s> list) {
        this.f501m = list;
    }
}
