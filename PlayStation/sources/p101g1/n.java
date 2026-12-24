package p101g1;

import S8.d;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DefaultContentMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f33765c = new n(Collections.emptyMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, byte[]> f33767b;

    public n() {
        this(Collections.emptyMap());
    }

    private static void e(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            map.put(entry.getKey(), i(entry.getValue()));
        }
    }

    private static Map<String, byte[]> f(Map<String, byte[]> map, m mVar) {
        HashMap map2 = new HashMap(map);
        k(map2, mVar.c());
        e(map2, mVar.b());
        return map2;
    }

    private static byte[] i(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(d.f7951c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean j(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void k(HashMap<String, byte[]> map, List<String> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.remove(list.get(i10));
        }
    }

    @Override // p101g1.l
    public final String c(String str, String str2) {
        byte[] bArr = this.f33767b.get(str);
        return bArr != null ? new String(bArr, d.f7951c) : str2;
    }

    @Override // p101g1.l
    public final long d(String str, long j10) {
        byte[] bArr = this.f33767b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        return j(this.f33767b, ((n) obj).f33767b);
    }

    public n g(m mVar) {
        Map<String, byte[]> mapF = f(this.f33767b, mVar);
        return j(this.f33767b, mapF) ? this : new n(mapF);
    }

    public Set<Map.Entry<String, byte[]>> h() {
        return this.f33767b.entrySet();
    }

    public int hashCode() {
        if (this.f33766a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f33767b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f33766a = iHashCode;
        }
        return this.f33766a;
    }

    public n(Map<String, byte[]> map) {
        this.f33767b = Collections.unmodifiableMap(map);
    }
}
