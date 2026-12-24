package p047cb;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p031bb.e;
import p340w0.c;

/* JADX INFO: compiled from: NpRequester.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f22799e = c.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p031bb.d f22800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f22801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ExecutorService f22802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p047cb.b f22803d;

    /* JADX INFO: compiled from: NpRequester.java */
    public interface a {
        void onFailure(c cVar, Exception exc);

        void onResponse(c cVar, e eVar);
    }

    /* JADX INFO: compiled from: NpRequester.java */
    static class b extends p047cb.a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final a f22804A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private p047cb.b f22805B;

        b(p031bb.d dVar, c cVar, a aVar, p047cb.b bVar) {
            super(dVar, cVar);
            this.f22804A = aVar;
            this.f22805B = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x006a  */
        /* JADX WARN: Code duplicated, block: B:32:0x006b A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:3:0x0004, B:5:0x000e, B:7:0x0016, B:11:0x001f, B:13:0x0025, B:15:0x0032, B:17:0x0038, B:20:0x003f, B:22:0x0045, B:29:0x0064, B:41:0x00a0, B:32:0x006b, B:34:0x0071, B:35:0x0076, B:36:0x007e, B:38:0x0084, B:40:0x0094, B:26:0x0050, B:28:0x005b), top: B:45:0x0004 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:3:0x0004, B:5:0x000e, B:7:0x0016, B:11:0x001f, B:13:0x0025, B:15:0x0032, B:17:0x0038, B:20:0x003f, B:22:0x0045, B:29:0x0064, B:41:0x00a0, B:32:0x006b, B:34:0x0071, B:35:0x0076, B:36:0x007e, B:38:0x0084, B:40:0x0094, B:26:0x0050, B:28:0x005b), top: B:45:0x0004 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x0084 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:3:0x0004, B:5:0x000e, B:7:0x0016, B:11:0x001f, B:13:0x0025, B:15:0x0032, B:17:0x0038, B:20:0x003f, B:22:0x0045, B:29:0x0064, B:41:0x00a0, B:32:0x006b, B:34:0x0071, B:35:0x0076, B:36:0x007e, B:38:0x0084, B:40:0x0094, B:26:0x0050, B:28:0x005b), top: B:45:0x0004 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0094 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x007e A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            int iD;
            int iJ;
            int i10;
            int i11;
            Map<String, String> mapC;
            Map mapG;
            c cVarD = d();
            try {
                c<String, e> cVarD2 = this.f22805B.d(cVarD);
                e eVar = cVarD2.f47943b;
                if (eVar != null) {
                    e eVar2 = eVar;
                    if (!eVar2.g()) {
                        this.f22804A.onResponse(cVarD, eVar2);
                        return;
                    }
                }
                String str = cVarD2.f47942a;
                if (str == null) {
                    this.f22804A.onFailure(cVarD, new RuntimeException("baseUrl is null."));
                    return;
                }
                if (cVarD.d() < 0 && cVarD.j() < 0) {
                    if (b() >= 0 || e() >= 0) {
                        iD = b();
                        iJ = e();
                    } else {
                        i10 = -1;
                        i11 = -1;
                    }
                    mapC = c();
                    if (mapC != null) {
                        mapG = cVarD.g();
                        if (mapG == null) {
                            mapG = new HashMap();
                        }
                        for (Map.Entry<String, String> entry : mapC.entrySet()) {
                            if (!mapG.containsKey(entry.getKey())) {
                                mapG.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    this.f22804A.onResponse(cVarD, f.e(str, f(), cVarD, a(), i10, i11));
                }
                iD = cVarD.d();
                iJ = cVarD.j();
                i10 = iD;
                i11 = iJ;
                mapC = c();
                if (mapC != null) {
                    mapG = cVarD.g();
                    if (mapG == null) {
                        mapG = new HashMap();
                    }
                    while (r1.hasNext()) {
                        if (!mapG.containsKey(entry.getKey())) {
                            mapG.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                this.f22804A.onResponse(cVarD, f.e(str, f(), cVarD, a(), i10, i11));
            } catch (Exception e10) {
                this.f22804A.onFailure(cVarD, e10);
            }
        }
    }

    public d() {
        d(new p031bb.d(p031bb.c.a()));
    }

    private void d(p031bb.d dVar) {
        this.f22800a = dVar;
        this.f22801b = Executors.newCachedThreadPool();
        this.f22802c = Executors.newSingleThreadExecutor();
        e eVarC = this.f22800a.c();
        this.f22803d = new p047cb.b(eVarC.c(), eVarC.e(), this.f22800a.a(), this.f22800a.b());
    }

    public void a() {
        this.f22801b.shutdownNow();
    }

    public void b(c cVar, a aVar) {
        this.f22801b.submit(new b(this.f22800a, cVar, aVar, this.f22803d));
    }

    public void c(c cVar, a aVar) {
        this.f22802c.submit(new b(this.f22800a, cVar, aVar, this.f22803d));
    }

    public d(p031bb.d dVar) {
        d(dVar);
    }
}
