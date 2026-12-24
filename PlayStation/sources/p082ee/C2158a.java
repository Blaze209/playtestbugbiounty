package p082ee;

import Fc.o;
import kotlin.Metadata;

/* JADX INFO: renamed from: ee.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\u000f\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lee/y;", "S", "", "id", "Lkotlin/Function2;", "createNewSegment", "Lee/z;", "b", "(Lee/y;JLFc/o;)Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicInt;", "", "delta", "Lkotlin/Function1;", "", "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILkotlin/jvm/functions/Function1;)Z", "Lee/A;", "a", "Lee/A;", "CLOSED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C2158a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final A f32287a = new A("CLOSED");

    public static final <S extends y<S>> Object b(S s10, long j10, o<? super Long, ? super S, ? extends S> oVar) {
        while (true) {
            if (s10.id >= j10 && !s10.k()) {
                return z.a(s10);
            }
            Object objG = s10.g();
            if (objG == f32287a) {
                return z.a(f32287a);
            }
            S sInvoke = (S) ((AbstractC2159b) objG);
            if (sInvoke == null) {
                sInvoke = oVar.invoke(Long.valueOf(s10.id + 1), s10);
                if (s10.n(sInvoke)) {
                    if (s10.k()) {
                        s10.m();
                    }
                }
            }
            s10 = (Object) sInvoke;
        }
    }
}
