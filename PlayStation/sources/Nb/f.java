package Nb;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: AaFlowEndActionEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends d {
    public f(Context context, i iVar, a.EnumC0091a enumC0091a) {
        super(context, iVar, "state.end", g(context, iVar, enumC0091a));
    }

    private static Bundle g(Context context, i iVar, a.EnumC0091a enumC0091a) {
        Bundle bundle = new Bundle();
        h(bundle, context, iVar, enumC0091a);
        return bundle;
    }

    private static void h(Bundle bundle, Context context, i iVar, a.EnumC0091a enumC0091a) {
        bundle.putString("state.name", iVar.g());
        bundle.putInt("state.elapsed_time", j.a(iVar.a()));
        bundle.putString("state.result", enumC0091a.d());
    }
}
