package p072e4;

import X3.i;
import Y3.b;
import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import p056d4.n;
import p056d4.o;
import p056d4.r;
import p104g4.D;
import p269r4.d;

/* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31972a;

    public c(Context context) {
        this.f31972a = context.getApplicationContext();
    }

    private boolean e(i iVar) {
        Long l10 = (Long) iVar.c(D.f33808d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(Uri uri, int i10, int i11, i iVar) {
        if (b.d(i10, i11) && e(iVar)) {
            return new n.a<>(new d(uri), Y3.c.g(this.f31972a, uri));
        }
        return null;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return b.c(uri);
    }

    /* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f31973a;

        public a(Context context) {
            this.f31973a = context;
        }

        @Override // p056d4.o
        public n<Uri, InputStream> a(r rVar) {
            return new c(this.f31973a);
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
