package p072e4;

import X3.i;
import java.io.InputStream;
import java.net.URL;
import p056d4.n;
import p056d4.o;
import p056d4.r;

/* JADX INFO: compiled from: UrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements n<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<p056d4.g, InputStream> f31991a;

    public g(n<p056d4.g, InputStream> nVar) {
        this.f31991a = nVar;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(URL url, int i10, int i11, i iVar) {
        return this.f31991a.b(new p056d4.g(url), i10, i11, iVar);
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(URL url) {
        return true;
    }

    /* JADX INFO: compiled from: UrlLoader.java */
    public static class a implements o<URL, InputStream> {
        @Override // p056d4.o
        public n<URL, InputStream> a(r rVar) {
            return new g(rVar.d(p056d4.g.class, InputStream.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
