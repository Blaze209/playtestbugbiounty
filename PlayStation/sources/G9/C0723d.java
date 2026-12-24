package G9;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: G9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0723d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p199m9.b f3350a;

    public C0723d(p199m9.b bVar) {
        this.f3350a = bVar;
    }

    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.f3350a.get();
    }
}
