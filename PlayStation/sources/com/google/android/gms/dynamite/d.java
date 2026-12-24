package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d implements DynamiteModule.b {
    d() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0325b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0325b c0325b = new DynamiteModule.b.C0325b();
        int iA = aVar.a(context, str, true);
        c0325b.f26904b = iA;
        if (iA != 0) {
            c0325b.f26905c = 1;
        } else {
            int iB = aVar.b(context, str);
            c0325b.f26903a = iB;
            if (iB != 0) {
                c0325b.f26905c = -1;
            }
        }
        return c0325b;
    }
}
