package p157jc;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.C2955d;
import p187lc.C2958g;
import p187lc.C2961j;
import p187lc.C2966o;
import p187lc.C2967p;
import p187lc.P;
import p187lc.s;
import p187lc.v;
import p232oc.e;
import p232oc.g;
import p232oc.i;

/* JADX INFO: compiled from: BranchUniversalObject.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C0425a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ArrayList<String> f37692A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f37693B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private b f37694C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f37695D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f37696q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f37697u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f37698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f37699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f37700x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p232oc.d f37701y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f37702z;

    /* JADX INFO: renamed from: jc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BranchUniversalObject.java */
    class C0425a implements Parcelable.Creator {
        C0425a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* JADX INFO: compiled from: BranchUniversalObject.java */
    public enum b {
        PUBLIC,
        PRIVATE
    }

    /* JADX INFO: compiled from: BranchUniversalObject.java */
    private class c implements C2955d.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2955d.e f37706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C2966o f37707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f37708c;

        c(C2955d.e eVar, C2966o c2966o, g gVar) {
            this.f37706a = eVar;
            this.f37707b = c2966o;
            this.f37708c = gVar;
        }

        @Override // p187lc.C2955d.e
        public void a() {
            C2955d.e eVar = this.f37706a;
            if (eVar != null) {
                eVar.a();
            }
        }

        @Override // p187lc.C2955d.e
        public void b() {
            C2955d.e eVar = this.f37706a;
            if (eVar != null) {
                eVar.b();
            }
        }

        @Override // p187lc.C2955d.e
        public void d(String str) {
            C2955d.e eVar = this.f37706a;
            if (eVar != null) {
                eVar.d(str);
            }
            C2955d.e eVar2 = this.f37706a;
            if ((eVar2 instanceof C2955d.h) && ((C2955d.h) eVar2).c(str, a.this, this.f37708c)) {
                C2966o c2966o = this.f37707b;
                c2966o.M(a.this.t(c2966o.w(), this.f37708c));
            }
        }

        @Override // p187lc.C2955d.e
        public void e(String str, String str2, C2958g c2958g) {
            p232oc.c cVar = new p232oc.c(p232oc.a.SHARE);
            if (c2958g == null) {
                cVar.c(v.SharedLink.d(), str);
                cVar.c(v.SharedChannel.d(), str2);
                cVar.b(a.this);
            } else {
                cVar.c(v.ShareError.d(), c2958g.b());
            }
            cVar.f(C2955d.V().L());
            C2955d.e eVar = this.f37706a;
            if (eVar != null) {
                eVar.e(str, str2, c2958g);
            }
        }
    }

    /* JADX INFO: compiled from: BranchUniversalObject.java */
    public interface d {
        void a(boolean z10, C2958g c2958g);
    }

    /* synthetic */ a(Parcel parcel, C0425a c0425a) {
        this(parcel);
    }

    public static a i(JSONObject jSONObject) {
        a aVar = null;
        JSONArray jSONArray = null;
        try {
            a aVar2 = new a();
            try {
                s.a aVar3 = new s.a(jSONObject);
                aVar2.f37698v = aVar3.h(v.ContentTitle.d());
                aVar2.f37696q = aVar3.h(v.CanonicalIdentifier.d());
                aVar2.f37697u = aVar3.h(v.CanonicalUrl.d());
                aVar2.f37699w = aVar3.h(v.ContentDesc.d());
                aVar2.f37700x = aVar3.h(v.ContentImgUrl.d());
                aVar2.f37693B = aVar3.g(v.ContentExpiryTime.d());
                Object objB = aVar3.b(v.ContentKeyWords.d());
                if (objB instanceof JSONArray) {
                    jSONArray = (JSONArray) objB;
                } else if (objB instanceof String) {
                    jSONArray = new JSONArray((String) objB);
                }
                if (jSONArray != null) {
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        aVar2.f37692A.add((String) jSONArray.get(i10));
                    }
                }
                Object objB2 = aVar3.b(v.PublicallyIndexable.d());
                if (objB2 instanceof Boolean) {
                    aVar2.f37702z = ((Boolean) objB2).booleanValue() ? b.PUBLIC : b.PRIVATE;
                } else if (objB2 instanceof Integer) {
                    aVar2.f37702z = ((Integer) objB2).intValue() == 1 ? b.PUBLIC : b.PRIVATE;
                }
                aVar2.f37694C = aVar3.c(v.LocallyIndexable.d()) ? b.PUBLIC : b.PRIVATE;
                aVar2.f37695D = aVar3.g(v.CreationTimestamp.d());
                aVar2.f37701y = p232oc.d.g(aVar3);
                JSONObject jSONObjectA = aVar3.a();
                Iterator<String> itKeys = jSONObjectA.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    aVar2.f37701y.a(next, jSONObjectA.optString(next));
                }
                return aVar2;
            } catch (Exception e10) {
                e = e10;
                aVar = aVar2;
                C2961j.a(e.getMessage());
                return aVar;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private C2967p s(Context context, g gVar) {
        return t(new C2967p(context), gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C2967p t(C2967p c2967p, g gVar) {
        if (gVar.x() != null) {
            c2967p.b(gVar.x());
        }
        if (gVar.r() != null) {
            c2967p.k(gVar.r());
        }
        if (gVar.c() != null) {
            c2967p.g(gVar.c());
        }
        if (gVar.i() != null) {
            c2967p.i(gVar.i());
        }
        if (gVar.w() != null) {
            c2967p.l(gVar.w());
        }
        if (gVar.g() != null) {
            c2967p.h(gVar.g());
        }
        if (gVar.s() > 0) {
            c2967p.j(gVar.s());
        }
        if (!TextUtils.isEmpty(this.f37698v)) {
            c2967p.a(v.ContentTitle.d(), this.f37698v);
        }
        if (!TextUtils.isEmpty(this.f37696q)) {
            c2967p.a(v.CanonicalIdentifier.d(), this.f37696q);
        }
        if (!TextUtils.isEmpty(this.f37697u)) {
            c2967p.a(v.CanonicalUrl.d(), this.f37697u);
        }
        JSONArray jSONArrayR = r();
        if (jSONArrayR.length() > 0) {
            c2967p.a(v.ContentKeyWords.d(), jSONArrayR);
        }
        if (!TextUtils.isEmpty(this.f37699w)) {
            c2967p.a(v.ContentDesc.d(), this.f37699w);
        }
        if (!TextUtils.isEmpty(this.f37700x)) {
            c2967p.a(v.ContentImgUrl.d(), this.f37700x);
        }
        if (this.f37693B > 0) {
            c2967p.a(v.ContentExpiryTime.d(), "" + this.f37693B);
        }
        c2967p.a(v.PublicallyIndexable.d(), "" + z());
        JSONObject jSONObjectC = this.f37701y.c();
        try {
            Iterator<String> itKeys = jSONObjectC.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                c2967p.a(next, jSONObjectC.get(next));
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        HashMap<String, String> mapP = gVar.p();
        for (String str : mapP.keySet()) {
            c2967p.a(str, mapP.get(str));
        }
        return c2967p;
    }

    public static a x() {
        C2955d c2955dV = C2955d.V();
        a aVarI = null;
        if (c2955dV != null) {
            try {
                if (c2955dV.X() != null) {
                    if (c2955dV.X().has("+clicked_branch_link") && c2955dV.X().getBoolean("+clicked_branch_link")) {
                        aVarI = i(c2955dV.X());
                    } else if (c2955dV.Q() != null && c2955dV.Q().length() > 0) {
                        aVarI = i(c2955dV.X());
                    }
                }
            } catch (Exception e10) {
                C2961j.a(e10.getMessage());
            }
        }
        return aVarI;
    }

    public void A() {
        B(null);
    }

    public void B(d dVar) {
        if (C2955d.V() != null) {
            C2955d.V().z0(this, dVar);
        } else if (dVar != null) {
            dVar.a(false, new C2958g("Register view error", -109));
        }
    }

    public a C(String str) {
        this.f37696q = str;
        return this;
    }

    public a D(String str) {
        this.f37697u = str;
        return this;
    }

    public a E(String str) {
        this.f37699w = str;
        return this;
    }

    public a F(Date date) {
        this.f37693B = date.getTime();
        return this;
    }

    public a G(String str) {
        this.f37700x = str;
        return this;
    }

    public a H(b bVar) {
        this.f37702z = bVar;
        return this;
    }

    public a I(p232oc.d dVar) {
        this.f37701y = dVar;
        return this;
    }

    public a K(b bVar) {
        this.f37694C = bVar;
        return this;
    }

    public a M(String str) {
        this.f37698v = str;
        return this;
    }

    public void N(Activity activity, g gVar, i iVar, C2955d.e eVar) {
        O(activity, gVar, iVar, eVar, null);
    }

    public void O(Activity activity, g gVar, i iVar, C2955d.e eVar, C2955d.j jVar) {
        if (C2955d.V() == null) {
            if (eVar != null) {
                eVar.e(null, null, new C2958g("Trouble sharing link. ", -109));
                return;
            } else {
                C2961j.i("Sharing error. Branch instance is not created yet. Make sure you have initialised Branch.");
                return;
            }
        }
        C2966o c2966o = new C2966o(activity, s(activity, gVar));
        c2966o.B(new c(eVar, c2966o, gVar)).C(jVar).O(iVar.l()).I(iVar.k());
        if (iVar.c() != null) {
            c2966o.D(iVar.c(), iVar.b(), iVar.s());
        }
        if (iVar.m() != null) {
            c2966o.J(iVar.m(), iVar.n());
        }
        if (iVar.d() != null) {
            c2966o.E(iVar.d());
        }
        if (iVar.o().size() > 0) {
            c2966o.a(iVar.o());
        }
        if (iVar.r() > 0) {
            c2966o.N(iVar.r());
        }
        c2966o.G(iVar.f());
        c2966o.A(iVar.j());
        c2966o.F(iVar.e());
        c2966o.L(iVar.p());
        c2966o.K(iVar.q());
        c2966o.H(iVar.h());
        if (iVar.i() != null && iVar.i().size() > 0) {
            c2966o.z(iVar.i());
        }
        if (iVar.g() != null && iVar.g().size() > 0) {
            c2966o.c(iVar.g());
        }
        c2966o.P();
    }

    public a b(String str, String str2) {
        this.f37701y.a(str, str2);
        return this;
    }

    public a c(String str) {
        this.f37692A.add(str);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectC = this.f37701y.c();
            Iterator<String> itKeys = jSONObjectC.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectC.get(next));
            }
            if (!TextUtils.isEmpty(this.f37698v)) {
                jSONObject.put(v.ContentTitle.d(), this.f37698v);
            }
            if (!TextUtils.isEmpty(this.f37696q)) {
                jSONObject.put(v.CanonicalIdentifier.d(), this.f37696q);
            }
            if (!TextUtils.isEmpty(this.f37697u)) {
                jSONObject.put(v.CanonicalUrl.d(), this.f37697u);
            }
            if (this.f37692A.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = this.f37692A.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(v.ContentKeyWords.d(), jSONArray);
            }
            if (!TextUtils.isEmpty(this.f37699w)) {
                jSONObject.put(v.ContentDesc.d(), this.f37699w);
            }
            if (!TextUtils.isEmpty(this.f37700x)) {
                jSONObject.put(v.ContentImgUrl.d(), this.f37700x);
            }
            if (this.f37693B > 0) {
                jSONObject.put(v.ContentExpiryTime.d(), this.f37693B);
            }
            jSONObject.put(v.PublicallyIndexable.d(), z());
            jSONObject.put(v.LocallyIndexable.d(), y());
            jSONObject.put(v.CreationTimestamp.d(), this.f37695D);
        } catch (JSONException e10) {
            C2961j.a(e10.getMessage());
        }
        return jSONObject;
    }

    public void p(Context context, g gVar, C2955d.InterfaceC0449d interfaceC0449d) {
        if (!P.d(context) || interfaceC0449d == null) {
            s(context, gVar).e(interfaceC0449d);
        } else {
            interfaceC0449d.a(s(context, gVar).f(), null);
        }
    }

    public JSONArray r() {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f37692A.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public HashMap<String, String> w() {
        return this.f37701y.i();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f37695D);
        parcel.writeString(this.f37696q);
        parcel.writeString(this.f37697u);
        parcel.writeString(this.f37698v);
        parcel.writeString(this.f37699w);
        parcel.writeString(this.f37700x);
        parcel.writeLong(this.f37693B);
        parcel.writeInt(this.f37702z.ordinal());
        parcel.writeSerializable(this.f37692A);
        parcel.writeParcelable(this.f37701y, i10);
        parcel.writeInt(this.f37694C.ordinal());
    }

    public boolean y() {
        return this.f37694C == b.PUBLIC;
    }

    public boolean z() {
        return this.f37702z == b.PUBLIC;
    }

    public a() {
        this.f37701y = new p232oc.d();
        this.f37692A = new ArrayList<>();
        this.f37696q = "";
        this.f37697u = "";
        this.f37698v = "";
        this.f37699w = "";
        b bVar = b.PUBLIC;
        this.f37702z = bVar;
        this.f37694C = bVar;
        this.f37693B = 0L;
        this.f37695D = System.currentTimeMillis();
    }

    private a(Parcel parcel) {
        this();
        this.f37695D = parcel.readLong();
        this.f37696q = parcel.readString();
        this.f37697u = parcel.readString();
        this.f37698v = parcel.readString();
        this.f37699w = parcel.readString();
        this.f37700x = parcel.readString();
        this.f37693B = parcel.readLong();
        this.f37702z = b.values()[parcel.readInt()];
        ArrayList arrayList = (ArrayList) parcel.readSerializable();
        if (arrayList != null) {
            this.f37692A.addAll(arrayList);
        }
        this.f37701y = (p232oc.d) parcel.readParcelable(p232oc.d.class.getClassLoader());
        this.f37694C = b.values()[parcel.readInt()];
    }

    public a J(String str) {
        return this;
    }

    public a L(double d10, e eVar) {
        return this;
    }
}
