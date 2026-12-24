package p060d8;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f31025a;

    public J(Context context, I i10) {
        ArrayList arrayList = new ArrayList();
        this.f31025a = arrayList;
        if (i10.c()) {
            arrayList.add(new S(context, i10));
        }
    }
}
