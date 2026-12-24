package Z4;

import I5.x;
import L4.n;
import android.content.res.Resources;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PipelineDraweeControllerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f12757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p041c5.a f12758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private N5.a f12759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f12760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x<F4.d, O5.e> f12761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private L4.f<N5.a> f12762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n<Boolean> f12763g;

    public void a(Resources resources, p041c5.a aVar, N5.a aVar2, Executor executor, x<F4.d, O5.e> xVar, L4.f<N5.a> fVar, n<Boolean> nVar) {
        this.f12757a = resources;
        this.f12758b = aVar;
        this.f12759c = aVar2;
        this.f12760d = executor;
        this.f12761e = xVar;
        this.f12762f = fVar;
        this.f12763g = nVar;
    }

    protected e b(Resources resources, p041c5.a aVar, N5.a aVar2, Executor executor, x<F4.d, O5.e> xVar, L4.f<N5.a> fVar) {
        return new e(resources, aVar, aVar2, executor, xVar, fVar);
    }

    public e c() {
        e eVarB = b(this.f12757a, this.f12758b, this.f12759c, this.f12760d, this.f12761e, this.f12762f);
        n<Boolean> nVar = this.f12763g;
        if (nVar != null) {
            eVarB.A0(nVar.get().booleanValue());
        }
        return eVarB;
    }
}
