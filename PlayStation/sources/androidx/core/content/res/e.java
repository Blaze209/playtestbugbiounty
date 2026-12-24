package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: FontResourcesParserCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public interface b {
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d[] f16139a;

        public c(d[] dVarArr) {
            this.f16139a = dVarArr;
        }

        public d[] a() {
            return this.f16139a;
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f16142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f16143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f16144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f16145f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f16140a = str;
            this.f16141b = i10;
            this.f16142c = z10;
            this.f16143d = str2;
            this.f16144e = i11;
            this.f16145f = i12;
        }

        public String a() {
            return this.f16140a;
        }

        public int b() {
            return this.f16145f;
        }

        public int c() {
            return this.f16144e;
        }

        public String d() {
            return this.f16143d;
        }

        public int e() {
            return this.f16141b;
        }

        public boolean f() {
            return this.f16142c;
        }
    }

    /* JADX INFO: renamed from: androidx.core.content.res.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class C0203e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p325v0.e f16146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f16149d;

        public C0203e(p325v0.e eVar, int i10, int i11, String str) {
            this.f16146a = eVar;
            this.f16148c = i10;
            this.f16147b = i11;
            this.f16149d = str;
        }

        public int a() {
            return this.f16148c;
        }

        public p325v0.e b() {
            return this.f16146a;
        }

        public String c() {
            return this.f16149d;
        }

        public int d() {
            return this.f16147b;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), p265r0.h.f45542h);
        String string = typedArrayObtainAttributes.getString(p265r0.h.f45543i);
        String string2 = typedArrayObtainAttributes.getString(p265r0.h.f45547m);
        String string3 = typedArrayObtainAttributes.getString(p265r0.h.f45548n);
        int resourceId = typedArrayObtainAttributes.getResourceId(p265r0.h.f45544j, 0);
        int integer = typedArrayObtainAttributes.getInteger(p265r0.h.f45545k, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(p265r0.h.f45546l, 500);
        String string4 = typedArrayObtainAttributes.getString(p265r0.h.f45549o);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new C0203e(new p325v0.e(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), p265r0.h.f45550p);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(p265r0.h.f45559y) ? p265r0.h.f45559y : p265r0.h.f45552r, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(p265r0.h.f45557w) ? p265r0.h.f45557w : p265r0.h.f45553s, 0);
        int i11 = typedArrayObtainAttributes.hasValue(p265r0.h.f45560z) ? p265r0.h.f45560z : p265r0.h.f45554t;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(p265r0.h.f45558x) ? p265r0.h.f45558x : p265r0.h.f45555u);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(p265r0.h.f45556v) ? p265r0.h.f45556v : p265r0.h.f45551q;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
