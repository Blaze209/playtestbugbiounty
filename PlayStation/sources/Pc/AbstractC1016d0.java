package Pc;

import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.C2918b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC2920d;
import p033bd.C1771f;
import p277rc.C3181o;

/* JADX INFO: renamed from: Pc.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 K2\u00020\u0001:\u0004LMNOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u000f\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012*\u0006\u0012\u0002\b\u00030\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u001a\u001a\u00020\u00192\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00152\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0006\u001a\u00020&H&¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0'2\u0006\u0010\u0006\u001a\u00020&H&¢\u0006\u0004\b,\u0010*J\u0019\u0010.\u001a\u0004\u0018\u00010(2\u0006\u0010-\u001a\u00020!H&¢\u0006\u0004\b.\u0010/J)\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003040'2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0004¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b<\u0010=J'\u0010?\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u001b\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\bA\u0010BJ\u001b\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\bC\u0010BR\u0018\u0010F\u001a\u0006\u0012\u0002\b\u00030\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020G0'8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006P"}, d2 = {"LPc/d0;", "Lkotlin/jvm/internal/d;", "<init>", "()V", "Ljava/lang/Class;", "", "name", "", "parameterTypes", "returnType", "", "isStaticDefault", "Ljava/lang/reflect/Method;", "L", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "P", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "Ljava/lang/reflect/Constructor;", "O", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", "valueParameters", "isConstructor", "Lqc/E;", "u", "(Ljava/util/List;Ljava/util/List;Z)V", "desc", "parseReturnType", "LPc/d0$c;", "M", "(Ljava/lang/String;Z)LPc/d0$c;", "", "begin", "end", "N", "(Ljava/lang/String;II)Ljava/lang/Class;", "Lud/f;", "", "LVc/a0;", "K", "(Lud/f;)Ljava/util/Collection;", "LVc/z;", "G", "index", "H", "(I)LVc/a0;", "LFd/k;", "scope", "LPc/d0$d;", "belonginess", "LPc/A;", "I", "(LFd/k;LPc/d0$d;)Ljava/util/Collection;", "signature", "B", "(Ljava/lang/String;Ljava/lang/String;)LVc/a0;", "y", "(Ljava/lang/String;Ljava/lang/String;)LVc/z;", "A", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "isMember", "x", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "v", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "w", "J", "()Ljava/lang/Class;", "methodOwner", "LVc/l;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "q", "b", "d", "c", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1016d0 implements InterfaceC2920d {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Class<?> f7328u = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Zd.j f7329v = new Zd.j("<v#(\\d+)>");

    /* JADX INFO: renamed from: Pc.d0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LPc/d0$a;", "", "<init>", "()V", "LZd/j;", "LOCAL_PROPERTY_SIGNATURE", "LZd/j;", "a", "()LZd/j;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Zd.j a() {
            return AbstractC1016d0.f7329v;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: Pc.d0$b */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"LPc/d0$b;", "", "<init>", "(LPc/d0;)V", "Lad/k;", "a", "LPc/a1$a;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f7330c = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final a1.a moduleData;

        public b() {
            this.moduleData = a1.b(new C1018e0(AbstractC1016d0.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p016ad.k c(AbstractC1016d0 abstractC1016d0) {
            return Z0.a(abstractC1016d0.e());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final p016ad.k b() {
            T tB = this.moduleData.b(this, f7330c[0]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (p016ad.k) tB;
        }
    }

    /* JADX INFO: renamed from: Pc.d0$c */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R!\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"LPc/d0$c;", "", "", "Ljava/lang/Class;", "parameters", "returnType", "<init>", "(Ljava/util/List;Ljava/lang/Class;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/Class;", "()Ljava/lang/Class;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<Class<?>> parameters;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Class<?> returnType;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends Class<?>> parameters, Class<?> cls) {
            kotlin.jvm.internal.l.g(parameters, "parameters");
            this.parameters = parameters;
            this.returnType = cls;
        }

        public final List<Class<?>> a() {
            return this.parameters;
        }

        public final Class<?> b() {
            return this.returnType;
        }
    }

    /* JADX INFO: renamed from: Pc.d0$d */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"LPc/d0$d;", "", "<init>", "(Ljava/lang/String;I)V", "LVc/b;", "member", "", "d", "(LVc/b;)Z", "q", "u", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    protected enum d {
        DECLARED,
        INHERITED;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f7338w = p382yc.a.a(b());

        public final boolean d(InterfaceC1163b member) {
            kotlin.jvm.internal.l.g(member, "member");
            return member.i().b() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: Pc.d0$e */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Pc/d0$e", "LPc/j;", "LVc/l;", "descriptor", "Lqc/E;", "data", "LPc/A;", "visitConstructorDescriptor", "(Lorg/jetbrains/kotlin/descriptors/ConstructorDescriptor;Lqc/E;)LPc/A;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends C1027j {
        e(AbstractC1016d0 abstractC1016d0) {
            super(abstractC1016d0);
        }

        @Override // Yc.C1247o, Vc.InterfaceC1176o
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public A<?> d(InterfaceC1173l descriptor, p262qc.E data) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(AbstractC1181u abstractC1181u, AbstractC1181u abstractC1181u2) {
        Integer numD = C1180t.d(abstractC1181u, abstractC1181u2);
        if (numD != null) {
            return numD.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(Fc.o oVar, Object obj, Object obj2) {
        return ((Number) oVar.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence E(Vc.a0 descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return p368xd.n.f49720k.O(descriptor) + " | " + f1.f7348a.f(descriptor).getString();
    }

    private final Method L(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z10) {
        Method methodL;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodP = P(cls, str, clsArr, cls2);
        if (methodP != null) {
            return methodP;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && (methodL = L(superclass, str, clsArr, cls2, z10)) != null) {
            return methodL;
        }
        Iterator itA = C2918b.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class<?> cls3 = (Class) itA.next();
            kotlin.jvm.internal.l.d(cls3);
            Method methodL2 = L(cls3, str, clsArr, cls2, z10);
            if (methodL2 != null) {
                return methodL2;
            }
            if (z10) {
                Class<?> clsA = p016ad.e.a(C1771f.j(cls3), cls3.getName() + "$DefaultImpls");
                if (clsA != null) {
                    clsArr[0] = cls3;
                    Method methodP2 = P(clsA, str, clsArr, cls2);
                    if (methodP2 != null) {
                        return methodP2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final c M(String desc, boolean parseReturnType) {
        int iY;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (true) {
            if (desc.charAt(i10) == ')') {
                return new c(arrayList, parseReturnType ? N(desc, i10 + 1, desc.length()) : null);
            }
            int i11 = i10;
            while (desc.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = desc.charAt(i11);
            if (Zd.l.L("VZCBSIFJD", cCharAt, false, 2, null)) {
                iY = i11 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new Y0("Unknown type prefix in the method signature: " + desc);
                }
                iY = Zd.l.Y(desc, ';', i10, false, 4, null) + 1;
            }
            arrayList.add(N(desc, i10, iY));
            i10 = iY;
        }
    }

    private final Class<?> N(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderJ = C1771f.j(e());
            String strSubstring = desc.substring(begin + 1, end - 1);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderJ.loadClass(Zd.l.A(strSubstring, '/', '.', false, 4, null));
            kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            kotlin.jvm.internal.l.f(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return j1.f(N(desc, begin + 1, end));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new Y0("Unknown type prefix in the method signature: " + desc);
        }
    }

    private final Constructor<?> O(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method P(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.l.c(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.l.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.l.c(method.getName(), str) && kotlin.jvm.internal.l.c(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final void u(List<Class<?>> result, List<? extends Class<?>> valueParameters, boolean isConstructor) {
        if (kotlin.jvm.internal.l.c(C3181o.t0(valueParameters), f7328u)) {
            valueParameters = valueParameters.subList(0, valueParameters.size() - 1);
        }
        result.addAll(valueParameters);
        int size = (valueParameters.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class<?> TYPE = Integer.TYPE;
            kotlin.jvm.internal.l.f(TYPE, "TYPE");
            result.add(TYPE);
        }
        Class<?> cls = isConstructor ? f7328u : Object.class;
        kotlin.jvm.internal.l.d(cls);
        result.add(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence z(InterfaceC1186z descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return p368xd.n.f49720k.O(descriptor) + " | " + f1.f7348a.g(descriptor).get_signature();
    }

    public final Method A(String name, String desc) {
        Method methodL;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(desc, "desc");
        if (kotlin.jvm.internal.l.c(name, "<init>")) {
            return null;
        }
        c cVarM = M(desc, true);
        Class<?>[] clsArr = (Class[]) cVarM.a().toArray(new Class[0]);
        Class<?> clsB = cVarM.b();
        kotlin.jvm.internal.l.d(clsB);
        Method methodL2 = L(J(), name, clsArr, clsB, false);
        if (methodL2 != null) {
            return methodL2;
        }
        if (!J().isInterface() || (methodL = L(Object.class, name, clsArr, clsB, false)) == null) {
            return null;
        }
        return methodL;
    }

    public final Vc.a0 B(String name, String signature) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
        Zd.h hVarA = f7329v.a(signature);
        if (hVarA != null) {
            String str = hVarA.a().getMatch().b().get(1);
            Vc.a0 a0VarH = H(Integer.parseInt(str));
            if (a0VarH != null) {
                return a0VarH;
            }
            throw new Y0("Local property #" + str + " not found in " + e());
        }
        p323ud.f fVarJ = p323ud.f.j(name);
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        Collection<Vc.a0> collectionK = K(fVarJ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionK) {
            if (kotlin.jvm.internal.l.c(f1.f7348a.f((Vc.a0) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Y0("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (Vc.a0) C3181o.D0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            AbstractC1181u visibility = ((Vc.a0) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = p277rc.I.g(linkedHashMap, new C1010a0(Z.f7316q)).values();
        kotlin.jvm.internal.l.f(collectionValues, "<get-values>(...)");
        List list = (List) C3181o.q0(collectionValues);
        if (list.size() == 1) {
            kotlin.jvm.internal.l.d(list);
            return (Vc.a0) C3181o.g0(list);
        }
        p323ud.f fVarJ2 = p323ud.f.j(name);
        kotlin.jvm.internal.l.f(fVarJ2, "identifier(...)");
        String strP0 = C3181o.p0(K(fVarJ2), "\n", null, null, 0, null, C1012b0.f7322q, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Property '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strP0.length() == 0 ? " no members found" : '\n' + strP0);
        throw new Y0(sb2.toString());
    }

    public abstract Collection<InterfaceC1173l> F();

    public abstract Collection<InterfaceC1186z> G(p323ud.f name);

    public abstract Vc.a0 H(int index);

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    protected final Collection<A<?>> I(Fd.k scope, d belonginess) {
        A a10;
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(belonginess, "belonginess");
        e eVar = new e(this);
        Collection<InterfaceC1174m> collectionA = Fd.n.a.a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1174m interfaceC1174m : collectionA) {
            if (interfaceC1174m instanceof InterfaceC1163b) {
                InterfaceC1163b interfaceC1163b = (InterfaceC1163b) interfaceC1174m;
                if (kotlin.jvm.internal.l.c(interfaceC1163b.getVisibility(), C1180t.f10139h) || !belonginess.d(interfaceC1163b)) {
                    a10 = null;
                } else {
                    a10 = (A) interfaceC1174m.b0(eVar, p262qc.E.f45250a);
                }
            } else {
                a10 = null;
            }
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        return C3181o.P0(arrayList);
    }

    protected Class<?> J() {
        Class<?> clsK = C1771f.k(e());
        return clsK == null ? e() : clsK;
    }

    public abstract Collection<Vc.a0> K(p323ud.f name);

    public final Constructor<?> v(String desc) {
        kotlin.jvm.internal.l.g(desc, "desc");
        return O(e(), M(desc, false).a());
    }

    public final Constructor<?> w(String desc) {
        kotlin.jvm.internal.l.g(desc, "desc");
        Class<?> clsE = e();
        ArrayList arrayList = new ArrayList();
        u(arrayList, M(desc, false).a(), true);
        p262qc.E e10 = p262qc.E.f45250a;
        return O(clsE, arrayList);
    }

    public final Method x(String name, String desc, boolean isMember) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(desc, "desc");
        if (kotlin.jvm.internal.l.c(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(e());
        }
        c cVarM = M(desc, true);
        u(arrayList, cVarM.a(), false);
        Class<?> clsJ = J();
        String str = name + "$default";
        Class<?>[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> clsB = cVarM.b();
        kotlin.jvm.internal.l.d(clsB);
        return L(clsJ, str, clsArr, clsB, isMember);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ac  */
    public final InterfaceC1186z y(String name, String signature) {
        Collection<InterfaceC1186z> collectionG;
        ArrayList arrayList;
        String strA;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
        if (kotlin.jvm.internal.l.c(name, "<init>")) {
            collectionG = C3181o.P0(F());
            arrayList = new ArrayList();
            for (Object obj : collectionG) {
                InterfaceC1173l interfaceC1173l = (InterfaceC1173l) obj;
                if (interfaceC1173l.A()) {
                    InterfaceC1170i interfaceC1170iB = interfaceC1173l.b();
                    kotlin.jvm.internal.l.f(interfaceC1170iB, "getContainingDeclaration(...)");
                    if (p383yd.k.d(interfaceC1170iB)) {
                        String strA2 = f1.f7348a.g(interfaceC1173l).get_signature();
                        if (!Zd.l.H(strA2, "constructor-impl", false, 2, null) || !Zd.l.s(strA2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + interfaceC1173l + ": " + strA2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(Zd.l.r0(strA2, "V"));
                        InterfaceC1170i interfaceC1170iB2 = interfaceC1173l.b();
                        kotlin.jvm.internal.l.f(interfaceC1170iB2, "getContainingDeclaration(...)");
                        sb2.append(Qc.o.u(interfaceC1170iB2));
                        strA = sb2.toString();
                    } else {
                        strA = f1.f7348a.g(interfaceC1173l).get_signature();
                    }
                } else {
                    strA = f1.f7348a.g(interfaceC1173l).get_signature();
                }
                if (kotlin.jvm.internal.l.c(strA, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            p323ud.f fVarJ = p323ud.f.j(name);
            kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
            collectionG = G(fVarJ);
            arrayList = new ArrayList();
            for (Object obj2 : collectionG) {
                if (kotlin.jvm.internal.l.c(f1.f7348a.g((InterfaceC1186z) obj2).get_signature(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        Collection<InterfaceC1186z> collection = collectionG;
        if (arrayList.size() == 1) {
            return (InterfaceC1186z) C3181o.D0(arrayList);
        }
        String strP0 = C3181o.p0(collection, "\n", null, null, 0, null, C1014c0.f7324q, 30, null);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Function '");
        sb3.append(name);
        sb3.append("' (JVM signature: ");
        sb3.append(signature);
        sb3.append(") not resolved in ");
        sb3.append(this);
        sb3.append(':');
        sb3.append(strP0.length() == 0 ? " no members found" : '\n' + strP0);
        throw new Y0(sb3.toString());
    }
}
