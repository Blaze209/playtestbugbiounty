package p276rb;

import Nb.b;
import Nb.c;
import Ob.o;
import android.content.Context;

/* JADX INFO: compiled from: AaContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f45764k;

    private a(Context context, boolean z10, String str) {
        super(context, z10, str);
        this.f45764k = b.c();
    }

    public static a w(Context context, boolean z10) {
        o.o("AA(client)", null, new Object[0]);
        return new a(context, z10, context.getPackageName());
    }

    @Override // Nb.b
    protected c o() {
        return this.f45764k;
    }
}
