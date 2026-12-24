package Bb;

import Nb.c;
import Ob.o;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: AaContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Nb.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f1072k;

    private a(Context context, boolean z10, String str) {
        super(context, z10, str);
        this.f1072k = b.c();
    }

    public static a w(Context context, Bundle bundle) {
        o.o("AA(service)", null, new Object[0]);
        String string = bundle.getString("androidPackageName");
        if (!TextUtils.isEmpty(string)) {
            return new a(context, p321ub.a.b(bundle).f47529b, string);
        }
        o.i("AA(service)", "callerPackageName is null.", new Object[0]);
        return null;
    }

    public static a x(Context context, Map<String, String> map) {
        o.o("AA(service)", null, new Object[0]);
        String str = map.get("1tq");
        if (!TextUtils.isEmpty(str)) {
            return new a(context, p321ub.a.c(map).f47529b, str);
        }
        o.i("AA(service)", "callerPackageName is null.", new Object[0]);
        return null;
    }

    public static a y(Context context, Bundle bundle) {
        o.o("AA(service)", null, new Object[0]);
        return new a(context, bundle);
    }

    @Override // Nb.b
    protected c o() {
        return this.f1072k;
    }

    private a(Context context, Bundle bundle) {
        super(context, bundle);
        this.f1072k = b.c();
    }
}
