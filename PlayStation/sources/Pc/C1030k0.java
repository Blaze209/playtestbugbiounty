package Pc;

import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: renamed from: Pc.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"LPc/k0;", "V", "LPc/B0;", "LMc/i;", "LPc/d0;", "container", "LVc/a0;", "descriptor", "<init>", "(LPc/d0;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", "name", "signature", "", "boundReceiver", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "value", "Lqc/E;", "set", "(Ljava/lang/Object;)V", "Lkotlin/Lazy;", "LPc/k0$a;", "J", "Lkotlin/Lazy;", "_setter", "q0", "()LPc/k0$a;", "setter", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1030k0<V> extends B0<V> implements Mc.i<V> {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Lazy<a<V>> _setter;

    /* JADX INFO: renamed from: Pc.k0$a */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LPc/k0$a;", "R", "LPc/K0$d;", "LMc/i$a;", "LPc/k0;", "property", "<init>", "(LPc/k0;)V", "value", "Lqc/E;", "g0", "(Ljava/lang/Object;)V", "C", "LPc/k0;", "f0", "()LPc/k0;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<R> extends K0.d<R> implements Mc.i.a<R> {

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private final C1030k0<R> property;

        public a(C1030k0<R> property) {
            kotlin.jvm.internal.l.g(property, "property");
            this.property = property;
        }

        @Override // Mc.l.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public C1030k0<R> h() {
            return this.property;
        }

        public void g0(R value) throws Nc.a {
            h().set(value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ p262qc.E invoke(Object obj) throws Nc.a {
            g0(obj);
            return p262qc.E.f45250a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1030k0(AbstractC1016d0 container, Vc.a0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this._setter = p262qc.h.b(p262qc.k.PUBLICATION, new C1028j0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a o0(C1030k0 c1030k0) {
        return new a(c1030k0);
    }

    @Override // Mc.i, Mc.h
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public a<V> g() {
        return this._setter.getValue();
    }

    @Override // Mc.i
    public void set(V value) throws Nc.a {
        g().call(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1030k0(AbstractC1016d0 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
        this._setter = p262qc.h.b(p262qc.k.PUBLICATION, new C1028j0(this));
    }
}
