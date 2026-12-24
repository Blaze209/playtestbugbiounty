package Pc;

import Ad.C0654a;
import Ad.C0655b;
import Id.C0762n;
import Id.C0764p;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C2925i;
import p033bd.C1771f;
import p033bd.C1772g;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u0004\u0018\u00010\"*\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u0004\u0018\u00010\"*\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010.*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a'\u00108\u001a\u00028\u0000\"\u0004\b\u0000\u001052\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0080\bø\u0001\u0000¢\u0006\u0004\b8\u00109\u001ai\u0010I\u001a\u00028\u0001\"\b\b\u0000\u0010;*\u00020:\"\b\b\u0001\u0010=*\u00020<2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010?\u001a\u00028\u00002\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010FH\u0000¢\u0006\u0004\bI\u0010J\"\u001a\u0010O\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010L\u001a\u0004\bM\u0010N\"\u0018\u0010T\u001a\u00020Q*\u00020P8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u0018\u0010V\u001a\u00020Q*\u00020P8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010S\"\u001a\u0010Z\u001a\u0004\u0018\u00010W*\u00020<8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006["}, d2 = {"LVc/e;", "Ljava/lang/Class;", "q", "(LVc/e;)Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "classLoader", "Lud/b;", "kotlinClassId", "", "arrayDimensions", "n", "(Ljava/lang/ClassLoader;Lud/b;I)Ljava/lang/Class;", "", "packageName", "className", "m", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;", "f", "(Ljava/lang/Class;)Ljava/lang/Class;", "LVc/u;", "LMc/s;", "r", "(LVc/u;)LMc/s;", "LWc/a;", "", "", "e", "(LWc/a;)Ljava/util/List;", "t", "(Ljava/util/List;)Ljava/util/List;", "LWc/c;", "p", "(LWc/c;)Ljava/lang/annotation/Annotation;", "LAd/g;", "", "s", "(LAd/g;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "LAd/b;", "a", "(LAd/b;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "LPc/i0;", "c", "(Ljava/lang/Object;)LPc/i0;", "LPc/K0;", "d", "(Ljava/lang/Object;)LPc/K0;", "LPc/A;", "b", "(Ljava/lang/Object;)LPc/A;", "Ljava/lang/reflect/Type;", "type", "g", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "R", "Lkotlin/Function0;", "block", "reflectionCall", "(LFc/a;)Ljava/lang/Object;", "Lwd/q;", "M", "LVc/a;", "D", "moduleAnchor", "proto", "Lrd/c;", "nameResolver", "Lrd/g;", "typeTable", "Lrd/a;", "metadataVersion", "Lkotlin/Function2;", "LId/K;", "createDescriptor", "deserializeToDescriptor", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;LFc/o;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "Lud/c;", "Lud/c;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "JVM_STATIC", "LMc/o;", "", "l", "(LMc/o;)Z", "isInlineClassType", "k", "needsMultiFieldValueClassFlattening", "LVc/d0;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "instanceReceiverParameter", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p323ud.c f7370a = new p323ud.c("kotlin.jvm.JvmStatic");

    /* JADX INFO: compiled from: util.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7371a;

        static {
            int[] iArr = new int[Sc.m.values().length];
            try {
                iArr[Sc.m.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Sc.m.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Sc.m.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Sc.m.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Sc.m.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Sc.m.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Sc.m.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Sc.m.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f7371a = iArr;
        }
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r7v12, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r7v14, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v16, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v17, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v18, types: [long[]] */
    /* JADX WARN: Type inference failed for: r7v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.Object a(Ad.C0655b r6, java.lang.ClassLoader r7) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Pc.j1.a(Ad.b, java.lang.ClassLoader):java.lang.Object");
    }

    public static final A<?> b(Object obj) {
        A<?> a10 = obj instanceof A ? (A) obj : null;
        if (a10 != null) {
            return a10;
        }
        C1026i0 c1026i0C = c(obj);
        return c1026i0C != null ? c1026i0C : d(obj);
    }

    public static final C1026i0 c(Object obj) {
        C1026i0 c1026i0 = obj instanceof C1026i0 ? (C1026i0) obj : null;
        if (c1026i0 != null) {
            return c1026i0;
        }
        C2925i c2925i = obj instanceof C2925i ? (C2925i) obj : null;
        Mc.c cVarCompute = c2925i != null ? c2925i.compute() : null;
        if (cVarCompute instanceof C1026i0) {
            return (C1026i0) cVarCompute;
        }
        return null;
    }

    public static final K0<?> d(Object obj) {
        K0<?> k10 = obj instanceof K0 ? (K0) obj : null;
        if (k10 != null) {
            return k10;
        }
        kotlin.jvm.internal.y yVar = obj instanceof kotlin.jvm.internal.y ? (kotlin.jvm.internal.y) obj : null;
        Mc.c cVarCompute = yVar != null ? yVar.compute() : null;
        if (cVarCompute instanceof K0) {
            return (K0) cVarCompute;
        }
        return null;
    }

    public static final List<Annotation> e(Wc.a aVar) {
        Annotation annotationP;
        kotlin.jvm.internal.l.g(aVar, "<this>");
        Wc.h annotations = aVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (Wc.c cVar : annotations) {
            Vc.i0 i0VarJ = cVar.j();
            if (i0VarJ instanceof p016ad.b) {
                annotationP = ((p016ad.b) i0VarJ).d();
            } else if (i0VarJ instanceof ad.l.a) {
                p033bd.u uVarB = ((ad.l.a) i0VarJ).b();
                C1772g c1772g = uVarB instanceof C1772g ? (C1772g) uVarB : null;
                annotationP = c1772g != null ? c1772g.R() : null;
            } else {
                annotationP = p(cVar);
            }
            if (annotationP != null) {
                arrayList.add(annotationP);
            }
        }
        return t(arrayList);
    }

    public static final Class<?> f(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        return Array.newInstance(cls, 0).getClass();
    }

    public static final Object g(Type type) {
        kotlin.jvm.internal.l.g(type, "type");
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (kotlin.jvm.internal.l.c(cls, Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (kotlin.jvm.internal.l.c(cls, Character.TYPE)) {
                    return (char) 0;
                }
                if (kotlin.jvm.internal.l.c(cls, Byte.TYPE)) {
                    return (byte) 0;
                }
                if (kotlin.jvm.internal.l.c(cls, Short.TYPE)) {
                    return (short) 0;
                }
                if (kotlin.jvm.internal.l.c(cls, Integer.TYPE)) {
                    return 0;
                }
                if (kotlin.jvm.internal.l.c(cls, Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (kotlin.jvm.internal.l.c(cls, Long.TYPE)) {
                    return 0L;
                }
                if (kotlin.jvm.internal.l.c(cls, Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (kotlin.jvm.internal.l.c(cls, Void.TYPE)) {
                    throw new IllegalStateException("Parameter with void type is illegal");
                }
                throw new UnsupportedOperationException("Unknown primitive: " + type);
            }
        }
        return null;
    }

    public static final <M extends p353wd.q, D extends InterfaceC1162a> D h(Class<?> moduleAnchor, M proto, p278rd.c nameResolver, p278rd.g typeTable, p278rd.a metadataVersion, Fc.o<? super Id.K, ? super M, ? extends D> createDescriptor) {
        List<p248pd.s> listO0;
        kotlin.jvm.internal.l.g(moduleAnchor, "moduleAnchor");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(createDescriptor, "createDescriptor");
        p016ad.k kVarA = Z0.a(moduleAnchor);
        if (proto instanceof p248pd.i) {
            listO0 = ((p248pd.i) proto).n0();
        } else {
            if (!(proto instanceof p248pd.n)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listO0 = ((p248pd.n) proto).o0();
        }
        List<p248pd.s> list = listO0;
        C0762n c0762nA = kVarA.a();
        Vc.I iB = kVarA.b();
        p278rd.h hVarB = p278rd.h.f45859b.b();
        kotlin.jvm.internal.l.d(list);
        return createDescriptor.invoke(new Id.K(new C0764p(c0762nA, nameResolver, iB, typeTable, hVarB, metadataVersion, null, null, list)), proto);
    }

    public static final Vc.d0 i(InterfaceC1162a interfaceC1162a) {
        kotlin.jvm.internal.l.g(interfaceC1162a, "<this>");
        if (interfaceC1162a.c0() == null) {
            return null;
        }
        InterfaceC1174m interfaceC1174mB = interfaceC1162a.b();
        kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC1166e) interfaceC1174mB).J0();
    }

    public static final p323ud.c j() {
        return f7370a;
    }

    public static final boolean k(Mc.o oVar) {
        Md.U uW;
        kotlin.jvm.internal.l.g(oVar, "<this>");
        U0 u10 = oVar instanceof U0 ? (U0) oVar : null;
        return (u10 == null || (uW = u10.getType()) == null || !p383yd.k.i(uW)) ? false : true;
    }

    public static final boolean l(Mc.o oVar) {
        Md.U uW;
        kotlin.jvm.internal.l.g(oVar, "<this>");
        U0 u10 = oVar instanceof U0 ? (U0) oVar : null;
        return (u10 == null || (uW = u10.getType()) == null || !p383yd.k.c(uW)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Class<?> m(ClassLoader classLoader, String str, String str2, int i10) {
        if (kotlin.jvm.internal.l.c(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            sb2.append(str + '.');
        }
        sb2.append(Zd.l.A(str2, '.', '$', false, 4, null));
        if (i10 > 0) {
            sb2.append(";");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return p016ad.e.a(classLoader, string);
    }

    private static final Class<?> n(ClassLoader classLoader, p323ud.b bVar, int i10) {
        Uc.c cVar = Uc.c.f9571a;
        p323ud.d dVarJ = bVar.a().j();
        kotlin.jvm.internal.l.f(dVarJ, "toUnsafe(...)");
        p323ud.b bVarN = cVar.n(dVarJ);
        if (bVarN != null) {
            bVar = bVarN;
        }
        String strB = bVar.f().b();
        kotlin.jvm.internal.l.f(strB, "asString(...)");
        String strB2 = bVar.g().b();
        kotlin.jvm.internal.l.f(strB2, "asString(...)");
        return m(classLoader, strB, strB2, i10);
    }

    static /* synthetic */ Class o(ClassLoader classLoader, p323ud.b bVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return n(classLoader, bVar, i10);
    }

    private static final Annotation p(Wc.c cVar) {
        InterfaceC1166e interfaceC1166eL = Cd.e.l(cVar);
        Class<?> clsQ = interfaceC1166eL != null ? q(interfaceC1166eL) : null;
        if (clsQ == null) {
            clsQ = null;
        }
        if (clsQ == null) {
            return null;
        }
        Set<Map.Entry<p323ud.f, Ad.g<?>>> setEntrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            p323ud.f fVar = (p323ud.f) entry.getKey();
            Ad.g gVar = (Ad.g) entry.getValue();
            ClassLoader classLoader = clsQ.getClassLoader();
            kotlin.jvm.internal.l.f(classLoader, "getClassLoader(...)");
            Object objS = s(gVar, classLoader);
            p262qc.n nVarA = objS != null ? p262qc.t.a(fVar.d(), objS) : null;
            if (nVarA != null) {
                arrayList.add(nVarA);
            }
        }
        return (Annotation) Qc.f.h(clsQ, p277rc.I.s(arrayList), null, 4, null);
    }

    public static final Class<?> q(InterfaceC1166e interfaceC1166e) {
        kotlin.jvm.internal.l.g(interfaceC1166e, "<this>");
        Vc.i0 i0VarJ = interfaceC1166e.j();
        kotlin.jvm.internal.l.f(i0VarJ, "getSource(...)");
        if (i0VarJ instanceof p218nd.z) {
            p218nd.x xVarD = ((p218nd.z) i0VarJ).d();
            kotlin.jvm.internal.l.e(xVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((p016ad.f) xVarD).e();
        }
        if (i0VarJ instanceof ad.l.a) {
            p033bd.u uVarB = ((ad.l.a) i0VarJ).b();
            kotlin.jvm.internal.l.e(uVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((p033bd.q) uVarB).w();
        }
        p323ud.b bVarN = Cd.e.n(interfaceC1166e);
        if (bVarN == null) {
            return null;
        }
        return n(C1771f.j(interfaceC1166e.getClass()), bVarN, 0);
    }

    public static final Mc.s r(AbstractC1181u abstractC1181u) {
        kotlin.jvm.internal.l.g(abstractC1181u, "<this>");
        if (kotlin.jvm.internal.l.c(abstractC1181u, C1180t.f10136e)) {
            return Mc.s.PUBLIC;
        }
        if (kotlin.jvm.internal.l.c(abstractC1181u, C1180t.f10134c)) {
            return Mc.s.PROTECTED;
        }
        if (kotlin.jvm.internal.l.c(abstractC1181u, C1180t.f10135d)) {
            return Mc.s.INTERNAL;
        }
        if (kotlin.jvm.internal.l.c(abstractC1181u, C1180t.f10132a) || kotlin.jvm.internal.l.c(abstractC1181u, C1180t.f10133b)) {
            return Mc.s.PRIVATE;
        }
        return null;
    }

    private static final Object s(Ad.g<?> gVar, ClassLoader classLoader) {
        if (gVar instanceof C0654a) {
            return p(((C0654a) gVar).b());
        }
        if (gVar instanceof C0655b) {
            return a((C0655b) gVar, classLoader);
        }
        if (gVar instanceof Ad.k) {
            p262qc.n<? extends p323ud.b, ? extends p323ud.f> nVarB = ((Ad.k) gVar).b();
            p323ud.b bVarA = nVarB.a();
            p323ud.f fVarB = nVarB.b();
            Class clsO = o(classLoader, bVarA, 0, 4, null);
            if (clsO != null) {
                return i1.a(clsO, fVarB.d());
            }
        } else if (gVar instanceof Ad.t) {
            Ad.t.b bVarB = ((Ad.t) gVar).b();
            if (bVarB instanceof Ad.t.b.C0007b) {
                Ad.t.b.C0007b c0007b = (Ad.t.b.C0007b) bVarB;
                return n(classLoader, c0007b.b(), c0007b.a());
            }
            if (!(bVarB instanceof Ad.t.b.a)) {
                throw new p262qc.l();
            }
            InterfaceC1169h interfaceC1169hT = ((Ad.t.b.a) bVarB).a().N0().t();
            InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
            if (interfaceC1166e != null) {
                return q(interfaceC1166e);
            }
        } else if (!(gVar instanceof Ad.l) && !(gVar instanceof Ad.v)) {
            return gVar.b();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final List<Annotation> t(List<? extends Annotation> list) throws IllegalAccessException, InvocationTargetException {
        List listE;
        if (list != 0 && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.c(Ec.a.b(Ec.a.a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : list) {
                    Class clsB = Ec.a.b(Ec.a.a(annotation));
                    if (!kotlin.jvm.internal.l.c(clsB.getSimpleName(), "Container") || clsB.getAnnotation(kotlin.jvm.internal.F.class) == null) {
                        listE = C3181o.e(annotation);
                    } else {
                        Object objInvoke = clsB.getDeclaredMethod("value", new Class[0]).invoke(annotation, new Object[0]);
                        kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listE = C3175i.e((Annotation[]) objInvoke);
                    }
                    C3181o.C(arrayList, listE);
                }
                return arrayList;
            }
        }
        return list;
    }
}
