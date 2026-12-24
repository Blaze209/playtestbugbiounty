package Pc;

import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001dB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"LPc/B0;", "V", "LMc/m;", "LPc/K0;", "LPc/d0;", "container", "LVc/a0;", "descriptor", "<init>", "(LPc/d0;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", "name", "signature", "", "boundReceiver", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "get", "()Ljava/lang/Object;", "invoke", "Lkotlin/Lazy;", "LPc/B0$a;", "H", "Lkotlin/Lazy;", "_getter", "I", "delegateValue", "n0", "()LPc/B0$a;", "getter", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class B0<V> extends K0<V> implements Mc.m<V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final Lazy<a<V>> _getter;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final Lazy<Object> delegateValue;

    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LPc/B0$a;", "R", "LPc/K0$c;", "LMc/m$a;", "LPc/B0;", "property", "<init>", "(LPc/B0;)V", "invoke", "()Ljava/lang/Object;", "C", "LPc/B0;", "f0", "()LPc/B0;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<R> extends K0.c<R> implements Mc.m.a<R> {

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private final B0<R> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(B0<? extends R> property) {
            kotlin.jvm.internal.l.g(property, "property");
            this.property = property;
        }

        @Override // Mc.l.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public B0<R> h() {
            return this.property;
        }

        @Override // Fc.a
        public R invoke() {
            return h().get();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(AbstractC1016d0 container, Vc.a0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        p262qc.k kVar = p262qc.k.PUBLICATION;
        this._getter = p262qc.h.b(kVar, new C1059z0(this));
        this.delegateValue = p262qc.h.b(kVar, new A0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j0(B0 b10) {
        return new a(b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m0(B0 b10) {
        return b10.e0(b10.c0(), null, null);
    }

    @Override // Mc.m
    public V get() {
        return g0().call(new Object[0]);
    }

    @Override // Fc.a
    public V invoke() {
        return get();
    }

    @Override // Pc.K0
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public a<V> g0() {
        return this._getter.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(AbstractC1016d0 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
        p262qc.k kVar = p262qc.k.PUBLICATION;
        this._getter = p262qc.h.b(kVar, new C1059z0(this));
        this.delegateValue = p262qc.h.b(kVar, new A0(this));
    }
}
