package p216nb;

import android.content.Context;
import java.util.List;
import p079eb.o;
import p079eb.p;
import p141ib.a;
import p141ib.e;
import p141ib.i;
import p291sb.c;

/* JADX INFO: compiled from: WebViewDelegateCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends e {
    public d(Context context, o oVar, c cVar) {
        super(oVar, new b(cVar));
        if (oVar.d() != p.INAPP_WEBVIEW) {
            throw new IllegalArgumentException("SSO Type is invalid in SSO Spec.");
        }
    }

    @Override // p141ib.e
    public boolean b() {
        return false;
    }

    @Override // p141ib.e
    protected a d(Context context, List<e> list, int i10, i iVar) {
        return new a(context, list, i10, iVar);
    }

    @Override // p141ib.e
    protected boolean h(Context context) {
        return true;
    }
}
