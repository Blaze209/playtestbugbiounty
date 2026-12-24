package p359x4;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: TrustKitConfigurationParser.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: compiled from: TrustKitConfigurationParser.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f49523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Set<Certificate> f49524b;

        private b() {
            this.f49523a = false;
            this.f49524b = null;
        }
    }

    /* JADX INFO: compiled from: TrustKitConfigurationParser.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Boolean f49525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f49526b;

        private c() {
            this.f49525a = null;
            this.f49526b = null;
        }
    }

    /* JADX INFO: compiled from: TrustKitConfigurationParser.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Date f49527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Set<String> f49528b;

        private d() {
            this.f49527a = null;
            this.f49528b = null;
        }
    }

    /* JADX INFO: compiled from: TrustKitConfigurationParser.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Boolean f49529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Boolean f49530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set<String> f49531c;

        private e() {
            this.f49529a = Boolean.FALSE;
        }
    }

    private static String a(Context context, String str) {
        if (!TextUtils.isDigitsOnly(str.replace("@", ""))) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("@");
        sb2.append(context.getResources().getResourceName(Integer.parseInt(str.replace("@", ""))).replace(context.getPackageName() + ":", ""));
        return sb2.toString();
    }

    public static f b(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        int eventType = xmlPullParser.getEventType();
        b bVarC = null;
        while (eventType != 1) {
            if (eventType == 2) {
                if ("domain-config".equals(xmlPullParser.getName())) {
                    arrayList.addAll(e(xmlPullParser, null));
                } else if ("debug-overrides".equals(xmlPullParser.getName())) {
                    bVarC = c(context, xmlPullParser);
                }
            }
            eventType = xmlPullParser.next();
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p359x4.b bVarA = ((x4.b.a) it.next()).a();
            if (bVarA != null) {
                hashSet.add(bVarA);
            }
        }
        return bVarC != null ? new f(hashSet, bVarC.f49523a, bVarC.f49524b) : new f(hashSet);
    }

    private static b c(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Boolean boolValueOf;
        xmlPullParser.require(2, null, "debug-overrides");
        b bVar = new b();
        HashSet hashSet = new HashSet();
        int next = xmlPullParser.next();
        Boolean bool = null;
        while (true) {
            if (next == 3 && "trust-anchors".equals(xmlPullParser.getName())) {
                break;
            }
            if (next == 2 && "certificates".equals(xmlPullParser.getName())) {
                boolean z10 = Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, "overridePins"));
                if (bool == null || bool.booleanValue() == z10) {
                    boolValueOf = Boolean.valueOf(z10);
                } else {
                    boolValueOf = Boolean.FALSE;
                    A4.a.b("Warning: different values for overridePins are set in the policy but TrustKit only supports one value; using overridePins=false for all connections");
                }
                bool = boolValueOf;
                String strA = a(context, xmlPullParser.getAttributeValue(null, "src").trim());
                if (TextUtils.isEmpty(strA) || strA.equals("user") || strA.equals("system") || !strA.startsWith("@raw")) {
                    A4.a.a("No <debug-overrides> certificates found by TrustKit. Please check your @raw folder (TrustKit doesn't support system and user installed certificates).");
                } else {
                    hashSet.add(CertificateFactory.getInstance("X.509").generateCertificate(context.getResources().openRawResource(context.getResources().getIdentifier(strA.split("/")[1], "raw", context.getPackageName()))));
                }
            }
            next = xmlPullParser.next();
        }
        if (bool != null) {
            bVar.f49523a = bool.booleanValue();
        }
        if (hashSet.size() > 0) {
            bVar.f49524b = hashSet;
        }
        return bVar;
    }

    private static c d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "domain");
        c cVar = new c();
        String attributeValue = xmlPullParser.getAttributeValue(null, "includeSubdomains");
        if (attributeValue != null) {
            cVar.f49525a = Boolean.valueOf(Boolean.parseBoolean(attributeValue));
        }
        cVar.f49526b = xmlPullParser.nextText();
        return cVar;
    }

    private static List<x4.b.a> e(XmlPullParser xmlPullParser, x4.b.a aVar) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "domain-config");
        x4.b.a aVarJ = new x4.b.a().j(aVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVarJ);
        int next = xmlPullParser.next();
        while (true) {
            if (next == 3 && "domain-config".equals(xmlPullParser.getName())) {
                return arrayList;
            }
            if (next == 2) {
                if ("domain-config".equals(xmlPullParser.getName())) {
                    arrayList.addAll(e(xmlPullParser, aVarJ));
                } else if ("domain".equals(xmlPullParser.getName())) {
                    c cVarD = d(xmlPullParser);
                    aVarJ.i(cVarD.f49526b).o(cVarD.f49525a);
                } else if ("pin-set".equals(xmlPullParser.getName())) {
                    d dVarF = f(xmlPullParser);
                    aVarJ.k(dVarF.f49528b).h(dVarF.f49527a);
                } else if ("trustkit-config".equals(xmlPullParser.getName())) {
                    e eVarG = g(xmlPullParser);
                    aVarJ.l(eVarG.f49531c).n(eVarG.f49529a).m(eVarG.f49530b);
                }
            }
            next = xmlPullParser.next();
        }
    }

    private static d f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "pin-set");
        d dVar = new d();
        dVar.f49528b = new HashSet();
        String attributeValue = xmlPullParser.getAttributeValue(null, "expiration");
        if (attributeValue != null) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                simpleDateFormat.setLenient(false);
                Date date = simpleDateFormat.parse(attributeValue);
                if (date == null) {
                    throw new p359x4.a("Invalid expiration date in pin-set");
                }
                dVar.f49527a = date;
            } catch (ParseException unused) {
                throw new p359x4.a("Invalid expiration date in pin-set");
            }
        }
        int next = xmlPullParser.next();
        while (true) {
            if (next == 3 && "pin-set".equals(xmlPullParser.getName())) {
                return dVar;
            }
            if (next == 2 && "pin".equals(xmlPullParser.getName())) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "digest");
                if (attributeValue2 == null || !attributeValue2.equals("SHA-256")) {
                    throw new IllegalArgumentException("Unexpected digest value: " + attributeValue2);
                }
                dVar.f49528b.add(xmlPullParser.nextText());
            }
            next = xmlPullParser.next();
        }
    }

    private static e g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "trustkit-config");
        e eVar = new e();
        HashSet hashSet = new HashSet();
        String attributeValue = xmlPullParser.getAttributeValue(null, "enforcePinning");
        if (attributeValue != null) {
            eVar.f49529a = Boolean.valueOf(Boolean.parseBoolean(attributeValue));
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "disableDefaultReportUri");
        if (attributeValue2 != null) {
            eVar.f49530b = Boolean.valueOf(Boolean.parseBoolean(attributeValue2));
        }
        int next = xmlPullParser.next();
        while (true) {
            if (next == 3 && "trustkit-config".equals(xmlPullParser.getName())) {
                eVar.f49531c = hashSet;
                return eVar;
            }
            if (next == 2 && "report-uri".equals(xmlPullParser.getName())) {
                hashSet.add(xmlPullParser.nextText());
            }
            next = xmlPullParser.next();
        }
    }
}
