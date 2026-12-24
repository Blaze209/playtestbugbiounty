package p187lc;

import android.R;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShareLinkManager.java */
/* JADX INFO: loaded from: classes2.dex */
class L {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f39291p = 100;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f39292q = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    DialogC2952a f39293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C2955d.e f39294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ResolveInfo> f39295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Intent f39296d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Context f39299g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C2966o f39303k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f39297e = Color.argb(60, 17, 4, 56);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f39298f = Color.argb(20, 17, 4, 56);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f39300h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f39301i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39302j = 50;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f39304l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final int f39305m = 100;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<String> f39306n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f39307o = new ArrayList();

    /* JADX INFO: compiled from: ShareLinkManager.java */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List f39308q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ e f39309u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ListView f39310v;

        a(List list, e eVar, ListView listView) {
            this.f39308q = list;
            this.f39309u = eVar;
            this.f39310v = listView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (view == null) {
                return;
            }
            if (view.getTag() instanceof g) {
                L.this.f39295c = this.f39308q;
                this.f39309u.notifyDataSetChanged();
                return;
            }
            if (view.getTag() instanceof ResolveInfo) {
                ResolveInfo resolveInfo = (ResolveInfo) view.getTag();
                L l10 = L.this;
                if (l10.f39294b != null) {
                    PackageManager packageManager = l10.f39299g.getPackageManager();
                    String string = (L.this.f39299g == null || resolveInfo.loadLabel(packageManager) == null) ? "" : resolveInfo.loadLabel(packageManager).toString();
                    L.this.f39303k.w().i(resolveInfo.loadLabel(packageManager).toString());
                    L.this.f39294b.d(string);
                }
                this.f39309u.f39319q = i10 - this.f39310v.getHeaderViewsCount();
                this.f39309u.notifyDataSetChanged();
                L.this.u(resolveInfo);
                DialogC2952a dialogC2952a = L.this.f39293a;
                if (dialogC2952a != null) {
                    dialogC2952a.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    class b implements DialogInterface.OnDismissListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C2955d.e eVar = L.this.f39294b;
            if (eVar != null) {
                eVar.a();
                L.this.f39294b = null;
            }
            if (!L.this.f39300h) {
                L l10 = L.this;
                l10.f39299g = null;
                l10.f39303k = null;
            }
            L.this.f39293a = null;
        }
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    class c implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f39313q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ListView f39314u;

        c(e eVar, ListView listView) {
            this.f39313q = eVar;
            this.f39314u = listView;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 1) {
                return false;
            }
            if (i10 == 4) {
                L.this.f39293a.dismiss();
            } else {
                if (i10 == 23 || i10 == 66) {
                    e eVar = this.f39313q;
                    int i11 = eVar.f39319q;
                    if (i11 < 0 || i11 >= eVar.getCount()) {
                        return false;
                    }
                    ListView listView = this.f39314u;
                    e eVar2 = this.f39313q;
                    View view = eVar2.getView(eVar2.f39319q, null, null);
                    int i12 = this.f39313q.f39319q;
                    listView.performItemClick(view, i12, this.f39314u.getItemIdAtPosition(i12));
                    return false;
                }
                if (i10 == 19) {
                    e eVar3 = this.f39313q;
                    int i13 = eVar3.f39319q;
                    if (i13 > 0) {
                        eVar3.f39319q = i13 - 1;
                        eVar3.notifyDataSetChanged();
                    }
                } else {
                    if (i10 != 20) {
                        return false;
                    }
                    e eVar4 = this.f39313q;
                    if (eVar4.f39319q < eVar4.getCount() - 1) {
                        e eVar5 = this.f39313q;
                        eVar5.f39319q++;
                        eVar5.notifyDataSetChanged();
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    class d implements C2955d.InterfaceC0449d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ResolveInfo f39316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39317b;

        d(ResolveInfo resolveInfo, String str) {
            this.f39316a = resolveInfo;
            this.f39317b = str;
        }

        @Override // p187lc.C2955d.InterfaceC0449d
        public void a(String str, C2958g c2958g) {
            if (c2958g == null) {
                L.this.w(this.f39316a, str, this.f39317b);
                return;
            }
            String strI = L.this.f39303k.i();
            if (strI != null && strI.trim().length() > 0) {
                L.this.w(this.f39316a, strI, this.f39317b);
                return;
            }
            C2955d.e eVar = L.this.f39294b;
            if (eVar != null) {
                eVar.e(str, this.f39317b, c2958g);
            } else {
                C2961j.i("Unable to share link " + c2958g.b());
            }
            if (c2958g.a() == -113 || c2958g.a() == -117) {
                L.this.w(this.f39316a, str, this.f39317b);
            } else {
                L.this.p(false);
                L.this.f39300h = false;
            }
        }
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    private class f extends ResolveInfo {
        private f() {
        }

        @Override // android.content.pm.ResolveInfo
        public Drawable loadIcon(PackageManager packageManager) {
            return L.this.f39303k.h();
        }

        @Override // android.content.pm.ResolveInfo
        public CharSequence loadLabel(PackageManager packageManager) {
            return L.this.f39303k.g();
        }

        /* synthetic */ f(L l10, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    private class g extends ResolveInfo {
        private g() {
        }

        @Override // android.content.pm.ResolveInfo
        public Drawable loadIcon(PackageManager packageManager) {
            return L.this.f39303k.p();
        }

        @Override // android.content.pm.ResolveInfo
        public CharSequence loadLabel(PackageManager packageManager) {
            return L.this.f39303k.q();
        }

        /* synthetic */ g(L l10, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    private class h extends TextView {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Context f39323q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39324u;

        public h(Context context) {
            super(context);
            this.f39323q = context;
            setPadding(100, 5, 5, 5);
            setGravity(8388627);
            setMinWidth(this.f39323q.getResources().getDisplayMetrics().widthPixels);
            this.f39324u = L.this.f39302j != 0 ? s.b(context, L.this.f39302j) : 0;
        }

        public void a(String str, Drawable drawable, boolean z10) {
            setText("\t" + str);
            setTag(str);
            if (drawable == null) {
                setTextAppearance(this.f39323q, R.style.TextAppearance.Large);
                setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                int i10 = this.f39324u;
                if (i10 != 0) {
                    drawable.setBounds(0, 0, i10, i10);
                    setCompoundDrawables(drawable, null, null, null);
                } else {
                    setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                setTextAppearance(this.f39323q, R.style.TextAppearance.Medium);
                int unused = L.f39291p = Math.max(L.f39291p, (drawable.getCurrent().getBounds().centerY() * L.f39292q) + 5);
            }
            setMinHeight(L.f39291p);
            setTextColor(this.f39323q.getResources().getColor(R.color.black));
            if (z10) {
                setBackgroundColor(L.this.f39297e);
            } else {
                setBackgroundColor(L.this.f39298f);
            }
        }
    }

    L() {
    }

    @SuppressLint({"NewApi"})
    private void o(String str, String str2) {
        ((ClipboardManager) this.f39299g.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str2, str));
        Toast.makeText(this.f39299g, this.f39303k.y(), 0).show();
    }

    private void q(List<M> list) {
        List<ResolveInfo> listQueryIntentActivities = this.f39299g.getPackageManager().queryIntentActivities(this.f39296d, 65536);
        ArrayList arrayList = new ArrayList(s(listQueryIntentActivities));
        List<ResolveInfo> listT = t(listQueryIntentActivities, list);
        arrayList.removeAll(listT);
        arrayList.addAll(0, listT);
        a aVar = null;
        arrayList.add(new f(this, aVar));
        listT.add(new f(this, aVar));
        r(arrayList);
        if (listT.size() > 1) {
            if (arrayList.size() > listT.size()) {
                listT.add(new g(this, aVar));
            }
            this.f39295c = listT;
        } else {
            this.f39295c = arrayList;
        }
        e eVar = new e(this, aVar);
        ListView listView = this.f39301i > 1 ? new ListView(this.f39299g, null, 0, this.f39301i) : new ListView(this.f39299g);
        listView.setHorizontalFadingEdgeEnabled(false);
        listView.setBackgroundColor(-1);
        listView.setSelector(new ColorDrawable(0));
        if (this.f39303k.v() != null) {
            listView.addHeaderView(this.f39303k.v(), null, false);
        } else if (!TextUtils.isEmpty(this.f39303k.u())) {
            TextView textView = new TextView(this.f39299g);
            textView.setText(this.f39303k.u());
            textView.setBackgroundColor(this.f39298f);
            textView.setTextColor(this.f39298f);
            textView.setTextAppearance(this.f39299g, R.style.TextAppearance.Medium);
            textView.setTextColor(this.f39299g.getResources().getColor(R.color.darker_gray));
            textView.setPadding(100, 5, 5, 5);
            listView.addHeaderView(textView, null, false);
        }
        listView.setAdapter((ListAdapter) eVar);
        if (this.f39303k.k() >= 0) {
            listView.setDividerHeight(this.f39303k.k());
        } else if (this.f39303k.o()) {
            listView.setDividerHeight(0);
        }
        listView.setOnItemClickListener(new a(arrayList, eVar, listView));
        if (this.f39303k.j() > 0) {
            this.f39293a = new DialogC2952a(this.f39299g, this.f39303k.j());
        } else {
            this.f39293a = new DialogC2952a(this.f39299g, this.f39303k.o());
        }
        this.f39293a.setContentView(listView);
        this.f39293a.show();
        C2955d.e eVar2 = this.f39294b;
        if (eVar2 != null) {
            eVar2.b();
        }
        this.f39293a.setOnDismissListener(new b());
        this.f39293a.setOnKeyListener(new c(eVar, listView));
    }

    private void r(List<ResolveInfo> list) {
        ActivityInfo activityInfo;
        Iterator<ResolveInfo> it = list.iterator();
        while (it.hasNext()) {
            ResolveInfo next = it.next();
            if (next != null && (activityInfo = next.activityInfo) != null && this.f39307o.contains(activityInfo.packageName)) {
                it.remove();
            }
        }
    }

    private List<ResolveInfo> s(List<ResolveInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (this.f39306n.size() <= 0) {
            return list;
        }
        for (ResolveInfo resolveInfo : list) {
            if (this.f39306n.contains(resolveInfo.activityInfo.packageName)) {
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    private List<ResolveInfo> t(List<ResolveInfo> list, List<M> list2) {
        ActivityInfo activityInfo;
        M next;
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : list) {
            if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null) {
                String str = activityInfo.packageName;
                Iterator<M> it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!str.toLowerCase().contains(next.toString().toLowerCase()));
                if (next != null) {
                    arrayList.add(resolveInfo);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(ResolveInfo resolveInfo) {
        this.f39300h = true;
        this.f39303k.w().e(new d(resolveInfo, resolveInfo.loadLabel(this.f39299g.getPackageManager()).toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(ResolveInfo resolveInfo, String str, String str2) {
        C2955d.e eVar = this.f39294b;
        if (eVar != null) {
            eVar.e(str, str2, null);
        } else {
            C2961j.i("Shared link with " + str2);
        }
        if (resolveInfo instanceof f) {
            o(str, this.f39303k.s());
            return;
        }
        this.f39296d.setPackage(resolveInfo.activityInfo.packageName);
        String strT = this.f39303k.t();
        String strS = this.f39303k.s();
        if (strT != null && strT.trim().length() > 0) {
            this.f39296d.putExtra("android.intent.extra.SUBJECT", strT);
        }
        this.f39296d.putExtra("android.intent.extra.TEXT", strS + "\n" + str);
        this.f39299g.startActivity(this.f39296d);
    }

    void p(boolean z10) {
        DialogC2952a dialogC2952a = this.f39293a;
        if (dialogC2952a == null || !dialogC2952a.isShowing()) {
            return;
        }
        if (z10) {
            this.f39293a.cancel();
        } else {
            this.f39293a.dismiss();
        }
    }

    Dialog v(C2966o c2966o) {
        this.f39303k = c2966o;
        this.f39299g = c2966o.d();
        this.f39294b = c2966o.e();
        c2966o.f();
        Intent intent = new Intent("android.intent.action.SEND");
        this.f39296d = intent;
        intent.setType("text/plain");
        this.f39301i = c2966o.x();
        this.f39306n = c2966o.n();
        this.f39307o = c2966o.l();
        this.f39302j = c2966o.m();
        try {
            q(c2966o.r());
        } catch (Exception e10) {
            C2961j.b("Caught Exception" + e10.getMessage());
            C2955d.e eVar = this.f39294b;
            if (eVar != null) {
                eVar.e(null, null, new C2958g("Trouble sharing link", -110));
            } else {
                C2961j.j("Unable create share options. Couldn't find applications on device to share the link.");
            }
        }
        return this.f39293a;
    }

    /* JADX INFO: compiled from: ShareLinkManager.java */
    private class e extends BaseAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f39319q;

        private e() {
            this.f39319q = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return L.this.f39295c.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return L.this.f39295c.get(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            h hVar;
            if (view == null) {
                L l10 = L.this;
                hVar = l10.new h(l10.f39299g);
            } else {
                hVar = (h) view;
            }
            ResolveInfo resolveInfo = (ResolveInfo) L.this.f39295c.get(i10);
            hVar.a(resolveInfo.loadLabel(L.this.f39299g.getPackageManager()).toString(), resolveInfo.loadIcon(L.this.f39299g.getPackageManager()), i10 == this.f39319q);
            hVar.setTag(resolveInfo);
            return hVar;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return this.f39319q < 0;
        }

        /* synthetic */ e(L l10, a aVar) {
            this();
        }
    }
}
