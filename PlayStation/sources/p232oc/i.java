package p232oc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p187lc.M;

/* JADX INFO: compiled from: ShareSheetStyle.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f42064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f42065g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Context f42070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f42071m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f42068j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f42069k = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f42072n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f42073o = 50;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f42074p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f42075q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<String> f42076r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<String> f42077s = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f42059a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42060b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f42061c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42062d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42063e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList<M> f42066h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42067i = null;

    public i(Context context, String str, String str2) {
        this.f42070l = context;
        this.f42064f = str;
        this.f42065g = str2;
    }

    public i a(M m10) {
        this.f42066h.add(m10);
        return this;
    }

    public String b() {
        return this.f42062d;
    }

    public Drawable c() {
        return this.f42061c;
    }

    public String d() {
        return this.f42067i;
    }

    public int e() {
        return this.f42069k;
    }

    public int f() {
        return this.f42072n;
    }

    public List<String> g() {
        return this.f42077s;
    }

    public int h() {
        return this.f42073o;
    }

    public List<String> i() {
        return this.f42076r;
    }

    public boolean j() {
        return this.f42071m;
    }

    public String k() {
        return this.f42065g;
    }

    public String l() {
        return this.f42064f;
    }

    public Drawable m() {
        return this.f42059a;
    }

    public String n() {
        return this.f42060b;
    }

    public ArrayList<M> o() {
        return this.f42066h;
    }

    public String p() {
        return this.f42074p;
    }

    public View q() {
        return this.f42075q;
    }

    public int r() {
        return this.f42068j;
    }

    public String s() {
        return this.f42063e;
    }

    public i t(Drawable drawable, String str, String str2) {
        this.f42061c = drawable;
        this.f42062d = str;
        this.f42063e = str2;
        return this;
    }

    public i u(Drawable drawable, String str) {
        this.f42059a = drawable;
        this.f42060b = str;
        return this;
    }
}
