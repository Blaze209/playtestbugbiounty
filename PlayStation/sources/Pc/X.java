package Pc;

import Kd.C0813m;
import Md.AbstractC0880f0;
import Vc.C1185y;
import Vc.EnumC1167f;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Yc.C1243k;
import Yc.C1248p;
import app.notifee.core.event.BlockStateEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.C2925i;
import p033bd.C1771f;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: KClassImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0001JB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0002\u0010\u0011J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R'\u00103\u001a\u0012\u0012\u000e\u0012\f0.R\b\u0012\u0004\u0012\u00028\u00000\u00000-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u00109\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010(R\u0016\u0010;\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010(R\u0014\u0010>\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010F¨\u0006K"}, d2 = {"LPc/X;", "", "T", "LPc/d0;", "LMc/d;", "LPc/Y;", "LPc/X0;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lud/b;", "classId", "Lad/k;", "moduleData", "LVc/e;", "U", "(Lud/b;Lad/k;)LVc/e;", "Lud/f;", "name", "", "LVc/a0;", "K", "(Lud/f;)Ljava/util/Collection;", "LVc/z;", "G", "", "index", "H", "(I)LVc/a0;", "value", "", "s", "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "w", "Ljava/lang/Class;", "e", "()Ljava/lang/Class;", "Lkotlin/Lazy;", "LPc/X$a;", "x", "Lkotlin/Lazy;", "X", "()Lkotlin/Lazy;", "data", "LVc/l;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "r", "simpleName", "q", "qualifiedName", "o", "()Z", "isValue", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "LFd/k;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class X<T> extends AbstractC1016d0 implements Mc.d<T>, Y, X0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Class<T> jClass;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Lazy<X<T>.a> data;

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u0018R-\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R%\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b'\u0010!R#\u0010.\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010#\u001a\u0004\b+\u0010,R!\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b1\u0010\u0014R!\u00106\u001a\b\u0012\u0004\u0012\u0002030\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\u0014R)\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000%0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\f\u001a\u0004\b8\u0010\u0014R%\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b<\u0010!R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\f\u001a\u0004\b?\u0010!R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\bB\u0010!R%\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\f\u001a\u0004\bE\u0010!R%\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\f\u001a\u0004\bH\u0010!R%\u0010L\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010!R%\u0010O\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\f\u001a\u0004\bN\u0010!R%\u0010R\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\f\u001a\u0004\bQ\u0010!¨\u0006S"}, d2 = {"LPc/X$a;", "LPc/d0$b;", "LPc/d0;", "<init>", "(LPc/X;)V", "Ljava/lang/Class;", "jClass", "", "B", "(Ljava/lang/Class;)Ljava/lang/String;", "LVc/e;", "d", "LPc/a1$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "e", "getAnnotations", "()Ljava/util/List;", "annotations", "f", "P", "()Ljava/lang/String;", "simpleName", "g", "O", "qualifiedName", "", "LMc/g;", "h", "getConstructors", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "LMc/d;", "i", "getNestedClasses", "nestedClasses", "j", "Lkotlin/Lazy;", "getObjectInstance", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "LMc/p;", "k", "getTypeParameters", "typeParameters", "LMc/o;", "l", "getSupertypes", "supertypes", "m", "getSealedSubclasses", "sealedSubclasses", "LPc/A;", "n", "J", "declaredNonStaticMembers", "o", "K", "declaredStaticMembers", "p", "M", "inheritedNonStaticMembers", "q", "N", "inheritedStaticMembers", "r", "H", "allNonStaticMembers", "s", "I", "allStaticMembers", "t", "getDeclaredMembers", "declaredMembers", "u", "getAllMembers", "allMembers", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class a extends AbstractC1016d0.b {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f7294w = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "annotations", "getAnnotations()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "simpleName", "getSimpleName()Ljava/lang/String;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "constructors", "getConstructors()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "supertypes", "getSupertypes()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(a.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final a1.a descriptor;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final a1.a annotations;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final a1.a simpleName;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final a1.a qualifiedName;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final a1.a constructors;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final a1.a nestedClasses;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final Lazy objectInstance;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final a1.a typeParameters;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final a1.a supertypes;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final a1.a sealedSubclasses;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final a1.a declaredNonStaticMembers;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final a1.a declaredStaticMembers;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final a1.a inheritedNonStaticMembers;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final a1.a inheritedStaticMembers;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private final a1.a allNonStaticMembers;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private final a1.a allStaticMembers;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private final a1.a declaredMembers;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final a1.a allMembers;

        public a() {
            super();
            this.descriptor = a1.b(new C(X.this));
            this.annotations = a1.b(new N(this));
            this.simpleName = a1.b(new O(X.this, this));
            this.qualifiedName = a1.b(new P(X.this));
            this.constructors = a1.b(new Q(X.this));
            this.nestedClasses = a1.b(new S(this));
            this.objectInstance = p262qc.h.b(p262qc.k.PUBLICATION, new T(this, X.this));
            this.typeParameters = a1.b(new U(this, X.this));
            this.supertypes = a1.b(new V(this, X.this));
            this.sealedSubclasses = a1.b(new W(this));
            this.declaredNonStaticMembers = a1.b(new D(X.this));
            this.declaredStaticMembers = a1.b(new E(X.this));
            this.inheritedNonStaticMembers = a1.b(new F(X.this));
            this.inheritedStaticMembers = a1.b(new G(X.this));
            this.allNonStaticMembers = a1.b(new H(this));
            this.allStaticMembers = a1.b(new I(this));
            this.declaredMembers = a1.b(new J(this));
            this.allMembers = a1.b(new K(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List A(a aVar) {
            return j1.e(aVar.L());
        }

        private final String B(Class<?> jClass) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                kotlin.jvm.internal.l.d(simpleName);
                return Zd.l.N0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                kotlin.jvm.internal.l.d(simpleName);
                return Zd.l.M0(simpleName, '$', null, 2, null);
            }
            kotlin.jvm.internal.l.d(simpleName);
            return Zd.l.N0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(X x10) {
            Collection<InterfaceC1173l> collectionF = x10.F();
            ArrayList arrayList = new ArrayList(C3181o.w(collectionF, 10));
            Iterator<T> it = collectionF.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1026i0(x10, (InterfaceC1173l) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List D(a aVar) {
            return C3181o.z0(aVar.J(), aVar.K());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection E(X x10) {
            return x10.I(x10.Z(), AbstractC1016d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(X x10) {
            return x10.I(x10.a0(), AbstractC1016d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC1166e G(X x10) {
            p323ud.b bVarW = x10.W();
            p016ad.k kVarB = x10.X().getValue().b();
            InterfaceC1166e interfaceC1166eB = (bVarW.i() && x10.e().isAnnotationPresent(Metadata.class)) ? kVarB.a().b(bVarW) : C1185y.b(kVarB.b(), bVarW);
            return interfaceC1166eB == null ? x10.U(bVarW, kVarB) : interfaceC1166eB;
        }

        private final Collection<A<?>> K() {
            T tB = this.declaredStaticMembers.b(this, f7294w[10]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Collection) tB;
        }

        private final Collection<A<?>> M() {
            T tB = this.inheritedNonStaticMembers.b(this, f7294w[11]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Collection) tB;
        }

        private final Collection<A<?>> N() {
            T tB = this.inheritedStaticMembers.b(this, f7294w[12]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Collection) tB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection Q(X x10) {
            return x10.I(x10.Z(), AbstractC1016d0.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection R(X x10) {
            return x10.I(x10.a0(), AbstractC1016d0.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List S(a aVar) {
            Collection collectionA = Fd.n.a.a(aVar.L().y0(), null, null, 3, null);
            ArrayList<InterfaceC1174m> arrayList = new ArrayList();
            for (T t10 : collectionA) {
                if (!p383yd.i.B((InterfaceC1174m) t10)) {
                    arrayList.add(t10);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC1174m interfaceC1174m : arrayList) {
                InterfaceC1166e interfaceC1166e = interfaceC1174m instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174m : null;
                Class<?> clsQ = interfaceC1166e != null ? j1.q(interfaceC1166e) : null;
                X x10 = clsQ != null ? new X(clsQ) : null;
                if (x10 != null) {
                    arrayList2.add(x10);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object T(a aVar, X x10) throws IllegalAccessException {
            InterfaceC1166e interfaceC1166eL = aVar.L();
            if (interfaceC1166eL.i() != EnumC1167f.OBJECT) {
                return null;
            }
            Object obj = ((!interfaceC1166eL.x() || Sc.e.a(Sc.d.f8231a, interfaceC1166eL)) ? x10.e().getDeclaredField("INSTANCE") : x10.e().getEnclosingClass().getDeclaredField(interfaceC1166eL.getName().d())).get(null);
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl.Data.objectInstance_delegate$lambda$11");
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String U(X x10) {
            if (x10.e().isAnonymousClass()) {
                return null;
            }
            p323ud.b bVarW = x10.W();
            if (bVarW.i()) {
                return null;
            }
            return bVarW.a().b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List V(a aVar) {
            Collection<InterfaceC1166e> collectionI = aVar.L().I();
            kotlin.jvm.internal.l.f(collectionI, "getSealedSubclasses(...)");
            ArrayList arrayList = new ArrayList();
            for (InterfaceC1166e interfaceC1166e : collectionI) {
                kotlin.jvm.internal.l.e(interfaceC1166e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class<?> clsQ = j1.q(interfaceC1166e);
                X x10 = clsQ != null ? new X(clsQ) : null;
                if (x10 != null) {
                    arrayList.add(x10);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String W(X x10, a aVar) {
            if (x10.e().isAnonymousClass()) {
                return null;
            }
            p323ud.b bVarW = x10.W();
            if (bVarW.i()) {
                return aVar.B(x10.e());
            }
            String strD = bVarW.h().d();
            kotlin.jvm.internal.l.f(strD, "asString(...)");
            return strD;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List X(a aVar, X x10) {
            Collection<Md.U> collectionR = aVar.L().l().r();
            kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionR.size());
            for (Md.U u10 : collectionR) {
                kotlin.jvm.internal.l.d(u10);
                arrayList.add(new U0(u10, new L(u10, aVar, x10)));
            }
            if (!Sc.j.u0(aVar.L())) {
                if (arrayList.isEmpty()) {
                    AbstractC0880f0 abstractC0880f0I = Cd.e.m(aVar.L()).i();
                    kotlin.jvm.internal.l.f(abstractC0880f0I, "getAnyType(...)");
                    arrayList.add(new U0(abstractC0880f0I, M.f7256q));
                } else {
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        EnumC1167f enumC1167fI = p383yd.i.e(((U0) it.next()).getType()).i();
                        kotlin.jvm.internal.l.f(enumC1167fI, "getKind(...)");
                        if (enumC1167fI == EnumC1167f.INTERFACE || enumC1167fI == EnumC1167f.ANNOTATION_CLASS) {
                        }
                    }
                    AbstractC0880f0 abstractC0880f0I2 = Cd.e.m(aVar.L()).i();
                    kotlin.jvm.internal.l.f(abstractC0880f0I2, "getAnyType(...)");
                    arrayList.add(new U0(abstractC0880f0I2, M.f7256q));
                }
            }
            return Wd.a.c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type Y(Md.U u10, a aVar, X x10) {
            InterfaceC1169h interfaceC1169hT = u10.N0().t();
            if (!(interfaceC1169hT instanceof InterfaceC1166e)) {
                throw new Y0("Supertype not a class: " + interfaceC1169hT);
            }
            Class<?> clsQ = j1.q((InterfaceC1166e) interfaceC1169hT);
            if (clsQ == null) {
                throw new Y0("Unsupported superclass of " + aVar + ": " + interfaceC1169hT);
            }
            if (kotlin.jvm.internal.l.c(x10.e().getSuperclass(), clsQ)) {
                Type genericSuperclass = x10.e().getGenericSuperclass();
                kotlin.jvm.internal.l.d(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = x10.e().getInterfaces();
            kotlin.jvm.internal.l.f(interfaces, "getInterfaces(...)");
            int iO = C3175i.O(interfaces, clsQ);
            if (iO >= 0) {
                Type type = x10.e().getGenericInterfaces()[iO];
                kotlin.jvm.internal.l.d(type);
                return type;
            }
            throw new Y0("No superclass of " + aVar + " in Java reflection for " + interfaceC1169hT);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type Z() {
            return Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List a0(a aVar, X x10) {
            List<Vc.n0> listV = aVar.L().v();
            kotlin.jvm.internal.l.f(listV, "getDeclaredTypeParameters(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(listV, 10));
            for (Vc.n0 n0Var : listV) {
                kotlin.jvm.internal.l.d(n0Var);
                arrayList.add(new W0(x10, n0Var));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List x(a aVar) {
            return C3181o.z0(aVar.H(), aVar.I());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List y(a aVar) {
            return C3181o.z0(aVar.J(), aVar.M());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List z(a aVar) {
            return C3181o.z0(aVar.K(), aVar.N());
        }

        public final Collection<A<?>> H() {
            T tB = this.allNonStaticMembers.b(this, f7294w[13]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Collection) tB;
        }

        public final Collection<A<?>> I() {
            T tB = this.allStaticMembers.b(this, f7294w[14]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Collection) tB;
        }

        public final Collection<A<?>> J() {
            T tB = this.declaredNonStaticMembers.b(this, f7294w[9]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Collection) tB;
        }

        public final InterfaceC1166e L() {
            T tB = this.descriptor.b(this, f7294w[0]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (InterfaceC1166e) tB;
        }

        public final String O() {
            return (String) this.qualifiedName.b(this, f7294w[3]);
        }

        public final String P() {
            return (String) this.simpleName.b(this, f7294w[2]);
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7314a;

        static {
            int[] iArr = new int[p233od.a.EnumC0474a.values().length];
            try {
                iArr[p233od.a.EnumC0474a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p233od.a.EnumC0474a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p233od.a.EnumC0474a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p233od.a.EnumC0474a.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p233od.a.EnumC0474a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p233od.a.EnumC0474a.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f7314a = iArr;
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Pc/X$c", "LFd/f;", "", "LVc/z;", "j", "()Ljava/util/List;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends Fd.f {
        c(C1243k c1243k, Ld.n nVar) {
            super(nVar, c1243k);
        }

        @Override // Fd.f
        protected List<InterfaceC1186z> j() {
            return C3181o.l();
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends C2925i implements Fc.o<Id.K, p248pd.n, Vc.a0> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f7315q = new d();

        d() {
            super(2);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(Id.K.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Vc.a0 invoke(Id.K p10, p248pd.n p11) {
            kotlin.jvm.internal.l.g(p10, "p0");
            kotlin.jvm.internal.l.g(p11, "p1");
            return p10.u(p11);
        }
    }

    public X(Class<T> jClass) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        this.jClass = jClass;
        this.data = p262qc.h.b(p262qc.k.PUBLICATION, new B(this));
    }

    private final InterfaceC1166e T(p323ud.b classId, p016ad.k moduleData) {
        C1243k c1243k = new C1243k(new C1248p(moduleData.b(), classId.f()), classId.h(), Vc.F.FINAL, EnumC1167f.CLASS, C3181o.e(moduleData.b().q().h().t()), Vc.i0.f10124a, false, moduleData.a().u());
        c1243k.K0(new c(c1243k, moduleData.a().u()), p277rc.Q.d(), null);
        return c1243k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1166e U(p323ud.b classId, p016ad.k moduleData) {
        p233od.a aVarA;
        if (e().isSynthetic()) {
            return T(classId, moduleData);
        }
        p016ad.f fVarA = p016ad.f.f13401c.a(e());
        p233od.a.EnumC0474a enumC0474aC = (fVarA == null || (aVarA = fVarA.a()) == null) ? null : aVarA.c();
        switch (enumC0474aC == null ? -1 : b.f7314a[enumC0474aC.ordinal()]) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                throw new Y0("Unresolved class: " + e() + " (kind = " + enumC0474aC + ')');
            case 0:
            default:
                throw new p262qc.l();
            case 1:
            case 2:
            case 3:
            case 4:
                return T(classId, moduleData);
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                throw new Y0("Unknown class: " + e() + " (kind = " + enumC0474aC + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a V(X x10) {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p323ud.b W() {
        return f1.f7348a.c(e());
    }

    @Override // Pc.AbstractC1016d0
    public Collection<InterfaceC1173l> F() {
        InterfaceC1166e interfaceC1166eH = h();
        if (interfaceC1166eH.i() == EnumC1167f.INTERFACE || interfaceC1166eH.i() == EnumC1167f.OBJECT) {
            return C3181o.l();
        }
        Collection<InterfaceC1165d> collectionN = interfaceC1166eH.n();
        kotlin.jvm.internal.l.f(collectionN, "getConstructors(...)");
        return collectionN;
    }

    @Override // Pc.AbstractC1016d0
    public Collection<InterfaceC1186z> G(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        Fd.k kVarZ = Z();
        p065dd.d dVar = p065dd.d.FROM_REFLECTION;
        return C3181o.z0(kVarZ.a(name, dVar), a0().a(name, dVar));
    }

    @Override // Pc.AbstractC1016d0
    public Vc.a0 H(int index) {
        Class<?> declaringClass;
        if (kotlin.jvm.internal.l.c(e().getSimpleName(), "DefaultImpls") && (declaringClass = e().getDeclaringClass()) != null && declaringClass.isInterface()) {
            Mc.d dVarE = Ec.a.e(declaringClass);
            kotlin.jvm.internal.l.e(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((X) dVarE).H(index);
        }
        InterfaceC1166e interfaceC1166eH = h();
        C0813m c0813m = interfaceC1166eH instanceof C0813m ? (C0813m) interfaceC1166eH : null;
        if (c0813m == null) {
            return null;
        }
        p248pd.c cVarE1 = c0813m.e1();
        wd.i.f<p248pd.c, List<p248pd.n>> classLocalVariable = p293sd.a.f46293j;
        kotlin.jvm.internal.l.f(classLocalVariable, "classLocalVariable");
        p248pd.n nVar = (p248pd.n) p278rd.e.b(cVarE1, classLocalVariable, index);
        if (nVar != null) {
            return (Vc.a0) j1.h(e(), nVar, c0813m.d1().g(), c0813m.d1().j(), c0813m.g1(), d.f7315q);
        }
        return null;
    }

    @Override // Pc.AbstractC1016d0
    public Collection<Vc.a0> K(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        Fd.k kVarZ = Z();
        p065dd.d dVar = p065dd.d.FROM_REFLECTION;
        return C3181o.z0(kVarZ.c(name, dVar), a0().c(name, dVar));
    }

    public final Lazy<X<T>.a> X() {
        return this.data;
    }

    @Override // Pc.Y
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public InterfaceC1166e getDescriptor() {
        return this.data.getValue().L();
    }

    public final Fd.k Z() {
        return h().t().r();
    }

    public final Fd.k a0() {
        Fd.k kVarO = h().O();
        kotlin.jvm.internal.l.f(kVarO, "getStaticScope(...)");
        return kVarO;
    }

    @Override // kotlin.jvm.internal.InterfaceC2920d
    public Class<T> e() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof X) && kotlin.jvm.internal.l.c(Ec.a.c(this), Ec.a.c((Mc.d) other));
    }

    public int hashCode() {
        return Ec.a.c(this).hashCode();
    }

    @Override // Mc.d
    public boolean o() {
        return h().o();
    }

    @Override // Mc.d
    public String q() {
        return this.data.getValue().O();
    }

    @Override // Mc.d
    public String r() {
        return this.data.getValue().P();
    }

    @Override // Mc.d
    public boolean s(Object value) {
        Integer numG = C1771f.g(e());
        if (numG != null) {
            return kotlin.jvm.internal.I.m(value, numG.intValue());
        }
        Class clsK = C1771f.k(e());
        if (clsK == null) {
            clsK = e();
        }
        return clsK.isInstance(value);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        p323ud.b bVarW = W();
        p323ud.c cVarF = bVarW.f();
        if (cVarF.d()) {
            str = "";
        } else {
            str = cVarF.b() + '.';
        }
        String strB = bVarW.g().b();
        kotlin.jvm.internal.l.f(strB, "asString(...)");
        sb2.append(str + Zd.l.A(strB, '.', '$', false, 4, null));
        return sb2.toString();
    }
}
