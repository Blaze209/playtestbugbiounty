package p023b3;

import V2.C;
import V2.D;
import kotlin.Metadata;
import p133i3.Options;
import p133i3.g;
import p238p3.E;

/* JADX INFO: compiled from: FileUriKeyer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lb3/b;", "Lb3/c;", "LV2/C;", "<init>", "()V", "data", "Li3/n;", "options", "", "b", "(LV2/C;Li3/n;)Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c<C> {
    @Override // p023b3.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(C data, Options options) {
        String strD;
        if (!E.l(data) || !g.a(options) || (strD = D.d(data)) == null) {
            return null;
        }
        Long lastModifiedAtMillis = options.getFileSystem().l(ze.C.Companion.e(ze.C.INSTANCE, strD, false, 1, null)).getLastModifiedAtMillis();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(data);
        sb2.append('-');
        sb2.append(lastModifiedAtMillis);
        return sb2.toString();
    }
}
