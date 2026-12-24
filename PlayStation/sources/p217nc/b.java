package p217nc;

import T7.n;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.TrafficStats;
import android.os.NetworkOnMainThreadException;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.OutputStreamWriter;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.A;
import p187lc.C2955d;
import p187lc.C2961j;
import p187lc.t;
import p187lc.v;

/* JADX INFO: compiled from: BranchRemoteInterfaceUrlConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2955d f40910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40911b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f40912c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40913d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A f40914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40915f;

    public b(C2955d c2955d) {
        this.f40910a = c2955d;
        A aC = A.C(c2955d.L());
        this.f40914e = aC;
        this.f40915f = aC.S();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c1 A[Catch: all -> 0x007b, IOException -> 0x007f, InterruptedIOException -> 0x0083, SocketTimeoutException -> 0x0088, SocketException -> 0x008d, FileNotFoundException -> 0x00bf, TRY_LEAVE, TryCatch #2 {FileNotFoundException -> 0x00bf, blocks: (B:40:0x00ab, B:42:0x00b1, B:45:0x00c1), top: B:84:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    private a.b h(String str, int i10) throws Throwable {
        a.b bVar;
        A aC = A.C(this.f40910a.L());
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                int iY = aC.Y();
                int iS = aC.s();
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(str + (str.contains("?") ? "&" : "?") + "retryNumber=" + i10).openConnection();
                try {
                    httpsURLConnection2.setConnectTimeout(iS);
                    httpsURLConnection2.setReadTimeout(iY);
                    String headerField = httpsURLConnection2.getHeaderField(t.RequestId.d());
                    int responseCode = httpsURLConnection2.getResponseCode();
                    if (responseCode >= 500 && i10 < this.f40915f) {
                        try {
                            Thread.sleep(aC.T());
                        } catch (InterruptedException e10) {
                            C2961j.b(j(e10, str, i10));
                        }
                        a.b bVarH = h(str, i10 + 1);
                        httpsURLConnection2.disconnect();
                        l();
                        return bVarH;
                    }
                    if (responseCode != 200) {
                        try {
                            if (httpsURLConnection2.getErrorStream() != null) {
                                bVar = new a.b(k(httpsURLConnection2.getErrorStream()), responseCode);
                            } else {
                                bVar = new a.b(k(httpsURLConnection2.getInputStream()), responseCode);
                            }
                        } catch (FileNotFoundException e11) {
                            C2961j.b(j(e11, str, i10));
                            bVar = new a.b(null, responseCode);
                        }
                    } else {
                        bVar = new a.b(k(httpsURLConnection2.getInputStream()), responseCode);
                    }
                    bVar.f40909c = n.a(headerField);
                    httpsURLConnection2.disconnect();
                    l();
                    return bVar;
                } catch (InterruptedIOException e12) {
                    httpsURLConnection = httpsURLConnection2;
                    e = e12;
                    C2961j.b(j(e, str, i10));
                    if (i10 >= this.f40915f) {
                        throw new a.C0458a(-120, e.getMessage());
                    }
                    try {
                        Thread.sleep(aC.T());
                    } catch (InterruptedException e13) {
                        C2961j.b(j(e13, str, i10));
                    }
                    a.b bVarH2 = h(str, i10 + 1);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    return bVarH2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    throw th;
                } catch (SocketException e14) {
                    e = e14;
                    C2961j.b(j(e, str, i10));
                    throw new a.C0458a(-113, e.getMessage());
                } catch (SocketTimeoutException e15) {
                    httpsURLConnection = httpsURLConnection2;
                    e = e15;
                    if (i10 >= this.f40915f) {
                        throw new a.C0458a(-111, e.getMessage());
                    }
                    try {
                        Thread.sleep(aC.T());
                    } catch (InterruptedException e16) {
                        C2961j.b(j(e16, str, i10));
                    }
                    a.b bVarH3 = h(str, i10 + 1);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    return bVarH3;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    throw th;
                } catch (IOException e17) {
                    e = e17;
                    C2961j.b(j(e, str, i10));
                    throw new a.C0458a(-113, e.getMessage());
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection = httpsURLConnection2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (InterruptedIOException e18) {
            e = e18;
        } catch (SocketException e19) {
            e = e19;
        } catch (SocketTimeoutException e20) {
            e = e20;
        } catch (IOException e21) {
            e = e21;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c8 A[Catch: all -> 0x024c, TRY_ENTER, TryCatch #10 {all -> 0x024c, blocks: (B:98:0x029b, B:100:0x02a6, B:105:0x02ba, B:109:0x02c8, B:110:0x02d3, B:104:0x02b2, B:113:0x02d9, B:115:0x02e4, B:120:0x02f8, B:124:0x0306, B:125:0x0311, B:119:0x02f0, B:75:0x0230, B:77:0x023b, B:78:0x024b, B:81:0x0250, B:82:0x025b, B:83:0x025c, B:85:0x0267, B:90:0x027b, B:94:0x028b, B:95:0x0296, B:89:0x0273), top: B:135:0x0053, inners: #6, #17, #18 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:124:0x0306 A[Catch: all -> 0x024c, TRY_ENTER, TryCatch #10 {all -> 0x024c, blocks: (B:98:0x029b, B:100:0x02a6, B:105:0x02ba, B:109:0x02c8, B:110:0x02d3, B:104:0x02b2, B:113:0x02d9, B:115:0x02e4, B:120:0x02f8, B:124:0x0306, B:125:0x0311, B:119:0x02f0, B:75:0x0230, B:77:0x023b, B:78:0x024b, B:81:0x0250, B:82:0x025b, B:83:0x025c, B:85:0x0267, B:90:0x027b, B:94:0x028b, B:95:0x0296, B:89:0x0273), top: B:135:0x0053, inners: #6, #17, #18 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0314  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x02a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0178 A[Catch: all -> 0x0088, Exception -> 0x008d, IOException -> 0x0092, FileNotFoundException -> 0x0174, InterruptedIOException -> 0x01a5, SocketTimeoutException -> 0x01ac, TRY_ENTER, TryCatch #16 {FileNotFoundException -> 0x0174, blocks: (B:43:0x0125, B:45:0x012b, B:49:0x0178, B:51:0x0182, B:57:0x01c1, B:56:0x01b3), top: B:136:0x0125 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0182 A[Catch: all -> 0x0088, Exception -> 0x008d, IOException -> 0x0092, FileNotFoundException -> 0x0174, InterruptedIOException -> 0x01a5, SocketTimeoutException -> 0x01ac, TryCatch #16 {FileNotFoundException -> 0x0174, blocks: (B:43:0x0125, B:45:0x012b, B:49:0x0178, B:51:0x0182, B:57:0x01c1, B:56:0x01b3), top: B:136:0x0125 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x01b3 A[Catch: all -> 0x0088, Exception -> 0x008d, IOException -> 0x0092, FileNotFoundException -> 0x0174, InterruptedIOException -> 0x01a5, SocketTimeoutException -> 0x01ac, TryCatch #16 {FileNotFoundException -> 0x0174, blocks: (B:43:0x0125, B:45:0x012b, B:49:0x0178, B:51:0x0182, B:57:0x01c1, B:56:0x01b3), top: B:136:0x0125 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    private a.b i(String str, JSONObject jSONObject, int i10) throws Throwable {
        ?? r11;
        Throwable th;
        ?? r12;
        Exception exc;
        IOException iOException;
        JSONObject jSONObject2;
        Object obj;
        JSONObject jSONObject3;
        Object obj2;
        Object obj3;
        Object obj4;
        InterruptedIOException interruptedIOException;
        SocketTimeoutException socketTimeoutException;
        a.b bVar;
        A aC = A.C(this.f40910a.L());
        int iY = aC.Y();
        int iS = aC.s();
        try {
            jSONObject.put("retryNumber", i10);
        } catch (JSONException e10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Caught JSONException, retry number: ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append(e10.getMessage());
            r11 = " stacktrace ";
            sb2.append(" stacktrace ");
            sb2.append(C2961j.g(e10));
            C2961j.b(sb2.toString());
        }
        try {
            try {
                try {
                    TrafficStats.setThreadStatsTag(102);
                    try {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                        try {
                            try {
                                httpsURLConnection.setConnectTimeout(iS);
                                httpsURLConnection.setReadTimeout(iY);
                                httpsURLConnection.setDoInput(true);
                                httpsURLConnection.setDoOutput(true);
                                v vVar = v.QRCodeTag;
                                if (str.contains(vVar.d())) {
                                    try {
                                        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                                        httpsURLConnection.setRequestProperty("Accept", "image/*");
                                    } catch (SocketTimeoutException e11) {
                                        e = e11;
                                        jSONObject3 = jSONObject;
                                        obj4 = httpsURLConnection;
                                        socketTimeoutException = e;
                                        r11 = obj4;
                                        C2961j.b(j(socketTimeoutException, str, i10));
                                        if (i10 >= this.f40915f) {
                                            throw new a.C0458a(-111, socketTimeoutException.getMessage());
                                        }
                                        try {
                                            Thread.sleep(aC.T());
                                        } catch (InterruptedException e12) {
                                            C2961j.b(j(e12, str, i10));
                                        }
                                        a.b bVarI = i(str, jSONObject3, i10 + 1);
                                        if (r11 != 0) {
                                            r11.disconnect();
                                            l();
                                        }
                                        return bVarI;
                                    } catch (InterruptedIOException e13) {
                                        e = e13;
                                        jSONObject2 = jSONObject;
                                        obj3 = httpsURLConnection;
                                        interruptedIOException = e;
                                        r11 = obj3;
                                        C2961j.b(j(interruptedIOException, str, i10));
                                        if (i10 >= this.f40915f) {
                                            throw new a.C0458a(-120, interruptedIOException.getMessage());
                                        }
                                        try {
                                            Thread.sleep(aC.T());
                                        } catch (InterruptedException e14) {
                                            C2961j.b(j(e14, str, i10));
                                        }
                                        a.b bVarI2 = i(str, jSONObject2, i10 + 1);
                                        if (r11 != 0) {
                                            r11.disconnect();
                                            l();
                                        }
                                        return bVarI2;
                                    }
                                } else {
                                    httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                                    httpsURLConnection.setRequestProperty("Accept", "application/json");
                                }
                                httpsURLConnection.setRequestMethod("POST");
                                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                                outputStreamWriter.write(jSONObject.toString());
                                outputStreamWriter.flush();
                                outputStreamWriter.close();
                                String headerField = httpsURLConnection.getHeaderField(t.RequestId.d());
                                this.f40913d = headerField;
                                int responseCode = httpsURLConnection.getResponseCode();
                                this.f40911b = responseCode;
                                this.f40912c = httpsURLConnection.getResponseMessage();
                                C2961j.a("lastResponseMessage " + this.f40912c);
                                if (responseCode >= 500 && i10 < this.f40915f) {
                                    try {
                                        Thread.sleep(aC.T());
                                    } catch (InterruptedException e15) {
                                        C2961j.b(j(e15, str, i10));
                                    }
                                    a.b bVarI3 = i(str, jSONObject, i10 + 1);
                                    httpsURLConnection.disconnect();
                                    l();
                                    return bVarI3;
                                }
                                if (responseCode != 200) {
                                    try {
                                        if (httpsURLConnection.getErrorStream() != null) {
                                            C2961j.b("Branch Networking Error: \nURL: " + str + "\nResponse Code: " + this.f40911b + "\nResponse Message: " + this.f40912c + "\nRetry number: " + i10 + "\nFinal attempt: true\nrequestId: " + this.f40913d + "\nObject: " + this);
                                            bVar = new a.b(k(httpsURLConnection.getErrorStream()), responseCode);
                                        } else {
                                            if (str.contains(vVar.d())) {
                                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpsURLConnection.getInputStream());
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                bVar = new a.b(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0), responseCode);
                                            } else {
                                                bVar = new a.b(k(httpsURLConnection.getInputStream()), responseCode);
                                            }
                                            C2961j.i("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.f40911b + "\nResponse Message: " + this.f40912c + "\nRetry number: " + i10 + "\nrequestId: " + this.f40913d + "\nObject: " + this);
                                        }
                                    } catch (FileNotFoundException e16) {
                                        C2961j.b(j(e16, str, i10));
                                        bVar = new a.b(null, responseCode);
                                    }
                                } else {
                                    if (str.contains(vVar.d())) {
                                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(httpsURLConnection.getInputStream());
                                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                        bitmapDecodeStream2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                                        bVar = new a.b(Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0), responseCode);
                                    } else {
                                        bVar = new a.b(k(httpsURLConnection.getInputStream()), responseCode);
                                    }
                                    C2961j.i("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.f40911b + "\nResponse Message: " + this.f40912c + "\nRetry number: " + i10 + "\nrequestId: " + this.f40913d + "\nObject: " + this);
                                }
                                bVar.f40909c = headerField;
                                httpsURLConnection.disconnect();
                                l();
                                return bVar;
                            } catch (SocketTimeoutException e17) {
                                jSONObject3 = jSONObject;
                                socketTimeoutException = e17;
                                r11 = httpsURLConnection;
                                C2961j.b(j(socketTimeoutException, str, i10));
                                if (i10 >= this.f40915f) {
                                    throw new a.C0458a(-111, socketTimeoutException.getMessage());
                                }
                                Thread.sleep(aC.T());
                                a.b bVarI4 = i(str, jSONObject3, i10 + 1);
                                if (r11 != 0) {
                                    r11.disconnect();
                                    l();
                                }
                                return bVarI4;
                            } catch (InterruptedIOException e18) {
                                jSONObject2 = jSONObject;
                                interruptedIOException = e18;
                                r11 = httpsURLConnection;
                                C2961j.b(j(interruptedIOException, str, i10));
                                if (i10 >= this.f40915f) {
                                    throw new a.C0458a(-120, interruptedIOException.getMessage());
                                }
                                Thread.sleep(aC.T());
                                a.b bVarI5 = i(str, jSONObject2, i10 + 1);
                                if (r11 != 0) {
                                    r11.disconnect();
                                    l();
                                }
                                return bVarI5;
                            }
                        } catch (IOException e19) {
                            iOException = e19;
                            r11 = httpsURLConnection;
                            C2961j.b(j(iOException, str, i10));
                            if (i10 >= this.f40915f) {
                                throw new a.C0458a(-113, iOException.getMessage());
                            }
                            try {
                                Thread.sleep(aC.T());
                            } catch (InterruptedException e20) {
                                C2961j.b(j(e20, str, i10));
                            }
                            a.b bVarI6 = i(str, jSONObject, i10 + 1);
                            if (r11 != 0) {
                                r11.disconnect();
                                l();
                            }
                            return bVarI6;
                        } catch (Exception e21) {
                            exc = e21;
                            C2961j.b(j(exc, str, i10));
                            if (!(exc instanceof NetworkOnMainThreadException)) {
                                throw new a.C0458a(-122, exc.getMessage());
                            }
                            C2961j.b("Cannot make network request on main thread.");
                            throw new a.C0458a(-121, exc.getMessage());
                        } catch (Throwable th2) {
                            th = th2;
                            r12 = httpsURLConnection;
                            if (r12 != 0) {
                                throw th;
                            }
                            r12.disconnect();
                            l();
                            throw th;
                        }
                    } catch (SocketTimeoutException e22) {
                        e = e22;
                        obj2 = null;
                        jSONObject3 = jSONObject;
                        obj4 = obj2;
                        socketTimeoutException = e;
                        r11 = obj4;
                        C2961j.b(j(socketTimeoutException, str, i10));
                        if (i10 >= this.f40915f) {
                            throw new a.C0458a(-111, socketTimeoutException.getMessage());
                        }
                        Thread.sleep(aC.T());
                        a.b bVarI7 = i(str, jSONObject3, i10 + 1);
                        if (r11 != 0) {
                            r11.disconnect();
                            l();
                        }
                        return bVarI7;
                    } catch (InterruptedIOException e23) {
                        e = e23;
                        obj = null;
                        jSONObject2 = jSONObject;
                        obj3 = obj;
                        interruptedIOException = e;
                        r11 = obj3;
                        C2961j.b(j(interruptedIOException, str, i10));
                        if (i10 >= this.f40915f) {
                            throw new a.C0458a(-120, interruptedIOException.getMessage());
                        }
                        Thread.sleep(aC.T());
                        a.b bVarI8 = i(str, jSONObject2, i10 + 1);
                        if (r11 != 0) {
                            r11.disconnect();
                            l();
                        }
                        return bVarI8;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r12 = r11;
                    if (r12 != 0) {
                        throw th;
                    }
                    r12.disconnect();
                    l();
                    throw th;
                }
            } catch (SocketTimeoutException e24) {
                e = e24;
                jSONObject3 = jSONObject;
                obj2 = null;
            } catch (InterruptedIOException e25) {
                e = e25;
                jSONObject2 = jSONObject;
                obj = null;
            }
        } catch (IOException e26) {
            r11 = 0;
            iOException = e26;
        } catch (Exception e27) {
            exc = e27;
        } catch (Throwable th4) {
            th = th4;
            r12 = 0;
        }
    }

    private String k(InputStream inputStream) {
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return sb2.toString();
                    }
                    sb2.append(line);
                }
            } catch (IOException e10) {
                C2961j.a(e10.getMessage());
            }
        }
        return null;
    }

    private void l() {
        this.f40913d = "";
        this.f40911b = -1;
        this.f40912c = "";
    }

    @Override // p217nc.a
    public a.b c(String str) {
        return h(str, 0);
    }

    @Override // p217nc.a
    public a.b d(String str, JSONObject jSONObject) {
        return i(str, jSONObject, 0);
    }

    String j(Exception exc, String str, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Branch Networking Error: \nURL: ");
        sb2.append(str);
        sb2.append("\nResponse Code: ");
        sb2.append(this.f40911b);
        sb2.append("\nResponse Message: ");
        sb2.append(this.f40912c);
        sb2.append("\nCaught exception type: ");
        sb2.append(exc.getClass().getCanonicalName());
        sb2.append("\nRetry number: ");
        sb2.append(i10);
        sb2.append("\nrequestId: ");
        sb2.append(this.f40913d);
        sb2.append("\nFinal attempt: ");
        sb2.append(i10 >= this.f40915f);
        sb2.append("\nObject: ");
        sb2.append(this);
        sb2.append("\nException Message: ");
        sb2.append(exc.getMessage());
        sb2.append("\nStacktrace: ");
        sb2.append(C2961j.g(exc));
        return sb2.toString();
    }
}
