package io.branch.rnbranch;

/* JADX INFO: compiled from: AgingItem.java */
/* JADX INFO: loaded from: classes2.dex */
public class b<ValueType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f37323a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ValueType f37324b;

    public b(ValueType valuetype) {
        this.f37324b = valuetype;
    }

    public ValueType a() {
        this.f37323a = System.currentTimeMillis();
        return this.f37324b;
    }

    public long b() {
        return this.f37323a;
    }
}
