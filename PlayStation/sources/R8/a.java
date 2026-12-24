package R8;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.review.b;
import com.google.android.play.core.review.c;
import p213n8.AbstractC3022l;
import p213n8.C3025o;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f7839b;

    public a(Context context) {
        this.f7838a = context;
    }

    @Override // com.google.android.play.core.review.c
    public AbstractC3022l<Void> a(Activity activity, b bVar) {
        return bVar != this.f7839b ? C3025o.e(new com.google.android.play.core.review.a(-2)) : C3025o.f(null);
    }

    @Override // com.google.android.play.core.review.c
    public AbstractC3022l<b> b() {
        b bVarC = b.c(PendingIntent.getBroadcast(this.f7838a, 0, new Intent(), 67108864), false);
        this.f7839b = bVarC;
        return C3025o.f(bVarC);
    }
}
