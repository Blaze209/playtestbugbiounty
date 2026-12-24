package M5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ImageDecoderConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<B5.c, c> f5888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<B5.c.b> f5889b;

    /* JADX INFO: compiled from: ImageDecoderConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<B5.c, c> f5890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<B5.c.b> f5891b;

        public a c(B5.c cVar, B5.c.b bVar, c cVar2) {
            if (this.f5891b == null) {
                this.f5891b = new ArrayList();
            }
            this.f5891b.add(bVar);
            if (cVar2 != null) {
                e(cVar, cVar2);
            }
            return this;
        }

        public d d() {
            return new d(this);
        }

        public a e(B5.c cVar, c cVar2) {
            if (this.f5890a == null) {
                this.f5890a = new HashMap();
            }
            this.f5890a.put(cVar, cVar2);
            return this;
        }
    }

    public Map<B5.c, c> a() {
        return this.f5888a;
    }

    public List<B5.c.b> b() {
        return this.f5889b;
    }

    private d(a aVar) {
        this.f5888a = aVar.f5890a;
        this.f5889b = aVar.f5891b;
    }
}
