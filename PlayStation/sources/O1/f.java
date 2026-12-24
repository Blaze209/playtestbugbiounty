package O1;

import T8.AbstractC1093y;
import Z0.J;
import com.reactnativecommunity.clipboard.ClipboardModule;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p037c1.U;
import p037c1.r;

/* JADX INFO: compiled from: XmpMotionPhotoDescriptionParser.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f6445a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6446b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f6447c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) {
        try {
            return b(str);
        } catch (J | NumberFormatException | XmlPullParserException unused) {
            r.i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static c b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!U.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw J.a("Couldn't find xmp metadata", null);
        }
        AbstractC1093y<c.a> abstractC1093yZ = AbstractC1093y.z();
        long jE = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (U.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                abstractC1093yZ = c(xmlPullParserNewPullParser);
            } else if (U.f(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC1093yZ = f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (U.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC1093yZ = f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!U.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC1093yZ.isEmpty()) {
            return null;
        }
        return new c(jE, abstractC1093yZ);
    }

    private static AbstractC1093y<c.a> c(XmlPullParser xmlPullParser) {
        for (String str : f6447c) {
            String strA = U.a(xmlPullParser, str);
            if (strA != null) {
                return AbstractC1093y.B(new c.a(ClipboardModule.MIMETYPE_JPEG, "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return AbstractC1093y.z();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : f6445a) {
            String strA = U.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) {
        for (String str : f6446b) {
            String strA = U.a(xmlPullParser, str);
            if (strA != null) {
                long j10 = Long.parseLong(strA);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    private static AbstractC1093y<c.a> f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (U.f(xmlPullParser, str3)) {
                String strA = U.a(xmlPullParser, str2 + ":Mime");
                String strA2 = U.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = U.a(xmlPullParser, str2 + ":Length");
                String strA4 = U.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return AbstractC1093y.z();
                }
                aVarS.a(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!U.d(xmlPullParser, str4));
        return aVarS.k();
    }
}
