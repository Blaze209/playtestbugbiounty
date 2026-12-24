package p187lc;

import android.R;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchShareSheetBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2966o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f39474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f39476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C2955d.e f39477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<M> f39478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f39479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f39480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f39481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f39482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f39483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f39484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f39486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39488o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f39489p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f39490q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f39491r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C2967p f39492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<String> f39493t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<String> f39494u;

    public C2966o(Activity activity, JSONObject jSONObject) {
        this.f39488o = -1;
        this.f39489p = null;
        this.f39490q = null;
        this.f39491r = 50;
        this.f39493t = new ArrayList();
        this.f39494u = new ArrayList();
        this.f39474a = activity;
        this.f39492s = new C2967p(activity);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.f39492s.a(next, jSONObject.get(next));
            }
        } catch (Exception e10) {
            C2961j.a(e10.getMessage());
        }
        this.f39475b = "";
        this.f39477d = null;
        this.f39478e = new ArrayList<>();
        this.f39479f = null;
        this.f39480g = s.d(activity.getApplicationContext(), R.drawable.ic_menu_more);
        this.f39481h = "More...";
        this.f39482i = s.d(activity.getApplicationContext(), R.drawable.ic_menu_save);
        this.f39483j = "Copy link";
        this.f39484k = "Copied link to clipboard!";
        if (C2955d.V().R().i()) {
            b("com.google.android.tv.frameworkpackagestubs");
        }
    }

    public C2966o A(boolean z10) {
        this.f39486m = z10;
        return this;
    }

    public C2966o B(C2955d.e eVar) {
        this.f39477d = eVar;
        return this;
    }

    public C2966o D(Drawable drawable, String str, String str2) {
        this.f39482i = drawable;
        this.f39483j = str;
        this.f39484k = str2;
        return this;
    }

    public C2966o E(String str) {
        this.f39479f = str;
        return this;
    }

    public C2966o F(int i10) {
        this.f39487n = i10;
        return this;
    }

    public C2966o G(int i10) {
        this.f39488o = i10;
        return this;
    }

    public C2966o H(int i10) {
        this.f39491r = i10;
        return this;
    }

    public C2966o I(String str) {
        this.f39475b = str;
        return this;
    }

    public C2966o J(Drawable drawable, String str) {
        this.f39480g = drawable;
        this.f39481h = str;
        return this;
    }

    public C2966o K(View view) {
        this.f39490q = view;
        return this;
    }

    public C2966o L(String str) {
        this.f39489p = str;
        return this;
    }

    public void M(C2967p c2967p) {
        this.f39492s = c2967p;
    }

    public void N(int i10) {
        this.f39485l = i10;
    }

    public C2966o O(String str) {
        this.f39476c = str;
        return this;
    }

    public void P() {
        C2955d.V().N0(this);
    }

    public C2966o a(ArrayList<M> arrayList) {
        this.f39478e.addAll(arrayList);
        return this;
    }

    public C2966o b(String str) {
        this.f39494u.add(str);
        return this;
    }

    public C2966o c(List<String> list) {
        this.f39494u.addAll(list);
        return this;
    }

    public Activity d() {
        return this.f39474a;
    }

    public C2955d.e e() {
        return this.f39477d;
    }

    public C2955d.j f() {
        return null;
    }

    public String g() {
        return this.f39483j;
    }

    public Drawable h() {
        return this.f39482i;
    }

    public String i() {
        return this.f39479f;
    }

    public int j() {
        return this.f39487n;
    }

    public int k() {
        return this.f39488o;
    }

    List<String> l() {
        return this.f39494u;
    }

    public int m() {
        return this.f39491r;
    }

    List<String> n() {
        return this.f39493t;
    }

    public boolean o() {
        return this.f39486m;
    }

    public Drawable p() {
        return this.f39480g;
    }

    public String q() {
        return this.f39481h;
    }

    public ArrayList<M> r() {
        return this.f39478e;
    }

    public String s() {
        return this.f39475b;
    }

    public String t() {
        return this.f39476c;
    }

    public String u() {
        return this.f39489p;
    }

    public View v() {
        return this.f39490q;
    }

    public C2967p w() {
        return this.f39492s;
    }

    public int x() {
        return this.f39485l;
    }

    public String y() {
        return this.f39484k;
    }

    public C2966o z(List<String> list) {
        this.f39493t.addAll(list);
        return this;
    }

    public C2966o C(C2955d.j jVar) {
        return this;
    }

    public C2966o(Activity activity, C2967p c2967p) {
        this(activity, new JSONObject());
        this.f39492s = c2967p;
    }
}
