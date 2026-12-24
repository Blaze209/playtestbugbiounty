package p311u1;

import C1.n;
import Z0.T;
import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import p311u1.a;

/* JADX INFO: compiled from: FilteringManifestParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<T extends a<T>> implements n.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n.a<? extends T> f46919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<T> f46920b;

    public b(n.a<? extends T> aVar, List<T> list) {
        this.f46919a = aVar;
        this.f46920b = list;
    }

    @Override // C1.n.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(Uri uri, InputStream inputStream) {
        T tA = this.f46919a.a(uri, inputStream);
        List<T> list = this.f46920b;
        return (list == null || list.isEmpty()) ? tA : (T) tA.a(this.f46920b);
    }
}
