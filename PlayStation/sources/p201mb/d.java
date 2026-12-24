package p201mb;

import android.os.Bundle;
import p079eb.m;
import p171kb.a;

/* JADX INFO: compiled from: InvalidatedDelegateState.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements a {
    @Override // p201mb.a
    public a a() {
        return a.Invalidated;
    }

    @Override // p201mb.a
    public void b(b bVar, a aVar, Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3 = new Bundle();
        if (bundle != null && (bundle2 = bundle.getBundle("D7o")) != null) {
            bundle3.putAll(bundle2);
        }
        bVar.c().c(m.a.INSTANCE_INVALIDATED, bundle3);
    }

    @Override // p201mb.a
    public void c(b bVar, a aVar, Bundle bundle) {
    }
}
