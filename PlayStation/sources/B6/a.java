package B6;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: FileIoHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f980x = B6.b.class.getSimpleName();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f981q = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Handler f982u = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map<Integer, d> f983v = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map<String, f> f984w;

    /* JADX INFO: renamed from: B6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileIoHandler.java */
    class C0011a extends g {
        C0011a() {
        }

        @Override // B6.f
        public void b(Object obj, h hVar) {
            synchronized (a.this.f983v) {
                try {
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { mode: string, filename: string }");
                        }
                        String strOptString = jSONObject.optString("mode");
                        if (strOptString == null) {
                            throw new Exception("missing params.mode");
                        }
                        String strOptString2 = jSONObject.optString("filename");
                        if (strOptString2 == null) {
                            throw new Exception("missing params.filename");
                        }
                        if (!strOptString.equals("r")) {
                            throw new IllegalArgumentException("unsupported mode: " + strOptString);
                        }
                        hVar.a(Integer.valueOf(a.this.c(strOptString2)));
                    } catch (Exception e10) {
                        hVar.b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FileIoHandler.java */
    class b extends g {
        b() {
        }

        @Override // B6.f
        public void b(Object obj, h hVar) {
            synchronized (a.this.f983v) {
                try {
                    try {
                        if (!(obj instanceof Number)) {
                            throw new Exception("params must be a file handle");
                        }
                        d dVar = (d) a.this.f983v.get(obj);
                        if (dVar == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        a.this.f983v.remove(obj);
                        dVar.a();
                        hVar.a("");
                    } catch (Exception e10) {
                        hVar.b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FileIoHandler.java */
    class c extends g {
        c() {
        }

        @Override // B6.f
        public void b(Object obj, h hVar) {
            synchronized (a.this.f983v) {
                try {
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { file: handle, size: number }");
                        }
                        int iOptInt = jSONObject.optInt("file");
                        if (iOptInt == 0) {
                            throw new Exception("invalid or missing file handle");
                        }
                        int iOptInt2 = jSONObject.optInt("size");
                        if (iOptInt2 == 0) {
                            throw new Exception("invalid or missing read size");
                        }
                        d dVar = (d) a.this.f983v.get(Integer.valueOf(iOptInt));
                        if (dVar == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        hVar.a(dVar.d(iOptInt2));
                    } catch (Exception e10) {
                        hVar.b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FileIoHandler.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileInputStream f988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f989b = System.currentTimeMillis() + 30000;

        public d(String str) {
            this.f988a = new FileInputStream(str);
        }

        private void c() {
            this.f989b = System.currentTimeMillis() + 30000;
        }

        public void a() throws IOException {
            this.f988a.close();
        }

        public boolean b() {
            return System.currentTimeMillis() >= this.f989b;
        }

        public String d(int i10) {
            c();
            byte[] bArr = new byte[i10];
            return Base64.encodeToString(bArr, 0, this.f988a.read(bArr), 0);
        }
    }

    public a() {
        HashMap map = new HashMap();
        this.f984w = map;
        map.put("fopen", new C0011a());
        map.put("fclose", new b());
        map.put("fread", new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(String str) {
        int i10 = this.f981q;
        this.f981q = i10 + 1;
        this.f983v.put(Integer.valueOf(i10), new d(str));
        if (this.f983v.size() == 1) {
            this.f982u.postDelayed(this, 30000L);
        }
        return i10;
    }

    public Map<String, f> d() {
        return this.f984w;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f983v) {
            Iterator<d> it = this.f983v.values().iterator();
            while (it.hasNext()) {
                d next = it.next();
                if (next.b()) {
                    it.remove();
                    try {
                        next.a();
                    } catch (IOException e10) {
                        M4.a.m(f980x, "closing expired file failed: " + e10.toString());
                    }
                }
            }
            if (!this.f983v.isEmpty()) {
                this.f982u.postDelayed(this, 30000L);
            }
        }
    }
}
