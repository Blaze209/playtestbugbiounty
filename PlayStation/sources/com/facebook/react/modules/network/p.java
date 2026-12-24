package com.facebook.react.modules.network;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ke.t;
import ke.u;

/* JADX INFO: compiled from: ReactCookieJarContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ke.n f24917c = null;

    @Override // ke.n
    public List<ke.m> a(u uVar) {
        ke.n nVar = this.f24917c;
        if (nVar == null) {
            return Collections.emptyList();
        }
        List<ke.m> listA = nVar.a(uVar);
        ArrayList arrayList = new ArrayList();
        for (ke.m mVar : listA) {
            try {
                new t.a().a(mVar.getName(), mVar.getValue());
                arrayList.add(mVar);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.modules.network.a
    public void b() {
        this.f24917c = null;
    }

    @Override // com.facebook.react.modules.network.a
    public void c(ke.n nVar) {
        this.f24917c = nVar;
    }

    @Override // ke.n
    public void d(u uVar, List<ke.m> list) {
        ke.n nVar = this.f24917c;
        if (nVar != null) {
            nVar.d(uVar, list);
        }
    }
}
