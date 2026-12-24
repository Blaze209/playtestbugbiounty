package W6;

import android.content.Context;
import com.facebook.soloader.E;
import com.facebook.soloader.p;
import com.facebook.soloader.w;
import java.io.File;

/* JADX INFO: compiled from: DetectDataAppMove.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10303c;

    public g(Context context, a aVar) {
        this.f10301a = context;
        this.f10302b = aVar;
        this.f10303c = aVar.c();
    }

    private boolean b() {
        String strC = c();
        return new File(strC).exists() && this.f10302b.a(strC);
    }

    private String c() {
        return this.f10301a.getApplicationInfo().sourceDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d(E[] eArr) {
        for (int i10 = 0; i10 < eArr.length; i10++) {
            Object[] objArr = eArr[i10];
            if (objArr instanceof w) {
                eArr[i10] = ((w) objArr).b(this.f10301a);
            }
        }
    }

    @Override // W6.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, E[] eArr) {
        if (b()) {
            d(eArr);
            return true;
        }
        if (this.f10303c == this.f10302b.c()) {
            return false;
        }
        p.g("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }
}
