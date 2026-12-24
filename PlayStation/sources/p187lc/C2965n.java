package p187lc;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchQRCodeCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2965n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f39471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap<JSONObject, byte[]> f39472c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f39470a = new a();

    /* JADX INFO: renamed from: lc.n$a */
    /* JADX INFO: compiled from: BranchQRCodeCache.java */
    private class a extends N {
        public a() {
        }
    }

    C2965n(Context context) {
        this.f39471b = context;
    }

    public static boolean b(Object obj, Object obj2) {
        return d(obj).equals(d(obj2));
    }

    private static Object d(Object obj) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, d(jSONObject.get(next)));
            }
            return map;
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            hashSet.add(d(jSONArray.get(i10)));
        }
        return hashSet;
    }

    public static C2965n e() {
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return null;
        }
        return c2955dV.N();
    }

    public void a(JSONObject jSONObject, byte[] bArr) {
        this.f39472c.clear();
        try {
            jSONObject.getJSONObject("data").remove(v.CreationTimestamp.d());
            this.f39472c.put(jSONObject, bArr);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public byte[] c(JSONObject jSONObject) {
        if (this.f39472c.isEmpty()) {
            return null;
        }
        try {
            jSONObject.getJSONObject("data").remove(v.CreationTimestamp.d());
            JSONObject next = this.f39472c.keySet().iterator().next();
            if (b(jSONObject, next)) {
                return this.f39472c.get(next);
            }
            return null;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
