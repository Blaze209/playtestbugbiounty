package W6;

import android.content.Context;

/* JADX INFO: compiled from: DefaultRecoveryStrategyFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10300c;

    public f(Context context, int i10) {
        this.f10298a = context;
        this.f10300c = i10;
        a aVar = new a(5);
        this.f10299b = aVar;
        aVar.a(context.getApplicationInfo().sourceDir);
    }

    @Override // W6.i
    public h get() {
        return new e(new g(this.f10298a, this.f10299b), new b(this.f10298a, this.f10299b), new l(), new c(this.f10298a), new j(this.f10300c), new d(), new k(), new l());
    }
}
