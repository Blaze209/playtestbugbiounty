package p238p3;

import android.os.StatFs;
import java.io.File;
import kotlin.Metadata;
import ze.AbstractC3380l;
import ze.C;

/* JADX INFO: compiled from: fileSystems.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lze/l;", "Lze/C;", "directory", "", "a", "(Lze/l;Lze/C;)J", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {
    public static final long a(AbstractC3380l abstractC3380l, C c10) {
        File fileQ = c10.q();
        fileQ.mkdir();
        StatFs statFs = new StatFs(fileQ.getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }
}
