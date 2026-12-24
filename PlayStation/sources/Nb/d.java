package Nb;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: AaActionEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class d extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f6320g = d.class.getCanonicalName() + "@t2T";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f6321h = d.class.getCanonicalName() + "@4pF";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f6323f;

    public d(Context context, i iVar, String str, Bundle bundle) {
        this.f6322e = str;
        Bundle bundle2 = new Bundle(bundle);
        e(bundle2, context, iVar);
        this.f6323f = bundle2;
    }

    private void e(Bundle bundle, Context context, i iVar) {
        if (bundle.containsKey("page.storefront")) {
            return;
        }
        bundle.putString("page.storefront", iVar.h());
    }

    @Override // Nb.e
    protected void b(c cVar) {
        cVar.a(f(), j.f(this.f6323f));
    }

    public String f() {
        return this.f6322e;
    }

    public String toString() {
        return String.format("Action [name=%s, contextData=%s]", this.f6322e, this.f6323f);
    }
}
