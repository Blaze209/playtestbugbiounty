package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: ContextThemeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f13974f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f13976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f13977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f13978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f13979e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f13979e == null) {
            Configuration configuration = this.f13978d;
            if (configuration == null || e(configuration)) {
                this.f13979e = super.getResources();
            } else {
                this.f13979e = createConfigurationContext(this.f13978d).getResources();
            }
        }
        return this.f13979e;
    }

    private void d() {
        boolean z10 = this.f13976b == null;
        if (z10) {
            this.f13976b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f13976b.setTo(theme);
            }
        }
        f(this.f13976b, this.f13975a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f13974f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f13974f = configuration2;
        }
        return configuration.equals(f13974f);
    }

    public void a(Configuration configuration) {
        if (this.f13979e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f13978d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f13978d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f13975a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f13977c == null) {
            this.f13977c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f13977c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f13976b;
        if (theme != null) {
            return theme;
        }
        if (this.f13975a == 0) {
            this.f13975a = p067e.i.f31416c;
        }
        d();
        return this.f13976b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f13975a != i10) {
            this.f13975a = i10;
            d();
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f13975a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f13976b = theme;
    }
}
