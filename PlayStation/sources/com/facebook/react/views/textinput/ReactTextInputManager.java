package com.facebook.react.views.textinput;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1979t0;
import com.facebook.react.uimanager.C1986x;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.T;
import com.facebook.react.uimanager.W;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.playstation.ssowebview.SsoWebViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ReactTextInputManager.REACT_CLASS)
public class ReactTextInputManager extends BaseViewManager<j, T> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    private static final int PASSWORD_VISIBILITY_FLAG = 16;
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    public static final String TAG = "ReactTextInputManager";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_HASH = 2;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    protected com.facebook.react.views.text.j mReactTextViewManagerCallback;
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3};
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP = new a();
    private static final InputFilter[] EMPTY_FILTERS = new InputFilter[0];
    private static final String[] DRAWABLE_HANDLE_RESOURCES = {"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
    private static final String[] DRAWABLE_HANDLE_FIELDS = {"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};

    class a extends HashMap<String, String> {
        a() {
            put("birthdate-day", "birthDateDay");
            put("birthdate-full", "birthDateFull");
            put("birthdate-month", "birthDateMonth");
            put("birthdate-year", "birthDateYear");
            put("cc-csc", "creditCardSecurityCode");
            put("cc-exp", "creditCardExpirationDate");
            put("cc-exp-day", "creditCardExpirationDay");
            put("cc-exp-month", "creditCardExpirationMonth");
            put("cc-exp-year", "creditCardExpirationYear");
            put("cc-number", "creditCardNumber");
            put("email", "emailAddress");
            put("gender", "gender");
            put("name", "personName");
            put("name-family", "personFamilyName");
            put("name-given", "personGivenName");
            put("name-middle", "personMiddleName");
            put("name-middle-initial", "personMiddleInitial");
            put("name-prefix", "personNamePrefix");
            put("name-suffix", "personNameSuffix");
            put("password", "password");
            put("password-new", "newPassword");
            put("postal-address", "postalAddress");
            put("postal-address-country", "addressCountry");
            put("postal-address-extended", "extendedAddress");
            put("postal-address-extended-postal-code", "extendedPostalCode");
            put("postal-address-locality", "addressLocality");
            put("postal-address-region", "addressRegion");
            put("postal-code", "postalCode");
            put("street-address", "streetAddress");
            put("sms-otp", "smsOTPCode");
            put("tel", "phoneNumber");
            put("tel-country-code", "phoneCountryCode");
            put("tel-national", "phoneNational");
            put("tel-device", "phoneNumberDevice");
            put("username", "username");
            put("username-new", "newUsername");
        }
    }

    private static class b implements InterfaceC1993a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f25995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final EventDispatcher f25996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f25998d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25999e = 0;

        public b(j jVar) {
            this.f25995a = jVar;
            ReactContext reactContextD = J0.d(jVar);
            this.f25996b = ReactTextInputManager.getEventDispatcher(reactContextD, jVar);
            this.f25997c = J0.e(reactContextD);
        }

        @Override // com.facebook.react.views.textinput.InterfaceC1993a
        public void a() {
            if (this.f25996b == null) {
                return;
            }
            int width = this.f25995a.getWidth();
            int height = this.f25995a.getHeight();
            if (this.f25995a.getLayout() != null) {
                width = this.f25995a.getCompoundPaddingLeft() + this.f25995a.getLayout().getWidth() + this.f25995a.getCompoundPaddingRight();
                height = this.f25995a.getCompoundPaddingTop() + this.f25995a.getLayout().getHeight() + this.f25995a.getCompoundPaddingBottom();
            }
            if (width == this.f25998d && height == this.f25999e) {
                return;
            }
            this.f25999e = height;
            this.f25998d = width;
            this.f25996b.c(new C1994b(this.f25997c, this.f25995a.getId(), C1950e0.f(width), C1950e0.f(height)));
        }
    }

    private static class c implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f26000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final EventDispatcher f26001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f26002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f26004e;

        public c(j jVar) {
            this.f26000a = jVar;
            ReactContext reactContextD = J0.d(jVar);
            this.f26001b = ReactTextInputManager.getEventDispatcher(reactContextD, jVar);
            this.f26002c = J0.e(reactContextD);
        }

        @Override // com.facebook.react.views.textinput.F
        public void a(int i10, int i11, int i12, int i13) {
            if (this.f26003d == i10 && this.f26004e == i11) {
                return;
            }
            this.f26001b.c(com.facebook.react.views.scroll.j.e(this.f26002c, this.f26000a.getId(), com.facebook.react.views.scroll.k.SCROLL, i10, i11, 0.0f, 0.0f, 0, 0, this.f26000a.getWidth(), this.f26000a.getHeight()));
            this.f26003d = i10;
            this.f26004e = i11;
        }
    }

    private static class d implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f26005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final EventDispatcher f26006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f26007c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26008d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f26009e;

        public d(j jVar) {
            this.f26005a = jVar;
            ReactContext reactContextD = J0.d(jVar);
            this.f26006b = ReactTextInputManager.getEventDispatcher(reactContextD, jVar);
            this.f26007c = J0.e(reactContextD);
        }

        @Override // com.facebook.react.views.textinput.G
        public void a(int i10, int i11) {
            int iMin = Math.min(i10, i11);
            int iMax = Math.max(i10, i11);
            if (this.f26008d == iMin && this.f26009e == iMax) {
                return;
            }
            this.f26006b.c(new C(this.f26007c, this.f26005a.getId(), iMin, iMax));
            this.f26008d = iMin;
            this.f26009e = iMax;
        }
    }

    private static void checkPasswordType(j jVar) {
        if ((jVar.getStagedInputType() & INPUT_TYPE_KEYBOARD_NUMBERED) == 0 || (jVar.getStagedInputType() & 128) == 0) {
            return;
        }
        updateStagedInputTypeFlag(jVar, 128, PASSWORD_VISIBILITY_FLAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static EventDispatcher getEventDispatcher(ReactContext reactContext, j jVar) {
        return J0.c(reactContext, jVar.getId());
    }

    private com.facebook.react.views.text.h getReactTextUpdate(String str, int i10) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) com.facebook.react.views.text.p.d(str, com.facebook.react.views.text.p.UNSET));
        return new com.facebook.react.views.text.h(spannableStringBuilder, i10, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addEventEmitters$0(D0 d10, j jVar, View view, boolean z10) {
        int iC = d10.c();
        EventDispatcher eventDispatcher = getEventDispatcher(d10, jVar);
        if (z10) {
            eventDispatcher.c(new p(iC, jVar.getId()));
        } else {
            eventDispatcher.c(new n(iC, jVar.getId()));
            eventDispatcher.c(new o(iC, jVar.getId(), jVar.getText().toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$addEventEmitters$1(j jVar, D0 d10, TextView textView, int i10, KeyEvent keyEvent) {
        if ((i10 & 255) == 0 && i10 != 0) {
            return true;
        }
        boolean zA = jVar.A();
        boolean zX = jVar.X();
        boolean zW = jVar.W();
        if (zX) {
            getEventDispatcher(d10, jVar).c(new E(d10.c(), jVar.getId(), jVar.getText().toString()));
        }
        if (zW) {
            jVar.clearFocus();
        }
        return zW || zX || !zA || i10 == 5 || i10 == 7;
    }

    private void setAutofillHints(j jVar, String... strArr) {
        jVar.setAutofillHints(strArr);
    }

    private static boolean shouldHideCursorForEmailTextInput() {
        return Build.VERSION.SDK_INT == 29 && Build.MANUFACTURER.toLowerCase(Locale.ROOT).contains("xiaomi");
    }

    private static void updateStagedInputTypeFlag(j jVar, int i10, int i11) {
        jVar.setStagedInputType(((~i10) & jVar.getStagedInputType()) | i11);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return p058d6.d.e("focusTextInput", 1, "blurTextInput", 2);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new HashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(p058d6.d.a().b("topSubmitEditing", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onSubmitEditing", "captured", "onSubmitEditingCapture"))).b("topEndEditing", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onEndEditing", "captured", "onEndEditingCapture"))).b("topFocus", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onFocus", "captured", "onFocusCapture"))).b("topBlur", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onBlur", "captured", "onBlurCapture"))).b("topKeyPress", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onKeyPress", "captured", "onKeyPressCapture"))).a());
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(p058d6.d.a().b(com.facebook.react.views.scroll.k.d(com.facebook.react.views.scroll.k.SCROLL), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, SsoWebViewManager.PROP_SCROLL)).a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return p058d6.d.d("AutoCapitalizationType", p058d6.d.g("none", 0, "characters", 4096, "words", 8192, "sentences", 16384));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends T> getShadowNodeClass() {
        return D.class;
    }

    @F6.a(defaultBoolean = true, name = "allowFontScaling")
    public void setAllowFontScaling(j jVar, boolean z10) {
        jVar.setAllowFontScaling(z10);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @F6.a(name = "autoCapitalize")
    public void setAutoCapitalize(j jVar, Dynamic dynamic) {
        int iAsInt = 0;
        if (dynamic.getType() == ReadableType.Number) {
            iAsInt = dynamic.asInt();
        } else if (dynamic.getType() == ReadableType.String) {
            String strAsString = dynamic.asString();
            strAsString.hashCode();
            byte b10 = -1;
            switch (strAsString.hashCode()) {
                case 3387192:
                    if (strAsString.equals("none")) {
                        b10 = 0;
                    }
                    break;
                case 113318569:
                    if (strAsString.equals("words")) {
                        b10 = 1;
                    }
                    break;
                case 490141296:
                    if (strAsString.equals("sentences")) {
                        b10 = 2;
                    }
                    break;
                case 1245424234:
                    if (strAsString.equals("characters")) {
                        b10 = 3;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    break;
                case 1:
                    iAsInt = 8192;
                    break;
                case 2:
                default:
                    iAsInt = 16384;
                    break;
                case 3:
                    iAsInt = 4096;
                    break;
            }
        } else {
            iAsInt = 16384;
        }
        updateStagedInputTypeFlag(jVar, AUTOCAPITALIZE_FLAGS, iAsInt);
    }

    @F6.a(name = "autoCorrect")
    public void setAutoCorrect(j jVar, Boolean bool) {
        int i10;
        if (bool != null) {
            i10 = bool.booleanValue() ? 32768 : 524288;
        } else {
            i10 = 0;
        }
        updateStagedInputTypeFlag(jVar, 557056, i10);
    }

    @F6.a(defaultBoolean = false, name = "autoFocus")
    public void setAutoFocus(j jVar, boolean z10) {
        jVar.setAutoFocus(z10);
    }

    @F6.b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public void setBorderColor(j jVar, int i10, Integer num) {
        C1941a.q(jVar, K6.m.ALL, num);
    }

    @F6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public void setBorderRadius(j jVar, int i10, float f10) {
        C1941a.r(jVar, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(f10, W.POINT));
    }

    @F6.a(name = "borderStyle")
    public void setBorderStyle(j jVar, String str) {
        C1941a.s(jVar, str == null ? null : K6.f.d(str));
    }

    @F6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public void setBorderWidth(j jVar, int i10, float f10) {
        C1941a.t(jVar, K6.m.values()[i10], Float.valueOf(f10));
    }

    @F6.a(defaultBoolean = false, name = "caretHidden")
    public void setCaretHidden(j jVar, boolean z10) {
        if (jVar.getStagedInputType() == 32 && shouldHideCursorForEmailTextInput()) {
            return;
        }
        jVar.setCursorVisible(!z10);
    }

    @F6.a(customType = "Color", name = "color")
    public void setColor(j jVar, Integer num) {
        if (num != null) {
            jVar.setTextColor(num.intValue());
            return;
        }
        ColorStateList colorStateListB = com.facebook.react.views.text.a.b(jVar.getContext());
        if (colorStateListB != null) {
            jVar.setTextColor(colorStateListB);
            return;
        }
        Context context = jVar.getContext();
        String str = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Could not get default text color from View Context: ");
        sb2.append(context != null ? context.getClass().getCanonicalName() : "null");
        ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException(sb2.toString()));
    }

    @F6.a(defaultBoolean = false, name = "contextMenuHidden")
    public void setContextMenuHidden(j jVar, boolean z10) {
        jVar.setContextMenuHidden(z10);
    }

    @F6.a(customType = "Color", name = "cursorColor")
    public void setCursorColor(j jVar, Integer num) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Drawable textCursorDrawable = jVar.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (num != null) {
                    com.facebook.react.uimanager.A.a();
                    textCursorDrawable.setColorFilter(C1986x.a(num.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                jVar.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i10 == 28) {
            return;
        }
        try {
            Field declaredField = jVar.getClass().getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i11 = declaredField.getInt(jVar);
            if (i11 == 0) {
                return;
            }
            Drawable drawableMutate = androidx.core.content.b.e(jVar.getContext(), i11).mutate();
            if (num != null) {
                drawableMutate.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawableMutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(jVar);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawableMutate, drawableMutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @F6.a(defaultBoolean = false, name = "disableFullscreenUI")
    public void setDisableFullscreenUI(j jVar, boolean z10) {
        jVar.setDisableFullscreenUI(z10);
    }

    @F6.a(defaultBoolean = true, name = "editable")
    public void setEditable(j jVar, boolean z10) {
        jVar.setEnabled(z10);
    }

    @F6.a(name = "fontFamily")
    public void setFontFamily(j jVar, String str) {
        jVar.setFontFamily(str);
    }

    @F6.a(defaultFloat = 14.0f, name = "fontSize")
    public void setFontSize(j jVar, float f10) {
        jVar.setFontSize(f10);
    }

    @F6.a(name = "fontStyle")
    public void setFontStyle(j jVar, String str) {
        jVar.setFontStyle(str);
    }

    @F6.a(name = "fontVariant")
    public void setFontVariant(j jVar, ReadableArray readableArray) {
        jVar.setFontFeatureSettings(com.facebook.react.views.text.k.c(readableArray));
    }

    @F6.a(name = "fontWeight")
    public void setFontWeight(j jVar, String str) {
        jVar.setFontWeight(str);
    }

    @F6.a(name = "importantForAutofill")
    public void setImportantForAutofill(j jVar, String str) {
        int i10;
        if ("no".equals(str)) {
            i10 = 2;
        } else if ("noExcludeDescendants".equals(str)) {
            i10 = 8;
        } else if ("yes".equals(str)) {
            i10 = 1;
        } else {
            i10 = "yesExcludeDescendants".equals(str) ? 4 : 0;
        }
        setImportantForAutofill(jVar, i10);
    }

    @F6.a(defaultBoolean = true, name = "includeFontPadding")
    public void setIncludeFontPadding(j jVar, boolean z10) {
        jVar.setIncludeFontPadding(z10);
    }

    @F6.a(name = "inlineImageLeft")
    public void setInlineImageLeft(j jVar, String str) {
        jVar.setCompoundDrawablesWithIntrinsicBounds(R6.c.d().f(jVar.getContext(), str), 0, 0, 0);
    }

    @F6.a(name = "inlineImagePadding")
    public void setInlineImagePadding(j jVar, int i10) {
        jVar.setCompoundDrawablePadding(i10);
    }

    @F6.a(name = "keyboardType")
    public void setKeyboardType(j jVar, String str) {
        int i10;
        if (KEYBOARD_TYPE_NUMERIC.equalsIgnoreCase(str)) {
            i10 = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (KEYBOARD_TYPE_NUMBER_PAD.equalsIgnoreCase(str)) {
            i10 = 2;
        } else if (KEYBOARD_TYPE_DECIMAL_PAD.equalsIgnoreCase(str)) {
            i10 = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (KEYBOARD_TYPE_EMAIL_ADDRESS.equalsIgnoreCase(str)) {
            if (shouldHideCursorForEmailTextInput()) {
                jVar.setCursorVisible(false);
            }
            i10 = 33;
        } else if (KEYBOARD_TYPE_PHONE_PAD.equalsIgnoreCase(str)) {
            i10 = 3;
        } else if (KEYBOARD_TYPE_VISIBLE_PASSWORD.equalsIgnoreCase(str)) {
            i10 = 144;
        } else {
            i10 = KEYBOARD_TYPE_URI.equalsIgnoreCase(str) ? PASSWORD_VISIBILITY_FLAG : 1;
        }
        updateStagedInputTypeFlag(jVar, 15, i10);
        checkPasswordType(jVar);
    }

    @F6.a(defaultFloat = 0.0f, name = "letterSpacing")
    public void setLetterSpacing(j jVar, float f10) {
        jVar.setLetterSpacingPt(f10);
    }

    @F6.a(defaultFloat = 0.0f, name = "lineHeight")
    public void setLineHeight(j jVar, int i10) {
        jVar.setLineHeight(i10);
    }

    @F6.a(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public void setMaxFontSizeMultiplier(j jVar, float f10) {
        jVar.setMaxFontSizeMultiplier(f10);
    }

    @F6.a(name = "maxLength")
    public void setMaxLength(j jVar, Integer num) {
        InputFilter[] filters = jVar.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (num == null) {
            if (filters.length > 0) {
                LinkedList linkedList = new LinkedList();
                for (InputFilter inputFilter : filters) {
                    if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                        linkedList.add(inputFilter);
                    }
                }
                if (!linkedList.isEmpty()) {
                    inputFilterArr = (InputFilter[]) linkedList.toArray(new InputFilter[linkedList.size()]);
                }
            }
        } else if (filters.length > 0) {
            boolean z10 = false;
            for (int i10 = 0; i10 < filters.length; i10++) {
                if (filters[i10] instanceof InputFilter.LengthFilter) {
                    filters[i10] = new InputFilter.LengthFilter(num.intValue());
                    z10 = true;
                }
            }
            if (!z10) {
                InputFilter[] inputFilterArr2 = new InputFilter[filters.length + 1];
                System.arraycopy(filters, 0, inputFilterArr2, 0, filters.length);
                filters[filters.length] = new InputFilter.LengthFilter(num.intValue());
                filters = inputFilterArr2;
            }
            inputFilterArr = filters;
        } else {
            inputFilterArr = new InputFilter[]{new InputFilter.LengthFilter(num.intValue())};
        }
        jVar.setFilters(inputFilterArr);
    }

    @F6.a(defaultBoolean = false, name = "multiline")
    public void setMultiline(j jVar, boolean z10) {
        updateStagedInputTypeFlag(jVar, z10 ? 0 : 131072, z10 ? 131072 : 0);
    }

    @F6.a(defaultInt = 1, name = "numberOfLines")
    public void setNumLines(j jVar, int i10) {
        jVar.setLines(i10);
    }

    @F6.a(defaultBoolean = false, name = "onContentSizeChange")
    public void setOnContentSizeChange(j jVar, boolean z10) {
        if (z10) {
            jVar.setContentSizeWatcher(new b(jVar));
        } else {
            jVar.setContentSizeWatcher(null);
        }
    }

    @F6.a(defaultBoolean = false, name = "onKeyPress")
    public void setOnKeyPress(j jVar, boolean z10) {
        jVar.setOnKeyPress(z10);
    }

    @F6.a(defaultBoolean = false, name = SsoWebViewManager.PROP_SCROLL)
    public void setOnScroll(j jVar, boolean z10) {
        if (z10) {
            jVar.setScrollWatcher(new c(jVar));
        } else {
            jVar.setScrollWatcher(null);
        }
    }

    @F6.a(defaultBoolean = false, name = "onSelectionChange")
    public void setOnSelectionChange(j jVar, boolean z10) {
        if (z10) {
            jVar.setSelectionWatcher(new d(jVar));
        } else {
            jVar.setSelectionWatcher(null);
        }
    }

    @F6.a(name = "overflow")
    public void setOverflow(j jVar, String str) {
        jVar.setOverflow(str);
    }

    @F6.a(name = "placeholder")
    public void setPlaceholder(j jVar, String str) {
        jVar.setPlaceholder(str);
    }

    @F6.a(customType = "Color", name = "placeholderTextColor")
    public void setPlaceholderTextColor(j jVar, Integer num) {
        if (num == null) {
            jVar.setHintTextColor(com.facebook.react.views.text.a.d(jVar.getContext()));
        } else {
            jVar.setHintTextColor(num.intValue());
        }
    }

    @F6.a(name = "returnKeyLabel")
    public void setReturnKeyLabel(j jVar, String str) {
        jVar.setImeActionLabel(str, IME_ACTION_ID);
    }

    @F6.a(name = "returnKeyType")
    public void setReturnKeyType(j jVar, String str) {
        jVar.setReturnKeyType(str);
    }

    @F6.a(defaultBoolean = false, name = "secureTextEntry")
    public void setSecureTextEntry(j jVar, boolean z10) {
        updateStagedInputTypeFlag(jVar, 144, z10 ? 128 : 0);
        checkPasswordType(jVar);
    }

    @F6.a(defaultBoolean = false, name = "selectTextOnFocus")
    public void setSelectTextOnFocus(j jVar, boolean z10) {
        jVar.setSelectTextOnFocus(z10);
    }

    @F6.a(customType = "Color", name = "selectionColor")
    public void setSelectionColor(j jVar, Integer num) {
        if (num == null) {
            jVar.setHighlightColor(com.facebook.react.views.text.a.c(jVar.getContext()));
        } else {
            jVar.setHighlightColor(num.intValue());
        }
    }

    @F6.a(customType = "Color", name = "selectionHandleColor")
    public void setSelectionHandleColor(j jVar, Integer num) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Drawable drawableMutate = jVar.getTextSelectHandle().mutate();
            Drawable drawableMutate2 = jVar.getTextSelectHandleLeft().mutate();
            Drawable drawableMutate3 = jVar.getTextSelectHandleRight().mutate();
            if (num != null) {
                com.facebook.react.uimanager.A.a();
                BlendModeColorFilter blendModeColorFilterA = C1986x.a(num.intValue(), BlendMode.SRC_IN);
                drawableMutate.setColorFilter(blendModeColorFilterA);
                drawableMutate2.setColorFilter(blendModeColorFilterA);
                drawableMutate3.setColorFilter(blendModeColorFilterA);
            } else {
                drawableMutate.clearColorFilter();
                drawableMutate2.clearColorFilter();
                drawableMutate3.clearColorFilter();
            }
            jVar.setTextSelectHandle(drawableMutate);
            jVar.setTextSelectHandleLeft(drawableMutate2);
            jVar.setTextSelectHandleRight(drawableMutate3);
            return;
        }
        if (i10 == 28) {
            return;
        }
        int i11 = 0;
        while (true) {
            String[] strArr = DRAWABLE_HANDLE_RESOURCES;
            if (i11 >= strArr.length) {
                return;
            }
            try {
                Field declaredField = jVar.getClass().getDeclaredField(strArr[i11]);
                declaredField.setAccessible(true);
                int i12 = declaredField.getInt(jVar);
                if (i12 == 0) {
                    return;
                }
                Drawable drawableMutate4 = androidx.core.content.b.e(jVar.getContext(), i12).mutate();
                if (num != null) {
                    drawableMutate4.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
                } else {
                    drawableMutate4.clearColorFilter();
                }
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(jVar);
                Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i11]);
                declaredField3.setAccessible(true);
                declaredField3.set(obj, drawableMutate4);
                i11++;
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
    }

    @F6.a(name = "submitBehavior")
    public void setSubmitBehavior(j jVar, String str) {
        jVar.setSubmitBehavior(str);
    }

    @F6.a(name = "textAlign")
    public void setTextAlign(j jVar, String str) {
        if ("justify".equals(str)) {
            jVar.setJustificationMode(1);
            jVar.setGravityHorizontal(3);
            return;
        }
        jVar.setJustificationMode(0);
        if (str == null || "auto".equals(str)) {
            jVar.setGravityHorizontal(0);
            return;
        }
        if ("left".equals(str)) {
            jVar.setGravityHorizontal(3);
            return;
        }
        if ("right".equals(str)) {
            jVar.setGravityHorizontal(5);
            return;
        }
        if ("center".equals(str)) {
            jVar.setGravityHorizontal(1);
            return;
        }
        M4.a.J("ReactNative", "Invalid textAlign: " + str);
        jVar.setGravityHorizontal(0);
    }

    @F6.a(name = "textAlignVertical")
    public void setTextAlignVertical(j jVar, String str) {
        if (str == null || "auto".equals(str)) {
            jVar.setGravityVertical(0);
            return;
        }
        if ("top".equals(str)) {
            jVar.setGravityVertical(48);
            return;
        }
        if ("bottom".equals(str)) {
            jVar.setGravityVertical(80);
            return;
        }
        if ("center".equals(str)) {
            jVar.setGravityVertical(PASSWORD_VISIBILITY_FLAG);
            return;
        }
        M4.a.J("ReactNative", "Invalid textAlignVertical: " + str);
        jVar.setGravityVertical(0);
    }

    @F6.a(name = "autoComplete")
    public void setTextContentType(j jVar, String str) {
        if (str == null) {
            setImportantForAutofill(jVar, 2);
            return;
        }
        if ("off".equals(str)) {
            setImportantForAutofill(jVar, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (map.containsKey(str)) {
            setAutofillHints(jVar, map.get(str));
            return;
        }
        M4.a.J("ReactNative", "Invalid autoComplete: " + str);
        setImportantForAutofill(jVar, 2);
    }

    @F6.a(name = "textDecorationLine")
    public void setTextDecorationLine(j jVar, String str) {
        jVar.setPaintFlags(jVar.getPaintFlags() & (-25));
        if (str == null) {
            return;
        }
        for (String str2 : str.split(" ")) {
            if (str2.equals("underline")) {
                jVar.setPaintFlags(jVar.getPaintFlags() | 8);
            } else if (str2.equals("line-through")) {
                jVar.setPaintFlags(jVar.getPaintFlags() | PASSWORD_VISIBILITY_FLAG);
            }
        }
    }

    @F6.a(customType = "Color", name = "underlineColorAndroid")
    public void setUnderlineColor(j jVar, Integer num) {
        Drawable background = jVar.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                background = background.mutate();
            } catch (NullPointerException e10) {
                M4.a.n(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e10);
            }
        }
        if (num == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @F6.a(defaultBoolean = true, name = "showSoftInputOnFocus")
    public void showKeyboardOnFocus(j jVar, boolean z10) {
        jVar.setShowSoftInputOnFocus(z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final D0 d10, final j jVar) {
        jVar.setEventDispatcher(getEventDispatcher(d10, jVar));
        jVar.addTextChangedListener(new e(d10, jVar));
        jVar.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.facebook.react.views.textinput.A
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                ReactTextInputManager.lambda$addEventEmitters$0(d10, jVar, view, z10);
            }
        });
        jVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.facebook.react.views.textinput.B
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return ReactTextInputManager.lambda$addEventEmitters$1(jVar, d10, textView, i10, keyEvent);
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.react.views.text.c createShadowNodeInstance() {
        return new D();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public j createViewInstance(D0 d10) {
        j jVar = new j(d10);
        jVar.setInputType(jVar.getInputType() & (-131073));
        jVar.setReturnKeyType("done");
        jVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(j jVar) {
        super.onAfterUpdateTransaction(jVar);
        jVar.P();
        jVar.x();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(j jVar, int i10, int i11, int i12, int i13) {
        jVar.setPadding(i10, i11, i12, i13);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(j jVar, Object obj) {
        if (obj instanceof com.facebook.react.views.text.h) {
            com.facebook.react.views.text.h hVar = (com.facebook.react.views.text.h) obj;
            int paddingLeft = (int) hVar.getPaddingLeft();
            int paddingTop = (int) hVar.getPaddingTop();
            int paddingRight = (int) hVar.getPaddingRight();
            int paddingBottom = (int) hVar.getPaddingBottom();
            int length = -1;
            if (paddingLeft != -1 || paddingTop != -1 || paddingRight != -1 || paddingBottom != -1) {
                if (paddingLeft == -1) {
                    paddingLeft = jVar.getPaddingLeft();
                }
                if (paddingTop == -1) {
                    paddingTop = jVar.getPaddingTop();
                }
                if (paddingRight == -1) {
                    paddingRight = jVar.getPaddingRight();
                }
                if (paddingBottom == -1) {
                    paddingBottom = jVar.getPaddingBottom();
                }
                jVar.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
            if (hVar.getContainsImages()) {
                T6.q.g(hVar.getText(), jVar);
            }
            if (jVar.getSelectionStart() == jVar.getSelectionEnd()) {
                length = hVar.getText().length() - ((jVar.getText() != null ? jVar.getText().length() : 0) - jVar.getSelectionStart());
            }
            jVar.O(hVar);
            jVar.L(hVar.getJsEventCounter(), length, length);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(j jVar, C1979t0 c1979t0, C0 c10) {
        if (j.f26024k0) {
            M4.a.m(TAG, "updateState: [" + jVar.getId() + "]");
        }
        if (jVar.getStateWrapper() == null) {
            jVar.setPadding(0, 0, 0, 0);
        }
        jVar.setStateWrapper(c10);
        ReadableMapBuffer stateDataMapBuffer = c10.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(jVar, c1979t0, stateDataMapBuffer);
        }
        return null;
    }

    public com.facebook.react.views.text.c createShadowNodeInstance(com.facebook.react.views.text.j jVar) {
        return new D(jVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(j jVar, int i10, ReadableArray readableArray) {
        if (i10 == 1) {
            receiveCommand(jVar, "focus", readableArray);
        } else if (i10 == 2) {
            receiveCommand(jVar, "blur", readableArray);
        } else {
            if (i10 != 4) {
                return;
            }
            receiveCommand(jVar, "setTextAndSelection", readableArray);
        }
    }

    public Object getReactTextUpdate(j jVar, C1979t0 c1979t0, com.facebook.react.common.mapbuffer.a aVar) {
        if (aVar.getCount() == 0) {
            return null;
        }
        com.facebook.react.common.mapbuffer.a aVarK = aVar.k(0);
        com.facebook.react.common.mapbuffer.a aVarK2 = aVar.k(1);
        return com.facebook.react.views.text.h.a(com.facebook.react.views.text.o.g(jVar.getContext(), aVarK, null), aVar.getInt(3), com.facebook.react.views.text.m.l(c1979t0, com.facebook.react.views.text.o.l(aVarK), jVar.getGravityHorizontal()), com.facebook.react.views.text.m.m(aVarK2.getString(2)), com.facebook.react.views.text.m.h(c1979t0, jVar.getJustificationMode()));
    }

    private void setImportantForAutofill(j jVar, int i10) {
        jVar.setImportantForAutofill(i10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(j jVar, String str, ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "blurTextInput":
            case "blur":
                jVar.w();
                break;
            case "focus":
            case "focusTextInput":
                jVar.R();
                break;
            case "setTextAndSelection":
                int i10 = readableArray.getInt(0);
                if (i10 != -1) {
                    int i11 = readableArray.getInt(2);
                    int i12 = readableArray.getInt(3);
                    if (i12 == -1) {
                        i12 = i11;
                    }
                    if (!readableArray.isNull(1)) {
                        jVar.N(getReactTextUpdate(readableArray.getString(1), i10));
                    }
                    jVar.L(i10, i11, i12);
                    break;
                }
                break;
        }
    }

    private final class e implements TextWatcher {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final j f26010q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final EventDispatcher f26011u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f26012v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private String f26013w = null;

        public e(ReactContext reactContext, j jVar) {
            this.f26011u = ReactTextInputManager.getEventDispatcher(reactContext, jVar);
            this.f26010q = jVar;
            this.f26012v = J0.e(reactContext);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.f26013w = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (this.f26010q.f26056h0) {
                return;
            }
            if (i12 == 0 && i11 == 0) {
                return;
            }
            p009a6.a.c(this.f26013w);
            String strSubstring = charSequence.toString().substring(i10, i10 + i12);
            String strSubstring2 = this.f26013w.substring(i10, i10 + i11);
            if (i12 == i11 && strSubstring.equals(strSubstring2)) {
                return;
            }
            C0 stateWrapper = this.f26010q.getStateWrapper();
            if (stateWrapper != null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putInt("mostRecentEventCount", this.f26010q.z());
                writableNativeMap.putInt("opaqueCacheId", this.f26010q.getId());
                stateWrapper.updateState(writableNativeMap);
            }
            this.f26011u.c(new m(this.f26012v, this.f26010q.getId(), charSequence.toString(), this.f26010q.z()));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
