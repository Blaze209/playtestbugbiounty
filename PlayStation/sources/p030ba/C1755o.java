package p030ba;

import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ba.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HandshakeBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
class C1755o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f22258j = {"Connection", "Upgrade"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f22259k = {"Upgrade", "websocket"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f22260l = {"Sec-WebSocket-Version", "13"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final URI f22265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f22266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<String> f22267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<U> f22268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<String[]> f22269i;

    public C1755o(boolean z10, String str, String str2, String str3) {
        this.f22261a = z10;
        this.f22262b = str;
        this.f22263c = str2;
        this.f22264d = str3;
        this.f22265e = URI.create(String.format("%s://%s%s", z10 ? "wss" : "ws", str2, str3));
    }

    public static String c(String str, List<String[]> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("\r\n");
        for (String[] strArr : list) {
            sb2.append(strArr[0]);
            sb2.append(": ");
            sb2.append(strArr[1]);
            sb2.append("\r\n");
        }
        sb2.append("\r\n");
        return sb2.toString();
    }

    private static boolean h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '!' || '~' < cCharAt || O.a(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public void a(String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        synchronized (this) {
            try {
                if (this.f22269i == null) {
                    this.f22269i = new ArrayList();
                }
                this.f22269i.add(new String[]{str, str2});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str) {
        if (!h(str)) {
            throw new IllegalArgumentException("'protocol' must be a non-empty string with characters in the range U+0021 to U+007E not including separator characters.");
        }
        synchronized (this) {
            try {
                if (this.f22267g == null) {
                    this.f22267g = new LinkedHashSet();
                }
                this.f22267g.add(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<String[]> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"Host", this.f22263c});
        arrayList.add(f22258j);
        arrayList.add(f22259k);
        arrayList.add(f22260l);
        arrayList.add(new String[]{"Sec-WebSocket-Key", this.f22266f});
        Set<String> set = this.f22267g;
        if (set != null && set.size() != 0) {
            arrayList.add(new String[]{"Sec-WebSocket-Protocol", C1760u.h(this.f22267g, ", ")});
        }
        List<U> list = this.f22268h;
        if (list != null && list.size() != 0) {
            arrayList.add(new String[]{"Sec-WebSocket-Extensions", C1760u.h(this.f22268h, ", ")});
        }
        String str = this.f22262b;
        if (str != null && str.length() != 0) {
            arrayList.add(new String[]{"Authorization", "Basic " + C1742b.a(this.f22262b)});
        }
        List<String[]> list2 = this.f22269i;
        if (list2 != null && list2.size() != 0) {
            arrayList.addAll(this.f22269i);
        }
        return arrayList;
    }

    public String e() {
        return String.format("GET %s HTTP/1.1", this.f22264d);
    }

    public boolean f(String str) {
        if (str == null) {
            return false;
        }
        synchronized (this) {
            try {
                List<U> list = this.f22268h;
                if (list == null) {
                    return false;
                }
                Iterator<U> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().c().equals(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(String str) {
        synchronized (this) {
            try {
                Set<String> set = this.f22267g;
                if (set == null) {
                    return false;
                }
                return set.contains(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(String str) {
        this.f22266f = str;
    }
}
