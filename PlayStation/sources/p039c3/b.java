package p039c3;

import V2.C;
import V2.D;
import java.io.File;
import kotlin.Metadata;
import p133i3.Options;

/* JADX INFO: compiled from: FileMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lc3/b;", "Lc3/c;", "Ljava/io/File;", "LV2/C;", "<init>", "()V", "data", "Li3/n;", "options", "b", "(Ljava/io/File;Li3/n;)LV2/C;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c<File, C> {
    @Override // p039c3.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C a(File data, Options options) {
        return D.b("file", null, data.getPath(), null, null, null, 58, null);
    }
}
