package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintLayoutStates.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f15378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f15379b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f15380c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<a> f15381d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<e> f15382e = new SparseArray<>();

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f15384b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e f15386d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f15385c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), k.f15702d5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15709e5) {
                    this.f15383a = typedArrayObtainStyledAttributes.getResourceId(index, this.f15383a);
                } else if (index == k.f15716f5) {
                    this.f15385c = typedArrayObtainStyledAttributes.getResourceId(index, this.f15385c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f15385c);
                    context.getResources().getResourceName(this.f15385c);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f15386d = eVar;
                        eVar.e(context, this.f15385c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f15384b.add(bVar);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f15387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f15388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f15389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f15390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        e f15392f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f15387a = Float.NaN;
            this.f15388b = Float.NaN;
            this.f15389c = Float.NaN;
            this.f15390d = Float.NaN;
            this.f15391e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), k.f15856z5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15517A5) {
                    this.f15391e = typedArrayObtainStyledAttributes.getResourceId(index, this.f15391e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f15391e);
                    context.getResources().getResourceName(this.f15391e);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f15392f = eVar;
                        eVar.e(context, this.f15391e);
                    }
                } else if (index == k.f15524B5) {
                    this.f15390d = typedArrayObtainStyledAttributes.getDimension(index, this.f15390d);
                } else if (index == k.f15531C5) {
                    this.f15388b = typedArrayObtainStyledAttributes.getDimension(index, this.f15388b);
                } else if (index == k.f15538D5) {
                    this.f15389c = typedArrayObtainStyledAttributes.getDimension(index, this.f15389c);
                } else if (index == k.f15545E5) {
                    this.f15387a = typedArrayObtainStyledAttributes.getDimension(index, this.f15387a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    d(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f15378a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(Context context, int i10) {
        byte b10;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b10 = 4;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 != 0 && b10 != 1) {
                        if (b10 == 2) {
                            aVar = new a(context, xml);
                            this.f15381d.put(aVar.f15383a, aVar);
                        } else if (b10 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (b10 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        e eVar = new e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if ("id".equals(xmlPullParser.getAttributeName(i10))) {
                String attributeValue = xmlPullParser.getAttributeValue(i10);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                eVar.m(context, xmlPullParser);
                this.f15382e.put(identifier, eVar);
                return;
            }
        }
    }

    public void c(g gVar) {
    }
}
