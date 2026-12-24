package p202mc;

import android.content.Context;
import android.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.A;
import p187lc.C2955d;
import p187lc.C2961j;
import p187lc.C2965n;
import p187lc.K;
import p187lc.v;
import p187lc.w;
import p187lc.y;
import p232oc.g;

/* JADX INFO: compiled from: BranchQRCode.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40280a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40281b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f40282c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f40283d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f40284e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f40285f = null;

    /* JADX INFO: renamed from: mc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BranchQRCode.java */
    class C0452a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f40286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f40287b;

        C0452a(Map map, c cVar) {
            this.f40286a = map;
            this.f40287b = cVar;
        }

        @Override // mc.a.d
        public void a(K k10) {
            try {
                byte[] bArrDecode = Base64.decode(k10.c().getString(v.QRCodeResponseString.d()), 0);
                C2965n.e().a(new JSONObject(this.f40286a), bArrDecode);
                this.f40287b.g0(bArrDecode);
            } catch (JSONException e10) {
                e10.printStackTrace();
                this.f40287b.onFailure(e10);
            }
        }

        @Override // mc.a.d
        public void onFailure(Exception exc) {
            this.f40287b.onFailure(exc);
        }
    }

    /* JADX INFO: compiled from: BranchQRCode.java */
    public enum b {
        JPEG,
        PNG
    }

    /* JADX INFO: compiled from: BranchQRCode.java */
    public interface c<T> {
        void g0(byte[] bArr);

        void onFailure(Exception exc);
    }

    /* JADX INFO: compiled from: BranchQRCode.java */
    public interface d<T> {
        void a(K k10);

        void onFailure(Exception exc);
    }

    public void a(Context context, p157jc.a aVar, g gVar, c cVar) {
        HashMap map = new HashMap();
        if (this.f40280a != null) {
            map.put(v.CodeColor.d(), this.f40280a);
        }
        if (this.f40281b != null) {
            map.put(v.BackgroundColor.d(), this.f40281b);
        }
        if (this.f40283d != null) {
            map.put(v.Width.d(), this.f40283d);
        }
        if (this.f40284e != null) {
            map.put(v.Margin.d(), this.f40284e);
        }
        if (this.f40285f == b.JPEG) {
            map.put(v.ImageFormat.d(), "JPEG");
        } else {
            map.put(v.ImageFormat.d(), "PNG");
        }
        if (this.f40282c != null) {
            map.put(v.CenterLogo.d(), this.f40282c);
        }
        HashMap map2 = new HashMap();
        if (gVar.i() != null) {
            map2.put(w.Channel.d(), gVar.i());
        }
        if (gVar.r() != null) {
            map2.put(w.Feature.d(), gVar.r());
        }
        if (gVar.g() != null) {
            map2.put(w.Campaign.d(), gVar.g());
        }
        if (gVar.w() != null) {
            map2.put(w.Stage.d(), gVar.w());
        }
        if (gVar.x() != null) {
            map2.put(w.Tags.d(), gVar.x());
        }
        map2.put(v.QRCodeSettings.d(), map);
        map2.put(v.QRCodeData.d(), aVar.g());
        map2.put(v.QRCodeBranchKey.d(), A.C(context).q());
        JSONObject jSONObject = new JSONObject(map2);
        byte[] bArrC = C2965n.e().c(jSONObject);
        if (bArrC != null) {
            cVar.g0(bArrC);
        } else {
            C2955d.V().f39406h.k(new p202mc.b(y.QRCode, jSONObject, context, new C0452a(map2, cVar)));
        }
    }

    public a b(String str) {
        this.f40281b = str;
        return this;
    }

    public a c(String str) {
        this.f40282c = str;
        return this;
    }

    public a d(String str) {
        this.f40280a = str;
        return this;
    }

    public a e(b bVar) {
        this.f40285f = bVar;
        return this;
    }

    public a f(Integer num) {
        if (num.intValue() > 20) {
            C2961j.i("Margin was reduced to the maximum of 20.");
            this.f40284e = 20;
        } else if (num.intValue() < 1) {
            C2961j.i("Margin was increased to the minimum of 1.");
            this.f40284e = 1;
        } else {
            this.f40284e = num;
        }
        return this;
    }

    public a g(Integer num) {
        if (num.intValue() > 2000) {
            C2961j.i("Width was reduced to the maximum of 2000.");
            this.f40283d = 2000;
        } else if (num.intValue() < 300) {
            C2961j.i("Width was increased to the minimum of 300.");
            this.f40283d = 300;
        } else {
            this.f40283d = num;
        }
        return this;
    }
}
