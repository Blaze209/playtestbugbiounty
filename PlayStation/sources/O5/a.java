package O5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: BaseCloseableImage.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set<String> f6579v = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map<String, Object> f6580q = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private l f6581u;

    @Override // O5.e
    public boolean E1() {
        return false;
    }

    @Override // p330v5.a
    public void I(Map<String, ? extends Object> map) {
        if (map == null) {
            return;
        }
        for (String str : f6579v) {
            Object obj = map.get(str);
            if (obj != null) {
                this.f6580q.put(str, obj);
            }
        }
    }

    @Override // O5.e
    public o I0() {
        return n.f6611d;
    }

    @Override // p330v5.a
    public <E> void e0(String str, E e10) {
        if (f6579v.contains(str)) {
            this.f6580q.put(str, e10);
        }
    }

    @Override // O5.k, p330v5.a
    public Map<String, Object> getExtras() {
        return this.f6580q;
    }

    @Override // O5.e
    public l l() {
        if (this.f6581u == null) {
            this.f6581u = new m(getWidth(), getHeight(), q(), I0(), getExtras());
        }
        return this.f6581u;
    }
}
