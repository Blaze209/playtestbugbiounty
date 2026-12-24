package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SearchBarView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002hiB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u001b\u0010\u001a\u001a\u00020\u00062\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\bJ\u000f\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\bJ\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\bJ\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\bJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\bJ\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0011¢\u0006\u0004\b&\u0010\u0014J\u0017\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b(\u0010\u0010R\"\u0010/\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010<\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010?\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R$\u0010B\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00107\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R$\u0010E\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00107\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R\"\u0010K\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u0010R\"\u0010P\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u0014R\"\u0010S\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010L\u001a\u0004\bQ\u0010N\"\u0004\bR\u0010\u0014R\"\u0010W\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010L\u001a\u0004\bU\u0010N\"\u0004\bV\u0010\u0014R\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010LR\u0014\u0010_\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010^R\u0016\u0010c\u001a\u0004\u0018\u00010`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0016\u0010g\u001a\u0004\u0018\u00010d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010f¨\u0006j"}, d2 = {"Lcom/swmansion/rnscreens/m0;", "Lcom/facebook/react/views/view/g;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "Lqc/E;", "F", "()V", "Landroidx/appcompat/widget/SearchView;", "searchView", "setSearchViewListeners", "(Landroidx/appcompat/widget/SearchView;)V", "", "newText", "w", "(Ljava/lang/String;)V", "", "hasFocus", "q", "(Z)V", "p", "u", "x", "Lcom/facebook/react/uimanager/events/d;", "event", "B", "(Lcom/facebook/react/uimanager/events/d;)V", "", "visibility", "setToolbarElementsVisibility", "(I)V", "A", "onAttachedToWindow", "o", "t", "n", "flag", "y", "text", "v", "Lcom/swmansion/rnscreens/m0$b;", "Lcom/swmansion/rnscreens/m0$b;", "getInputType", "()Lcom/swmansion/rnscreens/m0$b;", "setInputType", "(Lcom/swmansion/rnscreens/m0$b;)V", "inputType", "Lcom/swmansion/rnscreens/m0$a;", "Lcom/swmansion/rnscreens/m0$a;", "getAutoCapitalize", "()Lcom/swmansion/rnscreens/m0$a;", "setAutoCapitalize", "(Lcom/swmansion/rnscreens/m0$a;)V", "autoCapitalize", "Ljava/lang/Integer;", "getTextColor", "()Ljava/lang/Integer;", "setTextColor", "(Ljava/lang/Integer;)V", "textColor", "getTintColor", "setTintColor", "tintColor", "getHeaderIconColor", "setHeaderIconColor", "headerIconColor", "getHintTextColor", "setHintTextColor", "hintTextColor", "z", "Ljava/lang/String;", "getPlaceholder", "()Ljava/lang/String;", "setPlaceholder", "placeholder", "Z", "getShouldOverrideBackButton", "()Z", "setShouldOverrideBackButton", "shouldOverrideBackButton", "getAutoFocus", "setAutoFocus", "autoFocus", "C", "getShouldShowHintSearchIcon", "setShouldShowHintSearchIcon", "shouldShowHintSearchIcon", "Lcom/swmansion/rnscreens/n0;", "D", "Lcom/swmansion/rnscreens/n0;", "searchViewFormatter", "E", "areListenersSet", "I", "surfaceId", "Lcom/swmansion/rnscreens/X;", "getHeaderConfig", "()Lcom/swmansion/rnscreens/X;", "headerConfig", "Lcom/swmansion/rnscreens/U;", "getScreenStackFragment", "()Lcom/swmansion/rnscreens/U;", "screenStackFragment", "a", "b", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class m0 extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private boolean shouldOverrideBackButton;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean autoFocus;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowHintSearchIcon;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private n0 searchViewFormatter;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private boolean areListenersSet;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final int surfaceId;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private b inputType;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private a autoCapitalize;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Integer textColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Integer tintColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Integer headerIconColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Integer hintTextColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private String placeholder;

    /* JADX INFO: compiled from: SearchBarView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/m0$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        NONE,
        WORDS,
        SENTENCES,
        CHARACTERS;


        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30455y = p382yc.a.a(b());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SearchBarView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/swmansion/rnscreens/m0$b;", "", "<init>", "(Ljava/lang/String;I)V", "Lcom/swmansion/rnscreens/m0$a;", "capitalize", "", "d", "(Lcom/swmansion/rnscreens/m0$a;)I", "q", "u", "v", "w", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f30456q = new d("TEXT", 0);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final b f30457u = new c("PHONE", 1);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final b f30458v = new C0369b("NUMBER", 2);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final b f30459w = new a("EMAIL", 3);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ b[] f30460x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30461y;

        /* JADX INFO: compiled from: SearchBarView.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/swmansion/rnscreens/SearchBarView.SearchBarInputTypes.EMAIL", "Lcom/swmansion/rnscreens/m0$b;", "Lcom/swmansion/rnscreens/m0$a;", "capitalize", "", "d", "(Lcom/swmansion/rnscreens/m0$a;)I", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        static final class a extends b {
            a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.m0.b
            public int d(a capitalize) {
                kotlin.jvm.internal.l.g(capitalize, "capitalize");
                return 32;
            }
        }

        /* JADX INFO: renamed from: com.swmansion.rnscreens.m0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SearchBarView.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/swmansion/rnscreens/SearchBarView.SearchBarInputTypes.NUMBER", "Lcom/swmansion/rnscreens/m0$b;", "Lcom/swmansion/rnscreens/m0$a;", "capitalize", "", "d", "(Lcom/swmansion/rnscreens/m0$a;)I", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        static final class C0369b extends b {
            C0369b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.m0.b
            public int d(a capitalize) {
                kotlin.jvm.internal.l.g(capitalize, "capitalize");
                return 2;
            }
        }

        /* JADX INFO: compiled from: SearchBarView.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/swmansion/rnscreens/SearchBarView.SearchBarInputTypes.PHONE", "Lcom/swmansion/rnscreens/m0$b;", "Lcom/swmansion/rnscreens/m0$a;", "capitalize", "", "d", "(Lcom/swmansion/rnscreens/m0$a;)I", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        static final class c extends b {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.m0.b
            public int d(a capitalize) {
                kotlin.jvm.internal.l.g(capitalize, "capitalize");
                return 3;
            }
        }

        /* JADX INFO: compiled from: SearchBarView.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/swmansion/rnscreens/SearchBarView.SearchBarInputTypes.TEXT", "Lcom/swmansion/rnscreens/m0$b;", "Lcom/swmansion/rnscreens/m0$a;", "capitalize", "", "d", "(Lcom/swmansion/rnscreens/m0$a;)I", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        static final class d extends b {

            /* JADX INFO: compiled from: SearchBarView.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f30462a;

                static {
                    int[] iArr = new int[a.values().length];
                    try {
                        iArr[a.NONE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[a.WORDS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[a.SENTENCES.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[a.CHARACTERS.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f30462a = iArr;
                }
            }

            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.m0.b
            public int d(a capitalize) {
                kotlin.jvm.internal.l.g(capitalize, "capitalize");
                int i10 = a.f30462a[capitalize.ordinal()];
                if (i10 == 1) {
                    return 1;
                }
                if (i10 == 2) {
                    return 8192;
                }
                if (i10 == 3) {
                    return 16384;
                }
                if (i10 == 4) {
                    return 4096;
                }
                throw new p262qc.l();
            }
        }

        static {
            b[] bVarArrB = b();
            f30460x = bVarArrB;
            f30461y = p382yc.a.a(bVarArrB);
        }

        public /* synthetic */ b(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ b[] b() {
            return new b[]{f30456q, f30457u, f30458v, f30459w};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f30460x.clone();
        }

        public abstract int d(a capitalize);

        private b(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX INFO: compiled from: SearchBarView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/m0$c", "Landroidx/appcompat/widget/SearchView$m;", "", "newText", "", "a", "(Ljava/lang/String;)Z", "query", "b", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements SearchView.m {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean a(String newText) {
            m0.this.w(newText);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean b(String query) {
            m0.this.x(query);
            return true;
        }
    }

    public m0(ReactContext reactContext) {
        super(reactContext);
        this.inputType = b.f30456q;
        this.autoCapitalize = a.NONE;
        this.placeholder = "";
        this.shouldOverrideBackButton = true;
        this.shouldShowHintSearchIcon = true;
        this.surfaceId = J0.f(this);
    }

    private final void B(com.facebook.react.uimanager.events.d<?> event) {
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = J0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(m0 m0Var, View view, boolean z10) {
        m0Var.q(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(m0 m0Var) {
        m0Var.p();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(m0 m0Var, View view) {
        m0Var.u();
    }

    private final void F() {
        U screenStackFragment = getScreenStackFragment();
        C2085c searchView = screenStackFragment != null ? screenStackFragment.getSearchView() : null;
        if (searchView != null) {
            if (!this.areListenersSet) {
                setSearchViewListeners(searchView);
                this.areListenersSet = true;
            }
            searchView.setInputType(this.inputType.d(this.autoCapitalize));
            n0 n0Var = this.searchViewFormatter;
            if (n0Var != null) {
                n0Var.h(this.textColor);
            }
            n0 n0Var2 = this.searchViewFormatter;
            if (n0Var2 != null) {
                n0Var2.i(this.tintColor);
            }
            n0 n0Var3 = this.searchViewFormatter;
            if (n0Var3 != null) {
                n0Var3.e(this.headerIconColor);
            }
            n0 n0Var4 = this.searchViewFormatter;
            if (n0Var4 != null) {
                n0Var4.f(this.hintTextColor);
            }
            n0 n0Var5 = this.searchViewFormatter;
            if (n0Var5 != null) {
                n0Var5.g(this.placeholder, this.shouldShowHintSearchIcon);
            }
            searchView.setOverrideBackAction(this.shouldOverrideBackButton);
        }
    }

    private final X getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof Z) {
            return ((Z) parent).getConfig();
        }
        return null;
    }

    private final U getScreenStackFragment() {
        X headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    private final void p() {
        B(new Vb.o(this.surfaceId, getId()));
        setToolbarElementsVisibility(0);
    }

    private final void q(boolean hasFocus) {
        B(hasFocus ? new Vb.p(this.surfaceId, getId()) : new Vb.m(this.surfaceId, getId()));
    }

    private final void setSearchViewListeners(SearchView searchView) {
        searchView.setOnQueryTextListener(new c());
        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.swmansion.rnscreens.j0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                m0.C(this.f30432a, view, z10);
            }
        });
        searchView.setOnCloseListener(new SearchView.l() { // from class: com.swmansion.rnscreens.k0
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean a() {
                return m0.D(this.f30434a);
            }
        });
        searchView.setOnSearchClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m0.E(this.f30436q, view);
            }
        });
    }

    private final void setToolbarElementsVisibility(int visibility) {
        X headerConfig = getHeaderConfig();
        int i10 = 0;
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        while (true) {
            X headerConfig2 = getHeaderConfig();
            Z zG = headerConfig2 != null ? headerConfig2.g(i10) : null;
            if ((zG != null ? zG.getType() : null) != Z.a.SEARCH_BAR && zG != null) {
                zG.setVisibility(visibility);
            }
            if (i10 == configSubviewsCount) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void u() {
        B(new Vb.q(this.surfaceId, getId()));
        setToolbarElementsVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(String newText) {
        B(new Vb.n(this.surfaceId, getId(), newText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(String newText) {
        B(new Vb.r(this.surfaceId, getId(), newText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E z(m0 m0Var, C2085c newSearchView) {
        U screenStackFragment;
        C2085c searchView;
        kotlin.jvm.internal.l.g(newSearchView, "newSearchView");
        if (m0Var.searchViewFormatter == null) {
            m0Var.searchViewFormatter = new n0(newSearchView);
        }
        m0Var.F();
        if (m0Var.autoFocus && (screenStackFragment = m0Var.getScreenStackFragment()) != null && (searchView = screenStackFragment.getSearchView()) != null) {
            searchView.r0();
        }
        return p262qc.E.f45250a;
    }

    public final void A() {
        F();
    }

    public final a getAutoCapitalize() {
        return this.autoCapitalize;
    }

    public final boolean getAutoFocus() {
        return this.autoFocus;
    }

    public final Integer getHeaderIconColor() {
        return this.headerIconColor;
    }

    public final Integer getHintTextColor() {
        return this.hintTextColor;
    }

    public final b getInputType() {
        return this.inputType;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.shouldOverrideBackButton;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.shouldShowHintSearchIcon;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final Integer getTintColor() {
        return this.tintColor;
    }

    public final void n() {
        C2085c searchView;
        U screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.clearFocus();
    }

    public final void o() {
        C2085c searchView;
        U screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.q0();
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        U screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.a3(new Function1() { // from class: com.swmansion.rnscreens.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return m0.z(this.f30425q, (C2085c) obj);
                }
            });
        }
    }

    public final void setAutoCapitalize(a aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.autoCapitalize = aVar;
    }

    public final void setAutoFocus(boolean z10) {
        this.autoFocus = z10;
    }

    public final void setHeaderIconColor(Integer num) {
        this.headerIconColor = num;
    }

    public final void setHintTextColor(Integer num) {
        this.hintTextColor = num;
    }

    public final void setInputType(b bVar) {
        kotlin.jvm.internal.l.g(bVar, "<set-?>");
        this.inputType = bVar;
    }

    public final void setPlaceholder(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.placeholder = str;
    }

    public final void setShouldOverrideBackButton(boolean z10) {
        this.shouldOverrideBackButton = z10;
    }

    public final void setShouldShowHintSearchIcon(boolean z10) {
        this.shouldShowHintSearchIcon = z10;
    }

    public final void setTextColor(Integer num) {
        this.textColor = num;
    }

    public final void setTintColor(Integer num) {
        this.tintColor = num;
    }

    public final void t() {
        C2085c searchView;
        U screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.r0();
    }

    public final void v(String text) {
        U screenStackFragment;
        C2085c searchView;
        if (text == null || (screenStackFragment = getScreenStackFragment()) == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.setText(text);
    }

    public final void y(boolean flag) {
    }
}
