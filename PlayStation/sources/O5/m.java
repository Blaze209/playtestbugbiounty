package O5;

import java.util.Map;

/* JADX INFO: compiled from: ImageInfoImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class m implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f6606q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f6607u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f6608v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final o f6609w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map<String, Object> f6610x;

    public m(int i10, int i11, int i12, o oVar, Map<String, Object> map) {
        this.f6606q = i10;
        this.f6607u = i11;
        this.f6608v = i12;
        this.f6609w = oVar;
        this.f6610x = map;
    }

    @Override // O5.k, p330v5.a
    public Map<String, Object> getExtras() {
        return this.f6610x;
    }

    @Override // O5.l
    public int getHeight() {
        return this.f6607u;
    }

    @Override // O5.l
    public int getWidth() {
        return this.f6606q;
    }
}
