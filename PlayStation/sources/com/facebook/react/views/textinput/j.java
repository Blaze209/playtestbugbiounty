package com.facebook.react.views.textinput;

import T6.ReactTextPaintHolderSpan;
import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.QwertyKeyListener;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.C1357l;
import androidx.core.view.C1382f0;
import app.notifee.core.event.BlockStateEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1954g0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.W;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: ReactEditText.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends C1357l {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f26024k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final KeyListener f26025l0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f26026A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected boolean f26027B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final int f26028C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final int f26029D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected int f26030E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ArrayList<TextWatcher> f26031F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private d f26032G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f26033H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected boolean f26034I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f26035J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f26036K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f26037L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private G f26038M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private InterfaceC1993a f26039N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private F f26040O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private c f26041P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f26042Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f26043R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private com.facebook.react.views.text.n f26044S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f26045T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private String f26046U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f26047V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f26048W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f26049a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f26050b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f26051c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f26052d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private String f26053e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private K6.o f26054f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private C0 f26055g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected boolean f26056h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected boolean f26057i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private EventDispatcher f26058j0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final InputMethodManager f26059z;

    /* JADX INFO: compiled from: ReactEditText.java */
    class a extends C1954g0 {
        a(View view, boolean z10, int i10) {
            super(view, z10, i10);
        }

        @Override // com.facebook.react.uimanager.C1954g0, androidx.core.view.C1371a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            int length = j.this.getText().length();
            if (length > 0) {
                j.this.setSelection(length);
            }
            return j.this.S();
        }
    }

    /* JADX INFO: compiled from: ReactEditText.java */
    private static class c implements KeyListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26062a = 0;

        public void a(int i10) {
            this.f26062a = i10;
        }

        @Override // android.text.method.KeyListener
        public void clearMetaKeyState(View view, Editable editable, int i10) {
            j.f26025l0.clearMetaKeyState(view, editable, i10);
        }

        @Override // android.text.method.KeyListener
        public int getInputType() {
            return this.f26062a;
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
            return j.f26025l0.onKeyDown(view, editable, i10, keyEvent);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
            return j.f26025l0.onKeyOther(view, editable, keyEvent);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
            return j.f26025l0.onKeyUp(view, editable, i10, keyEvent);
        }
    }

    /* JADX INFO: compiled from: ReactEditText.java */
    private class d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            j jVar = j.this;
            if (jVar.f26027B || jVar.f26031F == null) {
                return;
            }
            Iterator it = j.this.f26031F.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            j jVar = j.this;
            if (jVar.f26027B || jVar.f26031F == null) {
                return;
            }
            Iterator it = j.this.f26031F.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).beforeTextChanged(charSequence, i10, i11, i12);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (j.f26024k0) {
                M4.a.m(j.this.f26026A, "onTextChanged[" + j.this.getId() + "]: " + ((Object) charSequence) + " " + i10 + " " + i11 + " " + i12);
            }
            j jVar = j.this;
            if (!jVar.f26027B && jVar.f26031F != null) {
                Iterator it = j.this.f26031F.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).onTextChanged(charSequence, i10, i11, i12);
                }
            }
            j.this.b0();
            j.this.Q();
        }

        private d() {
        }
    }

    static {
        p090f6.a aVar = p090f6.a.f32560a;
        f26024k0 = false;
        f26025l0 = QwertyKeyListener.getInstanceForFullKeyboard();
    }

    public j(Context context) {
        super(context);
        this.f26026A = j.class.getSimpleName();
        this.f26035J = null;
        this.f26042Q = false;
        this.f26043R = false;
        this.f26045T = false;
        this.f26046U = null;
        this.f26047V = -1;
        this.f26048W = -1;
        this.f26049a0 = false;
        this.f26050b0 = false;
        this.f26051c0 = false;
        this.f26052d0 = false;
        this.f26053e0 = null;
        this.f26054f0 = K6.o.VISIBLE;
        this.f26055g0 = null;
        this.f26056h0 = false;
        this.f26057i0 = false;
        setFocusableInTouchMode(false);
        this.f26059z = (InputMethodManager) p009a6.a.c(context.getSystemService("input_method"));
        this.f26028C = getGravity() & 8388615;
        this.f26029D = getGravity() & 112;
        this.f26030E = 0;
        this.f26027B = false;
        this.f26036K = false;
        this.f26031F = null;
        this.f26032G = null;
        this.f26033H = getInputType();
        if (this.f26041P == null) {
            this.f26041P = new c();
        }
        this.f26040O = null;
        this.f26044S = new com.facebook.react.views.text.n();
        t();
        if (Build.VERSION.SDK_INT <= 27) {
            setLayerType(1, null);
        }
        C1382f0.n0(this, new a(this, isFocusable(), getImportantForAccessibility()));
        b bVar = new b();
        setCustomSelectionActionModeCallback(bVar);
        setCustomInsertionActionModeCallback(bVar);
    }

    private boolean B() {
        return (getInputType() & 144) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean C(T6.e eVar) {
        return eVar.getSize() == this.f26044S.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean D(T6.f fVar) {
        return Integer.valueOf(fVar.getBackgroundColor()).equals(C1941a.i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean E(T6.h hVar) {
        return hVar.getForegroundColor() == getCurrentTextColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean F(T6.k kVar) {
        return (getPaintFlags() & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G(T6.n nVar) {
        return (getPaintFlags() & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean H(T6.a aVar) {
        return aVar.getSpacing() == this.f26044S.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I(T6.c cVar) {
        return cVar.c() == this.f26048W && Objects.equals(cVar.getFontFamily(), this.f26046U) && cVar.d() == this.f26047V && Objects.equals(cVar.getFontFeatureSettings(), getFontFeatureSettings());
    }

    private void J(SpannableStringBuilder spannableStringBuilder) {
        for (Object obj : getText().getSpans(0, length(), Object.class)) {
            int spanFlags = getText().getSpanFlags(obj);
            boolean z10 = (spanFlags & 33) == 33;
            if (obj instanceof T6.j) {
                getText().removeSpan(obj);
            }
            if (z10) {
                int spanStart = getText().getSpanStart(obj);
                int spanEnd = getText().getSpanEnd(obj);
                getText().removeSpan(obj);
                if (T(getText(), spannableStringBuilder, spanStart, spanEnd)) {
                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                }
            }
        }
    }

    private void K(int i10, int i11) {
        if (i10 == -1 || i11 == -1) {
            return;
        }
        setSelection(v(i10), v(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        InterfaceC1993a interfaceC1993a = this.f26039N;
        if (interfaceC1993a != null) {
            interfaceC1993a.a();
        }
        V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S() {
        setFocusableInTouchMode(true);
        boolean zRequestFocus = super.requestFocus(130, null);
        if (getShowSoftInputOnFocus()) {
            Y();
        }
        return zRequestFocus;
    }

    private static boolean T(Editable editable, SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
        if (i10 > spannableStringBuilder.length() || i11 > spannableStringBuilder.length()) {
            return false;
        }
        while (i10 < i11) {
            if (editable.charAt(i10) != spannableStringBuilder.charAt(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private void V() {
        ReactContext reactContextD = J0.d(this);
        if (this.f26055g0 != null || reactContextD.isBridgeless()) {
            return;
        }
        r rVar = new r(this);
        UIManagerModule uIManagerModule = (UIManagerModule) reactContextD.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), rVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void Z(SpannableStringBuilder spannableStringBuilder, Class<T> cls, p340w0.g<T> gVar) {
        for (Object obj : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cls)) {
            if (gVar.test(obj)) {
                spannableStringBuilder.removeSpan(obj);
            }
        }
    }

    private void a0(SpannableStringBuilder spannableStringBuilder) {
        Z(spannableStringBuilder, T6.e.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.c
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26017a.C((T6.e) obj);
            }
        });
        Z(spannableStringBuilder, T6.f.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.d
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26018a.D((T6.f) obj);
            }
        });
        Z(spannableStringBuilder, T6.h.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.e
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26019a.E((T6.h) obj);
            }
        });
        Z(spannableStringBuilder, T6.k.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.f
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26020a.F((T6.k) obj);
            }
        });
        Z(spannableStringBuilder, T6.n.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.g
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26021a.G((T6.n) obj);
            }
        });
        Z(spannableStringBuilder, T6.a.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.h
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26022a.H((T6.a) obj);
            }
        });
        Z(spannableStringBuilder, T6.c.class, new p340w0.g() { // from class: com.facebook.react.views.textinput.i
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return this.f26023a.I((T6.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        if (this.f26055g0 == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z10 = text != null && text.length() > 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z10) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e10) {
                ReactSoftExceptionLogger.logSoftException(this.f26026A, e10);
            }
        }
        if (!z10) {
            if (getHint() != null && getHint().length() > 0) {
                spannableStringBuilder.append(getHint());
            } else if (G6.a.c(this) != 2) {
                spannableStringBuilder.append("I");
            }
        }
        s(spannableStringBuilder);
        spannableStringBuilder.setSpan(new ReactTextPaintHolderSpan(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        com.facebook.react.views.text.o.o(getId(), spannableStringBuilder);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void c0() {
        int i10 = 5;
        String str = this.f26037L;
        if (str != null) {
            str.hashCode();
            byte b10 = -1;
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        b10 = 0;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        b10 = 1;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        b10 = 2;
                    }
                    break;
                case 3089282:
                    if (str.equals("done")) {
                        b10 = 3;
                    }
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        b10 = 4;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        b10 = 5;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        b10 = 6;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    i10 = 7;
                    break;
                case 1:
                    i10 = 3;
                    break;
                case 2:
                    i10 = 2;
                    break;
                case 3:
                default:
                    i10 = 6;
                    break;
                case 4:
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    i10 = 1;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    i10 = 4;
                    break;
            }
        } else {
            i10 = 6;
        }
        if (this.f26036K) {
            setImeOptions(i10 | 33554432);
        } else {
            setImeOptions(i10);
        }
    }

    private d getTextWatcherDelegator() {
        if (this.f26032G == null) {
            this.f26032G = new d();
        }
        return this.f26032G;
    }

    private void s(SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.setSpan(new T6.e(this.f26044S.c()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new T6.h(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer numI = C1941a.i(this);
        if (numI != null && numI.intValue() != 0) {
            spannableStringBuilder.setSpan(new T6.f(numI.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 16) != 0) {
            spannableStringBuilder.setSpan(new T6.k(), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new T6.n(), 0, spannableStringBuilder.length(), 16711698);
        }
        float fD = this.f26044S.d();
        if (!Float.isNaN(fD)) {
            spannableStringBuilder.setSpan(new T6.a(fD), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.f26048W != -1 || this.f26047V != -1 || this.f26046U != null || getFontFeatureSettings() != null) {
            spannableStringBuilder.setSpan(new T6.c(this.f26048W, this.f26047V, getFontFeatureSettings(), this.f26046U, getContext().getAssets()), 0, spannableStringBuilder.length(), 16711698);
        }
        float fE = this.f26044S.e();
        if (Float.isNaN(fE)) {
            return;
        }
        if (p211n6.b.d()) {
            spannableStringBuilder.setSpan(new T6.b(fE), 0, spannableStringBuilder.length(), 16711698);
        } else {
            spannableStringBuilder.setSpan(new T6.d(fE), 0, spannableStringBuilder.length(), 16711698);
        }
    }

    private int v(int i10) {
        return Math.max(0, Math.min(i10, getText() == null ? 0 : getText().length()));
    }

    boolean A() {
        return (getInputType() & 131072) != 0;
    }

    public void L(int i10, int i11, int i12) {
        if (u(i10)) {
            K(i11, i12);
        }
    }

    public void M(com.facebook.react.views.text.h hVar) {
        if (!(B() && TextUtils.equals(getText(), hVar.getText())) && u(hVar.getJsEventCounter())) {
            if (f26024k0) {
                M4.a.m(this.f26026A, "maybeSetText[" + getId() + "]: current text: " + ((Object) getText()) + " update: " + ((Object) hVar.getText()));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hVar.getText());
            J(spannableStringBuilder);
            a0(spannableStringBuilder);
            this.f26034I = hVar.getContainsImages();
            this.f26056h0 = true;
            if (hVar.getText().length() == 0) {
                setText((CharSequence) null);
            } else {
                getText().replace(0, length(), spannableStringBuilder);
            }
            this.f26056h0 = false;
            if (getBreakStrategy() != hVar.getTextBreakStrategy()) {
                setBreakStrategy(hVar.getTextBreakStrategy());
            }
            b0();
        }
    }

    public void N(com.facebook.react.views.text.h hVar) {
        this.f26027B = true;
        M(hVar);
        this.f26027B = false;
    }

    public void O(com.facebook.react.views.text.h hVar) {
        this.f26057i0 = true;
        M(hVar);
        this.f26057i0 = false;
    }

    public void P() {
        if (this.f26045T) {
            this.f26045T = false;
            setTypeface(com.facebook.react.views.text.k.a(getTypeface(), this.f26048W, this.f26047V, this.f26046U, getContext().getAssets()));
            if (this.f26048W == -1 && this.f26047V == -1 && this.f26046U == null && getFontFeatureSettings() == null) {
                setPaintFlags(getPaintFlags() & (-129));
            } else {
                setPaintFlags(getPaintFlags() | 128);
            }
        }
    }

    public void R() {
        S();
    }

    public void U(float f10, int i10) {
        C1941a.r(this, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(C1950e0.f(f10), W.POINT));
    }

    public boolean W() {
        String submitBehavior = getSubmitBehavior();
        if (submitBehavior == null) {
            return !A();
        }
        return submitBehavior.equals("blurAndSubmit");
    }

    public boolean X() {
        String submitBehavior = getSubmitBehavior();
        if (submitBehavior == null) {
            if (A()) {
                return false;
            }
        } else if (!submitBehavior.equals("submit") && !submitBehavior.equals("blurAndSubmit")) {
            return false;
        }
        return true;
    }

    protected boolean Y() {
        return this.f26059z.showSoftInput(this, 0);
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        if (this.f26031F == null) {
            this.f26031F = new ArrayList<>();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        this.f26031F.add(textWatcher);
    }

    @Override // android.view.View
    public void clearFocus() {
        setFocusableInTouchMode(false);
        super.clearFocus();
        y();
    }

    protected void finalize() {
        if (f26024k0) {
            M4.a.m(this.f26026A, "finalize[" + getId() + "] delete cached spannable");
        }
        com.facebook.react.views.text.o.f(getId());
    }

    public boolean getDisableFullscreenUI() {
        return this.f26036K;
    }

    int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public String getReturnKeyType() {
        return this.f26037L;
    }

    int getStagedInputType() {
        return this.f26033H;
    }

    public C0 getStateWrapper() {
        return this.f26055g0;
    }

    public String getSubmitBehavior() {
        return this.f26035J;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f26034I) {
            Editable text = getText();
            for (T6.q qVar : (T6.q[]) text.getSpans(0, text.length(), T6.q.class)) {
                if (qVar.a() == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public boolean isLayoutRequested() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setTextIsSelectable(true);
        K(selectionStart, selectionEnd);
        if (this.f26034I) {
            Editable text = getText();
            for (T6.q qVar : (T6.q[]) text.getSpans(0, text.length(), T6.q.class)) {
                qVar.c();
            }
        }
        if (this.f26049a0 && !this.f26051c0) {
            S();
        }
        this.f26051c0 = true;
    }

    @Override // androidx.appcompat.widget.C1357l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ReactContext reactContextD = J0.d(this);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && this.f26043R) {
            inputConnectionOnCreateInputConnection = new l(inputConnectionOnCreateInputConnection, reactContextD, this, this.f26058j0);
        }
        if (A() && (W() || X())) {
            editorInfo.imeOptions &= -1073741825;
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // androidx.appcompat.widget.C1357l, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f26034I) {
            Editable text = getText();
            for (T6.q qVar : (T6.q[]) text.getSpans(0, text.length(), T6.q.class)) {
                qVar.d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f26054f0 != K6.o.VISIBLE) {
            C1941a.a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f26034I) {
            Editable text = getText();
            for (T6.q qVar : (T6.q[]) text.getSpans(0, text.length(), T6.q.class)) {
                qVar.e();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        G g10;
        super.onFocusChanged(z10, i10, rect);
        if (!z10 || (g10 = this.f26038M) == null) {
            return;
        }
        g10.a(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 66 || A()) {
            return super.onKeyUp(i10, keyEvent);
        }
        y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Q();
        if (this.f26052d0 && isFocused()) {
            selectAll();
            this.f26052d0 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        F f10 = this.f26040O;
        if (f10 != null) {
            f10.a(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i10, int i11) {
        if (f26024k0) {
            M4.a.m(this.f26026A, "onSelectionChanged[" + getId() + "]: " + i10 + " " + i11);
        }
        super.onSelectionChanged(i10, i11);
        if (this.f26038M == null || !hasFocus()) {
            return;
        }
        this.f26038M.a(i10, i11);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f26034I) {
            Editable text = getText();
            for (T6.q qVar : (T6.q[]) text.getSpans(0, text.length(), T6.q.class)) {
                qVar.f();
            }
        }
    }

    @Override // androidx.appcompat.widget.C1357l, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (i10 == 16908322) {
            i10 = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f26042Q = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.f26042Q) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f26042Q = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher textWatcher) {
        ArrayList<TextWatcher> arrayList = this.f26031F;
        if (arrayList != null) {
            arrayList.remove(textWatcher);
            if (this.f26031F.isEmpty()) {
                this.f26031F = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    @Override // android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        return isFocused();
    }

    public void setAllowFontScaling(boolean z10) {
        if (this.f26044S.b() != z10) {
            this.f26044S.m(z10);
            t();
        }
    }

    public void setAutoFocus(boolean z10) {
        this.f26049a0 = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C1941a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        U(f10, K6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C1941a.s(this, str == null ? null : K6.f.d(str));
    }

    public void setContentSizeWatcher(InterfaceC1993a interfaceC1993a) {
        this.f26039N = interfaceC1993a;
    }

    public void setContextMenuHidden(boolean z10) {
        this.f26050b0 = z10;
    }

    public void setDisableFullscreenUI(boolean z10) {
        this.f26036K = z10;
        c0();
    }

    void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.f26058j0 = eventDispatcher;
    }

    public void setFontFamily(String str) {
        this.f26046U = str;
        this.f26045T = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String str) {
        if (Objects.equals(str, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(str);
        this.f26045T = true;
    }

    public void setFontSize(float f10) {
        this.f26044S.n(f10);
        t();
    }

    public void setFontStyle(String str) {
        int iB = com.facebook.react.views.text.k.b(str);
        if (iB != this.f26048W) {
            this.f26048W = iB;
            this.f26045T = true;
        }
    }

    public void setFontWeight(String str) {
        int iD = com.facebook.react.views.text.k.d(str);
        if (iD != this.f26047V) {
            this.f26047V = iD;
            this.f26045T = true;
        }
    }

    void setGravityHorizontal(int i10) {
        if (i10 == 0) {
            i10 = this.f26028C;
        }
        setGravity(i10 | (getGravity() & (-8388616)));
    }

    void setGravityVertical(int i10) {
        if (i10 == 0) {
            i10 = this.f26029D;
        }
        setGravity(i10 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int i10) {
        Typeface typeface = super.getTypeface();
        super.setInputType(i10);
        this.f26033H = i10;
        super.setTypeface(typeface);
        if (A()) {
            setSingleLine(false);
        }
        if (this.f26041P == null) {
            this.f26041P = new c();
        }
        this.f26041P.a(i10);
        setKeyListener(this.f26041P);
    }

    public void setLetterSpacingPt(float f10) {
        this.f26044S.p(f10);
        t();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        this.f26044S.q(i10);
    }

    public void setMaxFontSizeMultiplier(float f10) {
        if (f10 != this.f26044S.k()) {
            this.f26044S.r(f10);
            t();
        }
    }

    public void setOnKeyPress(boolean z10) {
        this.f26043R = z10;
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f26054f0 = K6.o.VISIBLE;
        } else {
            K6.o oVarD = K6.o.d(str);
            if (oVarD == null) {
                oVarD = K6.o.VISIBLE;
            }
            this.f26054f0 = oVarD;
        }
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.f26053e0)) {
            return;
        }
        this.f26053e0 = str;
        setHint(str);
    }

    public void setReturnKeyType(String str) {
        this.f26037L = str;
        c0();
    }

    public void setScrollWatcher(F f10) {
        this.f26040O = f10;
    }

    public void setSelectTextOnFocus(boolean z10) {
        super.setSelectAllOnFocus(z10);
        this.f26052d0 = z10;
    }

    @Override // android.widget.EditText
    public void setSelection(int i10, int i11) {
        if (f26024k0) {
            M4.a.m(this.f26026A, "setSelection[" + getId() + "]: " + i10 + " " + i11);
        }
        super.setSelection(i10, i11);
    }

    public void setSelectionWatcher(G g10) {
        this.f26038M = g10;
    }

    void setStagedInputType(int i10) {
        this.f26033H = i10;
    }

    public void setStateWrapper(C0 c10) {
        this.f26055g0 = c10;
    }

    public void setSubmitBehavior(String str) {
        this.f26035J = str;
    }

    protected void t() {
        setTextSize(0, this.f26044S.c());
        float fD = this.f26044S.d();
        if (Float.isNaN(fD)) {
            return;
        }
        setLetterSpacing(fD);
    }

    public boolean u(int i10) {
        return i10 >= this.f26030E;
    }

    @Override // android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (this.f26034I) {
            Editable text = getText();
            for (T6.q qVar : (T6.q[]) text.getSpans(0, text.length(), T6.q.class)) {
                if (qVar.a() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    void w() {
        clearFocus();
    }

    void x() {
        if (getInputType() != this.f26033H) {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            setInputType(this.f26033H);
            K(selectionStart, selectionEnd);
        }
    }

    protected void y() {
        this.f26059z.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public int z() {
        int i10 = this.f26030E + 1;
        this.f26030E = i10;
        return i10;
    }

    /* JADX INFO: compiled from: ReactEditText.java */
    class b implements ActionMode.Callback {
        b() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            if (j.this.f26050b0) {
                return false;
            }
            menu.removeItem(R.id.pasteAsPlainText);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }
}
