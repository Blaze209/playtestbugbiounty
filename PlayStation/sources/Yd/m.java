package Yd;

import app.notifee.core.event.BlockStateEvent;
import java.util.Iterator;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001aG\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f*\f\b\u0002\u0010\u000e\"\u00020\r2\u00020\r¨\u0006\u000f"}, d2 = {"T", "Lkotlin/Function2;", "LYd/k;", "Lwc/d;", "Lqc/E;", "", "block", "LYd/i;", "b", "(LFc/o;)LYd/i;", "", "a", "(LFc/o;)Ljava/util/Iterator;", "", "State", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
public class m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Yd/m$a", "LYd/i;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fc.o f11646a;

        public a(Fc.o oVar) {
            this.f11646a = oVar;
        }

        @Override // Yd.i
        public Iterator<T> iterator() {
            return m.a(this.f11646a);
        }
    }

    public static final <T> Iterator<T> a(Fc.o<? super k<? super T>, ? super p352wc.d<? super E>, ? extends Object> block) {
        kotlin.jvm.internal.l.g(block, "block");
        j jVar = new j();
        jVar.r(p367xc.b.a(block, jVar, jVar));
        return jVar;
    }

    public static <T> i<T> b(Fc.o<? super k<? super T>, ? super p352wc.d<? super E>, ? extends Object> block) {
        kotlin.jvm.internal.l.g(block, "block");
        return new a(block);
    }
}
