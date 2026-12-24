package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.T;
import androidx.core.view.C1382f0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    NestedScrollView f13664A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f13666C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ImageView f13667D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f13668E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextView f13669F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private View f13670G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    ListAdapter f13671H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f13673J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f13674K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f13675L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f13676M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f13677N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f13678O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f13679P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    Handler f13681R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p f13684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f13685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f13687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f13688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f13689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f13690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f13692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f13694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f13695m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f13697o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f13698p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f13699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f13700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f13701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f13702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f13703u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f13704v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f13705w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f13706x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f13707y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f13708z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f13696n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f13665B = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f13672I = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f13680Q = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f13682S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f13709q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f13710u;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p067e.j.f31552c2);
            this.f13710u = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p067e.j.f31557d2, -1);
            this.f13709q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p067e.j.f31562e2, -1);
        }

        public void a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f13709q, getPaddingRight(), z11 ? getPaddingBottom() : this.f13710u);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f13697o && (message3 = alertController.f13699q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f13701s || (message2 = alertController.f13703u) == null) {
                messageObtain = (view != alertController.f13705w || (message = alertController.f13707y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f13681R.obtainMessage(1, alertController2.f13684b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f13712A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f13713B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f13714C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f13715D;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean[] f13717F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f13718G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f13719H;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f13721J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public Cursor f13722K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f13723L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public String f13724M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f13725N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f13727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f13728b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f13730d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f13732f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f13733g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f13734h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f13735i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f13736j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f13737k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f13738l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f13739m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f13740n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f13741o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f13742p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f13743q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f13745s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f13746t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f13747u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f13748v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f13749w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f13750x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f13751y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f13752z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13729c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13731e = 0;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f13716E = false;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f13720I = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public boolean f13726O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f13744r = true;

        class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ RecycleListView f13753q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f13753q = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.f13717F;
                if (zArr != null && zArr[i10]) {
                    this.f13753q.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0183b extends CursorAdapter {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f13755q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private final int f13756u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ RecycleListView f13757v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ AlertController f13758w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0183b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f13757v = recycleListView;
                this.f13758w = alertController;
                Cursor cursor2 = getCursor();
                this.f13755q = cursor2.getColumnIndexOrThrow(b.this.f13723L);
                this.f13756u = cursor2.getColumnIndexOrThrow(b.this.f13724M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f13755q));
                this.f13757v.setItemChecked(cursor.getPosition(), cursor.getInt(this.f13756u) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f13728b.inflate(this.f13758w.f13676M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ AlertController f13760q;

            c(AlertController alertController) {
                this.f13760q = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                b.this.f13750x.onClick(this.f13760q.f13684b, i10);
                if (b.this.f13719H) {
                    return;
                }
                this.f13760q.f13684b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ RecycleListView f13762q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ AlertController f13763u;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f13762q = recycleListView;
                this.f13763u = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.f13717F;
                if (zArr != null) {
                    zArr[i10] = this.f13762q.isItemChecked(i10);
                }
                b.this.f13721J.onClick(this.f13763u.f13684b, i10, this.f13762q.isItemChecked(i10));
            }
        }

        public b(Context context) {
            this.f13727a = context;
            this.f13728b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f13728b.inflate(alertController.f13675L, (ViewGroup) null);
            if (this.f13718G) {
                dVar = this.f13722K == null ? new a(this.f13727a, alertController.f13676M, R.id.text1, this.f13748v, recycleListView) : new C0183b(this.f13727a, this.f13722K, false, recycleListView, alertController);
            } else {
                int i10 = this.f13719H ? alertController.f13677N : alertController.f13678O;
                if (this.f13722K != null) {
                    dVar = new SimpleCursorAdapter(this.f13727a, i10, this.f13722K, new String[]{this.f13723L}, new int[]{R.id.text1});
                } else {
                    dVar = this.f13749w;
                    if (dVar == null) {
                        dVar = new d(this.f13727a, i10, R.id.text1, this.f13748v);
                    }
                }
            }
            alertController.f13671H = dVar;
            alertController.f13672I = this.f13720I;
            if (this.f13750x != null) {
                recycleListView.setOnItemClickListener(new c(alertController));
            } else if (this.f13721J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f13725N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f13719H) {
                recycleListView.setChoiceMode(1);
            } else if (this.f13718G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f13689g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f13733g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f13732f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f13730d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i10 = this.f13729c;
                if (i10 != 0) {
                    alertController.l(i10);
                }
                int i11 = this.f13731e;
                if (i11 != 0) {
                    alertController.l(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f13734h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f13735i;
            if (charSequence3 != null || this.f13736j != null) {
                alertController.j(-1, charSequence3, this.f13737k, null, this.f13736j);
            }
            CharSequence charSequence4 = this.f13738l;
            if (charSequence4 != null || this.f13739m != null) {
                alertController.j(-2, charSequence4, this.f13740n, null, this.f13739m);
            }
            CharSequence charSequence5 = this.f13741o;
            if (charSequence5 != null || this.f13742p != null) {
                alertController.j(-3, charSequence5, this.f13743q, null, this.f13742p);
            }
            if (this.f13748v != null || this.f13722K != null || this.f13749w != null) {
                b(alertController);
            }
            View view2 = this.f13752z;
            if (view2 != null) {
                if (this.f13716E) {
                    alertController.s(view2, this.f13712A, this.f13713B, this.f13714C, this.f13715D);
                    return;
                } else {
                    alertController.r(view2);
                    return;
                }
            }
            int i12 = this.f13751y;
            if (i12 != 0) {
                alertController.q(i12);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<DialogInterface> f13765a;

        public c(DialogInterface dialogInterface) {
            this.f13765a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f13765a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, p pVar, Window window) {
        this.f13683a = context;
        this.f13684b = pVar;
        this.f13685c = window;
        this.f13681R = new c(pVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p067e.j.f31442F, p067e.a.f31261n, 0);
        this.f13673J = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31447G, 0);
        this.f13674K = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31457I, 0);
        this.f13675L = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31467K, 0);
        this.f13676M = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31472L, 0);
        this.f13677N = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31482N, 0);
        this.f13678O = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31462J, 0);
        this.f13679P = typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31477M, true);
        this.f13686d = typedArrayObtainStyledAttributes.getDimensionPixelSize(p067e.j.f31452H, 0);
        typedArrayObtainStyledAttributes.recycle();
        pVar.k(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i10 = this.f13674K;
        if (i10 == 0) {
            return this.f13673J;
        }
        return this.f13680Q == 1 ? i10 : this.f13673J;
    }

    private void o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f13685c.findViewById(p067e.f.f31376v);
        View viewFindViewById2 = this.f13685c.findViewById(p067e.f.f31375u);
        C1382f0.G0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f13697o = button;
        button.setOnClickListener(this.f13682S);
        if (TextUtils.isEmpty(this.f13698p) && this.f13700r == null) {
            this.f13697o.setVisibility(8);
            i10 = 0;
        } else {
            this.f13697o.setText(this.f13698p);
            Drawable drawable = this.f13700r;
            if (drawable != null) {
                int i11 = this.f13686d;
                drawable.setBounds(0, 0, i11, i11);
                this.f13697o.setCompoundDrawables(this.f13700r, null, null, null);
            }
            this.f13697o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f13701s = button2;
        button2.setOnClickListener(this.f13682S);
        if (TextUtils.isEmpty(this.f13702t) && this.f13704v == null) {
            this.f13701s.setVisibility(8);
        } else {
            this.f13701s.setText(this.f13702t);
            Drawable drawable2 = this.f13704v;
            if (drawable2 != null) {
                int i12 = this.f13686d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f13701s.setCompoundDrawables(this.f13704v, null, null, null);
            }
            this.f13701s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f13705w = button3;
        button3.setOnClickListener(this.f13682S);
        if (TextUtils.isEmpty(this.f13706x) && this.f13708z == null) {
            this.f13705w.setVisibility(8);
        } else {
            this.f13705w.setText(this.f13706x);
            Drawable drawable3 = this.f13708z;
            if (drawable3 != null) {
                int i13 = this.f13686d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f13705w.setCompoundDrawables(this.f13708z, null, null, null);
            }
            this.f13705w.setVisibility(0);
            i10 |= 4;
        }
        if (y(this.f13683a)) {
            if (i10 == 1) {
                b(this.f13697o);
            } else if (i10 == 2) {
                b(this.f13701s);
            } else if (i10 == 4) {
                b(this.f13705w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f13685c.findViewById(p067e.f.f31377w);
        this.f13664A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f13664A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f13669F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f13688f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f13664A.removeView(this.f13669F);
        if (this.f13689g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f13664A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f13664A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f13689g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f13690h;
        if (viewInflate == null) {
            viewInflate = this.f13691i != 0 ? LayoutInflater.from(this.f13683a).inflate(this.f13691i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f13685c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f13685c.findViewById(p067e.f.f31369o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f13696n) {
            frameLayout.setPadding(this.f13692j, this.f13693k, this.f13694l, this.f13695m);
        }
        if (this.f13689g != null) {
            ((LinearLayout.LayoutParams) ((T.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f13670G != null) {
            viewGroup.addView(this.f13670G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f13685c.findViewById(p067e.f.f31353O).setVisibility(8);
            return;
        }
        this.f13667D = (ImageView) this.f13685c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f13687e) || !this.f13679P) {
            this.f13685c.findViewById(p067e.f.f31353O).setVisibility(8);
            this.f13667D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f13685c.findViewById(p067e.f.f31365k);
        this.f13668E = textView;
        textView.setText(this.f13687e);
        int i10 = this.f13665B;
        if (i10 != 0) {
            this.f13667D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f13666C;
        if (drawable != null) {
            this.f13667D.setImageDrawable(drawable);
        } else {
            this.f13668E.setPadding(this.f13667D.getPaddingLeft(), this.f13667D.getPaddingTop(), this.f13667D.getPaddingRight(), this.f13667D.getPaddingBottom());
            this.f13667D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f13685c.findViewById(p067e.f.f31374t);
        View viewFindViewById4 = viewFindViewById3.findViewById(p067e.f.f31354P);
        View viewFindViewById5 = viewFindViewById3.findViewById(p067e.f.f31368n);
        View viewFindViewById6 = viewFindViewById3.findViewById(p067e.f.f31366l);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(p067e.f.f31370p);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(p067e.f.f31354P);
        View viewFindViewById8 = viewGroup.findViewById(p067e.f.f31368n);
        View viewFindViewById9 = viewGroup.findViewById(p067e.f.f31366l);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(p067e.f.f31349K)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f13664A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f13688f == null && this.f13689g == null) ? null : viewGroupH.findViewById(p067e.f.f31352N);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(p067e.f.f31350L)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f13689g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f13689g;
            if (view == null) {
                view = this.f13664A;
            }
            if (view != null) {
                o(viewGroupH2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f13689g;
        if (listView2 == null || (listAdapter = this.f13671H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f13672I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p067e.a.f31260m, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f13683a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f13689g;
    }

    public void e() {
        this.f13684b.setContentView(i());
        x();
    }

    public boolean f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f13664A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f13664A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f13681R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f13706x = charSequence;
            this.f13707y = message;
            this.f13708z = drawable;
        } else if (i10 == -2) {
            this.f13702t = charSequence;
            this.f13703u = message;
            this.f13704v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f13698p = charSequence;
            this.f13699q = message;
            this.f13700r = drawable;
        }
    }

    public void k(View view) {
        this.f13670G = view;
    }

    public void l(int i10) {
        this.f13666C = null;
        this.f13665B = i10;
        ImageView imageView = this.f13667D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f13667D.setImageResource(this.f13665B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f13666C = drawable;
        this.f13665B = 0;
        ImageView imageView = this.f13667D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f13667D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f13688f = charSequence;
        TextView textView = this.f13669F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f13687e = charSequence;
        TextView textView = this.f13668E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i10) {
        this.f13690h = null;
        this.f13691i = i10;
        this.f13696n = false;
    }

    public void r(View view) {
        this.f13690h = view;
        this.f13691i = 0;
        this.f13696n = false;
    }

    public void s(View view, int i10, int i11, int i12, int i13) {
        this.f13690h = view;
        this.f13691i = 0;
        this.f13696n = true;
        this.f13692j = i10;
        this.f13693k = i11;
        this.f13694l = i12;
        this.f13695m = i13;
    }
}
