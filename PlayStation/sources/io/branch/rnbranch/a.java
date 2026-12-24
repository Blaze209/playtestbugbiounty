package io.branch.rnbranch;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: AgingHash.java */
/* JADX INFO: loaded from: classes2.dex */
public class a<KeyType, ValueType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f37321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<KeyType, b<ValueType>> f37322b = new HashMap<>();

    public a(long j10) {
        this.f37321a = j10;
    }

    private void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<KeyType, b<ValueType>>> it = this.f37322b.entrySet().iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - it.next().getValue().b() >= this.f37321a) {
                it.remove();
            }
        }
    }

    public ValueType b(KeyType keytype) {
        b<ValueType> bVar = this.f37322b.get(keytype);
        if (bVar == null) {
            return null;
        }
        return bVar.a();
    }

    public void c(KeyType keytype, ValueType valuetype) {
        a();
        this.f37322b.put(keytype, new b<>(valuetype));
    }

    public void d(KeyType keytype) {
        this.f37322b.remove(keytype);
    }
}
