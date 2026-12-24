package p291sb;

import Kb.d;
import Ob.g;
import android.content.Context;
import java.io.IOException;
import p111gb.a;

/* JADX INFO: compiled from: LibraryExpirationTimeValidator.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f46225b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ boolean f46226c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f46227a;

    private b(Context context) {
        String str = a.f35326b;
        if (str == null) {
            this.f46227a = null;
        } else {
            this.f46227a = new g(context, str, "http://adrvdsstore.dl.playstation.net/adrvdsstore/versions/SnpAccountManager/versionInfo.xml");
        }
    }

    public static b a() {
        if (f46226c || f46225b != null) {
            return f46225b;
        }
        throw new AssertionError();
    }

    public static void b(Context context) {
        if (f46225b == null) {
            f46225b = new b(context);
        }
    }

    public void c() throws d {
        g gVar = this.f46227a;
        if (gVar == null) {
            return;
        }
        try {
            if (gVar.d()) {
            } else {
                throw new d(-2131755005);
            }
        } catch (IOException e10) {
            throw new d(-2131755007, e10);
        }
    }
}
