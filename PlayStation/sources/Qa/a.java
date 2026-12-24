package Qa;

import android.content.Context;
import com.facebook.react.modules.network.j;
import java.io.File;
import java.util.concurrent.TimeUnit;
import ke.C2910c;
import ke.z;

/* JADX INFO: compiled from: HttpClientFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static z a(Context context, String str) {
        File file = new File(context.getCacheDir(), "okhttp_cache");
        if (!file.exists()) {
            file.mkdir();
        }
        C2910c c2910c = file.exists() ? new C2910c(file, 52428800L) : null;
        p344w4.a.f(context);
        z.a aVarC = j.a().C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return aVarC.f(60L, timeUnit).S(60L, timeUnit).W(60L, timeUnit).d(c2910c).c();
    }
}
