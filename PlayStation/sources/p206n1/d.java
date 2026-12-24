package p206n1;

import C1.n;
import S8.b;
import T8.AbstractC1093y;
import T8.G;
import Z0.C1265i;
import Z0.C1271o;
import Z0.C1276u;
import Z0.C1281z;
import Z0.I;
import Z0.J;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p005a2.o;
import p037c1.C1774a;
import p037c1.K;
import p037c1.S;
import p037c1.U;
import p037c1.r;

/* JADX INFO: compiled from: DashManifestParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends DefaultHandler implements n.a<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f40527b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f40528c = Pattern.compile("CC([1-4])=.*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f40529d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f40530e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f40531a;

    /* JADX INFO: compiled from: DashManifestParser.java */
    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1276u f40532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC1093y<b> f40533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k f40534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f40535d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList<C1271o.b> f40536e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList<e> f40537f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f40538g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List<e> f40539h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final List<e> f40540i;

        public a(C1276u c1276u, List<b> list, k kVar, String str, ArrayList<C1271o.b> arrayList, ArrayList<e> arrayList2, List<e> list2, List<e> list3, long j10) {
            this.f40532a = c1276u;
            this.f40533b = AbstractC1093y.v(list);
            this.f40534c = kVar;
            this.f40535d = str;
            this.f40536e = arrayList;
            this.f40537f = arrayList2;
            this.f40539h = list2;
            this.f40540i = list3;
            this.f40538g = j10;
        }
    }

    public d() {
        try {
            this.f40531a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    protected static int D(List<e> list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f40541a) && (str = eVar.f40542b) != null) {
                Matcher matcher = f40528c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                r.i("MpdParser", "Unable to parse CEA-608 channel number from: " + eVar.f40542b);
            }
        }
        return -1;
    }

    protected static int E(List<e> list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f40541a) && (str = eVar.f40542b) != null) {
                Matcher matcher = f40529d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                r.i("MpdParser", "Unable to parse CEA-708 service block number from: " + eVar.f40542b);
            }
        }
        return -1;
    }

    protected static long H(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : S.j1(attributeValue);
    }

    protected static e I(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR1 = r0(xmlPullParser, "value", null);
        String strR2 = r0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!U.d(xmlPullParser, str));
        return new e(strR0, strR1, strR2);
    }

    protected static int J(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String strE = b.e(attributeValue);
        strE.hashCode();
        switch (strE) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f800":
                return 5;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    protected static int K(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU <= 0 || iU >= 33) {
            return -1;
        }
        return iU;
    }

    protected static int L(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long M(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : S.k1(attributeValue);
    }

    protected static String N(List<e> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            String str = eVar.f40541a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(eVar.f40542b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(eVar.f40542b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float R(XmlPullParser xmlPullParser, String str, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f10 : Float.parseFloat(attributeValue);
    }

    protected static float S(XmlPullParser xmlPullParser, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f10;
        }
        Matcher matcher = f40527b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f10;
        }
        int i10 = Integer.parseInt(matcher.group(1));
        String strGroup = matcher.group(2);
        return !TextUtils.isEmpty(strGroup) ? i10 / Integer.parseInt(strGroup) : i10;
    }

    protected static int U(XmlPullParser xmlPullParser, String str, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i10 : Integer.parseInt(attributeValue);
    }

    protected static long W(List<e> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            if (b.a("http://dashif.org/guidelines/last-segment-number", eVar.f40541a)) {
                return Long.parseLong(eVar.f40542b);
            }
        }
        return -1L;
    }

    protected static long X(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Long.parseLong(attributeValue);
    }

    protected static int Z(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU < 0) {
            return -1;
        }
        int[] iArr = f40530e;
        if (iU < iArr.length) {
            return iArr[iU];
        }
        return -1;
    }

    private long b(List<k.d> list, long j10, long j11, int i10, long j12) {
        int iO = i10 >= 0 ? i10 + 1 : (int) S.o(j12 - j10, j11);
        for (int i11 = 0; i11 < iO; i11++) {
            list.add(m(j10, j11));
            j10 += j11;
        }
        return j10;
    }

    private static int p(int i10, int i11) {
        if (i10 == -1) {
            return i11;
        }
        if (i11 == -1) {
            return i10;
        }
        C1774a.h(i10 == i11);
        return i10;
    }

    private static String q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        C1774a.h(str.equals(str2));
        return str;
    }

    private static void r(ArrayList<C1271o.b> arrayList) {
        String str;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                str = null;
                break;
            }
            C1271o.b bVar = arrayList.get(i10);
            if (C1265i.f12218c.equals(bVar.f12271u) && (str = bVar.f12272v) != null) {
                arrayList.remove(i10);
                break;
            }
            i10++;
        }
        if (str == null) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C1271o.b bVar2 = arrayList.get(i11);
            if (C1265i.f12217b.equals(bVar2.f12271u) && bVar2.f12272v == null) {
                arrayList.set(i11, new C1271o.b(C1265i.f12218c, str, bVar2.f12273w, bVar2.f12274x));
            }
        }
    }

    protected static String r0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static void s(ArrayList<C1271o.b> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1271o.b bVar = arrayList.get(size);
            if (!bVar.c()) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (arrayList.get(i10).a(bVar)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    protected static String s0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                w(xmlPullParser);
            }
        } while (!U.d(xmlPullParser, str));
        return text;
    }

    private static long t(long j10, long j11) {
        if (j11 != -9223372036854775807L) {
            j10 = j11;
        }
        if (j10 == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j10;
    }

    private static String u(String str, String str2) {
        if (I.o(str)) {
            return I.c(str2);
        }
        if (I.s(str)) {
            return I.n(str2);
        }
        if (I.r(str) || I.p(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String strG = I.g(str2);
        return "text/vtt".equals(strG) ? "application/x-mp4-vtt" : strG;
    }

    private boolean v(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    public static void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (U.e(xmlPullParser)) {
            int i10 = 1;
            while (i10 != 0) {
                xmlPullParser.next();
                if (U.e(xmlPullParser)) {
                    i10++;
                } else if (U.c(xmlPullParser)) {
                    i10--;
                }
            }
        }
    }

    protected int A(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strR0 = r0(xmlPullParser, "schemeIdUri", null);
        strR0.hashCode();
        int iK = -1;
        switch (strR0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iK = K(xmlPullParser);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iK = U(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iK = J(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iK = Z(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iK = L(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!U.d(xmlPullParser, "AudioChannelConfiguration"));
        return iK;
    }

    protected long B(XmlPullParser xmlPullParser, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j10;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List<b> C(XmlPullParser xmlPullParser, List<b> list, boolean z10) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : z10 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i11 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strS0 = s0(xmlPullParser, "BaseURL");
        if (K.c(strS0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strS0;
            }
            return G.j(new b(strS0, attributeValue3, i10, i11));
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            b bVar = list.get(i12);
            String strE = K.e(bVar.f40510a, strS0);
            String str = attributeValue3 == null ? strE : attributeValue3;
            if (z10) {
                i10 = bVar.f40512c;
                i11 = bVar.f40513d;
                str = bVar.f40511b;
            }
            arrayList.add(new b(strE, str, i10, i11));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    protected Pair<String, C1271o.b> F(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        UUID uuid;
        String attributeValue;
        String str;
        String text;
        ?? A10;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            String strE = b.e(attributeValue2);
            strE.hashCode();
            switch (strE) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = C1265i.f12218c;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = C1265i.f12220e;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = C1265i.f12219d;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strB = U.b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strB) && !"00000000-0000-0000-0000-000000000000".equals(strB)) {
                        String[] strArrSplit = strB.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                            uuidArr[i10] = UUID.fromString(strArrSplit[i10]);
                        }
                        uuid = C1265i.f12217b;
                        byte[] bArrB = o.b(uuid, uuidArr, null);
                        text = null;
                        A10 = bArrB;
                        break;
                    } else {
                        r.i("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        str = null;
                        text = str;
                        A10 = str;
                        break;
                    }
                    break;
                default:
                    uuid = null;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
            }
        } else {
            uuid = null;
            attributeValue = null;
            str = attributeValue;
            text = str;
            A10 = str;
        }
        do {
            xmlPullParser.next();
            if ((U.f(xmlPullParser, "clearkey:Laurl") || U.f(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                A10 = A10;
                text = xmlPullParser.getText();
            } else if (U.f(xmlPullParser, "ms:laurl")) {
                A10 = A10;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (A10 == 0 && U.g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidF = o.f(bArrDecode);
                if (uuidF == null) {
                    r.i("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidF;
                    A10 = 0;
                    text = text;
                } else {
                    A10 = bArrDecode;
                    uuid = uuidF;
                    text = text;
                }
            } else if (A10 == 0) {
                UUID uuid2 = C1265i.f12220e;
                if (uuid2.equals(uuid) && U.f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    A10 = o.a(uuid2, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    w(xmlPullParser);
                    A10 = A10;
                    text = text;
                }
            } else {
                w(xmlPullParser);
                A10 = A10;
                text = text;
            }
        } while (!U.d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new C1271o.b(uuid, text, "video/mp4", A10) : null);
    }

    protected int G(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair<Long, R1.a> O(XmlPullParser xmlPullParser, String str, String str2, long j10, long j11, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "id", 0L);
        long jX2 = X(xmlPullParser, "duration", -9223372036854775807L);
        long jX3 = X(xmlPullParser, "presentationTime", 0L);
        long jR1 = S.r1(jX2, 1000L, j10);
        long jR2 = S.r1(jX3 - j11, 1000000L, j10);
        String strR0 = r0(xmlPullParser, "messageData", null);
        byte[] bArrP = P(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jR2);
        if (strR0 != null) {
            bArrP = S.C0(strR0);
        }
        return Pair.create(lValueOf, d(str, str2, jX, jR1, bArrP));
    }

    protected byte[] P(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, S8.d.f7951c.name());
        xmlPullParser.nextToken();
        while (!U.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i10), xmlPullParser.getAttributeName(i10), xmlPullParser.getAttributeValue(i10));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected f Q(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        ArrayList arrayList;
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR1 = r0(xmlPullParser, "value", "");
        long jX = X(xmlPullParser, "timescale", 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList2 = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "Event")) {
                byteArrayOutputStream = byteArrayOutputStream2;
                long j10 = jX2;
                arrayList = arrayList2;
                arrayList.add(O(xmlPullParser, strR0, strR1, jX, j10, byteArrayOutputStream));
            } else {
                byteArrayOutputStream = byteArrayOutputStream2;
                arrayList = arrayList2;
                w(xmlPullParser);
            }
            if (U.d(xmlPullParser, "EventStream")) {
                break;
            }
            arrayList2 = arrayList;
            byteArrayOutputStream2 = byteArrayOutputStream;
            jX2 = jX2;
        }
        long[] jArr = new long[arrayList.size()];
        R1.a[] aVarArr = new R1.a[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            jArr[i10] = ((Long) pair.first).longValue();
            aVarArr[i10] = (R1.a) pair.second;
        }
        return e(strR0, strR1, jX, jArr, aVarArr);
    }

    protected i T(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "sourceURL", "range");
    }

    protected C1281z V(XmlPullParser xmlPullParser) {
        return new C1281z(xmlPullParser.getAttributeValue(null, "lang"), s0(xmlPullParser, "Label"));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6 A[LOOP:0: B:24:0x00a2->B:81:0x01e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a2 A[SYNTHETIC] */
    protected c Y(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        long j10;
        boolean z10;
        long j11;
        Throwable th;
        ArrayList arrayList;
        boolean z11;
        long j12;
        d dVar = this;
        boolean zV = dVar.v(dVar.b0(xmlPullParser, "profiles", new String[0]));
        long j13 = -9223372036854775807L;
        long jH = H(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long jM = M(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jM2 = M(xmlPullParser, "minBufferTime", -9223372036854775807L);
        Throwable th2 = null;
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jM3 = zEquals ? M(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jM4 = zEquals ? M(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jM5 = zEquals ? M(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long jH2 = H(xmlPullParser, "publishTime", -9223372036854775807L);
        long jB = zEquals ? 0L : -9223372036854775807L;
        boolean z12 = true;
        ArrayList arrayListJ = G.j(new b(uri.toString(), uri.toString(), zV ? 1 : Integer.MIN_VALUE, 1));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long j14 = zEquals ? -9223372036854775807L : 0L;
        h hVarC0 = null;
        o oVarW0 = null;
        Uri uriF = null;
        l lVarQ0 = null;
        boolean z13 = false;
        boolean z14 = false;
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "BaseURL")) {
                if (!z14) {
                    jB = dVar.B(xmlPullParser, jB);
                    z14 = z12;
                }
                arrayList3.addAll(dVar.C(xmlPullParser, arrayListJ, zV));
            } else if (U.f(xmlPullParser, "ProgramInformation")) {
                hVarC0 = c0(xmlPullParser);
            } else if (U.f(xmlPullParser, "UTCTiming")) {
                oVarW0 = w0(xmlPullParser);
            } else if (U.f(xmlPullParser, "Location")) {
                uriF = K.f(uri.toString(), xmlPullParser.nextText());
            } else {
                if (U.f(xmlPullParser, "ServiceDescription")) {
                    lVarQ0 = q0(xmlPullParser);
                } else {
                    if (!U.f(xmlPullParser, "Period") || z13) {
                        j10 = jB;
                        z10 = z12;
                        j11 = j13;
                        th = th2;
                        arrayList = arrayList2;
                        w(xmlPullParser);
                    } else {
                        j10 = jB;
                        arrayList = arrayList2;
                        z10 = z12;
                        j11 = j13;
                        th = th2;
                        Pair<g, Long> pairA0 = a0(xmlPullParser, !arrayList3.isEmpty() ? arrayList3 : arrayListJ, j14, j10, jH, jM4, zV);
                        g gVar = (g) pairA0.first;
                        if (gVar.f40550b != j11) {
                            long jLongValue = ((Long) pairA0.second).longValue();
                            long j15 = jLongValue == j11 ? j11 : gVar.f40550b + jLongValue;
                            arrayList.add(gVar);
                            j14 = j15;
                            z11 = z13;
                        } else {
                            if (!zEquals) {
                                throw J.c("Unable to determine start of period " + arrayList.size(), th);
                            }
                            arrayList = arrayList;
                            z11 = z10;
                        }
                        z13 = z11;
                    }
                    jB = j10;
                }
                if (U.d(xmlPullParser, "MPD")) {
                    if (jM != j11) {
                        j12 = jM;
                    } else if (j14 != j11) {
                        j12 = j14;
                    } else {
                        if (!zEquals) {
                            throw J.c("Unable to determine duration of static manifest.", th);
                        }
                        j12 = jM;
                    }
                    if (arrayList.isEmpty()) {
                        throw J.c("No periods found.", th);
                    }
                    return g(jH, j12, jM2, zEquals, jM3, jM4, jM5, jH2, hVarC0, oVarW0, lVarQ0, uriF, arrayList);
                }
                arrayList2 = arrayList;
                th2 = th;
                arrayList3 = arrayList3;
                z12 = z10;
                arrayListJ = arrayListJ;
                j13 = j11;
                dVar = this;
            }
            arrayList3 = arrayList3;
            arrayListJ = arrayListJ;
            z10 = z12;
            j11 = j13;
            th = th2;
            arrayList = arrayList2;
            if (U.d(xmlPullParser, "MPD")) {
                if (jM != j11) {
                    j12 = jM;
                } else if (j14 != j11) {
                    j12 = j14;
                } else {
                    if (!zEquals) {
                        throw J.c("Unable to determine duration of static manifest.", th);
                    }
                    j12 = jM;
                }
                if (arrayList.isEmpty()) {
                    return g(jH, j12, jM2, zEquals, jM3, jM4, jM5, jH2, hVarC0, oVarW0, lVarQ0, uriF, arrayList);
                }
                throw J.c("No periods found.", th);
            }
            arrayList2 = arrayList;
            th2 = th;
            arrayList3 = arrayList3;
            z12 = z10;
            arrayListJ = arrayListJ;
            j13 = j11;
            dVar = this;
        }
    }

    protected Pair<g, Long> a0(XmlPullParser xmlPullParser, List<b> list, long j10, long j11, long j12, long j13, boolean z10) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        List<p206n1.a> list2;
        List<f> list3;
        Object obj;
        long j14;
        k kVarL0;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jM = M(xmlPullParser2, "start", j10);
        long j15 = -9223372036854775807L;
        long j16 = j12 != -9223372036854775807L ? j12 + jM : -9223372036854775807L;
        long jM2 = M(xmlPullParser2, "duration", -9223372036854775807L);
        List<p206n1.a> arrayList2 = new ArrayList<>();
        List<f> arrayList3 = new ArrayList<>();
        ArrayList arrayList4 = new ArrayList();
        long jB = j11;
        boolean z11 = false;
        long j17 = -9223372036854775807L;
        k kVarJ0 = null;
        e eVarI = null;
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jB = B(xmlPullParser2, jB);
                    z11 = true;
                }
                arrayList4.addAll(C(xmlPullParser2, list, z10));
                list3 = arrayList3;
                arrayList = arrayList4;
                j14 = j15;
                obj = obj2;
                list2 = arrayList2;
            } else {
                if (U.f(xmlPullParser2, "AdaptationSet")) {
                    jB = jB;
                    arrayList = arrayList4;
                    list2 = arrayList2;
                    list2.add(y(xmlPullParser, !arrayList4.isEmpty() ? arrayList4 : list, kVarJ0, jM2, jB, j17, j16, j13, z10));
                    xmlPullParser2 = xmlPullParser;
                    list3 = arrayList3;
                } else {
                    jB = jB;
                    List<f> list4 = arrayList3;
                    arrayList = arrayList4;
                    list2 = arrayList2;
                    xmlPullParser2 = xmlPullParser;
                    if (U.f(xmlPullParser2, "EventStream")) {
                        list4.add(Q(xmlPullParser));
                        list3 = list4;
                    } else if (U.f(xmlPullParser2, "SegmentBase")) {
                        list3 = list4;
                        kVarJ0 = j0(xmlPullParser2, null);
                        obj = null;
                        jB = jB;
                        j14 = -9223372036854775807L;
                    } else {
                        list3 = list4;
                        if (U.f(xmlPullParser2, "SegmentList")) {
                            long jB2 = B(xmlPullParser2, -9223372036854775807L);
                            obj = null;
                            kVarL0 = k0(xmlPullParser, null, j16, jM2, jB, jB2, j13);
                            j17 = jB2;
                            j14 = -9223372036854775807L;
                        } else {
                            obj = null;
                            if (U.f(xmlPullParser2, "SegmentTemplate")) {
                                long jB3 = B(xmlPullParser2, -9223372036854775807L);
                                j14 = -9223372036854775807L;
                                kVarL0 = l0(xmlPullParser, null, AbstractC1093y.z(), j16, jM2, jB, jB3, j13);
                                j17 = jB3;
                            } else {
                                j14 = -9223372036854775807L;
                                if (U.f(xmlPullParser2, "AssetIdentifier")) {
                                    eVarI = I(xmlPullParser2, "AssetIdentifier");
                                } else {
                                    w(xmlPullParser);
                                }
                                jB = jB;
                            }
                        }
                        kVarJ0 = kVarL0;
                    }
                }
                obj = null;
                j14 = -9223372036854775807L;
                jB = jB;
            }
            if (U.d(xmlPullParser2, "Period")) {
                return Pair.create(h(attributeValue, jM, list2, list3, eVarI), Long.valueOf(jM2));
            }
            arrayList2 = list2;
            arrayList4 = arrayList;
            obj2 = obj;
            arrayList3 = list3;
            j15 = j14;
        }
    }

    protected String[] b0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    protected p206n1.a c(long j10, int i10, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        return new p206n1.a(j10, i10, list, list2, list3, list4);
    }

    protected h c0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strR0 = r0(xmlPullParser, "moreInformationURL", null);
        String strR1 = r0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (U.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (U.f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                w(xmlPullParser);
            }
            String str = strNextText3;
            if (U.d(xmlPullParser, "ProgramInformation")) {
                return new h(strNextText, strNextText2, str, strR0, strR1);
            }
            strNextText3 = str;
        }
    }

    protected R1.a d(String str, String str2, long j10, long j11, byte[] bArr) {
        return new R1.a(str, str2, j11, j10, bArr);
    }

    protected i d0(XmlPullParser xmlPullParser, String str, String str2) {
        long j10;
        long j11;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j10 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j11 = (Long.parseLong(strArrSplit[1]) - j10) + 1;
            }
            return i(attributeValue, j10, j11);
        }
        j10 = 0;
        j11 = -1;
        return i(attributeValue, j10, j11);
    }

    protected f e(String str, String str2, long j10, long[] jArr, R1.a[] aVarArr) {
        return new f(str, str2, j10, jArr, aVarArr);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01ee A[LOOP:0: B:3:0x006a->B:57:0x01ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0198 A[EDGE_INSN: B:58:0x0198->B:47:0x0198 BREAK  A[LOOP:0: B:3:0x006a->B:57:0x01ee], SYNTHETIC] */
    protected a e0(XmlPullParser xmlPullParser, List<b> list, String str, String str2, int i10, int i11, float f10, int i12, int i13, String str3, List<e> list2, List<e> list3, List<e> list4, List<e> list5, k kVar, long j10, long j11, long j12, long j13, long j14, boolean z10) throws XmlPullParserException, IOException {
        long j15;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long jB;
        ArrayList arrayList6;
        k eVar;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int iU = U(xmlPullParser, "bandwidth", -1);
        String strR0 = r0(xmlPullParser, "mimeType", str);
        String strR1 = r0(xmlPullParser, "codecs", str2);
        int iU2 = U(xmlPullParser, Snapshot.WIDTH, i10);
        int iU3 = U(xmlPullParser, Snapshot.HEIGHT, i11);
        float fS = S(xmlPullParser, f10);
        int iU4 = U(xmlPullParser, "audioSamplingRate", i13);
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList(list4);
        ArrayList arrayList13 = new ArrayList(list5);
        int iA = i12;
        long jB2 = j12;
        boolean z11 = false;
        String str4 = null;
        k kVarL0 = kVar;
        long j16 = j13;
        ArrayList arrayList14 = new ArrayList();
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "BaseURL")) {
                if (!z11) {
                    jB2 = B(xmlPullParser, jB2);
                    z11 = true;
                }
                arrayList14.addAll(C(xmlPullParser, list, z10));
            } else {
                if (U.f(xmlPullParser, "AudioChannelConfiguration")) {
                    eVar = kVarL0;
                    iA = A(xmlPullParser);
                    arrayList4 = arrayList11;
                    arrayList5 = arrayList13;
                    arrayList9 = arrayList14;
                } else if (U.f(xmlPullParser, "SegmentBase")) {
                    kVarL0 = j0(xmlPullParser, (k.e) kVarL0);
                } else {
                    if (U.f(xmlPullParser, "SegmentList")) {
                        jB = B(xmlPullParser, j16);
                        j15 = jB2;
                        arrayList8 = arrayList14;
                        arrayList = arrayList13;
                        arrayList2 = arrayList11;
                        arrayList3 = arrayList12;
                        kVarL0 = k0(xmlPullParser, (k.b) kVarL0, j10, j11, j15, jB, j14);
                    } else {
                        j15 = jB2;
                        ArrayList arrayList15 = arrayList14;
                        arrayList = arrayList13;
                        arrayList2 = arrayList11;
                        arrayList3 = arrayList12;
                        if (U.f(xmlPullParser, "SegmentTemplate")) {
                            jB = B(xmlPullParser, j16);
                            kVarL0 = l0(xmlPullParser, (k.c) kVarL0, list5, j10, j11, j15, jB, j14);
                            arrayList8 = arrayList15;
                        } else {
                            arrayList10 = arrayList10;
                            if (U.f(xmlPullParser, "ContentProtection")) {
                                Pair<String, C1271o.b> pairF = F(xmlPullParser);
                                Object obj = pairF.first;
                                if (obj != null) {
                                    str4 = (String) obj;
                                }
                                Object obj2 = pairF.second;
                                if (obj2 != null) {
                                    arrayList10.add((C1271o.b) obj2);
                                }
                                arrayList7 = arrayList15;
                                jB2 = j15;
                                arrayList5 = arrayList;
                                arrayList4 = arrayList2;
                                arrayList12 = arrayList3;
                                arrayList6 = arrayList7;
                            } else {
                                if (U.f(xmlPullParser, "InbandEventStream")) {
                                    arrayList4 = arrayList2;
                                    arrayList4.add(I(xmlPullParser, "InbandEventStream"));
                                    arrayList5 = arrayList;
                                    arrayList12 = arrayList3;
                                } else {
                                    arrayList4 = arrayList2;
                                    if (U.f(xmlPullParser, "EssentialProperty")) {
                                        arrayList12 = arrayList3;
                                        arrayList12.add(I(xmlPullParser, "EssentialProperty"));
                                        arrayList5 = arrayList;
                                    } else {
                                        arrayList12 = arrayList3;
                                        if (U.f(xmlPullParser, "SupplementalProperty")) {
                                            arrayList5 = arrayList;
                                            arrayList5.add(I(xmlPullParser, "SupplementalProperty"));
                                        } else {
                                            arrayList5 = arrayList;
                                            w(xmlPullParser);
                                        }
                                    }
                                }
                                iA = iA;
                                jB2 = j15;
                                arrayList6 = arrayList15;
                            }
                        }
                        eVar = kVarL0;
                        arrayList9 = arrayList6;
                    }
                    j16 = jB;
                    arrayList7 = arrayList8;
                    jB2 = j15;
                    arrayList5 = arrayList;
                    arrayList4 = arrayList2;
                    arrayList12 = arrayList3;
                    arrayList6 = arrayList7;
                    eVar = kVarL0;
                    arrayList9 = arrayList6;
                }
                if (U.d(xmlPullParser, "Representation")) {
                    break;
                }
                arrayList13 = arrayList5;
                arrayList11 = arrayList4;
                arrayList10 = arrayList10;
                kVarL0 = eVar;
                iA = iA;
                arrayList14 = arrayList9;
            }
            iA = iA;
            eVar = kVarL0;
            arrayList4 = arrayList11;
            arrayList5 = arrayList13;
            arrayList9 = arrayList14;
            if (U.d(xmlPullParser, "Representation")) {
                break;
                break;
            }
            arrayList13 = arrayList5;
            arrayList11 = arrayList4;
            arrayList10 = arrayList10;
            kVarL0 = eVar;
            iA = iA;
            arrayList14 = arrayList9;
        }
        List<e> list6 = arrayList5;
        List<e> list7 = arrayList12;
        ArrayList arrayList16 = arrayList4;
        C1276u c1276uF = f(attributeValue, strR0, iU2, iU3, fS, iA, iU4, iU, str3, list2, list3, strR1, list7, list6);
        if (eVar == null) {
            eVar = new k.e();
        }
        boolean zIsEmpty = arrayList9.isEmpty();
        List list8 = arrayList9;
        if (zIsEmpty) {
            list8 = list;
        }
        return new a(c1276uF, list8, eVar, str4, arrayList10, arrayList16, list7, list6, -1L);
    }

    protected C1276u f(String str, String str2, int i10, int i11, float f10, int i12, int i13, int i14, String str3, List<e> list, List<e> list2, String str4, List<e> list3, List<e> list4) {
        String str5 = str4;
        String strU = u(str2, str5);
        if ("audio/eac3".equals(strU)) {
            strU = N(list4);
            if ("audio/eac3-joc".equals(strU)) {
                str5 = "ec+3";
            }
        }
        int iP0 = p0(list);
        int iI0 = i0(list) | f0(list2) | h0(list3) | h0(list4);
        Pair<Integer, Integer> pairT0 = t0(list3);
        C1276u.b bVarE0 = new C1276u.b().a0(str).Q(str2).o0(strU).O(str5).j0(i14).q0(iP0).m0(iI0).e0(str3);
        int iE = -1;
        C1276u.b bVarU0 = bVarE0.t0(pairT0 != null ? ((Integer) pairT0.first).intValue() : -1).u0(pairT0 != null ? ((Integer) pairT0.second).intValue() : -1);
        if (I.s(strU)) {
            bVarU0.v0(i10).Y(i11).X(f10);
        } else if (I.o(strU)) {
            bVarU0.N(i12).p0(i13);
        } else if (I.r(strU)) {
            if ("application/cea-608".equals(strU)) {
                iE = D(list2);
            } else if ("application/cea-708".equals(strU)) {
                iE = E(list2);
            }
            bVarU0.L(iE);
        } else if (I.p(strU)) {
            bVarU0.v0(i10).Y(i11);
        }
        return bVarU0.K();
    }

    protected int f0(List<e> list) {
        int iU0;
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            e eVar = list.get(i11);
            if (b.a("urn:mpeg:dash:role:2011", eVar.f40541a)) {
                iU0 = g0(eVar.f40542b);
            } else {
                if (b.a("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar.f40541a)) {
                    iU0 = u0(eVar.f40542b);
                }
            }
            i10 |= iU0;
        }
        return i10;
    }

    protected c g(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, List<g> list) {
        return new c(j10, j11, j12, z10, j13, j14, j15, j16, hVar, oVar, lVar, uri, list);
    }

    protected int g0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "subtitle":
            case "forced_subtitle":
            case "forced-subtitle":
                return 128;
            case "description":
                return 512;
            case "enhanced-audio-intelligibility":
                return 2048;
            case "alternate":
                return 2;
            case "dub":
                return 16;
            case "main":
                return 1;
            case "sign":
                return 256;
            case "caption":
                return 64;
            case "commentary":
                return 8;
            case "emergency":
                return 32;
            case "supplementary":
                return 4;
            default:
                return 0;
        }
    }

    protected g h(String str, long j10, List<p206n1.a> list, List<f> list2, e eVar) {
        return new g(str, j10, list, list2, eVar);
    }

    protected int h0(List<e> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (b.a("http://dashif.org/guidelines/trickmode", list.get(i11).f40541a)) {
                i10 = 16384;
            }
        }
        return i10;
    }

    protected i i(String str, long j10, long j11) {
        return new i(str, j10, j11);
    }

    protected int i0(List<e> list) {
        int iG0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            if (b.a("urn:mpeg:dash:role:2011", eVar.f40541a)) {
                iG0 |= g0(eVar.f40542b);
            }
        }
        return iG0;
    }

    protected j j(a aVar, String str, List<C1281z> list, String str2, ArrayList<C1271o.b> arrayList, ArrayList<e> arrayList2) {
        C1276u.b bVarA = aVar.f40532a.a();
        if (str == null || !list.isEmpty()) {
            bVarA.d0(list);
        } else {
            bVarA.c0(str);
        }
        String str3 = aVar.f40535d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList<C1271o.b> arrayList3 = aVar.f40536e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            r(arrayList3);
            s(arrayList3);
            bVarA.U(new C1271o(str3, arrayList3));
        }
        ArrayList<e> arrayList4 = aVar.f40537f;
        arrayList4.addAll(arrayList2);
        return j.o(aVar.f40538g, bVarA.K(), aVar.f40533b, aVar.f40534c, arrayList4, aVar.f40539h, aVar.f40540i, null);
    }

    protected k.e j0(XmlPullParser xmlPullParser, k.e eVar) throws XmlPullParserException, IOException {
        long j10;
        long j11;
        long jX = X(xmlPullParser, "timescale", eVar != null ? eVar.f40578b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f40579c : 0L);
        long j12 = eVar != null ? eVar.f40592d : 0L;
        long j13 = eVar != null ? eVar.f40593e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j11 = Long.parseLong(strArrSplit[0]);
            j10 = (Long.parseLong(strArrSplit[1]) - j11) + 1;
        } else {
            j10 = j13;
            j11 = j12;
        }
        i iVarT = eVar != null ? eVar.f40577a : null;
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "Initialization")) {
                iVarT = T(xmlPullParser);
            } else {
                w(xmlPullParser);
            }
        } while (!U.d(xmlPullParser, "SegmentBase"));
        return n(iVarT, jX, jX2, j11, j10);
    }

    protected k.b k(i iVar, long j10, long j11, long j12, long j13, List<k.d> list, long j14, List<i> list2, long j15, long j16) {
        return new k.b(iVar, j10, j11, j12, j13, list, j14, list2, S.c1(j15), S.c1(j16));
    }

    protected k.b k0(XmlPullParser xmlPullParser, k.b bVar, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", bVar != null ? bVar.f40578b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f40579c : 0L);
        long jX3 = X(xmlPullParser, "duration", bVar != null ? bVar.f40581e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", bVar != null ? bVar.f40580d : 1L);
        long jT = t(j12, j13);
        List<k.d> listM0 = null;
        List<i> arrayList = null;
        i iVarT = null;
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "Initialization")) {
                iVarT = T(xmlPullParser);
            } else if (U.f(xmlPullParser, "SegmentTimeline")) {
                listM0 = m0(xmlPullParser, jX, j11);
            } else if (U.f(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(n0(xmlPullParser));
            } else {
                w(xmlPullParser);
            }
        } while (!U.d(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (iVarT == null) {
                iVarT = bVar.f40577a;
            }
            if (listM0 == null) {
                listM0 = bVar.f40582f;
            }
            if (arrayList == null) {
                arrayList = bVar.f40586j;
            }
        }
        return k(iVarT, jX, jX2, jX4, jX3, listM0, jT, arrayList, j14, j10);
    }

    protected k.c l(i iVar, long j10, long j11, long j12, long j13, long j14, List<k.d> list, long j15, n nVar, n nVar2, long j16, long j17) {
        return new k.c(iVar, j10, j11, j12, j13, j14, list, j15, nVar, nVar2, S.c1(j16), S.c1(j17));
    }

    protected k.c l0(XmlPullParser xmlPullParser, k.c cVar, List<e> list, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", cVar != null ? cVar.f40578b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f40579c : 0L);
        long jX3 = X(xmlPullParser, "duration", cVar != null ? cVar.f40581e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", cVar != null ? cVar.f40580d : 1L);
        long jW = W(list);
        long jT = t(j12, j13);
        List<k.d> listM0 = null;
        n nVarV0 = v0(xmlPullParser, "media", cVar != null ? cVar.f40588k : null);
        n nVarV1 = v0(xmlPullParser, "initialization", cVar != null ? cVar.f40587j : null);
        i iVarT = null;
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "Initialization")) {
                iVarT = T(xmlPullParser);
            } else if (U.f(xmlPullParser, "SegmentTimeline")) {
                listM0 = m0(xmlPullParser, jX, j11);
            } else {
                w(xmlPullParser);
            }
        } while (!U.d(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (iVarT == null) {
                iVarT = cVar.f40577a;
            }
            if (listM0 == null) {
                listM0 = cVar.f40582f;
            }
        }
        return l(iVarT, jX, jX2, jX4, jW, jX3, listM0, jT, nVarV1, nVarV0, j14, j10);
    }

    protected k.d m(long j10, long j11) {
        return new k.d(j10, j11);
    }

    protected List<k.d> m0(XmlPullParser xmlPullParser, long j10, long j11) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jB = 0;
        long jX = -9223372036854775807L;
        boolean z10 = false;
        int iU = 0;
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "S")) {
                long jX2 = X(xmlPullParser, "t", -9223372036854775807L);
                if (z10) {
                    jB = b(arrayList, jB, jX, iU, jX2);
                }
                if (jX2 == -9223372036854775807L) {
                    jX2 = jB;
                }
                jX = X(xmlPullParser, "d", -9223372036854775807L);
                iU = U(xmlPullParser, "r", 0);
                z10 = true;
                jB = jX2;
            } else {
                w(xmlPullParser);
            }
        } while (!U.d(xmlPullParser, "SegmentTimeline"));
        if (z10) {
            b(arrayList, jB, jX, iU, S.r1(j11, j10, 1000L));
        }
        return arrayList;
    }

    protected k.e n(i iVar, long j10, long j11, long j12, long j13) {
        return new k.e(iVar, j10, j11, j12, j13);
    }

    protected i n0(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "media", "mediaRange");
    }

    protected o o(String str, String str2) {
        return new o(str, str2);
    }

    protected int o0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int p0(List<e> list) {
        int iO0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            if (b.a("urn:mpeg:dash:role:2011", eVar.f40541a)) {
                iO0 |= o0(eVar.f40542b);
            }
        }
        return iO0;
    }

    protected l q0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jX = -9223372036854775807L;
        long jX2 = -9223372036854775807L;
        long jX3 = -9223372036854775807L;
        float fR = -3.4028235E38f;
        float fR2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser, "Latency")) {
                jX = X(xmlPullParser, "target", -9223372036854775807L);
                jX2 = X(xmlPullParser, "min", -9223372036854775807L);
                jX3 = X(xmlPullParser, "max", -9223372036854775807L);
            } else if (U.f(xmlPullParser, "PlaybackRate")) {
                fR = R(xmlPullParser, "min", -3.4028235E38f);
                fR2 = R(xmlPullParser, "max", -3.4028235E38f);
            }
            long j10 = jX;
            long j11 = jX2;
            long j12 = jX3;
            float f10 = fR;
            float f11 = fR2;
            if (U.d(xmlPullParser, "ServiceDescription")) {
                return new l(j10, j11, j12, f10, f11);
            }
            jX = j10;
            jX2 = j11;
            jX3 = j12;
            fR = f10;
            fR2 = f11;
        }
    }

    protected Pair<Integer, Integer> t0(List<e> list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            if ((b.a("http://dashif.org/thumbnail_tile", eVar.f40541a) || b.a("http://dashif.org/guidelines/thumbnail_tile", eVar.f40541a)) && (str = eVar.f40542b) != null) {
                String[] strArrC1 = S.C1(str, "x");
                if (strArrC1.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrC1[0])), Integer.valueOf(Integer.parseInt(strArrC1[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    protected int u0(String str) {
        if (str == null) {
            return 0;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    b10 = 0;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b10 = 1;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    b10 = 2;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    b10 = 3;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b10 = 4;
                }
                break;
        }
        switch (b10) {
            case 0:
                return 512;
            case 1:
                return 2048;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    protected n v0(XmlPullParser xmlPullParser, String str, n nVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? n.b(attributeValue) : nVar;
    }

    protected o w0(XmlPullParser xmlPullParser) {
        return o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // C1.n.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public c a(Uri uri, InputStream inputStream) throws J {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f40531a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return Y(xmlPullParserNewPullParser, uri);
            }
            throw J.c("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e10) {
            throw J.c(null, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0352 A[LOOP:0: B:3:0x007f->B:74:0x0352, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0310 A[EDGE_INSN: B:75:0x0310->B:68:0x0310 BREAK  A[LOOP:0: B:3:0x007f->B:74:0x0352], SYNTHETIC] */
    protected p206n1.a y(XmlPullParser xmlPullParser, List<b> list, k kVar, long j10, long j11, long j12, long j13, long j14, boolean z10) throws XmlPullParserException, IOException {
        List<C1281z> list2;
        Object obj;
        ArrayList<e> arrayList;
        String str;
        List<C1281z> list3;
        long j15;
        long j16;
        int i10;
        long jB;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long jX = X(xmlPullParser2, "id", -1L);
        int iG = G(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int iU = U(xmlPullParser2, Snapshot.WIDTH, -1);
        int iU2 = U(xmlPullParser2, Snapshot.HEIGHT, -1);
        float fS = S(xmlPullParser2, -1.0f);
        int iU3 = U(xmlPullParser2, "audioSamplingRate", -1);
        String str2 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "lang");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        List<C1281z> arrayList2 = new ArrayList<>();
        ArrayList<C1271o.b> arrayList3 = new ArrayList<>();
        ArrayList<e> arrayList4 = new ArrayList<>();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        k kVarL0 = kVar;
        String str3 = attributeValue3;
        int iA = -1;
        String str4 = null;
        boolean z11 = false;
        long jB2 = j11;
        long j17 = j12;
        while (true) {
            xmlPullParser.next();
            if (U.f(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jB2 = B(xmlPullParser2, jB2);
                    z11 = true;
                }
                arrayList10.addAll(C(xmlPullParser2, list, z10));
                jB2 = jB2;
                list2 = arrayList2;
            } else {
                jB2 = jB2;
                list2 = arrayList2;
                if (U.f(xmlPullParser2, "ContentProtection")) {
                    Pair<String, C1271o.b> pairF = F(xmlPullParser);
                    Object obj2 = pairF.first;
                    if (obj2 != null) {
                        str4 = (String) obj2;
                    }
                    Object obj3 = pairF.second;
                    if (obj3 != null) {
                        arrayList3.add((C1271o.b) obj3);
                    }
                    list2 = list2;
                    jB2 = jB2;
                } else {
                    if (U.f(xmlPullParser2, "ContentComponent")) {
                        String strQ = q(str3, xmlPullParser2.getAttributeValue(null, str2));
                        iG = p(iG, G(xmlPullParser));
                        str = strQ;
                        obj = null;
                    } else {
                        String str5 = str3;
                        if (U.f(xmlPullParser2, "Role")) {
                            arrayList6.add(I(xmlPullParser2, "Role"));
                        } else if (U.f(xmlPullParser2, "AudioChannelConfiguration")) {
                            iA = A(xmlPullParser);
                            obj = null;
                            str = str5;
                        } else if (U.f(xmlPullParser2, "Accessibility")) {
                            arrayList5.add(I(xmlPullParser2, "Accessibility"));
                        } else if (U.f(xmlPullParser2, "EssentialProperty")) {
                            arrayList7.add(I(xmlPullParser2, "EssentialProperty"));
                        } else if (U.f(xmlPullParser2, "SupplementalProperty")) {
                            arrayList8.add(I(xmlPullParser2, "SupplementalProperty"));
                        } else {
                            if (U.f(xmlPullParser2, "Representation")) {
                                int i11 = iG;
                                arrayList10 = arrayList10;
                                arrayList8 = arrayList8;
                                arrayList7 = arrayList7;
                                arrayList6 = arrayList6;
                                arrayList5 = arrayList5;
                                arrayList = arrayList4;
                                arrayList3 = arrayList3;
                                list3 = list2;
                                str2 = str2;
                                obj = null;
                                str = str5;
                                a aVarE0 = e0(xmlPullParser, !arrayList10.isEmpty() ? arrayList10 : list, attributeValue, attributeValue2, iU, iU2, fS, iA, iU3, str5, arrayList6, arrayList5, arrayList7, arrayList8, kVarL0, j13, j10, jB2, j17, j14, z10);
                                int iP = p(i11, I.k(aVarE0.f40532a.f12337n));
                                arrayList9 = arrayList9;
                                arrayList9.add(aVarE0);
                                xmlPullParser2 = xmlPullParser;
                                jB = j17;
                                iG = iP;
                                jB2 = jB2;
                            } else {
                                int i12 = iG;
                                obj = null;
                                arrayList10 = arrayList10;
                                arrayList8 = arrayList8;
                                arrayList7 = arrayList7;
                                arrayList6 = arrayList6;
                                arrayList5 = arrayList5;
                                arrayList = arrayList4;
                                arrayList3 = arrayList3;
                                str2 = str2;
                                str = str5;
                                list3 = list2;
                                j15 = jB2;
                                arrayList9 = arrayList9;
                                xmlPullParser2 = xmlPullParser;
                                if (U.f(xmlPullParser2, "SegmentBase")) {
                                    jB = j17;
                                    kVarL0 = j0(xmlPullParser2, (k.e) kVarL0);
                                    iG = i12;
                                    jB2 = j15;
                                    arrayList4 = arrayList;
                                    list2 = list3;
                                    xmlPullParser2 = xmlPullParser2;
                                } else {
                                    if (U.f(xmlPullParser2, "SegmentList")) {
                                        jB = B(xmlPullParser2, j17);
                                        i10 = i12;
                                        kVarL0 = k0(xmlPullParser, (k.b) kVarL0, j13, j10, j15, jB, j14);
                                    } else {
                                        j16 = j17;
                                        i10 = i12;
                                        if (U.f(xmlPullParser2, "SegmentTemplate")) {
                                            jB = B(xmlPullParser2, j16);
                                            kVarL0 = l0(xmlPullParser, (k.c) kVarL0, arrayList8, j13, j10, j15, jB, j14);
                                        } else {
                                            xmlPullParser2 = xmlPullParser2;
                                            if (U.f(xmlPullParser2, "InbandEventStream")) {
                                                arrayList4 = arrayList;
                                                arrayList4.add(I(xmlPullParser2, "InbandEventStream"));
                                                list2 = list3;
                                            } else {
                                                arrayList4 = arrayList;
                                                if (U.f(xmlPullParser2, "Label")) {
                                                    list2 = list3;
                                                    list2.add(V(xmlPullParser));
                                                } else {
                                                    list2 = list3;
                                                    if (U.e(xmlPullParser)) {
                                                        z(xmlPullParser);
                                                    }
                                                }
                                            }
                                            jB = j16;
                                            jB2 = j15;
                                            iG = i10;
                                        }
                                    }
                                    jB2 = j15;
                                    iG = i10;
                                }
                            }
                            arrayList4 = arrayList;
                            list2 = list3;
                        }
                        i10 = iG;
                        obj = null;
                        arrayList10 = arrayList10;
                        arrayList8 = arrayList8;
                        arrayList7 = arrayList7;
                        arrayList6 = arrayList6;
                        arrayList5 = arrayList5;
                        arrayList4 = arrayList4;
                        arrayList3 = arrayList3;
                        str2 = str2;
                        str = str5;
                        j15 = jB2;
                        j16 = j17;
                        arrayList9 = arrayList9;
                        list2 = list2;
                        jB = j16;
                        jB2 = j15;
                        iG = i10;
                    }
                    jB = j17;
                }
                if (U.d(xmlPullParser2, "AdaptationSet")) {
                    break;
                }
                arrayList4 = arrayList4;
                arrayList2 = list2;
                arrayList9 = arrayList9;
                j17 = jB;
                arrayList10 = arrayList10;
                arrayList8 = arrayList8;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList3 = arrayList3;
                str2 = str2;
                str3 = str;
            }
            str = str3;
            obj = null;
            jB = j17;
            arrayList10 = arrayList10;
            arrayList4 = arrayList4;
            if (U.d(xmlPullParser2, "AdaptationSet")) {
                break;
                break;
            }
            arrayList4 = arrayList4;
            arrayList2 = list2;
            arrayList9 = arrayList9;
            j17 = jB;
            arrayList10 = arrayList10;
            arrayList8 = arrayList8;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList3 = arrayList3;
            str2 = str2;
            str3 = str;
        }
        List<j> arrayList11 = new ArrayList<>(arrayList9.size());
        for (int i13 = 0; i13 < arrayList9.size(); i13++) {
            arrayList11.add(j((a) arrayList9.get(i13), attributeValue4, list2, str4, arrayList3, arrayList4));
        }
        return c(jX, iG, arrayList11, arrayList5, arrayList7, arrayList8);
    }

    protected void z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        w(xmlPullParser);
    }
}
