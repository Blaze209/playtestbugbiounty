package p201mb;

import android.os.Bundle;
import p079eb.m;
import p171kb.a;

/* JADX INFO: compiled from: SignedOutDelegateState.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements a {
    @Override // p201mb.a
    public a a() {
        return a.SignedOut;
    }

    @Override // p201mb.a
    public void b(b bVar, a aVar, Bundle bundle) {
        if (bundle == null || !bundle.getBoolean("qOm")) {
            return;
        }
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = bundle.getBundle("D7o");
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        bVar.c().c(m.a.ACCOUNT_SIGNED_OUT, bundle2);
    }

    @Override // p201mb.a
    public void c(b bVar, a aVar, Bundle bundle) {
    }
}
