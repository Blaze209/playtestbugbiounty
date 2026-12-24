package p187lc;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchJsonConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2959h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C2959h f39441b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f39442a;

    /* JADX INFO: renamed from: lc.h$a */
    /* JADX INFO: compiled from: BranchJsonConfig.java */
    public enum a {
        branchKey,
        testKey,
        liveKey,
        useTestInstance,
        enableLogging,
        deferInitForPluginRuntime,
        apiUrl
    }

    private C2959h(Context context) {
        this.f39442a = null;
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("branch.json")));
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        this.f39442a = new JSONObject(sb2.toString());
                        return;
                    }
                    sb2.append(line);
                }
            } catch (FileNotFoundException unused) {
            }
        } catch (IOException e10) {
            Log.e("BranchJsonConfig", "Error loading branch.json: " + e10.getMessage());
        } catch (JSONException e11) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e11.getMessage());
        }
    }

    public static C2959h e(Context context) {
        if (f39441b == null) {
            f39441b = new C2959h(context);
        }
        return f39441b;
    }

    private String f() {
        a aVar = a.liveKey;
        if (!j(aVar)) {
            return null;
        }
        try {
            return this.f39442a.getString(aVar.toString());
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return null;
        }
    }

    private String g() {
        JSONObject jSONObject = this.f39442a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.testKey;
            if (jSONObject.has(aVar.toString())) {
                return this.f39442a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return null;
        }
    }

    public String a() {
        JSONObject jSONObject = this.f39442a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.apiUrl;
            if (jSONObject.has(aVar.toString())) {
                return this.f39442a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return null;
        }
    }

    public String b() {
        a aVar = a.branchKey;
        if (!j(aVar) && (!j(a.liveKey) || !j(a.testKey) || !j(a.useTestInstance))) {
            return null;
        }
        try {
            if (j(aVar)) {
                return this.f39442a.getString(aVar.toString());
            }
            return h().booleanValue() ? g() : f();
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return null;
        }
    }

    public Boolean c() {
        a aVar = a.deferInitForPluginRuntime;
        if (!j(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.f39442a.getBoolean(aVar.toString()));
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return Boolean.FALSE;
        }
    }

    public Boolean d() {
        a aVar = a.enableLogging;
        if (!j(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.f39442a.getBoolean(aVar.toString()));
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return Boolean.FALSE;
        }
    }

    public Boolean h() {
        a aVar = a.useTestInstance;
        if (!j(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.f39442a.getBoolean(aVar.toString()));
        } catch (JSONException e10) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e10.getMessage());
            return Boolean.FALSE;
        }
    }

    public boolean i() {
        return this.f39442a != null;
    }

    public boolean j(a aVar) {
        JSONObject jSONObject = this.f39442a;
        return jSONObject != null && jSONObject.has(aVar.toString());
    }
}
