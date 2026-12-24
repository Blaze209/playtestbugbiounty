package Pc;

import java.lang.reflect.Member;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0006\b\u0002\u0010\u0003 \u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005:\u0001\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00028\u00022\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00028\u00022\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u000fR,\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R&\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"LPc/H0;", "D", "E", "V", "", "LPc/K0;", "LPc/d0;", "container", "LVc/a0;", "descriptor", "<init>", "(LPc/d0;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "receiver1", "receiver2", "n0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "invoke", "Lkotlin/Lazy;", "LPc/H0$a;", "H", "Lkotlin/Lazy;", "_getter", "Ljava/lang/reflect/Member;", "I", "delegateSource", "o0", "()LPc/H0$a;", "getter", "a", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class H0<D, E, V> extends K0<V> implements Mc.l, Fc.o {

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final Lazy<a<D, E, V>> _getter;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final Lazy<Member> delegateSource;

    /* JADX INFO: compiled from: KProperty2Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0006\b\u0005\u0010\u0003 \u00012\b\u0012\u0004\u0012\u00028\u00050\u00042\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00028\u00052\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\u000b\u001a\u00028\u0004H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LPc/H0$a;", "D", "E", "V", "LPc/K0$c;", "", "LPc/H0;", "property", "<init>", "(LPc/H0;)V", "receiver1", "receiver2", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "C", "LPc/H0;", "f0", "()LPc/H0;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<D, E, V> extends K0.c<V> implements Mc.l.b, Fc.o {

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private final H0<D, E, V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(H0<D, E, ? extends V> property) {
            kotlin.jvm.internal.l.g(property, "property");
            this.property = property;
        }

        @Override // Mc.l.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public H0<D, E, V> h() {
            return this.property;
        }

        @Override // Fc.o
        public V invoke(D receiver1, E receiver2) {
            return h().n0(receiver1, receiver2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(AbstractC1016d0 container, Vc.a0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        p262qc.k kVar = p262qc.k.PUBLICATION;
        this._getter = p262qc.h.b(kVar, new F0(this));
        this.delegateSource = p262qc.h.b(kVar, new G0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j0(H0 h10) {
        return new a(h10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member m0(H0 h10) {
        return h10.c0();
    }

    @Override // Fc.o
    public V invoke(D receiver1, E receiver2) {
        return n0(receiver1, receiver2);
    }

    public V n0(D receiver1, E receiver2) {
        return g0().call(receiver1, receiver2);
    }

    @Override // Pc.K0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public a<D, E, V> g0() {
        return this._getter.getValue();
    }
}
