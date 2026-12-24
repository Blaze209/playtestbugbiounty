package Z3;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: classes.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f12584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends X3.k<DataType, ResourceType>> f12585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p179l4.e<ResourceType, Transcode> f12586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p340w0.d<List<Throwable>> f12587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f12588e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        v<ResourceType> a(v<ResourceType> vVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends X3.k<DataType, ResourceType>> list, p179l4.e<ResourceType, Transcode> eVar, p340w0.d<List<Throwable>> dVar) {
        this.f12584a = cls;
        this.f12585b = list;
        this.f12586c = eVar;
        this.f12587d = dVar;
        this.f12588e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, X3.i iVar) {
        List<Throwable> list = (List) p284s4.j.d(this.f12587d.b());
        try {
            return c(eVar, i10, i11, iVar, list);
        } finally {
            this.f12587d.a(list);
        }
    }

    private v<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, X3.i iVar, List<Throwable> list) throws q {
        int size = this.f12585b.size();
        v<ResourceType> vVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            X3.k<DataType, ResourceType> kVar = this.f12585b.get(i12);
            try {
                if (kVar.b(eVar.a(), iVar)) {
                    vVarA = kVar.a(eVar.a(), i10, i11, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e10);
                }
                list.add(e10);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.f12588e, new ArrayList(list));
    }

    public v<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, X3.i iVar, a<ResourceType> aVar) {
        return this.f12586c.a(aVar.a(b(eVar, i10, i11, iVar)), iVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f12584a + ", decoders=" + this.f12585b + ", transcoder=" + this.f12586c + '}';
    }
}
