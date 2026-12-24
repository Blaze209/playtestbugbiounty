package L7;

import M7.C0860j;
import android.text.TextUtils;
import com.google.android.gms.common.api.internal.C2013b;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p145j0.a f5610q;

    public c(p145j0.a aVar) {
        this.f5610q = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (C2013b c2013b : this.f5610q.keySet()) {
            com.google.android.gms.common.a aVar = (com.google.android.gms.common.a) C0860j.l((com.google.android.gms.common.a) this.f5610q.get(c2013b));
            z10 &= !aVar.t();
            arrayList.add(c2013b.b() + ": " + String.valueOf(aVar));
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
