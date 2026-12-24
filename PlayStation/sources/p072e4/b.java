package p072e4;

import X3.i;
import Y3.c;
import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import p056d4.n;
import p056d4.o;
import p056d4.r;
import p269r4.d;

/* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31970a;

    public b(Context context) {
        this.f31970a = context.getApplicationContext();
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(Uri uri, int i10, int i11, i iVar) {
        if (Y3.b.d(i10, i11)) {
            return new n.a<>(new d(uri), c.f(this.f31970a, uri));
        }
        return null;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Y3.b.a(uri);
    }

    /* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f31971a;

        public a(Context context) {
            this.f31971a = context;
        }

        @Override // p056d4.o
        public n<Uri, InputStream> a(r rVar) {
            return new b(this.f31971a);
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
