package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h implements DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0325b a(Context context, String str, DynamiteModule.b.a aVar) {
        int iA;
        DynamiteModule.b.C0325b c0325b = new DynamiteModule.b.C0325b();
        int iB = aVar.b(context, str);
        c0325b.f26903a = iB;
        int i10 = 1;
        int i11 = 0;
        if (iB != 0) {
            iA = aVar.a(context, str, false);
            c0325b.f26904b = iA;
        } else {
            iA = aVar.a(context, str, true);
            c0325b.f26904b = iA;
        }
        int i12 = c0325b.f26903a;
        if (i12 == 0) {
            if (iA == 0) {
                i10 = 0;
            }
            c0325b.f26905c = i10;
            return c0325b;
        }
        i11 = i12;
        if (i11 >= iA) {
            i10 = -1;
        }
        c0325b.f26905c = i10;
        return c0325b;
    }
}
