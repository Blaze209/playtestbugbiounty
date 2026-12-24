package p341w1;

import C1.n;
import G1.C0700a;
import Z0.C1271o;
import Z0.C1276u;
import Z0.J;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p005a2.o;
import p005a2.t;
import p037c1.C1774a;
import p037c1.C1779f;
import p037c1.S;

/* JADX INFO: compiled from: SsManifestParser.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements n.a<p341w1.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f47972a;

    /* JADX INFO: renamed from: w1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsManifestParser.java */
    public static class C0563b extends J {
        public C0563b(String str) {
            super("Missing required field: " + str, null, true, 4);
        }
    }

    /* JADX INFO: compiled from: SsManifestParser.java */
    private static class c extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f47977e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private UUID f47978f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f47979g;

        public c(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        private static t[] q(byte[] bArr) {
            return new t[]{new t(true, null, 8, r(bArr), 0, 0, null)};
        }

        private static byte[] r(byte[] bArr) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < bArr.length; i10 += 2) {
                sb2.append((char) bArr[i10]);
            }
            String string = sb2.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            t(bArrDecode, 0, 3);
            t(bArrDecode, 1, 2);
            t(bArrDecode, 4, 5);
            t(bArrDecode, 6, 7);
            return bArrDecode;
        }

        private static String s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        private static void t(byte[] bArr, int i10, int i11) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }

        @Override // w1.b.a
        public Object b() {
            UUID uuid = this.f47978f;
            return new p341w1.a.C0562a(uuid, o.a(uuid, this.f47979g), q(this.f47979g));
        }

        @Override // w1.b.a
        public boolean d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // w1.b.a
        public void h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f47977e = false;
            }
        }

        @Override // w1.b.a
        public void n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f47977e = true;
                this.f47978f = UUID.fromString(s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // w1.b.a
        public void o(XmlPullParser xmlPullParser) {
            if (this.f47977e) {
                this.f47979g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: SsManifestParser.java */
    private static class d extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C1276u f47980e;

        public d(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        private static List<byte[]> q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrV = S.V(str);
                byte[][] bArrI = C1779f.i(bArrV);
                if (bArrI == null) {
                    arrayList.add(bArrV);
                } else {
                    Collections.addAll(arrayList, bArrI);
                }
            }
            return arrayList;
        }

        private static String r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        @Override // w1.b.a
        public Object b() {
            return this.f47980e;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
        @Override // w1.b.a
        public void n(XmlPullParser xmlPullParser) throws J {
            int i10;
            C1276u.b bVar = new C1276u.b();
            String strR = r(m(xmlPullParser, "FourCC"));
            int iIntValue = ((Integer) c("Type")).intValue();
            if (iIntValue == 2) {
                bVar.Q("video/mp4").v0(k(xmlPullParser, "MaxWidth")).Y(k(xmlPullParser, "MaxHeight")).b0(q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (iIntValue == 1) {
                if (strR == null) {
                    strR = "audio/mp4a-latm";
                }
                int iK = k(xmlPullParser, "Channels");
                int iK2 = k(xmlPullParser, "SamplingRate");
                List<byte[]> listQ = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (listQ.isEmpty() && "audio/mp4a-latm".equals(strR)) {
                    listQ = Collections.singletonList(C0700a.a(iK2, iK));
                }
                bVar.Q("audio/mp4").N(iK).p0(iK2).b0(listQ);
            } else if (iIntValue == 3) {
                String str = (String) c("Subtype");
                if (str == null) {
                    i10 = 0;
                } else if (str.equals("CAPT")) {
                    i10 = 64;
                } else if (str.equals("DESC")) {
                    i10 = 1024;
                } else {
                    i10 = 0;
                }
                bVar.Q("application/mp4").m0(i10);
            } else {
                bVar.Q("application/mp4");
            }
            this.f47980e = bVar.a0(xmlPullParser.getAttributeValue(null, "Index")).c0((String) c("Name")).o0(strR).M(k(xmlPullParser, "Bitrate")).e0((String) c("Language")).K();
        }
    }

    /* JADX INFO: compiled from: SsManifestParser.java */
    private static class e extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<w1.a.b> f47981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47982f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f47983g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f47984h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f47985i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f47986j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f47987k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f47988l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private p341w1.a.C0562a f47989m;

        public e(a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
            this.f47987k = -1;
            this.f47989m = null;
            this.f47981e = new LinkedList();
        }

        @Override // w1.b.a
        public void a(Object obj) {
            if (obj instanceof w1.a.b) {
                this.f47981e.add((w1.a.b) obj);
            } else if (obj instanceof p341w1.a.C0562a) {
                C1774a.h(this.f47989m == null);
                this.f47989m = (p341w1.a.C0562a) obj;
            }
        }

        @Override // w1.b.a
        public Object b() {
            int size = this.f47981e.size();
            w1.a.b[] bVarArr = new w1.a.b[size];
            this.f47981e.toArray(bVarArr);
            if (this.f47989m != null) {
                p341w1.a.C0562a c0562a = this.f47989m;
                C1271o c1271o = new C1271o(new C1271o.b(c0562a.f47953a, "video/mp4", c0562a.f47954b));
                for (int i10 = 0; i10 < size; i10++) {
                    w1.a.b bVar = bVarArr[i10];
                    int i11 = bVar.f47956a;
                    if (i11 == 2 || i11 == 1) {
                        C1276u[] c1276uArr = bVar.f47965j;
                        for (int i12 = 0; i12 < c1276uArr.length; i12++) {
                            c1276uArr[i12] = c1276uArr[i12].a().U(c1271o).K();
                        }
                    }
                }
            }
            return new p341w1.a(this.f47982f, this.f47983g, this.f47984h, this.f47985i, this.f47986j, this.f47987k, this.f47988l, this.f47989m, bVarArr);
        }

        @Override // w1.b.a
        public void n(XmlPullParser xmlPullParser) {
            this.f47982f = k(xmlPullParser, "MajorVersion");
            this.f47983g = k(xmlPullParser, "MinorVersion");
            this.f47984h = j(xmlPullParser, "TimeScale", 10000000L);
            this.f47985i = l(xmlPullParser, "Duration");
            this.f47986j = j(xmlPullParser, "DVRWindowLength", 0L);
            this.f47987k = i(xmlPullParser, "LookaheadCount", -1);
            this.f47988l = g(xmlPullParser, "IsLive", false);
            p("TimeScale", Long.valueOf(this.f47984h));
        }
    }

    /* JADX INFO: compiled from: SsManifestParser.java */
    private static class f extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f47990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<C1276u> f47991f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f47992g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f47993h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f47994i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f47995j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f47996k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f47997l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f47998m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f47999n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f48000o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f48001p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ArrayList<Long> f48002q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f48003r;

        public f(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f47990e = str;
            this.f47991f = new LinkedList();
        }

        private void q(XmlPullParser xmlPullParser) throws J {
            int iS = s(xmlPullParser);
            this.f47992g = iS;
            p("Type", Integer.valueOf(iS));
            if (this.f47992g == 3) {
                this.f47993h = m(xmlPullParser, "Subtype");
            } else {
                this.f47993h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            p("Subtype", this.f47993h);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Name");
            this.f47995j = attributeValue;
            p("Name", attributeValue);
            this.f47996k = m(xmlPullParser, "Url");
            this.f47997l = i(xmlPullParser, "MaxWidth", -1);
            this.f47998m = i(xmlPullParser, "MaxHeight", -1);
            this.f47999n = i(xmlPullParser, "DisplayWidth", -1);
            this.f48000o = i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
            this.f48001p = attributeValue2;
            p("Language", attributeValue2);
            long jI = i(xmlPullParser, "TimeScale", -1);
            this.f47994i = jI;
            if (jI == -1) {
                this.f47994i = ((Long) c("TimeScale")).longValue();
            }
            this.f48002q = new ArrayList<>();
        }

        private void r(XmlPullParser xmlPullParser) throws J {
            int size = this.f48002q.size();
            long j10 = j(xmlPullParser, "t", -9223372036854775807L);
            int i10 = 1;
            if (j10 == -9223372036854775807L) {
                if (size == 0) {
                    j10 = 0;
                } else {
                    if (this.f48003r == -1) {
                        throw J.c("Unable to infer start time", null);
                    }
                    j10 = this.f48003r + this.f48002q.get(size - 1).longValue();
                }
            }
            this.f48002q.add(Long.valueOf(j10));
            this.f48003r = j(xmlPullParser, "d", -9223372036854775807L);
            long j11 = j(xmlPullParser, "r", 1L);
            if (j11 > 1 && this.f48003r == -9223372036854775807L) {
                throw J.c("Repeated chunk with unspecified duration", null);
            }
            while (true) {
                long j12 = i10;
                if (j12 >= j11) {
                    return;
                }
                this.f48002q.add(Long.valueOf((this.f48003r * j12) + j10));
                i10++;
            }
        }

        private int s(XmlPullParser xmlPullParser) throws J {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new C0563b("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if ("video".equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            throw J.c("Invalid key value[" + attributeValue + "]", null);
        }

        @Override // w1.b.a
        public void a(Object obj) {
            if (obj instanceof C1276u) {
                this.f47991f.add((C1276u) obj);
            }
        }

        @Override // w1.b.a
        public Object b() {
            C1276u[] c1276uArr = new C1276u[this.f47991f.size()];
            this.f47991f.toArray(c1276uArr);
            return new w1.a.b(this.f47990e, this.f47996k, this.f47992g, this.f47993h, this.f47994i, this.f47995j, this.f47997l, this.f47998m, this.f47999n, this.f48000o, this.f48001p, c1276uArr, this.f48002q, this.f48003r);
        }

        @Override // w1.b.a
        public boolean d(String str) {
            return "c".equals(str);
        }

        @Override // w1.b.a
        public void n(XmlPullParser xmlPullParser) throws J {
            if ("c".equals(xmlPullParser.getName())) {
                r(xmlPullParser);
            } else {
                q(xmlPullParser);
            }
        }
    }

    public b() {
        try {
            this.f47972a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    @Override // C1.n.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p341w1.a a(Uri uri, InputStream inputStream) throws J {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f47972a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (p341w1.a) new e(null, uri.toString()).f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e10) {
            throw J.c(null, e10);
        }
    }

    /* JADX INFO: compiled from: SsManifestParser.java */
    private static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f47973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f47974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f47975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<Pair<String, Object>> f47976d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.f47975c = aVar;
            this.f47973a = str;
            this.f47974b = str2;
        }

        private a e(a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new d(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new c(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new f(aVar, str2);
            }
            return null;
        }

        protected abstract Object b();

        protected final Object c(String str) {
            for (int i10 = 0; i10 < this.f47976d.size(); i10++) {
                Pair<String, Object> pair = this.f47976d.get(i10);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            a aVar = this.f47975c;
            if (aVar == null) {
                return null;
            }
            return aVar.c(str);
        }

        protected boolean d(String str) {
            return false;
        }

        public final Object f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f47974b.equals(name)) {
                        n(xmlPullParser);
                        z10 = true;
                    } else if (z10) {
                        if (i10 > 0) {
                            i10++;
                        } else if (d(name)) {
                            n(xmlPullParser);
                        } else {
                            a aVarE = e(this, name, this.f47973a);
                            if (aVarE == null) {
                                i10 = 1;
                            } else {
                                a(aVarE.f(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z10 && i10 == 0) {
                        o(xmlPullParser);
                    }
                } else if (!z10) {
                    continue;
                } else if (i10 > 0) {
                    i10--;
                } else {
                    String name2 = xmlPullParser.getName();
                    h(xmlPullParser);
                    if (!d(name2)) {
                        return b();
                    }
                }
                xmlPullParser.next();
            }
        }

        protected final boolean g(XmlPullParser xmlPullParser, String str, boolean z10) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z10;
        }

        protected final int i(XmlPullParser xmlPullParser, String str, int i10) throws J {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i10;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e10) {
                throw J.c(null, e10);
            }
        }

        protected final long j(XmlPullParser xmlPullParser, String str, long j10) throws J {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j10;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e10) {
                throw J.c(null, e10);
            }
        }

        protected final int k(XmlPullParser xmlPullParser, String str) throws J {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0563b(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e10) {
                throw J.c(null, e10);
            }
        }

        protected final long l(XmlPullParser xmlPullParser, String str) throws J {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0563b(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e10) {
                throw J.c(null, e10);
            }
        }

        protected final String m(XmlPullParser xmlPullParser, String str) throws C0563b {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C0563b(str);
        }

        protected abstract void n(XmlPullParser xmlPullParser);

        protected final void p(String str, Object obj) {
            this.f47976d.add(Pair.create(str, obj));
        }

        protected void a(Object obj) {
        }

        protected void h(XmlPullParser xmlPullParser) {
        }

        protected void o(XmlPullParser xmlPullParser) {
        }
    }
}
