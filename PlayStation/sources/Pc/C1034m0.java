package Pc;

import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: renamed from: Pc.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001eB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"LPc/m0;", "T", "V", "LPc/E0;", "LMc/j;", "LPc/d0;", "container", "LVc/a0;", "descriptor", "<init>", "(LPc/d0;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", "name", "signature", "", "boundReceiver", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "value", "Lqc/E;", "r0", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Lazy;", "LPc/m0$a;", "J", "Lkotlin/Lazy;", "_setter", "q0", "()LPc/m0$a;", "setter", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1034m0<T, V> extends E0<T, V> implements Mc.j<T, V> {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Lazy<a<T, V>> _setter;

    /* JADX INFO: renamed from: Pc.m0$a */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010\n\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LPc/m0$a;", "T", "V", "LPc/K0$d;", "LMc/j$a;", "LPc/m0;", "property", "<init>", "(LPc/m0;)V", "receiver", "value", "Lqc/E;", "g0", "(Ljava/lang/Object;Ljava/lang/Object;)V", "C", "LPc/m0;", "f0", "()LPc/m0;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<T, V> extends K0.d<V> implements Mc.j.a<T, V> {

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private final C1034m0<T, V> property;

        public a(C1034m0<T, V> property) {
            kotlin.jvm.internal.l.g(property, "property");
            this.property = property;
        }

        @Override // Mc.l.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public C1034m0<T, V> h() {
            return this.property;
        }

        public void g0(T receiver, V value) throws Nc.a {
            h().r0(receiver, value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Fc.o
        public /* bridge */ /* synthetic */ p262qc.E invoke(Object obj, Object obj2) throws Nc.a {
            g0(obj, obj2);
            return p262qc.E.f45250a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1034m0(AbstractC1016d0 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
        this._setter = p262qc.h.b(p262qc.k.PUBLICATION, new C1032l0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a o0(C1034m0 c1034m0) {
        return new a(c1034m0);
    }

    @Override // Mc.j, Mc.h
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public a<T, V> g() {
        return this._setter.getValue();
    }

    public void r0(T receiver, V value) throws Nc.a {
        g().call(receiver, value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1034m0(AbstractC1016d0 container, Vc.a0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this._setter = p262qc.h.b(p262qc.k.PUBLICATION, new C1032l0(this));
    }
}
