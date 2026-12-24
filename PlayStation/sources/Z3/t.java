package Z3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: classes.dex */
public class t<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f12680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p340w0.d<List<Throwable>> f12681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f12682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12683d;

    public t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, p340w0.d<List<Throwable>> dVar) {
        this.f12680a = cls;
        this.f12681b = dVar;
        this.f12682c = (List) p284s4.j.c(list);
        this.f12683d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, X3.i iVar, int i10, int i11, i.a<ResourceType> aVar, List<Throwable> list) throws q {
        int size = this.f12682c.size();
        v<Transcode> vVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                vVarA = this.f12682c.get(i12).a(eVar, i10, i11, iVar, aVar);
            } catch (q e10) {
                list.add(e10);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.f12683d, new ArrayList(list));
    }

    public v<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, X3.i iVar, int i10, int i11, i.a<ResourceType> aVar) {
        List<Throwable> list = (List) p284s4.j.d(this.f12681b.b());
        try {
            return b(eVar, iVar, i10, i11, aVar, list);
        } finally {
            this.f12681b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f12682c.toArray()) + '}';
    }
}
