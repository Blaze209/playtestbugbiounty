package p056d4;

import X3.f;
import X3.i;
import com.bumptech.glide.load.data.d;
import java.util.Collections;
import java.util.List;
import p284s4.j;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f30905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<f> f30906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d<Data> f30907c;

        public a(f fVar, d<Data> dVar) {
            this(fVar, Collections.emptyList(), dVar);
        }

        public a(f fVar, List<f> list, d<Data> dVar) {
            this.f30905a = (f) j.d(fVar);
            this.f30906b = (List) j.d(list);
            this.f30907c = (d) j.d(dVar);
        }
    }

    boolean a(Model model);

    a<Data> b(Model model, int i10, int i11, i iVar);
}
