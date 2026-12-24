package p187lc;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: TrackingController.java */
/* JADX INFO: loaded from: classes2.dex */
public class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f39354a = true;

    P(Context context) {
        h(context);
    }

    public static boolean d(Context context) {
        return A.C(context).p("bnc_tracking_state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(C2955d.o oVar, JSONObject jSONObject, C2958g c2958g) {
        if (oVar != null) {
            oVar.a(false, jSONObject, c2958g);
        }
    }

    private void f(Context context) {
        C2955d.V().t();
        A aC = A.C(context);
        aC.P0("bnc_no_value");
        aC.G0("bnc_no_value");
        aC.H0("bnc_no_value");
        aC.p0("bnc_no_value");
        aC.C0("bnc_no_value");
        aC.q0("bnc_no_value");
        aC.r0("bnc_no_value");
        aC.y0("bnc_no_value");
        aC.A0("bnc_no_value");
        aC.x0("bnc_no_value");
        aC.w0("bnc_no_value");
        aC.Q0("bnc_no_value");
        aC.o0("bnc_no_value");
        aC.N0(new JSONObject());
        C2955d.V().s();
    }

    private void g(C2955d.f fVar) {
        C2955d c2955dV = C2955d.V();
        if (c2955dV != null) {
            c2955dV.x0(c2955dV.U(fVar, true), true, false);
        }
    }

    void b(Context context, boolean z10, final C2955d.o oVar) {
        boolean z11 = this.f39354a;
        if (z11 == z10) {
            if (oVar != null) {
                oVar.a(z11, C2955d.V().S(), null);
                return;
            }
            return;
        }
        this.f39354a = z10;
        A.C(context).t0("bnc_tracking_state", Boolean.valueOf(z10));
        if (!z10) {
            g(new C2955d.f(oVar) { // from class: lc.O
                @Override // p187lc.C2955d.f
                public final void a(JSONObject jSONObject, C2958g c2958g) {
                    P.e(null, jSONObject, c2958g);
                }
            });
            return;
        }
        f(context);
        if (oVar != null) {
            oVar.a(true, null, null);
        }
    }

    boolean c() {
        return this.f39354a;
    }

    void h(Context context) {
        this.f39354a = A.C(context).p("bnc_tracking_state");
    }
}
