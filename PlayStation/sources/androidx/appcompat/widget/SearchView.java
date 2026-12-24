package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends T implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    static final o f14456I0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private Runnable f14457A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f14458B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private final View.OnClickListener f14459C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    View.OnKeyListener f14460D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f14461E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f14462F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f14463G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private TextWatcher f14464H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    final SearchAutoComplete f14465I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final View f14466J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final View f14467K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final View f14468L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final ImageView f14469M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final ImageView f14470N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    final ImageView f14471O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    final ImageView f14472P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final View f14473Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private q f14474R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Rect f14475S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Rect f14476T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int[] f14477U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int[] f14478V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final ImageView f14479W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final Drawable f14480a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final int f14481b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final int f14482c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Intent f14483d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final Intent f14484e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CharSequence f14485f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private m f14486g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private l f14487h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    View.OnFocusChangeListener f14488i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View.OnClickListener f14489j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f14490k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f14491l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    G0.a f14492m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f14493n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f14494o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f14495p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f14496q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f14497r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f14498s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private CharSequence f14499t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private CharSequence f14500u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f14501v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f14502w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    SearchableInfo f14503x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private Bundle f14504y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Runnable f14505z0;

    public static class SearchAutoComplete extends C1349d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final Runnable f14506A;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f14507x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private SearchView f14508y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f14509z;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, p067e.a.f31263p);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f14456I0.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f14509z) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f14509z = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f14507x <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C1349d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f14509z) {
                removeCallbacks(this.f14506A);
                post(this.f14506A);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f14508y.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f14508y.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f14508y.hasFocus() && getVisibility() == 0) {
                this.f14509z = true;
                if (SearchView.M(getContext())) {
                    b();
                }
            }
        }

        void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f14509z = false;
                removeCallbacks(this.f14506A);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f14509z = true;
                    return;
                }
                this.f14509z = false;
                removeCallbacks(this.f14506A);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f14508y = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f14507x = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f14506A = new a();
            this.f14507x = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.f0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            G0.a aVar = SearchView.this.f14492m0;
            if (aVar instanceof b0) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f14488i0;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.B();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f14469M) {
                searchView.V();
                return;
            }
            if (view == searchView.f14471O) {
                searchView.R();
                return;
            }
            if (view == searchView.f14470N) {
                searchView.W();
            } else if (view == searchView.f14472P) {
                searchView.a0();
            } else if (view == searchView.f14465I) {
                searchView.H();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f14503x0 == null) {
                return false;
            }
            if (searchView.f14465I.isPopupShowing() && SearchView.this.f14465I.getListSelection() != -1) {
                return SearchView.this.X(view, i10, keyEvent);
            }
            if (SearchView.this.f14465I.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.f14465I.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.S(i10, 0, null);
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
        boolean a();
    }

    public interface m {
        boolean a(String str);

        boolean b(String str);
    }

    public interface n {
    }

    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f14521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f14522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f14523c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        o() {
            this.f14521a = null;
            this.f14522b = null;
            this.f14523c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f14521a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f14522b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f14523c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f14522b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f14521a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f14523c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    static class p extends I0.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f14524v;

        class a implements Parcelable.ClassLoaderCreator<p> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f14524v + "}";
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f14524v));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f14524v = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    private static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f14525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f14526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f14527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f14528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f14529e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14530f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f14529e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f14526b = new Rect();
            this.f14528d = new Rect();
            this.f14527c = new Rect();
            a(rect, rect2);
            this.f14525a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f14526b.set(rect);
            this.f14528d.set(rect);
            Rect rect3 = this.f14528d;
            int i10 = this.f14529e;
            rect3.inset(-i10, -i10);
            this.f14527c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f14530f;
                    if (z11 && !this.f14528d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f14530f;
                    this.f14530f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f14526b.contains(x10, y10)) {
                this.f14530f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f14527c.contains(x10, y10)) {
                Rect rect = this.f14527c;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f14525a.getWidth() / 2, this.f14525a.getHeight() / 2);
            }
            return this.f14525a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f14456I0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private Intent C(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f14500u0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f14504y0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f14503x0.getSearchActivity());
        return intent;
    }

    private Intent D(Cursor cursor, int i10, String str) {
        int position;
        String strO;
        try {
            String strO2 = b0.o(cursor, "suggest_intent_action");
            if (strO2 == null) {
                strO2 = this.f14503x0.getSuggestIntentAction();
            }
            if (strO2 == null) {
                strO2 = "android.intent.action.SEARCH";
            }
            String str2 = strO2;
            String strO3 = b0.o(cursor, "suggest_intent_data");
            if (strO3 == null) {
                strO3 = this.f14503x0.getSuggestIntentData();
            }
            if (strO3 != null && (strO = b0.o(cursor, "suggest_intent_data_id")) != null) {
                strO3 = strO3 + "/" + Uri.encode(strO);
            }
            return C(str2, strO3 == null ? null : Uri.parse(strO3), b0.o(cursor, "suggest_intent_extra_data"), b0.o(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            return null;
        }
    }

    private Intent E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f14504y0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent F(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void G() {
        this.f14465I.dismissDropDown();
    }

    private void I(View view, Rect rect) {
        view.getLocationInWindow(this.f14477U);
        getLocationInWindow(this.f14478V);
        int[] iArr = this.f14477U;
        int i10 = iArr[1];
        int[] iArr2 = this.f14478V;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f14490k0 || this.f14480a0 == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f14465I.getTextSize()) * 1.25d);
        this.f14480a0.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f14480a0), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        Intent intent;
        SearchableInfo searchableInfo = this.f14503x0;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        if (this.f14503x0.getVoiceSearchLaunchWebSearch()) {
            intent = this.f14483d0;
        } else {
            intent = this.f14503x0.getVoiceSearchLaunchRecognizer() ? this.f14484e0 : null;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    static boolean M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.f14493n0 || this.f14498s0) && !L();
    }

    private void O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    private boolean Q(int i10, int i11, String str) {
        Cursor cursorB = this.f14492m0.b();
        if (cursorB == null || !cursorB.moveToPosition(i10)) {
            return false;
        }
        O(D(cursorB, i11, str));
        return true;
    }

    private void b0() {
        post(this.f14505z0);
    }

    private void c0(int i10) {
        Editable text = this.f14465I.getText();
        Cursor cursorB = this.f14492m0.b();
        if (cursorB == null) {
            return;
        }
        if (!cursorB.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceC = this.f14492m0.c(cursorB);
        if (charSequenceC != null) {
            setQuery(charSequenceC);
        } else {
            setQuery(text);
        }
    }

    private void e0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f14465I.getText());
        this.f14471O.setVisibility(!zIsEmpty || (this.f14490k0 && !this.f14501v0) ? 0 : 8);
        Drawable drawable = this.f14471O.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f14465I;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(p067e.d.f31289g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(p067e.d.f31290h);
    }

    private void h0() {
        this.f14465I.setThreshold(this.f14503x0.getSuggestThreshold());
        this.f14465I.setImeOptions(this.f14503x0.getImeOptions());
        int inputType = this.f14503x0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f14503x0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f14465I.setInputType(inputType);
        G0.a aVar = this.f14492m0;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f14503x0.getSuggestAuthority() != null) {
            b0 b0Var = new b0(getContext(), this, this.f14503x0, this.f14458B0);
            this.f14492m0 = b0Var;
            this.f14465I.setAdapter(b0Var);
            ((b0) this.f14492m0).x(this.f14495p0 ? 2 : 1);
        }
    }

    private void i0() {
        this.f14468L.setVisibility((N() && (this.f14470N.getVisibility() == 0 || this.f14472P.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z10) {
        this.f14470N.setVisibility((this.f14493n0 && N() && hasFocus() && (z10 || !this.f14498s0)) ? 0 : 8);
    }

    private void k0(boolean z10) {
        this.f14491l0 = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f14465I.getText());
        this.f14469M.setVisibility(i11);
        j0(!zIsEmpty);
        this.f14466J.setVisibility(z10 ? 8 : 0);
        if (this.f14479W.getDrawable() != null && !this.f14490k0) {
            i10 = 0;
        }
        this.f14479W.setVisibility(i10);
        e0();
        l0(zIsEmpty);
        i0();
    }

    private void l0(boolean z10) {
        int i10 = 8;
        if (this.f14498s0 && !L() && z10) {
            this.f14470N.setVisibility(8);
            i10 = 0;
        }
        this.f14472P.setVisibility(i10);
    }

    private void setQuery(CharSequence charSequence) {
        this.f14465I.setText(charSequence);
        this.f14465I.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.f14473Q.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f14467K.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = o0.b(this);
            int dimensionPixelSize = this.f14490k0 ? resources.getDimensionPixelSize(p067e.d.f31287e) + resources.getDimensionPixelSize(p067e.d.f31288f) : 0;
            this.f14465I.getDropDownBackground().getPadding(rect);
            this.f14465I.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f14465I.setDropDownWidth((((this.f14473Q.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f14465I);
            return;
        }
        o oVar = f14456I0;
        oVar.b(this.f14465I);
        oVar.a(this.f14465I);
    }

    public boolean L() {
        return this.f14491l0;
    }

    void P(int i10, String str, String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.f14465I.getText())) {
            this.f14465I.setText("");
            this.f14465I.requestFocus();
            this.f14465I.setImeVisibility(true);
        } else if (this.f14490k0) {
            l lVar = this.f14487h0;
            if (lVar == null || !lVar.a()) {
                clearFocus();
                k0(true);
            }
        }
    }

    boolean S(int i10, int i11, String str) {
        Q(i10, 0, null);
        this.f14465I.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i10) {
        c0(i10);
        return true;
    }

    protected void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f14465I.requestFocus();
        this.f14465I.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f14489j0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.f14465I.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f14486g0;
        if (mVar == null || !mVar.b(text.toString())) {
            if (this.f14503x0 != null) {
                P(0, null, text.toString());
            }
            this.f14465I.setImeVisibility(false);
            G();
        }
    }

    boolean X(View view, int i10, KeyEvent keyEvent) {
        if (this.f14503x0 != null && this.f14492m0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return S(this.f14465I.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f14465I.setSelection(i10 == 21 ? 0 : this.f14465I.length());
                this.f14465I.setListSelection(0);
                this.f14465I.clearListSelection();
                this.f14465I.b();
                return true;
            }
            if (i10 == 19) {
                this.f14465I.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.f14465I.getText();
        this.f14500u0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        j0(!zIsEmpty);
        l0(zIsEmpty);
        e0();
        i0();
        if (this.f14486g0 != null && !TextUtils.equals(charSequence, this.f14499t0)) {
            this.f14486g0.a(charSequence.toString());
        }
        this.f14499t0 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f14465I.hasFocus()) {
            H();
        }
    }

    void a0() {
        SearchableInfo searchableInfo = this.f14503x0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(F(this.f14483d0, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(E(this.f14484e0, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void c() {
        if (this.f14501v0) {
            return;
        }
        this.f14501v0 = true;
        int imeOptions = this.f14465I.getImeOptions();
        this.f14502w0 = imeOptions;
        this.f14465I.setImeOptions(imeOptions | 33554432);
        this.f14465I.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f14496q0 = true;
        super.clearFocus();
        this.f14465I.clearFocus();
        this.f14465I.setImeVisibility(false);
        this.f14496q0 = false;
    }

    public void d0(CharSequence charSequence, boolean z10) {
        this.f14465I.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f14465I;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f14500u0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    @Override // androidx.appcompat.view.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f14465I.setImeOptions(this.f14502w0);
        this.f14501v0 = false;
    }

    void f0() {
        int[] iArr = this.f14465I.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f14467K.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f14468L.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f14465I.getImeOptions();
    }

    public int getInputType() {
        return this.f14465I.getInputType();
    }

    public int getMaxWidth() {
        return this.f14497r0;
    }

    public CharSequence getQuery() {
        return this.f14465I.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f14494o0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f14503x0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f14485f0 : getContext().getText(this.f14503x0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f14482c0;
    }

    int getSuggestionRowLayout() {
        return this.f14481b0;
    }

    public G0.a getSuggestionsAdapter() {
        return this.f14492m0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f14505z0);
        post(this.f14457A0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.T, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            I(this.f14465I, this.f14475S);
            Rect rect = this.f14476T;
            Rect rect2 = this.f14475S;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.f14474R;
            if (qVar != null) {
                qVar.a(this.f14476T, this.f14475S);
                return;
            }
            q qVar2 = new q(this.f14476T, this.f14475S, this.f14465I);
            this.f14474R = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    @Override // androidx.appcompat.widget.T, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        if (L()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f14497r0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f14497r0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f14497r0) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.a());
        k0(pVar.f14524v);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f14524v = L();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f14496q0 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f14465I.requestFocus(i10, rect);
        if (zRequestFocus) {
            k0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f14504y0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f14490k0 == z10) {
            return;
        }
        this.f14490k0 = z10;
        k0(z10);
        g0();
    }

    public void setImeOptions(int i10) {
        this.f14465I.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f14465I.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f14497r0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f14487h0 = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f14488i0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f14486g0 = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f14489j0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f14494o0 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f14495p0 = z10;
        G0.a aVar = this.f14492m0;
        if (aVar instanceof b0) {
            ((b0) aVar).x(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f14503x0 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean zK = K();
        this.f14498s0 = zK;
        if (zK) {
            this.f14465I.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f14493n0 = z10;
        k0(L());
    }

    public void setSuggestionsAdapter(G0.a aVar) {
        this.f14492m0 = aVar;
        this.f14465I.setAdapter(aVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31241J);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14475S = new Rect();
        this.f14476T = new Rect();
        this.f14477U = new int[2];
        this.f14478V = new int[2];
        this.f14505z0 = new b();
        this.f14457A0 = new c();
        this.f14458B0 = new WeakHashMap<>();
        f fVar = new f();
        this.f14459C0 = fVar;
        this.f14460D0 = new g();
        h hVar = new h();
        this.f14461E0 = hVar;
        i iVar = new i();
        this.f14462F0 = iVar;
        j jVar = new j();
        this.f14463G0 = jVar;
        this.f14464H0 = new a();
        h0 h0VarV = h0.v(context, attributeSet, p067e.j.f31567f2, i10, 0);
        C1382f0.l0(this, context, p067e.j.f31567f2, attributeSet, h0VarV.r(), i10, 0);
        LayoutInflater.from(context).inflate(h0VarV.n(p067e.j.f31617p2, p067e.g.f31398r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(p067e.f.f31342D);
        this.f14465I = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f14466J = findViewById(p067e.f.f31380z);
        View viewFindViewById = findViewById(p067e.f.f31341C);
        this.f14467K = viewFindViewById;
        View viewFindViewById2 = findViewById(p067e.f.f31348J);
        this.f14468L = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(p067e.f.f31378x);
        this.f14469M = imageView;
        ImageView imageView2 = (ImageView) findViewById(p067e.f.f31339A);
        this.f14470N = imageView2;
        ImageView imageView3 = (ImageView) findViewById(p067e.f.f31379y);
        this.f14471O = imageView3;
        ImageView imageView4 = (ImageView) findViewById(p067e.f.f31343E);
        this.f14472P = imageView4;
        ImageView imageView5 = (ImageView) findViewById(p067e.f.f31340B);
        this.f14479W = imageView5;
        C1382f0.r0(viewFindViewById, h0VarV.g(p067e.j.f31622q2));
        C1382f0.r0(viewFindViewById2, h0VarV.g(p067e.j.f31642u2));
        imageView.setImageDrawable(h0VarV.g(p067e.j.f31637t2));
        imageView2.setImageDrawable(h0VarV.g(p067e.j.f31607n2));
        imageView3.setImageDrawable(h0VarV.g(p067e.j.f31592k2));
        imageView4.setImageDrawable(h0VarV.g(p067e.j.f31652w2));
        imageView5.setImageDrawable(h0VarV.g(p067e.j.f31637t2));
        this.f14480a0 = h0VarV.g(p067e.j.f31632s2);
        m0.a(imageView, getResources().getString(p067e.h.f31413n));
        this.f14481b0 = h0VarV.n(p067e.j.f31647v2, p067e.g.f31397q);
        this.f14482c0 = h0VarV.n(p067e.j.f31597l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f14464H0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f14460D0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(h0VarV.a(p067e.j.f31612o2, true));
        int iF = h0VarV.f(p067e.j.f31577h2, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f14485f0 = h0VarV.p(p067e.j.f31602m2);
        this.f14494o0 = h0VarV.p(p067e.j.f31627r2);
        int iK = h0VarV.k(p067e.j.f31587j2, -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = h0VarV.k(p067e.j.f31582i2, -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(h0VarV.a(p067e.j.f31572g2, true));
        h0VarV.x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f14483d0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f14484e0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f14473Q = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f14490k0);
        g0();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.Y(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.T(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public void setOnSuggestionListener(n nVar) {
    }
}
