package Oc;

import Mc.g;
import Mc.o;
import Mc.v;
import Pc.A;
import Pc.K0;
import Pc.U0;
import Pc.j1;
import Qc.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\f\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"/\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\r8F¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LMc/l;", "Ljava/lang/reflect/Field;", "b", "(LMc/l;)Ljava/lang/reflect/Field;", "javaField", "Ljava/lang/reflect/Method;", "c", "(LMc/l;)Ljava/lang/reflect/Method;", "javaGetter", "LMc/h;", "e", "(LMc/h;)Ljava/lang/reflect/Method;", "javaSetter", "LMc/g;", "d", "(LMc/g;)Ljava/lang/reflect/Method;", "javaMethod", "T", "Ljava/lang/reflect/Constructor;", "a", "(LMc/g;)Ljava/lang/reflect/Constructor;", "getJavaConstructor$annotations", "(LMc/g;)V", "javaConstructor", "LMc/o;", "Ljava/lang/reflect/Type;", "f", "(LMc/o;)Ljava/lang/reflect/Type;", "javaType", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final <T> Constructor<T> a(g<? extends T> gVar) {
        h<?> hVarQ;
        l.g(gVar, "<this>");
        A<?> aB = j1.b(gVar);
        Member memberB = (aB == null || (hVarQ = aB.Q()) == null) ? null : hVarQ.b();
        if (memberB instanceof Constructor) {
            return (Constructor) memberB;
        }
        return null;
    }

    public static final Field b(Mc.l<?> lVar) {
        l.g(lVar, "<this>");
        K0<?> k0D = j1.d(lVar);
        if (k0D != null) {
            return k0D.h0();
        }
        return null;
    }

    public static final Method c(Mc.l<?> lVar) {
        l.g(lVar, "<this>");
        return d(lVar.g0());
    }

    public static final Method d(g<?> gVar) {
        h<?> hVarQ;
        l.g(gVar, "<this>");
        A<?> aB = j1.b(gVar);
        Member memberB = (aB == null || (hVarQ = aB.Q()) == null) ? null : hVarQ.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static final Method e(Mc.h<?> hVar) {
        l.g(hVar, "<this>");
        return d(hVar.g());
    }

    public static final Type f(o oVar) {
        l.g(oVar, "<this>");
        Type typeD = ((U0) oVar).d();
        return typeD == null ? v.f(oVar) : typeD;
    }
}
