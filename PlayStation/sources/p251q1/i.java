package p251q1;

import C1.n;
import T8.D;
import Z0.C1265i;
import Z0.C1271o;
import Z0.C1276u;
import Z0.H;
import Z0.I;
import Z0.J;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005a2.o;
import p037c1.C1774a;
import p037c1.K;
import p037c1.S;
import p037c1.r;
import p236p1.h;

/* JADX INFO: compiled from: HlsPlaylistParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements n.a<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f44757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f44758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f44733c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f44734d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f44735e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f44736f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f44737g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f44738h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f44739i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f44740j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f44741k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f44742l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f44743m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f44744n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f44745o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f44746p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f44747q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f44748r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f44749s = c("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f44750t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f44751u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f44752v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Pattern f44753w = c("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Pattern f44754x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f44755y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f44756z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Pattern f44705A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Pattern f44706B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Pattern f44707C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Pattern f44708D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Pattern f44709E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Pattern f44710F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Pattern f44711G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Pattern f44712H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Pattern f44713I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Pattern f44714J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final Pattern f44715K = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final Pattern f44716L = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Pattern f44717M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Pattern f44718N = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final Pattern f44719O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final Pattern f44720P = Pattern.compile("NAME=\"(.+?)\"");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final Pattern f44721Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final Pattern f44722R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Pattern f44723S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final Pattern f44724T = c("AUTOSELECT");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final Pattern f44725U = c("DEFAULT");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final Pattern f44726V = c("FORCED");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final Pattern f44727W = c("INDEPENDENT");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final Pattern f44728X = c("GAP");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Pattern f44729Y = c("PRECISE");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Pattern f44730Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final Pattern f44731a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Pattern f44732b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: compiled from: HlsPlaylistParser.java */
    public static final class a extends IOException {
    }

    /* JADX INFO: compiled from: HlsPlaylistParser.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedReader f44759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue<String> f44760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44761c;

        public b(Queue<String> queue, BufferedReader bufferedReader) {
            this.f44760b = queue;
            this.f44759a = bufferedReader;
        }

        public boolean a() throws IOException {
            String strTrim;
            if (this.f44761c != null) {
                return true;
            }
            if (!this.f44760b.isEmpty()) {
                this.f44761c = (String) C1774a.f(this.f44760b.poll());
                return true;
            }
            do {
                String line = this.f44759a.readLine();
                this.f44761c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f44761c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f44761c;
            this.f44761c = null;
            return str;
        }
    }

    public i() {
        this(g.f44681n, null);
    }

    private static long A(String str, Pattern pattern) {
        return new BigDecimal(z(str, pattern, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
    }

    private static String B(String str, Map<String, String> map) {
        Matcher matcher = f44732b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int C(BufferedReader bufferedReader, boolean z10, int i10) throws IOException {
        while (i10 != -1 && Character.isWhitespace(i10) && (z10 || !S.R0(i10))) {
            i10 = bufferedReader.read();
        }
        return i10;
    }

    private static boolean b(BufferedReader bufferedReader) throws IOException {
        int i10 = bufferedReader.read();
        if (i10 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i10 = bufferedReader.read();
        }
        int iC = C(bufferedReader, true, i10);
        for (int i11 = 0; i11 < 7; i11++) {
            if (iC != "#EXTM3U".charAt(i11)) {
                return false;
            }
            iC = bufferedReader.read();
        }
        return S.R0(C(bufferedReader, false, iC));
    }

    private static Pattern c(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    private static C1271o d(String str, C1271o.b[] bVarArr) {
        C1271o.b[] bVarArr2 = new C1271o.b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            bVarArr2[i10] = bVarArr[i10].b(null);
        }
        return new C1271o(str, bVarArr2);
    }

    private static String e(long j10, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j10);
    }

    private static g.b f(ArrayList<g.b> arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g.b bVar = arrayList.get(i10);
            if (str.equals(bVar.f44699d)) {
                return bVar;
            }
        }
        return null;
    }

    private static g.b g(ArrayList<g.b> arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g.b bVar = arrayList.get(i10);
            if (str.equals(bVar.f44700e)) {
                return bVar;
            }
        }
        return null;
    }

    private static g.b h(ArrayList<g.b> arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g.b bVar = arrayList.get(i10);
            if (str.equals(bVar.f44698c)) {
                return bVar;
            }
        }
        return null;
    }

    private static double j(String str, Pattern pattern) {
        return Double.parseDouble(z(str, pattern, Collections.emptyMap()));
    }

    private static C1271o.b k(String str, String str2, Map<String, String> map) throws J {
        String strU = u(str, f44714J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strZ = z(str, f44715K, map);
            return new C1271o.b(C1265i.f12219d, "video/mp4", Base64.decode(strZ.substring(strZ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new C1271o.b(C1265i.f12219d, "hls", S.C0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strU)) {
            return null;
        }
        String strZ2 = z(str, f44715K, map);
        byte[] bArrDecode = Base64.decode(strZ2.substring(strZ2.indexOf(44)), 0);
        UUID uuid = C1265i.f12220e;
        return new C1271o.b(uuid, "video/mp4", o.a(uuid, bArrDecode));
    }

    private static String l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    private static int m(String str, Pattern pattern) {
        return Integer.parseInt(z(str, pattern, Collections.emptyMap()));
    }

    private static long n(String str, Pattern pattern) {
        return Long.parseLong(z(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static f o(g gVar, f fVar, b bVar, String str) throws a, J {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        boolean z10;
        int i10;
        f.b bVar2;
        String strV;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z11;
        Object c1271o;
        gVar = gVar;
        fVar = fVar;
        boolean z12 = gVar.f44704c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        f.C0495f c0495f = new f.C0495f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        boolean z13 = false;
        String str3 = "";
        boolean z14 = z12;
        f.C0495f c0495fY = c0495f;
        int i11 = 0;
        boolean zQ = false;
        boolean z15 = false;
        int i12 = 0;
        boolean z16 = false;
        boolean z17 = false;
        int i13 = 0;
        boolean z18 = false;
        String strU = str3;
        String strZ = null;
        long j14 = -9223372036854775807L;
        long jC1 = 0;
        long j15 = 0;
        int iM = 1;
        long jM = -9223372036854775807L;
        long j16 = -9223372036854775807L;
        C1271o c1271oD = null;
        long j17 = 0;
        Object obj = null;
        long j18 = 0;
        long j19 = -1;
        String str4 = null;
        String strL = null;
        long j20 = 0;
        long jN = 0;
        f.d dVar = null;
        long jA = 0;
        long j21 = 0;
        ArrayList arrayList7 = arrayList4;
        f.b bVar3 = null;
        while (bVar.a()) {
            String strB = bVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList6.add(strB);
            }
            if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strZ2 = z(strB, f44747q, map);
                if ("VOD".equals(strZ2)) {
                    i11 = 1;
                } else if ("EVENT".equals(strZ2)) {
                    i11 = 2;
                }
            } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                z18 = true;
            } else if (strB.startsWith("#EXT-X-START")) {
                j14 = (long) (j(strB, f44707C) * 1000000.0d);
                zQ = q(strB, f44729Y, z13);
            } else if (strB.startsWith("#EXT-X-SERVER-CONTROL")) {
                c0495fY = y(strB);
            } else if (strB.startsWith("#EXT-X-PART-INF")) {
                j16 = (long) (j(strB, f44745o) * 1000000.0d);
            } else if (strB.startsWith("#EXT-X-MAP")) {
                String strZ3 = z(strB, f44715K, map);
                String strV2 = v(strB, f44709E, map);
                if (strV2 != null) {
                    String[] strArrC1 = S.C1(strV2, "@");
                    j19 = Long.parseLong(strArrC1[z13 ? 1 : 0]);
                    if (strArrC1.length > 1) {
                        j17 = Long.parseLong(strArrC1[1]);
                    }
                }
                if (j19 == -1) {
                    j17 = 0;
                }
                String str5 = str4;
                if (strZ != null && str5 == null) {
                    throw J.c("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                }
                dVar = new f.d(strZ3, j17, j19, strZ, str5);
                if (j19 != -1) {
                    j17 += j19;
                }
                str4 = str5;
                j19 = -1;
            } else {
                String str6 = str4;
                if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                    jM = 1000000 * ((long) m(strB, f44743m));
                } else {
                    if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        jN = n(strB, f44754x);
                        str4 = str6;
                        j15 = jN;
                    } else if (strB.startsWith("#EXT-X-VERSION")) {
                        iM = m(strB, f44746p);
                    } else {
                        if (strB.startsWith("#EXT-X-DEFINE")) {
                            String strV3 = v(strB, f44731a0, map);
                            if (strV3 != null) {
                                String str7 = gVar.f44690l.get(strV3);
                                if (str7 != null) {
                                    map.put(strV3, str7);
                                }
                            } else {
                                map.put(z(strB, f44720P, map), z(strB, f44730Z, map));
                            }
                            arrayList = arrayList7;
                            arrayList2 = arrayList6;
                            str2 = strL;
                            z10 = false;
                            i10 = i11;
                        } else if (strB.startsWith("#EXTINF")) {
                            jA = A(strB, f44755y);
                            strU = u(strB, f44756z, str3, map);
                        } else {
                            String str8 = str3;
                            if (strB.startsWith("#EXT-X-SKIP")) {
                                int iM2 = m(strB, f44750t);
                                C1774a.h(fVar != null && arrayList3.isEmpty());
                                int i14 = (int) (j15 - ((f) S.l(fVar)).f44646k);
                                int i15 = iM2 + i14;
                                if (i14 < 0 || i15 > fVar.f44653r.size()) {
                                    throw new a();
                                }
                                str3 = str8;
                                String str9 = str6;
                                long j22 = j20;
                                while (i14 < i15) {
                                    f.d dVarD = fVar.f44653r.get(i14);
                                    ArrayList arrayList8 = arrayList7;
                                    ArrayList arrayList9 = arrayList6;
                                    if (j15 != fVar.f44646k) {
                                        dVarD = dVarD.d(j22, (fVar.f44645j - i12) + dVarD.f44672w);
                                    }
                                    arrayList3.add(dVarD);
                                    j22 += dVarD.f44671v;
                                    long j23 = dVarD.f44667C;
                                    if (j23 != -1) {
                                        j17 = dVarD.f44666B + j23;
                                    }
                                    int i16 = dVarD.f44672w;
                                    f.d dVar2 = dVarD.f44670u;
                                    C1271o c1271o2 = dVarD.f44674y;
                                    String str10 = dVarD.f44675z;
                                    String str11 = dVarD.f44665A;
                                    if (str11 == null || !str11.equals(Long.toHexString(jN))) {
                                        str9 = dVarD.f44665A;
                                    }
                                    jN++;
                                    i14++;
                                    fVar = fVar;
                                    obj = c1271o2;
                                    strZ = str10;
                                    j18 = j22;
                                    i15 = i15;
                                    i13 = i16;
                                    dVar = dVar2;
                                    arrayList7 = arrayList8;
                                    arrayList6 = arrayList9;
                                }
                                gVar = gVar;
                                fVar = fVar;
                                j20 = j22;
                                str4 = str9;
                            } else {
                                ArrayList arrayList10 = arrayList7;
                                arrayList2 = arrayList6;
                                str3 = str8;
                                if (strB.startsWith("#EXT-X-KEY")) {
                                    String strZ4 = z(strB, f44712H, map);
                                    String strU2 = u(strB, f44713I, "identity", map);
                                    if ("NONE".equals(strZ4)) {
                                        treeMap.clear();
                                        strV = null;
                                        strZ = null;
                                    } else {
                                        strV = v(strB, f44716L, map);
                                        if ("identity".equals(strU2)) {
                                            if ("AES-128".equals(strZ4)) {
                                                strZ = z(strB, f44715K, map);
                                            }
                                            str4 = strV;
                                        } else {
                                            String str12 = strL;
                                            strL = str12 == null ? l(strZ4) : str12;
                                            C1271o.b bVarK = k(strB, strU2, map);
                                            if (bVarK != null) {
                                                treeMap.put(strU2, bVarK);
                                                strZ = null;
                                            }
                                            str4 = strV;
                                        }
                                        strZ = null;
                                        str4 = strV;
                                    }
                                    obj = strZ;
                                    str4 = strV;
                                } else {
                                    String str13 = strL;
                                    if (strB.startsWith("#EXT-X-BYTERANGE")) {
                                        String[] strArrC2 = S.C1(z(strB, f44708D, map), "@");
                                        j19 = Long.parseLong(strArrC2[0]);
                                        if (strArrC2.length > 1) {
                                            j17 = Long.parseLong(strArrC2[1]);
                                        }
                                    } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i12 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                                        gVar = gVar;
                                        fVar = fVar;
                                        strL = str13;
                                        str4 = str6;
                                        arrayList7 = arrayList10;
                                        arrayList6 = arrayList2;
                                        z13 = false;
                                        z15 = true;
                                    } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                                        i13++;
                                    } else {
                                        if (strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                            if (jC1 == 0) {
                                                jC1 = S.c1(S.j1(strB.substring(strB.indexOf(58) + 1))) - j20;
                                            } else {
                                                i10 = i11;
                                                str2 = str13;
                                            }
                                        } else if (strB.equals("#EXT-X-GAP")) {
                                            gVar = gVar;
                                            fVar = fVar;
                                            strL = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z13 = false;
                                            z17 = true;
                                        } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                            gVar = gVar;
                                            fVar = fVar;
                                            strL = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z13 = false;
                                            z14 = true;
                                        } else if (strB.equals("#EXT-X-ENDLIST")) {
                                            gVar = gVar;
                                            fVar = fVar;
                                            strL = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z13 = false;
                                            z16 = true;
                                        } else if (strB.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            i10 = i11;
                                            str2 = str13;
                                            arrayList5.add(new f.c(Uri.parse(K.e(str, z(strB, f44715K, map))), t(strB, f44705A, -1L), s(strB, f44706B, -1)));
                                        } else {
                                            i10 = i11;
                                            str2 = str13;
                                            if (!strB.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                jN = jN;
                                                if (strB.startsWith("#EXT-X-PART")) {
                                                    String strE = e(jN, strZ, str6);
                                                    String strZ5 = z(strB, f44715K, map);
                                                    long j24 = (long) (j(strB, f44744n) * 1000000.0d);
                                                    f.b bVar4 = bVar3;
                                                    boolean zQ2 = q(strB, f44727W, false) | (z14 && arrayList10.isEmpty());
                                                    boolean zQ3 = q(strB, f44728X, false);
                                                    String strV4 = v(strB, f44709E, map);
                                                    if (strV4 != null) {
                                                        String[] strArrC3 = S.C1(strV4, "@");
                                                        j11 = Long.parseLong(strArrC3[0]);
                                                        if (strArrC3.length > 1) {
                                                            j21 = Long.parseLong(strArrC3[1]);
                                                        }
                                                        j10 = -1;
                                                    } else {
                                                        j10 = -1;
                                                        j11 = -1;
                                                    }
                                                    if (j11 == j10) {
                                                        j21 = 0;
                                                    }
                                                    if (obj == null && !treeMap.isEmpty()) {
                                                        C1271o.b[] bVarArr = (C1271o.b[]) treeMap.values().toArray(new C1271o.b[0]);
                                                        C1271o c1271o3 = new C1271o(str2, bVarArr);
                                                        if (c1271oD == null) {
                                                            c1271oD = d(str2, bVarArr);
                                                        }
                                                        obj = c1271o3;
                                                    }
                                                    arrayList10.add(new f.b(strZ5, dVar, j24, i13, j18, obj, strZ, strE, j21, j11, zQ3, zQ2, false));
                                                    j18 += j24;
                                                    if (j11 != j10) {
                                                        j21 += j11;
                                                    }
                                                    gVar = gVar;
                                                    fVar = fVar;
                                                    str4 = str6;
                                                    i11 = i10;
                                                    bVar3 = bVar4;
                                                    jN = jN;
                                                    strL = str2;
                                                    arrayList7 = arrayList10;
                                                    arrayList6 = arrayList2;
                                                } else {
                                                    bVar2 = bVar3;
                                                    arrayList = arrayList10;
                                                    if (strB.startsWith("#")) {
                                                        z10 = false;
                                                        gVar = gVar;
                                                        str4 = str6;
                                                        i11 = i10;
                                                        bVar3 = bVar2;
                                                        jN = jN;
                                                        strL = str2;
                                                        arrayList7 = arrayList;
                                                        arrayList6 = arrayList2;
                                                        z13 = z10;
                                                        fVar = fVar;
                                                    } else {
                                                        String strE2 = e(jN, strZ, str6);
                                                        long j25 = jN + 1;
                                                        String strB2 = B(strB, map);
                                                        f.d dVar3 = (f.d) map2.get(strB2);
                                                        if (j19 == -1) {
                                                            j12 = 0;
                                                        } else {
                                                            if (z18 && dVar == null && dVar3 == null) {
                                                                dVar3 = new f.d(strB2, 0L, j17, null, null);
                                                                map2.put(strB2, dVar3);
                                                            }
                                                            j12 = j17;
                                                        }
                                                        if (obj != null || treeMap.isEmpty()) {
                                                            j13 = j25;
                                                            z11 = false;
                                                            c1271o = obj;
                                                        } else {
                                                            j13 = j25;
                                                            z11 = false;
                                                            C1271o.b[] bVarArr2 = (C1271o.b[]) treeMap.values().toArray(new C1271o.b[0]);
                                                            c1271o = new C1271o(str2, bVarArr2);
                                                            if (c1271oD == null) {
                                                                c1271oD = d(str2, bVarArr2);
                                                            }
                                                        }
                                                        arrayList3.add(new f.d(strB2, dVar != null ? dVar : dVar3, strU, jA, i13, j20, c1271o, strZ, strE2, j12, j19, z17, arrayList));
                                                        j18 = j20 + jA;
                                                        arrayList7 = new ArrayList();
                                                        if (j19 != -1) {
                                                            j12 += j19;
                                                        }
                                                        j17 = j12;
                                                        gVar = gVar;
                                                        z17 = z11;
                                                        str4 = str6;
                                                        obj = c1271o;
                                                        strU = str3;
                                                        j20 = j18;
                                                        i11 = i10;
                                                        bVar3 = bVar2;
                                                        arrayList6 = arrayList2;
                                                        j19 = -1;
                                                        jA = 0;
                                                        strL = str2;
                                                        jN = j13;
                                                        fVar = fVar;
                                                        z13 = z17;
                                                    }
                                                }
                                            } else if (bVar3 == null && "PART".equals(z(strB, f44718N, map))) {
                                                String strZ6 = z(strB, f44715K, map);
                                                long jT = t(strB, f44710F, -1L);
                                                long jT2 = t(strB, f44711G, -1L);
                                                long j26 = jN;
                                                String strE3 = e(j26, strZ, str6);
                                                if (obj == null && !treeMap.isEmpty()) {
                                                    C1271o.b[] bVarArr3 = (C1271o.b[]) treeMap.values().toArray(new C1271o.b[0]);
                                                    C1271o c1271o4 = new C1271o(str2, bVarArr3);
                                                    if (c1271oD == null) {
                                                        c1271oD = d(str2, bVarArr3);
                                                    }
                                                    obj = c1271o4;
                                                }
                                                if (jT == -1 || jT2 != -1) {
                                                    bVar3 = new f.b(strZ6, dVar, 0L, i13, j18, obj, strZ, strE3, jT != -1 ? jT : 0L, jT2, false, false, true);
                                                }
                                                gVar = gVar;
                                                fVar = fVar;
                                                jN = j26;
                                                str4 = str6;
                                                arrayList7 = arrayList10;
                                                i11 = i10;
                                                arrayList6 = arrayList2;
                                                strL = str2;
                                            }
                                        }
                                        arrayList = arrayList10;
                                        z10 = false;
                                    }
                                    strL = str13;
                                    str4 = str6;
                                }
                                arrayList7 = arrayList10;
                                arrayList6 = arrayList2;
                            }
                        }
                        bVar2 = bVar3;
                        gVar = gVar;
                        str4 = str6;
                        i11 = i10;
                        bVar3 = bVar2;
                        jN = jN;
                        strL = str2;
                        arrayList7 = arrayList;
                        arrayList6 = arrayList2;
                        z13 = z10;
                        fVar = fVar;
                    }
                    z13 = false;
                }
                str4 = str6;
                z13 = false;
            }
        }
        int i17 = i11;
        f.b bVar5 = bVar3;
        ArrayList arrayList11 = arrayList7;
        ArrayList arrayList12 = arrayList6;
        Object[] objArr = z13 ? 1 : 0;
        HashMap map3 = new HashMap();
        for (int i18 = objArr == true ? 1 : 0; i18 < arrayList5.size(); i18++) {
            f.c cVar = (f.c) arrayList5.get(i18);
            long size = cVar.f44661b;
            if (size == -1) {
                size = (j15 + ((long) arrayList3.size())) - (arrayList11.isEmpty() ? 1L : 0L);
            }
            int size2 = cVar.f44662c;
            if (size2 == -1 && j16 != -9223372036854775807L) {
                size2 = (arrayList11.isEmpty() ? ((f.d) D.d(arrayList3)).f44664F : arrayList11).size() - 1;
            }
            Uri uri = cVar.f44660a;
            map3.put(uri, new f.c(uri, size, size2));
        }
        if (bVar5 != null) {
            arrayList11.add(bVar5);
        }
        return new f(i17, str, arrayList12, j14, zQ, jC1, z15, i12, j15, iM, jM, j16, z14, z16, jC1 != 0, c1271oD, arrayList3, arrayList11, c0495fY, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:78:0x0311  */
    /* JADX WARN: Failed to find 'out' block for switch in B:95:0x033e. Please report as an issue. */
    private static g p(b bVar, String str) throws J {
        ArrayList arrayList;
        String strG;
        int i10;
        String str2;
        int i11;
        String strG2;
        int i12;
        int i13;
        int i14;
        Uri uriF;
        HashMap map;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        boolean z10 = false;
        boolean zContains = false;
        while (true) {
            String str3 = "application/x-mpegURL";
            if (!bVar.a()) {
                HashMap map4 = map2;
                ArrayList arrayList10 = arrayList3;
                ArrayList arrayList11 = arrayList4;
                ArrayList arrayList12 = arrayList5;
                ArrayList arrayList13 = arrayList6;
                ArrayList arrayList14 = arrayList7;
                ArrayList arrayList15 = arrayList8;
                ArrayList arrayList16 = arrayList9;
                ArrayList arrayList17 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    g.b bVar2 = (g.b) arrayList2.get(i15);
                    if (hashSet.add(bVar2.f44696a)) {
                        C1774a.h(bVar2.f44697b.f12334k == null);
                        i12 = 1;
                        arrayList17.add(bVar2.a(bVar2.f44697b.a().h0(new H(new h(null, null, (List) C1774a.f((ArrayList) map4.get(bVar2.f44696a))))).K()));
                    } else {
                        i12 = 1;
                    }
                    i15 += i12;
                }
                Uri uri = null;
                ArrayList arrayList18 = null;
                C1276u c1276uK = null;
                int i16 = 0;
                while (i16 < arrayList14.size()) {
                    ArrayList arrayList19 = arrayList14;
                    String str4 = (String) arrayList19.get(i16);
                    String strZ = z(str4, f44721Q, map3);
                    String strZ2 = z(str4, f44720P, map3);
                    C1276u.b bVarE0 = new C1276u.b().a0(strZ + ":" + strZ2).c0(strZ2).Q(str3).q0(x(str4)).m0(w(str4, map3)).e0(v(str4, f44719O, map3));
                    String strV = v(str4, f44715K, map3);
                    Uri uriF2 = strV == null ? uri : K.f(str, strV);
                    String str5 = str3;
                    arrayList14 = arrayList19;
                    H h10 = new H(new h(strZ, strZ2, Collections.emptyList()));
                    String strZ3 = z(str4, f44717M, map3);
                    strZ3.hashCode();
                    switch (strZ3) {
                        case "SUBTITLES":
                            arrayList11 = arrayList11;
                            arrayList = arrayList10;
                            g.b bVarG = g(arrayList2, strZ);
                            if (bVarG != null) {
                                String strX = S.X(bVarG.f44697b.f12333j, 3);
                                bVarE0.O(strX);
                                strG = I.g(strX);
                            } else {
                                strG = null;
                            }
                            if (strG == null) {
                                strG = "text/vtt";
                            }
                            bVarE0.o0(strG).h0(h10);
                            if (uriF2 != null) {
                                g.a aVar = new g.a(uriF2, bVarE0.K(), strZ, strZ2);
                                arrayList12 = arrayList12;
                                arrayList12.add(aVar);
                            } else {
                                arrayList12 = arrayList12;
                                r.i("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            i11 = 1;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList11 = arrayList11;
                            arrayList = arrayList10;
                            String strZ4 = z(str4, f44723S, map3);
                            if (strZ4.startsWith("CC")) {
                                i10 = Integer.parseInt(strZ4.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i10 = Integer.parseInt(strZ4.substring(7));
                                str2 = "application/cea-708";
                            }
                            if (arrayList18 == null) {
                                arrayList18 = new ArrayList();
                            }
                            bVarE0.o0(str2).L(i10);
                            arrayList18.add(bVarE0.K());
                            i11 = 1;
                            break;
                        case "AUDIO":
                            arrayList = arrayList10;
                            g.b bVarF = f(arrayList2, strZ);
                            if (bVarF != null) {
                                String strX2 = S.X(bVarF.f44697b.f12333j, 1);
                                bVarE0.O(strX2);
                                strG2 = I.g(strX2);
                            } else {
                                strG2 = null;
                            }
                            String strV2 = v(str4, f44739i, map3);
                            if (strV2 != null) {
                                bVarE0.N(Integer.parseInt(S.D1(strV2, "/")[0]));
                                if ("audio/eac3".equals(strG2) && strV2.endsWith("/JOC")) {
                                    bVarE0.O("ec+3");
                                    strG2 = "audio/eac3-joc";
                                }
                            }
                            bVarE0.o0(strG2);
                            if (uriF2 == null) {
                                arrayList11 = arrayList11;
                                if (bVarF != null) {
                                    c1276uK = bVarE0.K();
                                    i11 = 1;
                                }
                                break;
                            } else {
                                bVarE0.h0(h10);
                                arrayList11 = arrayList11;
                                arrayList11.add(new g.a(uriF2, bVarE0.K(), strZ, strZ2));
                            }
                            arrayList12 = arrayList12;
                            i11 = 1;
                            break;
                        case "VIDEO":
                            g.b bVarH = h(arrayList2, strZ);
                            if (bVarH != null) {
                                C1276u c1276u = bVarH.f44697b;
                                String strX3 = S.X(c1276u.f12333j, 2);
                                bVarE0.O(strX3).o0(I.g(strX3)).v0(c1276u.f12343t).Y(c1276u.f12344u).X(c1276u.f12345v);
                            }
                            if (uriF2 != null) {
                                bVarE0.h0(h10);
                                arrayList = arrayList10;
                                arrayList.add(new g.a(uriF2, bVarE0.K(), strZ, strZ2));
                            }
                            i11 = 1;
                        default:
                            arrayList = arrayList10;
                            i11 = 1;
                            break;
                    }
                    i16 += i11;
                    arrayList12 = arrayList12;
                    arrayList10 = arrayList;
                    arrayList11 = arrayList11;
                    str3 = str5;
                    uri = null;
                }
                return new g(str, arrayList16, arrayList17, arrayList10, arrayList11, arrayList12, arrayList13, c1276uK, zContains ? Collections.emptyList() : arrayList18, z10, map3, arrayList15);
            }
            String strB = bVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList9.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map3.put(z(strB, f44720P, map3), z(strB, f44730Z, map3));
            } else {
                if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    map = map2;
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    z10 = true;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList7.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    C1271o.b bVarK = k(strB, u(strB, f44713I, "identity", map3), map3);
                    if (bVarK != null) {
                        arrayList8.add(new C1271o(l(z(strB, f44712H, map3)), bVarK));
                    }
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    zContains |= strB.contains("CLOSED-CAPTIONS=NONE");
                    int i17 = zStartsWith ? 16384 : 0;
                    int iM = m(strB, f44738h);
                    int iS = s(strB, f44733c, -1);
                    String strV3 = v(strB, f44740j, map3);
                    String strV4 = v(strB, f44741k, map3);
                    if (strV4 != null) {
                        String[] strArrC1 = S.C1(strV4, "x");
                        i14 = Integer.parseInt(strArrC1[0]);
                        i13 = Integer.parseInt(strArrC1[1]);
                        if (i14 <= 0 || i13 <= 0) {
                            i13 = -1;
                            i14 = -1;
                        }
                    } else {
                        i13 = -1;
                        i14 = -1;
                    }
                    String strV5 = v(strB, f44742l, map3);
                    float f10 = strV5 != null ? Float.parseFloat(strV5) : -1.0f;
                    String strV6 = v(strB, f44734d, map3);
                    String strV7 = v(strB, f44735e, map3);
                    HashMap map5 = map2;
                    String strV8 = v(strB, f44736f, map3);
                    String strV9 = v(strB, f44737g, map3);
                    if (zStartsWith) {
                        uriF = K.f(str, z(strB, f44715K, map3));
                    } else {
                        if (!bVar.a()) {
                            throw J.c("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriF = K.f(str, B(bVar.b(), map3));
                    }
                    arrayList2.add(new g.b(uriF, new C1276u.b().Z(arrayList2.size()).Q("application/x-mpegURL").O(strV3).M(iS).j0(iM).v0(i14).Y(i13).X(f10).m0(i17).K(), strV6, strV7, strV8, strV9));
                    map = map5;
                    ArrayList arrayList20 = (ArrayList) map.get(uriF);
                    if (arrayList20 == null) {
                        arrayList20 = new ArrayList();
                        map.put(uriF, arrayList20);
                    }
                    arrayList20.add(new h.b(iS, iM, strV6, strV7, strV8, strV9));
                }
                map2 = map;
                arrayList8 = arrayList8;
                arrayList6 = arrayList6;
                arrayList9 = arrayList9;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                arrayList3 = arrayList3;
                arrayList7 = arrayList7;
            }
            map = map2;
            arrayList4 = arrayList4;
            arrayList5 = arrayList5;
            map2 = map;
            arrayList8 = arrayList8;
            arrayList6 = arrayList6;
            arrayList9 = arrayList9;
            arrayList5 = arrayList5;
            arrayList4 = arrayList4;
            arrayList3 = arrayList3;
            arrayList7 = arrayList7;
        }
    }

    private static boolean q(String str, Pattern pattern, boolean z10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z10;
    }

    private static double r(String str, Pattern pattern, double d10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) C1774a.f(matcher.group(1))) : d10;
    }

    private static int s(String str, Pattern pattern, int i10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) C1774a.f(matcher.group(1))) : i10;
    }

    private static long t(String str, Pattern pattern, long j10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) C1774a.f(matcher.group(1))) : j10;
    }

    private static String u(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) C1774a.f(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : B(str2, map);
    }

    private static String v(String str, Pattern pattern, Map<String, String> map) {
        return u(str, pattern, null, map);
    }

    private static int w(String str, Map<String, String> map) {
        String strV = v(str, f44722R, map);
        if (TextUtils.isEmpty(strV)) {
            return 0;
        }
        String[] strArrC1 = S.C1(strV, ",");
        int i10 = S.v(strArrC1, "public.accessibility.describes-video") ? 512 : 0;
        if (S.v(strArrC1, "public.accessibility.transcribes-spoken-dialog")) {
            i10 |= 4096;
        }
        if (S.v(strArrC1, "public.accessibility.describes-music-and-sound")) {
            i10 |= 1024;
        }
        return S.v(strArrC1, "public.easy-to-read") ? i10 | 8192 : i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private static int x(String str) {
        boolean zQ = q(str, f44725U, false);
        ?? r10 = zQ;
        if (q(str, f44726V, false)) {
            r10 = (zQ ? 1 : 0) | 2;
        }
        return q(str, f44724T, false) ? r10 | 4 : r10;
    }

    private static f.C0495f y(String str) {
        double dR = r(str, f44748r, -9.223372036854776E18d);
        long j10 = dR == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR * 1000000.0d);
        boolean zQ = q(str, f44749s, false);
        double dR2 = r(str, f44751u, -9.223372036854776E18d);
        long j11 = dR2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR2 * 1000000.0d);
        double dR3 = r(str, f44752v, -9.223372036854776E18d);
        return new f.C0495f(j10, zQ, j11, dR3 != -9.223372036854776E18d ? (long) (dR3 * 1000000.0d) : -9223372036854775807L, q(str, f44753w, false));
    }

    private static String z(String str, Pattern pattern, Map<String, String> map) throws J {
        String strV = v(str, pattern, map);
        if (strV != null) {
            return strV;
        }
        throw J.c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    @Override // C1.n.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public h a(Uri uri, InputStream inputStream) throws J {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!b(bufferedReader)) {
                throw J.c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    S.p(bufferedReader);
                    throw J.c("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        g gVarP = p(new b(arrayDeque, bufferedReader), uri.toString());
                        S.p(bufferedReader);
                        return gVarP;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    f fVarO = o(this.f44757a, this.f44758b, new b(arrayDeque, bufferedReader), uri.toString());
                    S.p(bufferedReader);
                    return fVarO;
                }
            }
        } catch (Throwable th) {
            S.p(bufferedReader);
            throw th;
        }
    }

    public i(g gVar, f fVar) {
        this.f44757a = gVar;
        this.f44758b = fVar;
    }
}
