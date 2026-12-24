package Jd;

import java.util.List;
import kotlin.jvm.internal.l;
import p248pd.n;
import p248pd.q;
import p248pd.s;
import p248pd.u;
import p353wd.g;
import p353wd.i;

/* JADX INFO: compiled from: BuiltInSerializerProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Hd.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f4491r = new a();

    /* JADX WARN: Illegal instructions before constructor call */
    private a() {
        g gVarD = g.d();
        p263qd.b.a(gVarD);
        l.f(gVarD, "apply(...)");
        i.f<p248pd.l, Integer> packageFqName = p263qd.b.f45301a;
        l.f(packageFqName, "packageFqName");
        i.f<p248pd.d, List<p248pd.b>> constructorAnnotation = p263qd.b.f45303c;
        l.f(constructorAnnotation, "constructorAnnotation");
        i.f<p248pd.c, List<p248pd.b>> classAnnotation = p263qd.b.f45302b;
        l.f(classAnnotation, "classAnnotation");
        i.f<p248pd.i, List<p248pd.b>> functionAnnotation = p263qd.b.f45304d;
        l.f(functionAnnotation, "functionAnnotation");
        i.f<n, List<p248pd.b>> propertyAnnotation = p263qd.b.f45305e;
        l.f(propertyAnnotation, "propertyAnnotation");
        i.f<n, List<p248pd.b>> propertyGetterAnnotation = p263qd.b.f45306f;
        l.f(propertyGetterAnnotation, "propertyGetterAnnotation");
        i.f<n, List<p248pd.b>> propertySetterAnnotation = p263qd.b.f45307g;
        l.f(propertySetterAnnotation, "propertySetterAnnotation");
        i.f<p248pd.g, List<p248pd.b>> enumEntryAnnotation = p263qd.b.f45309i;
        l.f(enumEntryAnnotation, "enumEntryAnnotation");
        i.f<n, p248pd.b.C0487b.c> compileTimeValue = p263qd.b.f45308h;
        l.f(compileTimeValue, "compileTimeValue");
        i.f<u, List<p248pd.b>> parameterAnnotation = p263qd.b.f45310j;
        l.f(parameterAnnotation, "parameterAnnotation");
        i.f<q, List<p248pd.b>> typeAnnotation = p263qd.b.f45311k;
        l.f(typeAnnotation, "typeAnnotation");
        i.f<s, List<p248pd.b>> typeParameterAnnotation = p263qd.b.f45312l;
        l.f(typeParameterAnnotation, "typeParameterAnnotation");
        super(gVarD, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    private final String s(p323ud.c cVar) {
        if (cVar.d()) {
            return "default-package";
        }
        String strD = cVar.g().d();
        l.f(strD, "asString(...)");
        return strD;
    }

    public final String q(p323ud.c fqName) {
        l.g(fqName, "fqName");
        return s(fqName) + ".kotlin_builtins";
    }

    public final String r(p323ud.c fqName) {
        l.g(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        String strB = fqName.b();
        l.f(strB, "asString(...)");
        sb2.append(Zd.l.A(strB, '.', '/', false, 4, null));
        sb2.append('/');
        sb2.append(q(fqName));
        return sb2.toString();
    }
}
