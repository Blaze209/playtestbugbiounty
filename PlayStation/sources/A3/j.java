package A3;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends g<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PathMeasure f493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i f494m;

    public j(List<? extends L3.a<PointF>> list) {
        super(list);
        this.f490i = new PointF();
        this.f491j = new float[2];
        this.f492k = new float[2];
        this.f493l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public PointF i(L3.a<PointF> aVar, float f10) {
        PointF pointF;
        i iVar = (i) aVar;
        Path pathK = iVar.k();
        L3.c<A> cVar = this.f460e;
        if (cVar != 0 && aVar.f5568h != null && (pointF = (PointF) cVar.b(iVar.f5567g, iVar.f5568h.floatValue(), (PointF) iVar.f5562b, (PointF) iVar.f5563c, e(), f10, f())) != null) {
            return pointF;
        }
        if (pathK == null) {
            return aVar.f5562b;
        }
        if (this.f494m != iVar) {
            this.f493l.setPath(pathK, false);
            this.f494m = iVar;
        }
        float length = this.f493l.getLength();
        float f11 = f10 * length;
        this.f493l.getPosTan(f11, this.f491j, this.f492k);
        PointF pointF2 = this.f490i;
        float[] fArr = this.f491j;
        pointF2.set(fArr[0], fArr[1]);
        if (f11 < 0.0f) {
            PointF pointF3 = this.f490i;
            float[] fArr2 = this.f492k;
            pointF3.offset(fArr2[0] * f11, fArr2[1] * f11);
        } else if (f11 > length) {
            PointF pointF4 = this.f490i;
            float[] fArr3 = this.f492k;
            float f12 = f11 - length;
            pointF4.offset(fArr3[0] * f12, fArr3[1] * f12);
        }
        return this.f490i;
    }
}
