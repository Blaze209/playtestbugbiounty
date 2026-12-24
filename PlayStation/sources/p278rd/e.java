package p278rd;

import java.util.List;
import kotlin.jvm.internal.l;
import p353wd.i;

/* JADX INFO: compiled from: ProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends i.d<M>, T> T a(i.d<M> dVar, i.f<M, T> extension) {
        l.g(dVar, "<this>");
        l.g(extension, "extension");
        if (dVar.z(extension)) {
            return (T) dVar.w(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends i.d<M>, T> T b(i.d<M> dVar, i.f<M, List<T>> extension, int i10) {
        l.g(dVar, "<this>");
        l.g(extension, "extension");
        if (i10 < dVar.y(extension)) {
            return (T) dVar.x(extension, i10);
        }
        return null;
    }
}
