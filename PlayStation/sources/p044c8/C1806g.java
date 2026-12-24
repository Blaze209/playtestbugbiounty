package p044c8;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: c8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1806g {
    public static final Appendable a(Appendable appendable, Iterator it, C1808h c1808h, String str) throws IOException {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            appendable.append(C1808h.d(entry.getKey()));
            appendable.append(" : ");
            appendable.append(C1808h.d(entry.getValue()));
            while (it.hasNext()) {
                appendable.append(c1808h.f22712a);
                Map.Entry entry2 = (Map.Entry) it.next();
                appendable.append(C1808h.d(entry2.getKey()));
                appendable.append(" : ");
                appendable.append(C1808h.d(entry2.getValue()));
            }
        }
        return appendable;
    }
}
