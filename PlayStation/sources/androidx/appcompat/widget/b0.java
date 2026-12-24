package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SuggestionsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class b0 extends G0.c implements View.OnClickListener {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final SearchView f14751E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final SearchableInfo f14752F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Context f14753G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f14754H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final int f14755I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f14756J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f14757K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private ColorStateList f14758L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f14759M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f14760N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f14761O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f14762P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f14763Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f14764R;

    /* JADX INFO: compiled from: SuggestionsAdapter.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f14765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f14766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f14767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f14768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f14769e;

        public a(View view) {
            this.f14765a = (TextView) view.findViewById(R.id.text1);
            this.f14766b = (TextView) view.findViewById(R.id.text2);
            this.f14767c = (ImageView) view.findViewById(R.id.icon1);
            this.f14768d = (ImageView) view.findViewById(R.id.icon2);
            this.f14769e = (ImageView) view.findViewById(p067e.f.f31372r);
        }
    }

    public b0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f14756J = false;
        this.f14757K = 1;
        this.f14759M = -1;
        this.f14760N = -1;
        this.f14761O = -1;
        this.f14762P = -1;
        this.f14763Q = -1;
        this.f14764R = -1;
        this.f14751E = searchView;
        this.f14752F = searchableInfo;
        this.f14755I = searchView.getSuggestionCommitIconResId();
        this.f14753G = context;
        this.f14754H = weakHashMap;
    }

    private void A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f14754H.put(str, drawable.getConstantState());
        }
    }

    private void B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable k(String str) {
        Drawable.ConstantState constantState = this.f14754H.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence l(CharSequence charSequence) {
        if (this.f14758L == null) {
            TypedValue typedValue = new TypedValue();
            this.f14753G.getTheme().resolveAttribute(p067e.a.f31245N, typedValue, true);
            this.f14758L = this.f14753G.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f14758L, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable m(ComponentName componentName) {
        PackageManager packageManager = this.f14753G.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("SuggestionsAdapter", e10.toString());
            return null;
        }
    }

    private Drawable n(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f14754H.containsKey(strFlattenToShortString)) {
            Drawable drawableM = m(componentName);
            this.f14754H.put(strFlattenToShortString, drawableM != null ? drawableM.getConstantState() : null);
            return drawableM;
        }
        Drawable.ConstantState constantState = this.f14754H.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f14753G.getResources());
    }

    public static String o(Cursor cursor, String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private Drawable p() {
        Drawable drawableN = n(this.f14752F.getSearchActivity());
        return drawableN != null ? drawableN : this.f14753G.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f14753G.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e10) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                }
                return drawableCreateFromStream;
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e11) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e11);
                }
                throw th;
            }
        } catch (FileNotFoundException e12) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
        return null;
    }

    private Drawable s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f14753G.getPackageName() + "/" + i10;
            Drawable drawableK = k(str2);
            if (drawableK != null) {
                return drawableK;
            }
            Drawable drawableE = androidx.core.content.b.e(this.f14753G, i10);
            A(str2, drawableE);
            return drawableE;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableK2 = k(str);
            if (drawableK2 != null) {
                return drawableK2;
            }
            Drawable drawableQ = q(Uri.parse(str));
            A(str, drawableQ);
            return drawableQ;
        }
    }

    private Drawable t(Cursor cursor) {
        int i10 = this.f14762P;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableS = s(cursor.getString(i10));
        return drawableS != null ? drawableS : p();
    }

    private Drawable u(Cursor cursor) {
        int i10 = this.f14763Q;
        if (i10 == -1) {
            return null;
        }
        return s(cursor.getString(i10));
    }

    private static String w(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    private void y(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // G0.a, G0.b.a
    public void a(Cursor cursor) {
        if (this.f14756J) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f14759M = cursor.getColumnIndex("suggest_text_1");
                this.f14760N = cursor.getColumnIndex("suggest_text_2");
                this.f14761O = cursor.getColumnIndex("suggest_text_2_url");
                this.f14762P = cursor.getColumnIndex("suggest_icon_1");
                this.f14763Q = cursor.getColumnIndex("suggest_icon_2");
                this.f14764R = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // G0.a, G0.b.a
    public CharSequence c(Cursor cursor) {
        String strO;
        String strO2;
        if (cursor == null) {
            return null;
        }
        String strO3 = o(cursor, "suggest_intent_query");
        if (strO3 != null) {
            return strO3;
        }
        if (this.f14752F.shouldRewriteQueryFromData() && (strO2 = o(cursor, "suggest_intent_data")) != null) {
            return strO2;
        }
        if (!this.f14752F.shouldRewriteQueryFromText() || (strO = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strO;
    }

    @Override // G0.b.a
    public Cursor d(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f14751E.getVisibility() == 0 && this.f14751E.getWindowVisibility() == 0) {
            try {
                Cursor cursorV = v(this.f14752F, string, 50);
                if (cursorV != null) {
                    cursorV.getCount();
                    return cursorV;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    @Override // G0.a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f14764R;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f14765a != null) {
            z(aVar.f14765a, w(cursor, this.f14759M));
        }
        if (aVar.f14766b != null) {
            String strW = w(cursor, this.f14761O);
            CharSequence charSequenceL = strW != null ? l(strW) : w(cursor, this.f14760N);
            if (TextUtils.isEmpty(charSequenceL)) {
                TextView textView = aVar.f14765a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f14765a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f14765a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f14765a.setMaxLines(1);
                }
            }
            z(aVar.f14766b, charSequenceL);
        }
        ImageView imageView = aVar.f14767c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        ImageView imageView2 = aVar.f14768d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i12 = this.f14757K;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f14769e.setVisibility(8);
            return;
        }
        aVar.f14769e.setVisibility(0);
        aVar.f14769e.setTag(aVar.f14765a.getText());
        aVar.f14769e.setOnClickListener(this);
    }

    @Override // G0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewG = g(this.f14753G, b(), viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f14765a.setText(e10.toString());
            }
            return viewG;
        }
    }

    @Override // G0.a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewH = h(this.f14753G, b(), viewGroup);
            if (viewH != null) {
                ((a) viewH.getTag()).f14765a.setText(e10.toString());
            }
            return viewH;
        }
    }

    @Override // G0.c, G0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewH = super.h(context, cursor, viewGroup);
        viewH.setTag(new a(viewH));
        ((ImageView) viewH.findViewById(p067e.f.f31372r)).setImageResource(this.f14755I);
        return viewH;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        B(b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        B(b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f14751E.U((CharSequence) tag);
        }
    }

    Drawable r(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f14753G.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor v(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f14753G.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void x(int i10) {
        this.f14757K = i10;
    }
}
