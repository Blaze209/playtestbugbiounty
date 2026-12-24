package Ld;

import kotlin.jvm.functions.Function1;
import p262qc.E;

/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5698a = a.f5699a;

    /* JADX INFO: compiled from: locks.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f5699a = new a();

        private a() {
        }

        public final d a(Runnable runnable, Function1<? super InterruptedException, E> function1) {
            return (runnable == null || function1 == null) ? new d(null, 1, null) : new c(runnable, function1);
        }
    }

    void lock();

    void unlock();
}
