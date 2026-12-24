package C3;

import D3.c;
import D3.i;
import K3.d;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p358x3.C3287b;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f1270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3287b f1271e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<String> f1267a = new i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<i<String>, Typeface> f1268b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Typeface> f1269c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1272f = ".ttf";

    public a(Drawable.Callback callback, C3287b c3287b) {
        this.f1271e = c3287b;
        if (callback instanceof View) {
            this.f1270d = ((View) callback).getContext().getAssets();
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f1270d = null;
        }
    }

    private Typeface a(c cVar) {
        Typeface typefaceCreateFromAsset;
        String strA = cVar.a();
        Typeface typeface = this.f1269c.get(strA);
        if (typeface != null) {
            return typeface;
        }
        String strC = cVar.c();
        String strB = cVar.b();
        C3287b c3287b = this.f1271e;
        if (c3287b != null) {
            typefaceCreateFromAsset = c3287b.b(strA, strC, strB);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.f1271e.a(strA);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        C3287b c3287b2 = this.f1271e;
        if (c3287b2 != null && typefaceCreateFromAsset == null) {
            String strD = c3287b2.d(strA, strC, strB);
            if (strD == null) {
                strD = this.f1271e.c(strA);
            }
            if (strD != null) {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f1270d, strD);
            }
        }
        if (cVar.d() != null) {
            return cVar.d();
        }
        if (typefaceCreateFromAsset == null) {
            typefaceCreateFromAsset = Typeface.createFromAsset(this.f1270d, "fonts/" + strA + this.f1272f);
        }
        this.f1269c.put(strA, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface e(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public Typeface b(c cVar) {
        this.f1267a.b(cVar.a(), cVar.c());
        Typeface typeface = this.f1268b.get(this.f1267a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceE = e(a(cVar), cVar.c());
        this.f1268b.put(this.f1267a, typefaceE);
        return typefaceE;
    }

    public void c(String str) {
        this.f1272f = str;
    }

    public void d(C3287b c3287b) {
        this.f1271e = c3287b;
    }
}
