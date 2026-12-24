package Nb;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: AaFlowErrorActionEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class g extends d {
    public g(Context context, i iVar, int i10) {
        super(context, iVar, "error.served", g(context, iVar, i10));
    }

    private static Bundle g(Context context, i iVar, int i10) {
        Bundle bundle = new Bundle();
        h(bundle, context, iVar, i10);
        return bundle;
    }

    private static void h(Bundle bundle, Context context, i iVar, int i10) {
        bundle.putString("error.state.name", iVar.g());
        bundle.putInt("error.state.elapsed_time", j.a(iVar.a()));
        bundle.putString("error.id", String.valueOf(i10));
        bundle.putString("error.type", j.e(iVar.h(), j.c(Db.b.a(i10), 8)));
    }
}
