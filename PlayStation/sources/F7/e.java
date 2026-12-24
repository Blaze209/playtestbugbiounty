package F7;

import M7.C0852b;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e extends L7.a.AbstractC0076a {
    e() {
    }

    @Override // L7.a.AbstractC0076a
    public final /* synthetic */ L7.a.f a(Context context, Looper looper, C0852b c0852b, Object obj, L7.g.a aVar, L7.g.b bVar) {
        return new com.google.android.gms.auth.api.signin.internal.h(context, looper, c0852b, (GoogleSignInOptions) obj, aVar, bVar);
    }
}
