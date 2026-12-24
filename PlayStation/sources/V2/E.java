package V2;

import android.net.Uri;
import kotlin.Metadata;

/* JADX INFO: compiled from: Uri.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/net/Uri;", "LV2/C;", "b", "(Landroid/net/Uri;)LV2/C;", "a", "(LV2/C;)Landroid/net/Uri;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class E {
    public static final Uri a(C c10) {
        return Uri.parse(c10.getData());
    }

    public static final C b(Uri uri) {
        return D.j(uri.toString(), null, 1, null);
    }
}
