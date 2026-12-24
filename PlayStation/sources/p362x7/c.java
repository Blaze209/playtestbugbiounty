package p362x7;

import A7.b;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p242p7.j;
import p272r7.i;
import p272r7.o;
import p272r7.t;
import p287s7.e;
import p287s7.m;
import p377y7.x;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f49545f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f49546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f49547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f49548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC3351d f49549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f49550e;

    public c(Executor executor, e eVar, x xVar, InterfaceC3351d interfaceC3351d, b bVar) {
        this.f49547b = executor;
        this.f49548c = eVar;
        this.f49546a = xVar;
        this.f49549d = interfaceC3351d;
        this.f49550e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(o oVar, i iVar) {
        this.f49549d.G0(oVar, iVar);
        this.f49546a.a(oVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final o oVar, j jVar, i iVar) {
        try {
            m mVarA = this.f49548c.a(oVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f49545f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final i iVarB = mVarA.b(iVar);
                this.f49550e.b(new b.a() { // from class: x7.b
                    @Override // A7.b.a
                    public final Object c() {
                        return this.f49542a.d(oVar, iVarB);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e10) {
            f49545f.warning("Error scheduling event " + e10.getMessage());
            jVar.a(e10);
        }
    }

    @Override // p362x7.e
    public void a(final o oVar, final i iVar, final j jVar) {
        this.f49547b.execute(new Runnable() { // from class: x7.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f49538q.e(oVar, jVar, iVar);
            }
        });
    }
}
