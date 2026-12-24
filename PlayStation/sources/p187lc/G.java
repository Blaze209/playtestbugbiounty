package p187lc;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p157jc.a;

/* JADX INFO: compiled from: ServerRequestLogEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class G extends C {
    public G(Context context, y yVar, String str, HashMap<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, List<a> list) {
        super(context, yVar);
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(v.Name.d(), str);
            if (jSONObject2.length() > 0) {
                jSONObject3.put(v.CustomData.d(), jSONObject2);
            }
            if (jSONObject.length() > 0) {
                jSONObject3.put(v.EventData.d(), jSONObject);
            }
            if (map.size() > 0) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject3.put(entry.getKey(), entry.getValue());
                }
            }
            if (list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONObject3.put(v.ContentItems.d(), jSONArray);
                Iterator<a> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().g());
                }
            }
            E(jSONObject3);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        M(context, jSONObject3);
    }

    @Override // p187lc.C
    protected void E(JSONObject jSONObject) throws JSONException {
        super.E(jSONObject);
        this.f39243c.e0(jSONObject);
    }

    @Override // p187lc.C
    protected boolean F() {
        return true;
    }

    @Override // p187lc.C
    public boolean G() {
        return false;
    }

    @Override // p187lc.C
    protected boolean H() {
        return true;
    }

    @Override // p187lc.C
    public C.a h() {
        return C.a.V2;
    }

    @Override // p187lc.C
    public boolean q() {
        return false;
    }

    @Override // p187lc.C
    public void c() {
    }
}
