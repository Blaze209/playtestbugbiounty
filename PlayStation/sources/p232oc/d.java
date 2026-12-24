package p232oc;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.s;
import p187lc.v;

/* JADX INFO: compiled from: ContentMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public h f41816A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f41817B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f41818C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Double f41819D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Double f41820E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Integer f41821F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Double f41822G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f41823H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f41824I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f41825J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public String f41826K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f41827L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Double f41828M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Double f41829N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final ArrayList<String> f41830O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final HashMap<String, String> f41831P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    p232oc.b f41832q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Double f41833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Double f41834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f41835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f41836x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f41837y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f41838z;

    /* JADX INFO: compiled from: ContentMetadata.java */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    /* JADX INFO: compiled from: ContentMetadata.java */
    public enum b {
        OTHER,
        NEW,
        GOOD,
        FAIR,
        POOR,
        USED,
        REFURBISHED,
        EXCELLENT;

        public static b d(String str) {
            if (!TextUtils.isEmpty(str)) {
                for (b bVar : values()) {
                    if (bVar.name().equalsIgnoreCase(str)) {
                        return bVar;
                    }
                }
            }
            return null;
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static d g(s.a aVar) {
        d dVar = new d();
        dVar.f41832q = p232oc.b.d(aVar.h(v.ContentSchema.d()));
        dVar.f41833u = aVar.d(v.Quantity.d(), null);
        dVar.f41834v = aVar.d(v.Price.d(), null);
        dVar.f41835w = e.d(aVar.h(v.PriceCurrency.d()));
        dVar.f41836x = aVar.h(v.SKU.d());
        dVar.f41837y = aVar.h(v.ProductName.d());
        dVar.f41838z = aVar.h(v.ProductBrand.d());
        dVar.f41816A = h.e(aVar.h(v.ProductCategory.d()));
        dVar.f41817B = b.d(aVar.h(v.Condition.d()));
        dVar.f41818C = aVar.h(v.ProductVariant.d());
        dVar.f41819D = aVar.d(v.Rating.d(), null);
        dVar.f41820E = aVar.d(v.RatingAverage.d(), null);
        dVar.f41821F = aVar.e(v.RatingCount.d(), null);
        dVar.f41822G = aVar.d(v.RatingMax.d(), null);
        dVar.f41823H = aVar.h(v.AddressStreet.d());
        dVar.f41824I = aVar.h(v.AddressCity.d());
        dVar.f41825J = aVar.h(v.AddressRegion.d());
        dVar.f41826K = aVar.h(v.AddressCountry.d());
        dVar.f41827L = aVar.h(v.AddressPostalCode.d());
        dVar.f41828M = aVar.d(v.Latitude.d(), null);
        dVar.f41829N = aVar.d(v.Longitude.d(), null);
        JSONArray jSONArrayF = aVar.f(v.ImageCaptions.d());
        if (jSONArrayF != null) {
            for (int i10 = 0; i10 < jSONArrayF.length(); i10++) {
                dVar.f41830O.add(jSONArrayF.optString(i10));
            }
        }
        try {
            JSONObject jSONObjectA = aVar.a();
            Iterator<String> itKeys = jSONObjectA.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                dVar.f41831P.put(next, jSONObjectA.optString(next));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return dVar;
    }

    public d A(String str) {
        this.f41818C = str;
        return this;
    }

    public d B(Double d10) {
        this.f41833u = d10;
        return this;
    }

    public d C(Double d10, Double d11, Integer num) {
        this.f41820E = d10;
        this.f41822G = d11;
        this.f41821F = num;
        return this;
    }

    public d D(String str) {
        this.f41836x = str;
        return this;
    }

    public d a(String str, String str2) {
        this.f41831P.put(str, str2);
        return this;
    }

    public d b(String... strArr) {
        Collections.addAll(this.f41830O, strArr);
        return this;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f41832q != null) {
                jSONObject.put(v.ContentSchema.d(), this.f41832q.name());
            }
            if (this.f41833u != null) {
                jSONObject.put(v.Quantity.d(), this.f41833u);
            }
            if (this.f41834v != null) {
                jSONObject.put(v.Price.d(), this.f41834v);
            }
            if (this.f41835w != null) {
                jSONObject.put(v.PriceCurrency.d(), this.f41835w.toString());
            }
            if (!TextUtils.isEmpty(this.f41836x)) {
                jSONObject.put(v.SKU.d(), this.f41836x);
            }
            if (!TextUtils.isEmpty(this.f41837y)) {
                jSONObject.put(v.ProductName.d(), this.f41837y);
            }
            if (!TextUtils.isEmpty(this.f41838z)) {
                jSONObject.put(v.ProductBrand.d(), this.f41838z);
            }
            if (this.f41816A != null) {
                jSONObject.put(v.ProductCategory.d(), this.f41816A.d());
            }
            if (this.f41817B != null) {
                jSONObject.put(v.Condition.d(), this.f41817B.name());
            }
            if (!TextUtils.isEmpty(this.f41818C)) {
                jSONObject.put(v.ProductVariant.d(), this.f41818C);
            }
            if (this.f41819D != null) {
                jSONObject.put(v.Rating.d(), this.f41819D);
            }
            if (this.f41820E != null) {
                jSONObject.put(v.RatingAverage.d(), this.f41820E);
            }
            if (this.f41821F != null) {
                jSONObject.put(v.RatingCount.d(), this.f41821F);
            }
            if (this.f41822G != null) {
                jSONObject.put(v.RatingMax.d(), this.f41822G);
            }
            if (!TextUtils.isEmpty(this.f41823H)) {
                jSONObject.put(v.AddressStreet.d(), this.f41823H);
            }
            if (!TextUtils.isEmpty(this.f41824I)) {
                jSONObject.put(v.AddressCity.d(), this.f41824I);
            }
            if (!TextUtils.isEmpty(this.f41825J)) {
                jSONObject.put(v.AddressRegion.d(), this.f41825J);
            }
            if (!TextUtils.isEmpty(this.f41826K)) {
                jSONObject.put(v.AddressCountry.d(), this.f41826K);
            }
            if (!TextUtils.isEmpty(this.f41827L)) {
                jSONObject.put(v.AddressPostalCode.d(), this.f41827L);
            }
            if (this.f41828M != null) {
                jSONObject.put(v.Latitude.d(), this.f41828M);
            }
            if (this.f41829N != null) {
                jSONObject.put(v.Longitude.d(), this.f41829N);
            }
            if (this.f41830O.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put(v.ImageCaptions.d(), jSONArray);
                Iterator<String> it = this.f41830O.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
            if (this.f41831P.size() > 0) {
                for (String str : this.f41831P.keySet()) {
                    jSONObject.put(str, this.f41831P.get(str));
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HashMap<String, String> i() {
        return this.f41831P;
    }

    public d p(String str, String str2, String str3, String str4, String str5) {
        this.f41823H = str;
        this.f41824I = str2;
        this.f41825J = str3;
        this.f41826K = str4;
        this.f41827L = str5;
        return this;
    }

    public d r(p232oc.b bVar) {
        this.f41832q = bVar;
        return this;
    }

    public d s(Double d10, Double d11) {
        this.f41828M = d10;
        this.f41829N = d11;
        return this;
    }

    public d t(Double d10, e eVar) {
        this.f41834v = d10;
        this.f41835w = eVar;
        return this;
    }

    public d w(String str) {
        this.f41838z = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        p232oc.b bVar = this.f41832q;
        parcel.writeString(bVar != null ? bVar.name() : "");
        parcel.writeSerializable(this.f41833u);
        parcel.writeSerializable(this.f41834v);
        e eVar = this.f41835w;
        parcel.writeString(eVar != null ? eVar.name() : "");
        parcel.writeString(this.f41836x);
        parcel.writeString(this.f41837y);
        parcel.writeString(this.f41838z);
        h hVar = this.f41816A;
        parcel.writeString(hVar != null ? hVar.d() : "");
        b bVar2 = this.f41817B;
        parcel.writeString(bVar2 != null ? bVar2.name() : "");
        parcel.writeString(this.f41818C);
        parcel.writeSerializable(this.f41819D);
        parcel.writeSerializable(this.f41820E);
        parcel.writeSerializable(this.f41821F);
        parcel.writeSerializable(this.f41822G);
        parcel.writeString(this.f41823H);
        parcel.writeString(this.f41824I);
        parcel.writeString(this.f41825J);
        parcel.writeString(this.f41826K);
        parcel.writeString(this.f41827L);
        parcel.writeSerializable(this.f41828M);
        parcel.writeSerializable(this.f41829N);
        parcel.writeSerializable(this.f41830O);
        parcel.writeSerializable(this.f41831P);
    }

    public d x(h hVar) {
        this.f41816A = hVar;
        return this;
    }

    public d y(b bVar) {
        this.f41817B = bVar;
        return this;
    }

    public d z(String str) {
        this.f41837y = str;
        return this;
    }

    public d() {
        this.f41830O = new ArrayList<>();
        this.f41831P = new HashMap<>();
    }

    private d(Parcel parcel) {
        this();
        this.f41832q = p232oc.b.d(parcel.readString());
        this.f41833u = (Double) parcel.readSerializable();
        this.f41834v = (Double) parcel.readSerializable();
        this.f41835w = e.d(parcel.readString());
        this.f41836x = parcel.readString();
        this.f41837y = parcel.readString();
        this.f41838z = parcel.readString();
        this.f41816A = h.e(parcel.readString());
        this.f41817B = b.d(parcel.readString());
        this.f41818C = parcel.readString();
        this.f41819D = (Double) parcel.readSerializable();
        this.f41820E = (Double) parcel.readSerializable();
        this.f41821F = (Integer) parcel.readSerializable();
        this.f41822G = (Double) parcel.readSerializable();
        this.f41823H = parcel.readString();
        this.f41824I = parcel.readString();
        this.f41825J = parcel.readString();
        this.f41826K = parcel.readString();
        this.f41827L = parcel.readString();
        this.f41828M = (Double) parcel.readSerializable();
        this.f41829N = (Double) parcel.readSerializable();
        this.f41830O.addAll((ArrayList) parcel.readSerializable());
        this.f41831P.putAll((HashMap) parcel.readSerializable());
    }
}
