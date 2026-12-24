package Q5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingRequestListener.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<e> f7523a;

    public c(Set<e> set) {
        this.f7523a = new ArrayList(set.size());
        for (e eVar : set) {
            if (eVar != null) {
                this.f7523a.add(eVar);
            }
        }
    }

    private void l(String str, Throwable th) {
        M4.a.n("ForwardingRequestListener", str, th);
    }

    @Override // Q5.e
    public void a(U5.b bVar, String str, boolean z10) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).a(bVar, str, z10);
            } catch (Exception e10) {
                l("InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // Q5.e
    public void b(U5.b bVar, String str, Throwable th, boolean z10) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).b(bVar, str, th, z10);
            } catch (Exception e10) {
                l("InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public void c(String str, String str2) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).c(str, str2);
            } catch (Exception e10) {
                l("InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public void d(String str, String str2, Map<String, String> map) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).d(str, str2, map);
            } catch (Exception e10) {
                l("InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public void e(String str, String str2, boolean z10) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).e(str, str2, z10);
            } catch (Exception e10) {
                l("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public boolean f(String str) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f7523a.get(i10).f(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public void g(String str, String str2, String str3) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).g(str, str2, str3);
            } catch (Exception e10) {
                l("InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public void h(String str, String str2, Map<String, String> map) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).h(str, str2, map);
            } catch (Exception e10) {
                l("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // Q5.e
    public void i(U5.b bVar, Object obj, String str, boolean z10) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).i(bVar, obj, str, z10);
            } catch (Exception e10) {
                l("InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.i0
    public void j(String str, String str2, Throwable th, Map<String, String> map) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).j(str, str2, th, map);
            } catch (Exception e10) {
                l("InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }

    @Override // Q5.e
    public void k(String str) {
        int size = this.f7523a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.f7523a.get(i10).k(str);
            } catch (Exception e10) {
                l("InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    public c(e... eVarArr) {
        this.f7523a = new ArrayList(eVarArr.length);
        for (e eVar : eVarArr) {
            if (eVar != null) {
                this.f7523a.add(eVar);
            }
        }
    }
}
