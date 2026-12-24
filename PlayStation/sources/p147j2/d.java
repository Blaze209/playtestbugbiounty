package p147j2;

import android.text.Layout;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p037c1.C1774a;
import p037c1.C1780g;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p037c1.U;
import p054d2.h;
import p054d2.j;
import p054d2.l;
import p054d2.r;

/* JADX INFO: compiled from: TtmlParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f37549b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f37550c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f37551d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f37552e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f37553f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f37554g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f37555h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f37556i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f37557a;

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f37558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37560c;

        a(float f10, int i10, int i11) {
            this.f37558a = f10;
            this.f37559b = i10;
            this.f37560c = i11;
        }
    }

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f37561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37562b;

        b(int i10, int i11) {
            this.f37561a = i10;
            this.f37562b = i11;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f37557a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    private static g d(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean e(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    private static Layout.Alignment f(String str) {
        String strE = S8.b.e(str);
        strE.hashCode();
        switch (strE) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static int g(XmlPullParser xmlPullParser, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i10;
        }
        Matcher matcher = f37555h.matcher(attributeValue);
        if (!matcher.matches()) {
            p037c1.r.i("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
        boolean z10 = true;
        try {
            int i11 = Integer.parseInt((String) C1774a.f(matcher.group(1)));
            int i12 = Integer.parseInt((String) C1774a.f(matcher.group(2)));
            if (i11 == 0 || i12 == 0) {
                z10 = false;
            }
            C1774a.b(z10, "Invalid cell resolution " + i11 + " " + i12);
            return i12;
        } catch (NumberFormatException unused) {
            p037c1.r.i("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
    }

    private static void h(String str, g gVar) throws l {
        Matcher matcher;
        String[] strArrC1 = S.C1(str, "\\s+");
        if (strArrC1.length == 1) {
            matcher = f37551d.matcher(str);
        } else {
            if (strArrC1.length != 2) {
                throw new l("Invalid number of entries for fontSize: " + strArrC1.length + ".");
            }
            matcher = f37551d.matcher(strArrC1[1]);
            p037c1.r.i("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new l("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) C1774a.f(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                gVar.z(3);
                break;
            case "em":
                gVar.z(2);
                break;
            case "px":
                gVar.z(1);
                break;
            default:
                throw new l("Invalid unit for fontSize: '" + str2 + "'.");
        }
        gVar.y(Float.parseFloat((String) C1774a.f(matcher.group(1))));
    }

    private static a i(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrC1 = S.C1(attributeValue2, " ");
            C1774a.b(strArrC1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f10 = Integer.parseInt(strArrC1[0]) / Integer.parseInt(strArrC1[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f37556i;
        int i11 = aVar.f37559b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aVar.f37560c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new a(i10 * f10, i11, i12);
    }

    private static Map<String, g> j(XmlPullParser xmlPullParser, Map<String, g> map, int i10, b bVar, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "style")) {
                String strA = U.a(xmlPullParser, "style");
                g gVarO = o(xmlPullParser, new g());
                if (strA != null) {
                    for (String str : p(strA)) {
                        gVarO.a(map.get(str));
                    }
                }
                String strG = gVarO.g();
                if (strG != null) {
                    map.put(strG, gVarO);
                }
            } else if (U.f(xmlPullParser, "region")) {
                e eVarM = m(xmlPullParser, i10, bVar);
                if (eVarM != null) {
                    map2.put(eVarM.f37563a, eVarM);
                }
            } else if (U.f(xmlPullParser, "metadata")) {
                k(xmlPullParser, map3);
            }
        } while (!U.d(xmlPullParser, "head"));
        return map;
    }

    private static void k(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "image") && (strA = U.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!U.d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:6:0x0039  */
    private static c l(XmlPullParser xmlPullParser, c cVar, Map<String, e> map, a aVar) throws l {
        long j10;
        long j11;
        int attributeCount = xmlPullParser.getAttributeCount();
        g gVarO = o(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jQ = -9223372036854775807L;
        long jQ2 = -9223372036854775807L;
        long jQ3 = -9223372036854775807L;
        String[] strArr = null;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jQ3 = q(attributeValue, aVar);
                    break;
                case "end":
                    jQ2 = q(attributeValue, aVar);
                    break;
                case "begin":
                    jQ = q(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrP = p(attributeValue);
                    if (strArrP.length > 0) {
                        strArr = strArrP;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (cVar != null) {
            long j12 = cVar.f37539d;
            j10 = -9223372036854775807L;
            if (j12 != -9223372036854775807L) {
                if (jQ != -9223372036854775807L) {
                    jQ += j12;
                }
                if (jQ2 != -9223372036854775807L) {
                    jQ2 += j12;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        long j13 = jQ;
        if (jQ2 != j10) {
            j11 = jQ2;
        } else if (jQ3 != j10) {
            j11 = j13 + jQ3;
        } else if (cVar != null) {
            long j14 = cVar.f37540e;
            if (j14 != j10) {
                j11 = j14;
            } else {
                j11 = jQ2;
            }
        } else {
            j11 = jQ2;
        }
        return c.c(xmlPullParser.getName(), j13, j11, gVarO, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b3  */
    private static e m(XmlPullParser xmlPullParser, int i10, b bVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i11;
        int i12;
        byte b10 = 0;
        int i13 = 1;
        String strA = U.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = U.a(xmlPullParser, "origin");
        if (strA2 == null) {
            p037c1.r.i("TtmlParser", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f37553f;
        Matcher matcher = pattern.matcher(strA2);
        Pattern pattern2 = f37554g;
        Matcher matcher2 = pattern2.matcher(strA2);
        if (matcher.matches()) {
            try {
                float f14 = Float.parseFloat((String) C1774a.f(matcher.group(1))) / 100.0f;
                f10 = Float.parseFloat((String) C1774a.f(matcher.group(2))) / 100.0f;
                f11 = f14;
            } catch (NumberFormatException unused) {
                p037c1.r.i("TtmlParser", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                p037c1.r.i("TtmlParser", "Ignoring region with unsupported origin: " + strA2);
                return null;
            }
            if (bVar == null) {
                p037c1.r.i("TtmlParser", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i14 = Integer.parseInt((String) C1774a.f(matcher2.group(1)));
                int i15 = Integer.parseInt((String) C1774a.f(matcher2.group(2)));
                f11 = i14 / bVar.f37561a;
                f10 = i15 / bVar.f37562b;
            } catch (NumberFormatException unused2) {
                p037c1.r.i("TtmlParser", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        }
        String strA3 = U.a(xmlPullParser, "extent");
        if (strA3 == null) {
            p037c1.r.i("TtmlParser", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strA3);
        Matcher matcher4 = pattern2.matcher(strA3);
        if (matcher3.matches()) {
            try {
                f12 = Float.parseFloat((String) C1774a.f(matcher3.group(1))) / 100.0f;
                f13 = Float.parseFloat((String) C1774a.f(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                p037c1.r.i("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                p037c1.r.i("TtmlParser", "Ignoring region with unsupported extent: " + strA2);
                return null;
            }
            if (bVar == null) {
                p037c1.r.i("TtmlParser", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i16 = Integer.parseInt((String) C1774a.f(matcher4.group(1)));
                int i17 = Integer.parseInt((String) C1774a.f(matcher4.group(2)));
                f12 = i16 / bVar.f37561a;
                f13 = i17 / bVar.f37562b;
            } catch (NumberFormatException unused4) {
                p037c1.r.i("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        }
        String strA4 = U.a(xmlPullParser, "displayAlign");
        if (strA4 != null) {
            String strE = S8.b.e(strA4);
            strE.hashCode();
            if (strE.equals("center")) {
                f10 += f13 / 2.0f;
                i11 = 1;
            } else if (strE.equals("after")) {
                f10 += f13;
                i11 = 2;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        float f15 = f10;
        float f16 = 1.0f / i10;
        String strA5 = U.a(xmlPullParser, "writingMode");
        if (strA5 != null) {
            String strE2 = S8.b.e(strA5);
            strE2.hashCode();
            switch (strE2.hashCode()) {
                case 3694:
                    if (!strE2.equals("tb")) {
                        b10 = -1;
                    }
                    break;
                case 3553396:
                    b10 = !strE2.equals("tblr") ? (byte) -1 : (byte) 1;
                    break;
                case 3553576:
                    b10 = !strE2.equals("tbrl") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    i12 = 2;
                    break;
                default:
                    i13 = Integer.MIN_VALUE;
                case 2:
                    i12 = i13;
                    break;
            }
        } else {
            i13 = Integer.MIN_VALUE;
            i12 = i13;
        }
        return new e(strA, f11, f15, 0, i11, f12, f13, 1, f16, i12);
    }

    private static float n(String str) {
        Matcher matcher = f37552e.matcher(str);
        if (!matcher.matches()) {
            p037c1.r.i("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C1774a.f(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            p037c1.r.j("TtmlParser", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    private static g o(XmlPullParser xmlPullParser, g gVar) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    gVar = d(gVar).B("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    gVar = d(gVar).x(attributeValue);
                    break;
                case "textAlign":
                    gVar = d(gVar).H(f(attributeValue));
                    break;
                case "textDecoration":
                    String strE = S8.b.e(attributeValue);
                    strE.hashCode();
                    switch (strE) {
                        case "nounderline":
                            gVar = d(gVar).K(false);
                            break;
                        case "underline":
                            gVar = d(gVar).K(true);
                            break;
                        case "nolinethrough":
                            gVar = d(gVar).C(false);
                            break;
                        case "linethrough":
                            gVar = d(gVar).C(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    gVar = d(gVar).v("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        gVar = d(gVar).A(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strE2 = S8.b.e(attributeValue);
                    strE2.hashCode();
                    switch (strE2) {
                        case "baseContainer":
                        case "base":
                            gVar = d(gVar).F(2);
                            break;
                        case "container":
                            gVar = d(gVar).F(1);
                            break;
                        case "delimiter":
                            gVar = d(gVar).F(4);
                            break;
                        case "textContainer":
                        case "text":
                            gVar = d(gVar).F(3);
                            break;
                    }
                    break;
                case "color":
                    gVar = d(gVar);
                    try {
                        gVar.w(C1780g.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        p037c1.r.i("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    gVar = d(gVar).G(n(attributeValue));
                    break;
                case "textCombine":
                    String strE3 = S8.b.e(attributeValue);
                    strE3.hashCode();
                    if (!strE3.equals("all")) {
                        if (strE3.equals("none")) {
                            gVar = d(gVar).I(false);
                        }
                        break;
                    } else {
                        gVar = d(gVar).I(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        gVar = d(gVar);
                        h(attributeValue, gVar);
                        break;
                    } catch (l unused2) {
                        p037c1.r.i("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    gVar = d(gVar).J(p147j2.b.a(attributeValue));
                    break;
                case "rubyPosition":
                    String strE4 = S8.b.e(attributeValue);
                    strE4.hashCode();
                    if (!strE4.equals("before")) {
                        if (strE4.equals("after")) {
                            gVar = d(gVar).E(2);
                        }
                        break;
                    } else {
                        gVar = d(gVar).E(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    gVar = d(gVar);
                    try {
                        gVar.u(C1780g.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        p037c1.r.i("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    gVar = d(gVar).D(f(attributeValue));
                    break;
            }
        }
        return gVar;
    }

    private static String[] p(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : S.C1(strTrim, "\\s+");
    }

    private static long q(String str, a aVar) throws l {
        double d10;
        double d11;
        byte b10 = 4;
        Matcher matcher = f37549b.matcher(str);
        if (matcher.matches()) {
            double d12 = (Long.parseLong((String) C1774a.f(matcher.group(1))) * 3600) + (Long.parseLong((String) C1774a.f(matcher.group(2))) * 60) + Long.parseLong((String) C1774a.f(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d13 = d12 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d14 = d13 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.f37558a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d14 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.f37559b)) / ((double) aVar.f37558a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f37550c.matcher(str);
        if (!matcher2.matches()) {
            throw new l("Malformed time expression: " + str);
        }
        double d15 = Double.parseDouble((String) C1774a.f(matcher2.group(1)));
        String str2 = (String) C1774a.f(matcher2.group(2));
        str2.hashCode();
        switch (str2.hashCode()) {
            case 102:
                b10 = !str2.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b10 = !str2.equals("h") ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b10 = !str2.equals("m") ? (byte) -1 : (byte) 2;
                break;
            case 116:
                b10 = !str2.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                d10 = aVar.f37558a;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 1:
                d11 = 3600.0d;
                break;
            case 2:
                d11 = 60.0d;
                break;
            case 3:
                d10 = aVar.f37560c;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 4:
                d10 = 1000.0d;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            default:
                return (long) (d15 * 1000000.0d);
        }
        d15 *= d11;
        return (long) (d15 * 1000000.0d);
    }

    private static b r(XmlPullParser xmlPullParser) {
        String strA = U.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f37554g.matcher(strA);
        if (!matcher.matches()) {
            p037c1.r.i("TtmlParser", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) C1774a.f(matcher.group(1))), Integer.parseInt((String) C1774a.f(matcher.group(2))));
        } catch (NumberFormatException unused) {
            p037c1.r.i("TtmlParser", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    @Override // p054d2.r
    public j a(byte[] bArr, int i10, int i11) {
        char c10;
        a aVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f37557a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            b bVarR = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            a aVarI = f37556i;
            h hVar = null;
            int i12 = 0;
            int iG = 15;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarI = i(xmlPullParserNewPullParser);
                            c10 = 15;
                            iG = g(xmlPullParserNewPullParser, 15);
                            bVarR = r(xmlPullParserNewPullParser);
                        } else {
                            c10 = 15;
                        }
                        b bVar = bVarR;
                        a aVar2 = aVarI;
                        int i13 = iG;
                        if (e(name)) {
                            if ("head".equals(name)) {
                                aVar = aVar2;
                                j(xmlPullParserNewPullParser, map, i13, bVar, map2, map3);
                            } else {
                                aVar = aVar2;
                                try {
                                    c cVarL = l(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarL);
                                    if (cVar != null) {
                                        cVar.a(cVarL);
                                    }
                                } catch (l e10) {
                                    p037c1.r.j("TtmlParser", "Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            aVarI = aVar;
                            bVarR = bVar;
                            iG = i13;
                        } else {
                            p037c1.r.g("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i12++;
                            aVarI = aVar2;
                            bVarR = bVar;
                            iG = i13;
                        }
                    } else if (eventType == 4) {
                        ((c) C1774a.f(cVar)).a(c.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((c) C1774a.f((c) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (j) C1774a.f(hVar);
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<p054d2.d> interfaceC1782i) {
        h.c(a(bArr, i10, i11), bVar, interfaceC1782i);
    }

    @Override // p054d2.r
    public int c() {
        return 1;
    }
}
