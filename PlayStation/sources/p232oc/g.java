package p232oc;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p187lc.C2955d;
import p187lc.C2961j;

/* JADX INFO: compiled from: LinkProperties.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f42028A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList<String> f42029q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f42030u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f42031v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f42032w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f42033x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final HashMap<String, String> f42034y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f42035z;

    /* JADX INFO: compiled from: LinkProperties.java */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    /* synthetic */ g(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static g t() {
        C2955d c2955dV = C2955d.V();
        g gVar = null;
        if (c2955dV == null || c2955dV.X() == null) {
            return null;
        }
        JSONObject jSONObjectX = c2955dV.X();
        try {
            if (!jSONObjectX.has("+clicked_branch_link") || !jSONObjectX.getBoolean("+clicked_branch_link")) {
                return null;
            }
            g gVar2 = new g();
            try {
                if (jSONObjectX.has("~channel")) {
                    gVar2.A(jSONObjectX.getString("~channel"));
                }
                if (jSONObjectX.has("~feature")) {
                    gVar2.C(jSONObjectX.getString("~feature"));
                }
                if (jSONObjectX.has("~stage")) {
                    gVar2.D(jSONObjectX.getString("~stage"));
                }
                if (jSONObjectX.has("~campaign")) {
                    gVar2.z(jSONObjectX.getString("~campaign"));
                }
                if (jSONObjectX.has("~duration")) {
                    gVar2.B(jSONObjectX.getInt("~duration"));
                }
                if (jSONObjectX.has("$match_duration")) {
                    gVar2.B(jSONObjectX.getInt("$match_duration"));
                }
                if (jSONObjectX.has("~tags")) {
                    JSONArray jSONArray = jSONObjectX.getJSONArray("~tags");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        gVar2.b(jSONArray.getString(i10));
                    }
                }
                Iterator<String> itKeys = jSONObjectX.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.startsWith("$")) {
                        gVar2.a(next, jSONObjectX.getString(next));
                    }
                }
                return gVar2;
            } catch (Exception e10) {
                e = e10;
                gVar = gVar2;
            }
        } catch (Exception e11) {
            e = e11;
        }
        C2961j.a(e.getMessage());
        return gVar;
    }

    public g A(String str) {
        this.f42035z = str;
        return this;
    }

    public g B(int i10) {
        this.f42033x = i10;
        return this;
    }

    public g C(String str) {
        this.f42030u = str;
        return this;
    }

    public g D(String str) {
        this.f42032w = str;
        return this;
    }

    public g a(String str, String str2) {
        this.f42034y.put(str, str2);
        return this;
    }

    public g b(String str) {
        this.f42029q.add(str);
        return this;
    }

    public String c() {
        return this.f42031v;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String g() {
        return this.f42028A;
    }

    public String i() {
        return this.f42035z;
    }

    public HashMap<String, String> p() {
        return this.f42034y;
    }

    public String r() {
        return this.f42030u;
    }

    public int s() {
        return this.f42033x;
    }

    public String w() {
        return this.f42032w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f42030u);
        parcel.writeString(this.f42031v);
        parcel.writeString(this.f42032w);
        parcel.writeString(this.f42035z);
        parcel.writeString(this.f42028A);
        parcel.writeInt(this.f42033x);
        parcel.writeSerializable(this.f42029q);
        parcel.writeInt(this.f42034y.size());
        for (Map.Entry<String, String> entry : this.f42034y.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public ArrayList<String> x() {
        return this.f42029q;
    }

    public g y(String str) {
        this.f42031v = str;
        return this;
    }

    public g z(String str) {
        this.f42028A = str;
        return this;
    }

    public g() {
        this.f42029q = new ArrayList<>();
        this.f42030u = "Share";
        this.f42034y = new HashMap<>();
        this.f42031v = "";
        this.f42032w = "";
        this.f42033x = 0;
        this.f42035z = "";
        this.f42028A = "";
    }

    private g(Parcel parcel) {
        this();
        this.f42030u = parcel.readString();
        this.f42031v = parcel.readString();
        this.f42032w = parcel.readString();
        this.f42035z = parcel.readString();
        this.f42028A = parcel.readString();
        this.f42033x = parcel.readInt();
        this.f42029q.addAll((ArrayList) parcel.readSerializable());
        int i10 = parcel.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            this.f42034y.put(parcel.readString(), parcel.readString());
        }
    }
}
