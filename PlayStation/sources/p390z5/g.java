package p390z5;

import android.icu.util.ULocale;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: LocaleObjectICU.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements b<ULocale> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ULocale f50648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ULocale.Builder f50649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f50650c;

    private g(ULocale uLocale) {
        this.f50649b = null;
        this.f50650c = false;
        this.f50648a = uLocale;
    }

    public static b<ULocale> i() {
        return new g(ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public static b<ULocale> j(String str) {
        return new g(str);
    }

    public static b<ULocale> k(ULocale uLocale) {
        return new g(uLocale);
    }

    private void l() throws e {
        if (this.f50650c) {
            try {
                this.f50648a = this.f50649b.build();
                this.f50650c = false;
            } catch (RuntimeException e10) {
                throw new e(e10.getMessage());
            }
        }
    }

    @Override // p390z5.b
    public String a() {
        return h().toLanguageTag();
    }

    @Override // p390z5.b
    public HashMap<String, String> b() throws e {
        l();
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> keywords = this.f50648a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                map.put(i.b(next), this.f50648a.getKeywordValue(next));
            }
        }
        return map;
    }

    @Override // p390z5.b
    public ArrayList<String> c(String str) throws e {
        l();
        String strA = i.a(str);
        ArrayList<String> arrayList = new ArrayList<>();
        String keywordValue = this.f50648a.getKeywordValue(strA);
        if (keywordValue != null && !keywordValue.isEmpty()) {
            Collections.addAll(arrayList, keywordValue.split("-|_"));
        }
        return arrayList;
    }

    @Override // p390z5.b
    public b<ULocale> e() throws e {
        l();
        return new g(this.f50648a);
    }

    @Override // p390z5.b
    public String f() {
        return d().toLanguageTag();
    }

    @Override // p390z5.b
    public void g(String str, ArrayList<String> arrayList) throws e {
        l();
        if (this.f50649b == null) {
            this.f50649b = new ULocale.Builder().setLocale(this.f50648a);
        }
        try {
            this.f50649b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.f50650c = true;
        } catch (RuntimeException e10) {
            throw new e(e10.getMessage());
        }
    }

    @Override // p390z5.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ULocale h() throws e {
        l();
        return this.f50648a;
    }

    @Override // p390z5.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ULocale d() throws e {
        l();
        ULocale.Builder builder = new ULocale.Builder();
        builder.setLocale(this.f50648a);
        builder.clearExtensions();
        return builder.build();
    }

    private g(String str) throws e {
        this.f50648a = null;
        this.f50649b = null;
        this.f50650c = false;
        ULocale.Builder builder = new ULocale.Builder();
        this.f50649b = builder;
        try {
            builder.setLanguageTag(str);
            this.f50650c = true;
        } catch (RuntimeException e10) {
            throw new e(e10.getMessage());
        }
    }
}
