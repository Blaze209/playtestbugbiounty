package Va;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* JADX INFO: compiled from: ConfigurationHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Locale f10020a = Locale.getDefault();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10021b;

    public b(Context context) {
        this.f10021b = context.getResources().getConfiguration().densityDpi;
    }

    public boolean a(Configuration configuration) {
        return (configuration.getLocales().get(0).equals(this.f10020a) && configuration.densityDpi == this.f10021b) ? false : true;
    }
}
