package com.facebook.react.devsupport;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.method.LinkMovementMethod;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.react.C1934n;
import com.facebook.react.C1936p;
import org.json.JSONObject;

/* JADX INFO: compiled from: RedBoxContentView.java */
/* JADX INFO: loaded from: classes2.dex */
public class Q extends LinearLayout implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ProgressBar f24585A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private View f24586B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f24587C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private j6.i.a f24588D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private View.OnClickListener f24589E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p151j6.i f24590q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p151j6.d f24591u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ListView f24592v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Button f24593w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Button f24594x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Button f24595y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f24596z;

    /* JADX INFO: compiled from: RedBoxContentView.java */
    class a implements j6.i.a {
        a() {
        }
    }

    /* JADX INFO: compiled from: RedBoxContentView.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Q.this.f24590q == null || !Q.this.f24590q.c() || Q.this.f24587C) {
                return;
            }
            Q.this.f24587C = true;
            ((TextView) p009a6.a.c(Q.this.f24596z)).setText("Reporting...");
            ((TextView) p009a6.a.c(Q.this.f24596z)).setVisibility(0);
            ((ProgressBar) p009a6.a.c(Q.this.f24585A)).setVisibility(0);
            ((View) p009a6.a.c(Q.this.f24586B)).setVisibility(0);
            ((Button) p009a6.a.c(Q.this.f24595y)).setEnabled(false);
            Q.this.f24590q.b(view.getContext(), (String) p009a6.a.c(Q.this.f24591u.m()), (p151j6.j[]) p009a6.a.c(Q.this.f24591u.C()), Q.this.f24591u.w(), (j6.i.a) p009a6.a.c(Q.this.f24588D));
        }
    }

    /* JADX INFO: compiled from: RedBoxContentView.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((p151j6.d) p009a6.a.c(Q.this.f24591u)).s();
        }
    }

    /* JADX INFO: compiled from: RedBoxContentView.java */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((p151j6.d) p009a6.a.c(Q.this.f24591u)).q();
        }
    }

    /* JADX INFO: compiled from: RedBoxContentView.java */
    private static class e extends AsyncTask<p151j6.j, Void, Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ke.x f24601b = ke.x.f("application/json; charset=utf-8");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p151j6.d f24602a;

        private static JSONObject b(p151j6.j jVar) {
            return new JSONObject(p058d6.d.g("file", jVar.getFile(), "methodName", jVar.b(), "lineNumber", Integer.valueOf(jVar.a()), "column", Integer.valueOf(jVar.getColumn())));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(p151j6.j... jVarArr) {
            try {
                String string = Uri.parse(this.f24602a.w()).buildUpon().path("/open-stack-frame").query(null).build().toString();
                ke.z zVar = new ke.z();
                for (p151j6.j jVar : jVarArr) {
                    zVar.a(new ke.B.a().l(string).h(ke.C.c(f24601b, b(jVar).toString())).b()).c();
                }
            } catch (Exception e10) {
                M4.a.n("ReactNative", "Could not open stack frame", e10);
            }
            return null;
        }

        private e(p151j6.d dVar) {
            this.f24602a = dVar;
        }
    }

    /* JADX INFO: compiled from: RedBoxContentView.java */
    private static class f extends BaseAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f24603q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final p151j6.j[] f24604u;

        /* JADX INFO: compiled from: RedBoxContentView.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextView f24605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final TextView f24606b;

            private a(View view) {
                this.f24605a = (TextView) view.findViewById(C1934n.f24969t);
                this.f24606b = (TextView) view.findViewById(C1934n.f24968s);
            }
        }

        public f(String str, p151j6.j[] jVarArr) {
            this.f24603q = str;
            this.f24604u = jVarArr;
            p009a6.a.c(str);
            p009a6.a.c(jVarArr);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f24604u.length + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return i10 == 0 ? this.f24603q : this.f24604u[i10 - 1];
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return i10 == 0 ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (i10 == 0) {
                TextView textView = view != null ? (TextView) view : (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C1936p.f24980d, viewGroup, false);
                String str = this.f24603q;
                if (str == null) {
                    str = "<unknown title>";
                }
                textView.setText(str.replaceAll("\\x1b\\[[0-9;]*m", ""));
                return textView;
            }
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(C1936p.f24979c, viewGroup, false);
                view.setTag(new a(view));
            }
            p151j6.j jVar = this.f24604u[i10 - 1];
            a aVar = (a) view.getTag();
            aVar.f24605a.setText(jVar.b());
            aVar.f24606b.setText(X.b(jVar));
            aVar.f24605a.setTextColor(jVar.d() ? -5592406 : -1);
            aVar.f24606b.setTextColor(jVar.d() ? -8355712 : -5000269);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return i10 > 0;
        }
    }

    public Q(Context context) {
        super(context);
        this.f24587C = false;
        this.f24588D = new a();
        this.f24589E = new b();
    }

    public void j() {
        LayoutInflater.from(getContext()).inflate(C1936p.f24981e, this);
        ListView listView = (ListView) findViewById(C1934n.f24943A);
        this.f24592v = listView;
        listView.setOnItemClickListener(this);
        Button button = (Button) findViewById(C1934n.f24973x);
        this.f24593w = button;
        button.setOnClickListener(new c());
        Button button2 = (Button) findViewById(C1934n.f24970u);
        this.f24594x = button2;
        button2.setOnClickListener(new d());
        p151j6.i iVar = this.f24590q;
        if (iVar == null || !iVar.c()) {
            return;
        }
        this.f24585A = (ProgressBar) findViewById(C1934n.f24972w);
        this.f24586B = findViewById(C1934n.f24971v);
        TextView textView = (TextView) findViewById(C1934n.f24975z);
        this.f24596z = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        this.f24596z.setHighlightColor(0);
        Button button3 = (Button) findViewById(C1934n.f24974y);
        this.f24595y = button3;
        button3.setOnClickListener(this.f24589E);
    }

    public void k() {
        String strM = this.f24591u.m();
        p151j6.j[] jVarArrC = this.f24591u.C();
        p151j6.f fVarV = this.f24591u.v();
        Pair<String, p151j6.j[]> pairT = this.f24591u.t(Pair.create(strM, jVarArrC));
        n((String) pairT.first, (p151j6.j[]) pairT.second);
        p151j6.i iVarZ = this.f24591u.z();
        if (iVarZ != null) {
            iVarZ.a(strM, jVarArrC, fVarV);
            l();
        }
    }

    public void l() {
        p151j6.i iVar = this.f24590q;
        if (iVar == null || !iVar.c()) {
            return;
        }
        this.f24587C = false;
        ((TextView) p009a6.a.c(this.f24596z)).setVisibility(8);
        ((ProgressBar) p009a6.a.c(this.f24585A)).setVisibility(8);
        ((View) p009a6.a.c(this.f24586B)).setVisibility(8);
        ((Button) p009a6.a.c(this.f24595y)).setVisibility(0);
        ((Button) p009a6.a.c(this.f24595y)).setEnabled(true);
    }

    public Q m(p151j6.d dVar) {
        this.f24591u = dVar;
        return this;
    }

    public void n(String str, p151j6.j[] jVarArr) {
        this.f24592v.setAdapter((ListAdapter) new f(str, jVarArr));
    }

    public Q o(p151j6.i iVar) {
        this.f24590q = iVar;
        return this;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        new e((p151j6.d) p009a6.a.c(this.f24591u)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (p151j6.j) this.f24592v.getAdapter().getItem(i10));
    }
}
