package V7;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f9826b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f9827a = null;

    public static b a(Context context) {
        return f9826b.b(context);
    }

    public final synchronized b b(Context context) {
        try {
            if (this.f9827a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f9827a = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9827a;
    }
}
