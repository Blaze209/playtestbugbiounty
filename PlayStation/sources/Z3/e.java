package Z3;

import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: classes.dex */
class e<DataType> implements b4.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X3.d<DataType> f12509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f12510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X3.i f12511c;

    e(X3.d<DataType> dVar, DataType datatype, X3.i iVar) {
        this.f12509a = dVar;
        this.f12510b = datatype;
        this.f12511c = iVar;
    }

    @Override // b4.a.b
    public boolean a(File file) {
        return this.f12509a.b(this.f12510b, file, this.f12511c);
    }
}
