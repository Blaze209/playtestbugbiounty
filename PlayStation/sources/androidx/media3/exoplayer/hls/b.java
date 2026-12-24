package androidx.media3.exoplayer.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import p037c1.C1774a;

/* JADX INFO: compiled from: FullSegmentEncryptionKeyCache.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<Uri, byte[]> f17855a;

    /* JADX INFO: compiled from: FullSegmentEncryptionKeyCache.java */
    class a extends LinkedHashMap<Uri, byte[]> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f17856q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, float f10, boolean z10, int i11) {
            super(i10, f10, z10);
            this.f17856q = i11;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.f17856q;
        }
    }

    public b(int i10) {
        this.f17855a = new a(i10 + 1, 1.0f, false, i10);
    }

    public byte[] a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f17855a.get(uri);
    }

    public byte[] b(Uri uri, byte[] bArr) {
        return this.f17855a.put((Uri) C1774a.f(uri), (byte[]) C1774a.f(bArr));
    }

    public byte[] c(Uri uri) {
        return this.f17855a.remove(C1774a.f(uri));
    }
}
