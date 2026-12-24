package M5;

import L4.k;
import O5.n;
import O5.o;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SimpleProgressiveJpegConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f5900a;

    /* JADX INFO: compiled from: SimpleProgressiveJpegConfig.java */
    private static class a implements b {
        @Override // M5.h.b
        public List<Integer> a() {
            return Collections.EMPTY_LIST;
        }

        @Override // M5.h.b
        public int b() {
            return 0;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: SimpleProgressiveJpegConfig.java */
    public interface b {
        List<Integer> a();

        int b();
    }

    public h() {
        this(new a());
    }

    @Override // M5.f
    public o a(int i10) {
        return n.d(i10, i10 >= this.f5900a.b(), false);
    }

    @Override // M5.f
    public int b(int i10) {
        List<Integer> listA = this.f5900a.a();
        if (listA == null || listA.isEmpty()) {
            return i10 + 1;
        }
        for (int i11 = 0; i11 < listA.size(); i11++) {
            if (listA.get(i11).intValue() > i10) {
                return listA.get(i11).intValue();
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override // M5.f
    public boolean c() {
        return true;
    }

    public h(b bVar) {
        this.f5900a = (b) k.g(bVar);
    }
}
