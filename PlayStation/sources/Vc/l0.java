package Vc;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SupertypeLoopChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface l0 {

    /* JADX INFO: compiled from: SupertypeLoopChecker.kt */
    public static final class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10127a = new a();

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Vc.l0
        public Collection<Md.U> a(Md.y0 currentTypeConstructor, Collection<? extends Md.U> superTypes, Function1<? super Md.y0, ? extends Iterable<? extends Md.U>> neighbors, Function1<? super Md.U, p262qc.E> reportLoop) {
            kotlin.jvm.internal.l.g(currentTypeConstructor, "currentTypeConstructor");
            kotlin.jvm.internal.l.g(superTypes, "superTypes");
            kotlin.jvm.internal.l.g(neighbors, "neighbors");
            kotlin.jvm.internal.l.g(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    Collection<Md.U> a(Md.y0 y0Var, Collection<? extends Md.U> collection, Function1<? super Md.y0, ? extends Iterable<? extends Md.U>> function1, Function1<? super Md.U, p262qc.E> function2);
}
