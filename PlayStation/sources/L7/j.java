package L7;

import M7.C0860j;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2036s;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static <R extends m> i<R> a(R r10, g gVar) {
        C0860j.m(r10, "Result must not be null");
        C0860j.b(!r10.a().t(), "Status code must not be SUCCESS");
        r rVar = new r(gVar, r10);
        rVar.g(r10);
        return rVar;
    }

    public static i<Status> b(Status status, g gVar) {
        C0860j.m(status, "Result must not be null");
        C2036s c2036s = new C2036s(gVar);
        c2036s.g(status);
        return c2036s;
    }
}
