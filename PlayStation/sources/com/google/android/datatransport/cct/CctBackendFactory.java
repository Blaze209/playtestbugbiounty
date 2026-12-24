package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p287s7.h;
import p287s7.m;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CctBackendFactory implements p287s7.d {
    @Override // p287s7.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
