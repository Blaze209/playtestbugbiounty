package L7;

import L7.m;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i<R extends m> {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface a {
        void a(Status status);
    }

    public abstract void b(a aVar);

    @ResultIgnorabilityUnspecified
    public abstract R c(long j10, TimeUnit timeUnit);
}
