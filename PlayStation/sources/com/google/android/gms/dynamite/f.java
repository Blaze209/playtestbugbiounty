package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f implements DynamiteModule.b {
    f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0325b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0325b c0325b = new DynamiteModule.b.C0325b();
        int iA = aVar.a(context, str, false);
        c0325b.f26904b = iA;
        c0325b.f26905c = iA != 0 ? 1 : 0;
        return c0325b;
    }
}
