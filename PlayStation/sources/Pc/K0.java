package Pc;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC2919c;
import p081ed.C2151o;

/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b \u0018\u0000 N*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004OPQRB5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010#R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010#R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\t0\t048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0006\u0012\u0002\b\u00030E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010<R\u0014\u0010\u000f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006S"}, d2 = {"LPc/K0;", "V", "LPc/A;", "LMc/l;", "LPc/d0;", "container", "", "name", "signature", "LVc/a0;", "descriptorInitialValue", "", "rawBoundReceiver", "<init>", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "descriptor", "(LPc/d0;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "boundReceiver", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Member;", "c0", "()Ljava/lang/reflect/Member;", "fieldOrMethod", "receiver1", "receiver2", "e0", "(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "z", "LPc/d0;", "R", "()LPc/d0;", "A", "Ljava/lang/String;", "getName", "B", "i0", "C", "Ljava/lang/Object;", "Lkotlin/Lazy;", "Ljava/lang/reflect/Field;", "D", "Lkotlin/Lazy;", "_javaField", "LPc/a1$a;", "kotlin.jvm.PlatformType", "E", "LPc/a1$a;", "_descriptor", "d0", "()Ljava/lang/Object;", "W", "()Z", "isBound", "h0", "()Ljava/lang/reflect/Field;", "javaField", "LPc/K0$c;", "g0", "()LPc/K0$c;", "getter", "LQc/h;", "Q", "()LQc/h;", "caller", "S", "defaultCaller", "isSuspend", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "F", "a", "c", "d", "b", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class K0<V> extends A<V> implements Mc.l<V> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Object f7239G = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final Object rawBoundReceiver;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final Lazy<Field> _javaField;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final a1.a<Vc.a0> _descriptor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1016d0 container;

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LPc/K0$a;", "PropertyType", "ReturnType", "LPc/A;", "LMc/l$a;", "LMc/g;", "<init>", "()V", "LPc/K0;", "Z", "()LPc/K0;", "property", "LPc/d0;", "R", "()LPc/d0;", "container", "LQc/h;", "S", "()LQc/h;", "defaultCaller", "", "W", "()Z", "isBound", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "LVc/Z;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class a<PropertyType, ReturnType> extends A<ReturnType> implements Mc.g<ReturnType>, Mc.l.a<PropertyType> {
        @Override // Pc.A
        /* JADX INFO: renamed from: R */
        public AbstractC1016d0 getContainer() {
            return h().getContainer();
        }

        @Override // Pc.A
        public Qc.h<?> S() {
            return null;
        }

        @Override // Pc.A
        public boolean W() {
            return h().W();
        }

        public abstract Vc.Z Y();

        /* JADX INFO: renamed from: Z */
        public abstract K0<PropertyType> h();

        @Override // Mc.g
        public boolean isExternal() {
            return Y().isExternal();
        }

        @Override // Mc.g
        public boolean isInfix() {
            return Y().isInfix();
        }

        @Override // Mc.g
        public boolean isInline() {
            return Y().isInline();
        }

        @Override // Mc.g
        public boolean isOperator() {
            return Y().isOperator();
        }

        @Override // Mc.c
        public boolean isSuspend() {
            return Y().isSuspend();
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, d2 = {"LPc/K0$c;", "V", "LPc/K0$a;", "LMc/l$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LVc/b0;", "z", "LPc/a1$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor", "LQc/h;", "A", "Lkotlin/Lazy;", "Q", "()LQc/h;", "caller", "getName", "name", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class c<V> extends a<V, V> implements Mc.l.b<V> {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f7246B = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private final a1.a descriptor = a1.b(new L0(this));

        /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
        private final Lazy caller = p262qc.h.b(p262qc.k.PUBLICATION, new M0(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final Qc.h c0(c cVar) {
            return P0.b(cVar, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Vc.b0 d0(c cVar) {
            Vc.b0 b0VarF = cVar.h().Y().f();
            if (b0VarF != null) {
                return b0VarF;
            }
            Yc.L lD = p383yd.h.d(cVar.h().Y(), Wc.h.f10353d.b());
            kotlin.jvm.internal.l.f(lD, "createDefaultGetter(...)");
            return lD;
        }

        @Override // Pc.A
        public Qc.h<?> Q() {
            return (Qc.h) this.caller.getValue();
        }

        @Override // Pc.K0.a
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Vc.b0 Y() {
            T tB = this.descriptor.b(this, f7246B[0]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Vc.b0) tB;
        }

        public boolean equals(Object other) {
            return (other instanceof c) && kotlin.jvm.internal.l.c(h(), ((c) other).h());
        }

        @Override // Mc.c
        public String getName() {
            return "<get-" + h().getName() + '>';
        }

        public int hashCode() {
            return h().hashCode();
        }

        public String toString() {
            return "getter of " + h();
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\t¨\u0006 "}, d2 = {"LPc/K0$d;", "V", "LPc/K0$a;", "Lqc/E;", "LMc/h$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LVc/c0;", "z", "LPc/a1$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor", "LQc/h;", "A", "Lkotlin/Lazy;", "Q", "()LQc/h;", "caller", "getName", "name", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class d<V> extends a<V, p262qc.E> implements Mc.h.a<V> {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f7249B = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(d.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private final a1.a descriptor = a1.b(new N0(this));

        /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
        private final Lazy caller = p262qc.h.b(p262qc.k.PUBLICATION, new O0(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final Qc.h c0(d dVar) {
            return P0.b(dVar, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Vc.c0 d0(d dVar) {
            Vc.c0 c0VarG = dVar.h().Y().g();
            if (c0VarG != null) {
                return c0VarG;
            }
            Vc.a0 a0VarY = dVar.h().Y();
            Wc.h.a aVar = Wc.h.f10353d;
            Yc.M mE = p383yd.h.e(a0VarY, aVar.b(), aVar.b());
            kotlin.jvm.internal.l.f(mE, "createDefaultSetter(...)");
            return mE;
        }

        @Override // Pc.A
        public Qc.h<?> Q() {
            return (Qc.h) this.caller.getValue();
        }

        @Override // Pc.K0.a
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public Vc.c0 Y() {
            T tB = this.descriptor.b(this, f7249B[0]);
            kotlin.jvm.internal.l.f(tB, "getValue(...)");
            return (Vc.c0) tB;
        }

        public boolean equals(Object other) {
            return (other instanceof d) && kotlin.jvm.internal.l.c(h(), ((d) other).h());
        }

        @Override // Mc.c
        public String getName() {
            return "<set-" + h().getName() + '>';
        }

        public int hashCode() {
            return h().hashCode();
        }

        public String toString() {
            return "setter of " + h();
        }
    }

    private K0(AbstractC1016d0 abstractC1016d0, String str, String str2, Vc.a0 a0Var, Object obj) {
        this.container = abstractC1016d0;
        this.name = str;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this._javaField = p262qc.h.b(p262qc.k.PUBLICATION, new I0(this));
        a1.a<Vc.a0> aVarC = a1.c(a0Var, new J0(this));
        kotlin.jvm.internal.l.f(aVarC, "lazySoft(...)");
        this._descriptor = aVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vc.a0 Y(K0 k10) {
        return k10.getContainer().B(k10.getName(), k10.signature);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field Z(K0 k10) {
        Class<?> enclosingClass;
        AbstractC1039p abstractC1039pF = f1.f7348a.f(k10.Y());
        if (!(abstractC1039pF instanceof AbstractC1039p.c)) {
            if (abstractC1039pF instanceof AbstractC1039p.a) {
                return ((AbstractC1039p.a) abstractC1039pF).getField();
            }
            if ((abstractC1039pF instanceof AbstractC1039p.b) || (abstractC1039pF instanceof AbstractC1039p.d)) {
                return null;
            }
            throw new p262qc.l();
        }
        AbstractC1039p.c cVar = (AbstractC1039p.c) abstractC1039pF;
        Vc.a0 a0VarB = cVar.getDescriptor();
        td.d.a aVarD = p308td.i.d(p308td.i.f46878a, cVar.getProto(), cVar.getNameResolver(), cVar.getTypeTable(), false, 8, null);
        if (aVarD == null) {
            return null;
        }
        if (C2151o.e(a0VarB) || p308td.i.f(cVar.getProto())) {
            enclosingClass = k10.getContainer().e().getEnclosingClass();
        } else {
            InterfaceC1174m interfaceC1174mB = a0VarB.b();
            enclosingClass = interfaceC1174mB instanceof InterfaceC1166e ? j1.q((InterfaceC1166e) interfaceC1174mB) : k10.getContainer().e();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarD.e());
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // Pc.A
    public Qc.h<?> Q() {
        return g0().Q();
    }

    @Override // Pc.A
    /* JADX INFO: renamed from: R, reason: from getter */
    public AbstractC1016d0 getContainer() {
        return this.container;
    }

    @Override // Pc.A
    public Qc.h<?> S() {
        return g0().S();
    }

    @Override // Pc.A
    public boolean W() {
        return this.rawBoundReceiver != AbstractC2919c.NO_RECEIVER;
    }

    protected final Member c0() {
        if (!Y().L()) {
            return null;
        }
        AbstractC1039p abstractC1039pF = f1.f7348a.f(Y());
        if (abstractC1039pF instanceof AbstractC1039p.c) {
            AbstractC1039p.c cVar = (AbstractC1039p.c) abstractC1039pF;
            if (cVar.getSignature().G()) {
                sd.a.c cVarB = cVar.getSignature().B();
                if (!cVarB.B() || !cVarB.A()) {
                    return null;
                }
                return getContainer().A(cVar.getNameResolver().getString(cVarB.z()), cVar.getNameResolver().getString(cVarB.y()));
            }
        }
        return h0();
    }

    public final Object d0() {
        return Qc.o.h(this.rawBoundReceiver, Y());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final Object e0(Member fieldOrMethod, Object receiver1, Object receiver2) throws Nc.b {
        try {
            Object obj = f7239G;
            if ((receiver1 == obj || receiver2 == obj) && Y().j0() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objD0 = W() ? d0() : receiver1;
            if (objD0 == obj) {
                objD0 = null;
            }
            if (!W()) {
                receiver1 = receiver2;
            }
            if (receiver1 == obj) {
                receiver1 = null;
            }
            AccessibleObject accessibleObject = fieldOrMethod instanceof AccessibleObject ? (AccessibleObject) fieldOrMethod : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(Oc.a.a(this));
            }
            if (fieldOrMethod == 0) {
                return null;
            }
            if (fieldOrMethod instanceof Field) {
                return ((Field) fieldOrMethod).get(objD0);
            }
            if (!(fieldOrMethod instanceof Method)) {
                throw new AssertionError("delegate field/method " + fieldOrMethod + " neither field nor method");
            }
            int length = ((Method) fieldOrMethod).getParameterTypes().length;
            if (length == 0) {
                return ((Method) fieldOrMethod).invoke(null, new Object[0]);
            }
            if (length == 1) {
                Method method = (Method) fieldOrMethod;
                if (objD0 == null) {
                    Class<?> cls = ((Method) fieldOrMethod).getParameterTypes()[0];
                    kotlin.jvm.internal.l.f(cls, "get(...)");
                    objD0 = j1.g(cls);
                }
                return method.invoke(null, objD0);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + fieldOrMethod + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) fieldOrMethod;
            if (receiver1 == null) {
                Class<?> cls2 = ((Method) fieldOrMethod).getParameterTypes()[1];
                kotlin.jvm.internal.l.f(cls2, "get(...)");
                receiver1 = j1.g(cls2);
            }
            return method2.invoke(null, objD0, receiver1);
        } catch (IllegalAccessException e10) {
            throw new Nc.b(e10);
        }
    }

    public boolean equals(Object other) {
        K0<?> k0D = j1.d(other);
        return k0D != null && kotlin.jvm.internal.l.c(getContainer(), k0D.getContainer()) && kotlin.jvm.internal.l.c(getName(), k0D.getName()) && kotlin.jvm.internal.l.c(this.signature, k0D.signature) && kotlin.jvm.internal.l.c(this.rawBoundReceiver, k0D.rawBoundReceiver);
    }

    @Override // Pc.A
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public Vc.a0 Y() {
        Vc.a0 a0VarInvoke = this._descriptor.invoke();
        kotlin.jvm.internal.l.f(a0VarInvoke, "invoke(...)");
        return a0VarInvoke;
    }

    public abstract c<V> g0();

    @Override // Mc.c
    public String getName() {
        return this.name;
    }

    public final Field h0() {
        return this._javaField.getValue();
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @Override // Mc.c
    public boolean isSuspend() {
        return false;
    }

    public String toString() {
        return e1.f7342a.k(Y());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K0(AbstractC1016d0 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public K0(AbstractC1016d0 container, Vc.a0 descriptor) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        String strD = descriptor.getName().d();
        kotlin.jvm.internal.l.f(strD, "asString(...)");
        this(container, strD, f1.f7348a.f(descriptor).getString(), descriptor, AbstractC2919c.NO_RECEIVER);
    }
}
