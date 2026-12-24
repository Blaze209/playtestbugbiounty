package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.facebook.react.C1934n;
import com.facebook.react.C1937q;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.react.uimanager.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1954g0 extends J0.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f25444v = 1056964608;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f25445w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final HashMap<String, Integer> f25446x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f25447q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f25448r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f25449s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final HashMap<Integer, String> f25450t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    View f25451u;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$a */
    /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ((View) message.obj).sendAccessibilityEvent(4);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$b */
    /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
    class b extends com.facebook.react.uimanager.events.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WritableMap f25453a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, int i11, WritableMap writableMap) {
            super(i10, i11);
            this.f25453a = writableMap;
        }

        @Override // com.facebook.react.uimanager.events.d
        /* JADX INFO: renamed from: getEventData */
        protected WritableMap getData() {
            return this.f25453a;
        }

        @Override // com.facebook.react.uimanager.events.d
        public String getEventName() {
            return "topAccessibilityAction";
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$c */
    /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f25456b;

        static {
            int[] iArr = new int[f.values().length];
            f25456b = iArr;
            try {
                iArr[f.ALERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25456b[f.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25456b[f.CHECKBOX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25456b[f.COMBOBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25456b[f.GRID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25456b[f.HEADING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25456b[f.IMG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25456b[f.LINK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25456b[f.LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25456b[f.MENU.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25456b[f.MENUBAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25456b[f.MENUITEM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f25456b[f.NONE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f25456b[f.PROGRESSBAR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f25456b[f.RADIO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f25456b[f.RADIOGROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f25456b[f.SCROLLBAR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f25456b[f.SEARCHBOX.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f25456b[f.SLIDER.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f25456b[f.SPINBUTTON.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f25456b[f.SUMMARY.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f25456b[f.SWITCH.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f25456b[f.TAB.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f25456b[f.TABLIST.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f25456b[f.TIMER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f25456b[f.TOOLBAR.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            int[] iArr2 = new int[e.values().length];
            f25455a = iArr2;
            try {
                iArr2[e.BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f25455a[e.DROPDOWNLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f25455a[e.TOGGLEBUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f25455a[e.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f25455a[e.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f25455a[e.IMAGEBUTTON.ordinal()] = 6;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f25455a[e.KEYBOARDKEY.ordinal()] = 7;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f25455a[e.TEXT.ordinal()] = 8;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f25455a[e.ADJUSTABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f25455a[e.CHECKBOX.ordinal()] = 10;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f25455a[e.RADIO.ordinal()] = 11;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f25455a[e.SPINBUTTON.ordinal()] = 12;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f25455a[e.SWITCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f25455a[e.LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f25455a[e.GRID.ordinal()] = 15;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f25455a[e.SCROLLVIEW.ordinal()] = 16;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f25455a[e.HORIZONTALSCROLLVIEW.ordinal()] = 17;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f25455a[e.PAGER.ordinal()] = 18;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f25455a[e.DRAWERLAYOUT.ordinal()] = 19;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f25455a[e.SLIDINGDRAWER.ordinal()] = 20;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f25455a[e.ICONMENU.ordinal()] = 21;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f25455a[e.VIEWGROUP.ordinal()] = 22;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f25455a[e.WEBVIEW.ordinal()] = 23;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f25455a[e.NONE.ordinal()] = 24;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f25455a[e.LINK.ordinal()] = 25;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f25455a[e.SUMMARY.ordinal()] = 26;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f25455a[e.HEADER.ordinal()] = 27;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f25455a[e.ALERT.ordinal()] = 28;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f25455a[e.COMBOBOX.ordinal()] = 29;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f25455a[e.MENU.ordinal()] = 30;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f25455a[e.MENUBAR.ordinal()] = 31;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f25455a[e.MENUITEM.ordinal()] = 32;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f25455a[e.PROGRESSBAR.ordinal()] = 33;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f25455a[e.RADIOGROUP.ordinal()] = 34;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f25455a[e.SCROLLBAR.ordinal()] = 35;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f25455a[e.TAB.ordinal()] = 36;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f25455a[e.TABLIST.ordinal()] = 37;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f25455a[e.TIMER.ordinal()] = 38;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f25455a[e.TOOLBAR.ordinal()] = 39;
            } catch (NoSuchFieldError unused65) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$d */
    /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<a> f25457a;

        /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$d$a */
        /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f25458a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f25459b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f25460c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f25461d;

            private a() {
            }
        }

        public d(ClickableSpan[] clickableSpanArr, Spannable spannable) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < clickableSpanArr.length; i10++) {
                ClickableSpan clickableSpan = clickableSpanArr[i10];
                int spanStart = spannable.getSpanStart(clickableSpan);
                int spanEnd = spannable.getSpanEnd(clickableSpan);
                if (spanStart != spanEnd && spanStart >= 0 && spanEnd >= 0 && spanStart <= spannable.length() && spanEnd <= spannable.length()) {
                    a aVar = new a();
                    aVar.f25458a = spannable.subSequence(spanStart, spanEnd).toString();
                    aVar.f25459b = spanStart;
                    aVar.f25460c = spanEnd;
                    aVar.f25461d = (clickableSpanArr.length - 1) - i10;
                    arrayList.add(aVar);
                }
            }
            this.f25457a = arrayList;
        }

        public a a(int i10) {
            for (a aVar : this.f25457a) {
                if (aVar.f25461d == i10) {
                    return aVar;
                }
            }
            return null;
        }

        public a b(int i10, int i11) {
            for (a aVar : this.f25457a) {
                if (aVar.f25459b == i10 && aVar.f25460c == i11) {
                    return aVar;
                }
            }
            return null;
        }

        public int c() {
            return this.f25457a.size();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$e */
    /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
    public enum e {
        NONE,
        BUTTON,
        DROPDOWNLIST,
        TOGGLEBUTTON,
        LINK,
        SEARCH,
        IMAGE,
        IMAGEBUTTON,
        KEYBOARDKEY,
        TEXT,
        ADJUSTABLE,
        SUMMARY,
        HEADER,
        ALERT,
        CHECKBOX,
        COMBOBOX,
        MENU,
        MENUBAR,
        MENUITEM,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        SCROLLBAR,
        SPINBUTTON,
        SWITCH,
        TAB,
        TABLIST,
        TIMER,
        LIST,
        GRID,
        PAGER,
        SCROLLVIEW,
        HORIZONTALSCROLLVIEW,
        VIEWGROUP,
        WEBVIEW,
        DRAWERLAYOUT,
        SLIDINGDRAWER,
        ICONMENU,
        TOOLBAR;

        public static e d(f fVar) {
            switch (c.f25456b[fVar.ordinal()]) {
                case 1:
                    return ALERT;
                case 2:
                    return BUTTON;
                case 3:
                    return CHECKBOX;
                case 4:
                    return COMBOBOX;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return GRID;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return HEADER;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return IMAGE;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return LINK;
                case 9:
                    return LIST;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return MENU;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    return MENUBAR;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    return MENUITEM;
                case 13:
                    return NONE;
                case 14:
                    return PROGRESSBAR;
                case 15:
                    return RADIO;
                case 16:
                    return RADIOGROUP;
                case 17:
                    return SCROLLBAR;
                case 18:
                    return SEARCH;
                case 19:
                    return ADJUSTABLE;
                case 20:
                    return SPINBUTTON;
                case 21:
                    return SUMMARY;
                case 22:
                    return SWITCH;
                case 23:
                    return TAB;
                case 24:
                    return TABLIST;
                case 25:
                    return TIMER;
                case 26:
                    return TOOLBAR;
                default:
                    return null;
            }
        }

        public static e e(String str) {
            if (str == null) {
                return NONE;
            }
            for (e eVar : values()) {
                if (eVar.name().equalsIgnoreCase(str)) {
                    return eVar;
                }
            }
            throw new IllegalArgumentException("Invalid accessibility role value: " + str);
        }

        public static e f(View view) {
            f fVar = (f) view.getTag(C1934n.f24944B);
            return fVar != null ? d(fVar) : (e) view.getTag(C1934n.f24956g);
        }

        public static String h(e eVar) {
            switch (c.f25455a[eVar.ordinal()]) {
                case 1:
                    return "android.widget.Button";
                case 2:
                    return "android.widget.Spinner";
                case 3:
                    return "android.widget.ToggleButton";
                case 4:
                    return "android.widget.EditText";
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return "android.widget.ImageView";
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return "android.widget.ImageButton";
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return "android.inputmethodservice.Keyboard$Key";
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return "android.widget.TextView";
                case 9:
                    return "android.widget.SeekBar";
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return "android.widget.CheckBox";
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    return "android.widget.RadioButton";
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    return "android.widget.SpinButton";
                case 13:
                    return "android.widget.Switch";
                case 14:
                    return "android.widget.AbsListView";
                case 15:
                    return "android.widget.GridView";
                case 16:
                    return "android.widget.ScrollView";
                case 17:
                    return "android.widget.HorizontalScrollView";
                case 18:
                    return "androidx.viewpager.widget.ViewPager";
                case 19:
                    return "androidx.drawerlayout.widget.DrawerLayout";
                case 20:
                    return "android.widget.SlidingDrawer";
                case 21:
                    return "com.android.internal.view.menu.IconMenuView";
                case 22:
                    return "android.view.ViewGroup";
                case 23:
                    return "android.webkit.WebView";
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 33:
                case 34:
                case 35:
                case SessionFilenameInfo.uuidLength /* 36 */:
                case 37:
                case 38:
                case 39:
                    return "android.view.View";
                default:
                    throw new IllegalArgumentException("Invalid accessibility role value: " + eVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$f */
    /* JADX INFO: compiled from: ReactAccessibilityDelegate.java */
    public enum f {
        ALERT,
        ALERTDIALOG,
        APPLICATION,
        ARTICLE,
        BANNER,
        BUTTON,
        CELL,
        CHECKBOX,
        COLUMNHEADER,
        COMBOBOX,
        COMPLEMENTARY,
        CONTENTINFO,
        DEFINITION,
        DIALOG,
        DIRECTORY,
        DOCUMENT,
        FEED,
        FIGURE,
        FORM,
        GRID,
        GROUP,
        HEADING,
        IMG,
        LINK,
        LIST,
        LISTITEM,
        LOG,
        MAIN,
        MARQUEE,
        MATH,
        MENU,
        MENUBAR,
        MENUITEM,
        METER,
        NAVIGATION,
        NONE,
        NOTE,
        OPTION,
        PRESENTATION,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        REGION,
        ROW,
        ROWGROUP,
        ROWHEADER,
        SCROLLBAR,
        SEARCHBOX,
        SEPARATOR,
        SLIDER,
        SPINBUTTON,
        STATUS,
        SUMMARY,
        SWITCH,
        TAB,
        TABLE,
        TABLIST,
        TABPANEL,
        TERM,
        TIMER,
        TOOLBAR,
        TOOLTIP,
        TREE,
        TREEGRID,
        TREEITEM;

        public static f d(String str) {
            for (f fVar : values()) {
                if (fVar.name().equalsIgnoreCase(str)) {
                    return fVar;
                }
            }
            return null;
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        f25446x = map;
        map.put("activate", Integer.valueOf(x0.v.a.f48748i.b()));
        map.put("longpress", Integer.valueOf(x0.v.a.f48749j.b()));
        map.put("increment", Integer.valueOf(x0.v.a.f48756q.b()));
        map.put("decrement", Integer.valueOf(x0.v.a.f48757r.b()));
        map.put("expand", Integer.valueOf(x0.v.a.f48762w.b()));
        map.put("collapse", Integer.valueOf(x0.v.a.f48763x.b()));
    }

    public C1954g0(View view, boolean z10, int i10) {
        super(view);
        this.f25447q = view;
        this.f25450t = new HashMap<>();
        this.f25449s = new a();
        view.setFocusable(z10);
        C1382f0.w0(view, i10);
        this.f25448r = (d) view.getTag(C1934n.f24955f);
    }

    public static p355x0.v W(View view) {
        if (view == null) {
            return null;
        }
        p355x0.v vVarY = p355x0.v.Y();
        try {
            C1382f0.a0(view, vVarY);
            return vVarY;
        } catch (NullPointerException unused) {
            if (vVarY != null) {
                vVarY.c0();
            }
            return null;
        }
    }

    private Rect X(d.a aVar) {
        View view = this.f25447q;
        if (!(view instanceof TextView)) {
            return new Rect(0, 0, this.f25447q.getWidth(), this.f25447q.getHeight());
        }
        TextView textView = (TextView) view;
        Layout layout = textView.getLayout();
        if (layout == null) {
            return new Rect(0, 0, textView.getWidth(), textView.getHeight());
        }
        double d10 = aVar.f25459b;
        double d11 = aVar.f25460c;
        int i10 = (int) d10;
        int lineForOffset = layout.getLineForOffset(i10);
        if (d10 > layout.getLineEnd(lineForOffset)) {
            return null;
        }
        Rect rect = new Rect();
        double primaryHorizontal = layout.getPrimaryHorizontal(i10);
        Paint paint = new Paint();
        AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) Y(aVar.f25459b, aVar.f25460c, AbsoluteSizeSpan.class);
        paint.setTextSize(absoluteSizeSpan != null ? absoluteSizeSpan.getSize() : textView.getTextSize());
        int iCeil = (int) Math.ceil(paint.measureText(aVar.f25458a));
        boolean z10 = lineForOffset != layout.getLineForOffset((int) d11);
        layout.getLineBounds(lineForOffset, rect);
        int scrollY = textView.getScrollY() + textView.getTotalPaddingTop();
        rect.top += scrollY;
        rect.bottom += scrollY;
        rect.left = (int) (((double) rect.left) + ((primaryHorizontal + ((double) textView.getTotalPaddingLeft())) - ((double) textView.getScrollX())));
        if (z10) {
            return new Rect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int i11 = rect.left;
        return new Rect(i11, rect.top, iCeil + i11, rect.bottom);
    }

    public static CharSequence Z(View view, p355x0.v vVar) {
        p355x0.v vVarW = vVar == null ? W(view) : p355x0.v.a0(vVar);
        if (vVarW == null) {
            return null;
        }
        try {
            CharSequence charSequenceS = vVarW.s();
            CharSequence charSequenceA = vVarW.A();
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceA);
            boolean z10 = view instanceof EditText;
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(charSequenceS) && (!z10 || zIsEmpty)) {
                sb2.append(charSequenceS);
                return sb2;
            }
            if (!zIsEmpty) {
                sb2.append(charSequenceA);
                return sb2;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            StringBuilder sb3 = new StringBuilder();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                p355x0.v vVarY = p355x0.v.Y();
                C1382f0.a0(childAt, vVarY);
                if (g0(vVarY, childAt) && !e0(vVarY, childAt)) {
                    CharSequence charSequenceZ = Z(childAt, null);
                    if (!TextUtils.isEmpty(charSequenceZ)) {
                        sb3.append(((Object) charSequenceZ) + ", ");
                    }
                }
                vVarY.c0();
            }
            return h0(sb3);
        } finally {
            vVarW.c0();
        }
    }

    public static boolean a0(p355x0.v vVar, View view) {
        if (vVar != null && view != null && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    p355x0.v vVarY = p355x0.v.Y();
                    try {
                        C1382f0.a0(childAt, vVarY);
                        if (vVarY.X() && !e0(vVarY, childAt) && g0(vVarY, childAt)) {
                            return true;
                        }
                        vVarY.c0();
                    } finally {
                        if (vVarY != null) {
                            vVarY.c0();
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean b0(p355x0.v vVar) {
        return vVar != null && (!TextUtils.isEmpty(vVar.z()) || vVar.H() || d0(vVar));
    }

    public static boolean c0(p355x0.v vVar) {
        return (vVar == null || vVar.q() != null || (TextUtils.isEmpty(vVar.A()) && TextUtils.isEmpty(vVar.s()) && TextUtils.isEmpty(vVar.v()))) ? false : true;
    }

    public static boolean d0(p355x0.v vVar) {
        x0.v.g gVarY;
        if (vVar == null || (gVarY = vVar.y()) == null) {
            return false;
        }
        float fB = gVarY.b();
        float fC = gVarY.c();
        float fA = gVarY.a();
        return fB - fC > 0.0f && fA >= fC && fA <= fB;
    }

    public static boolean e0(p355x0.v vVar, View view) {
        if (vVar == null || view == null || !vVar.X()) {
            return false;
        }
        return vVar.S() || f0(vVar);
    }

    public static boolean f0(p355x0.v vVar) {
        if (vVar == null) {
            return false;
        }
        if (vVar.J() || vVar.Q() || vVar.M()) {
            return true;
        }
        List<x0.v.a> listG = vVar.g();
        return listG.contains(16) || listG.contains(32) || listG.contains(1);
    }

    public static boolean g0(p355x0.v vVar, View view) {
        int iX;
        if (vVar == null || view == null || (iX = C1382f0.x(view)) == 4) {
            return false;
        }
        if (iX != 2 || vVar.n() > 0) {
            return c0(vVar) || b0(vVar) || vVar.H() || a0(vVar, view);
        }
        return false;
    }

    private static String h0(StringBuilder sb2) {
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - f25445w, length);
        }
        return sb2.toString();
    }

    public static void i0(View view, boolean z10, int i10) {
        C1382f0.n0(view, new C1954g0(view, z10, i10));
    }

    private void j0(View view) {
        if (this.f25449s.hasMessages(1, view)) {
            this.f25449s.removeMessages(1, view);
        }
        this.f25449s.sendMessageDelayed(this.f25449s.obtainMessage(1, view), 200L);
    }

    public static void k0(View view, boolean z10, int i10) {
        if (C1382f0.M(view)) {
            return;
        }
        if (view.getTag(C1934n.f24956g) == null && view.getTag(C1934n.f24957h) == null && view.getTag(C1934n.f24950a) == null && view.getTag(C1934n.f24967r) == null && view.getTag(C1934n.f24952c) == null && view.getTag(C1934n.f24955f) == null && view.getTag(C1934n.f24944B) == null) {
            return;
        }
        C1382f0.n0(view, new C1954g0(view, z10, i10));
    }

    public static void l0(p355x0.v vVar, e eVar, Context context) {
        if (eVar == null) {
            eVar = e.NONE;
        }
        vVar.k0(e.h(eVar));
        if (eVar.equals(e.LINK)) {
            vVar.D0(context.getString(C1937q.f25012u));
            return;
        }
        if (eVar.equals(e.IMAGE)) {
            vVar.D0(context.getString(C1937q.f25010s));
            return;
        }
        if (eVar.equals(e.IMAGEBUTTON)) {
            vVar.D0(context.getString(C1937q.f25011t));
            vVar.l0(true);
            return;
        }
        if (eVar.equals(e.BUTTON)) {
            vVar.l0(true);
            return;
        }
        if (eVar.equals(e.TOGGLEBUTTON)) {
            vVar.l0(true);
            vVar.i0(true);
            return;
        }
        if (eVar.equals(e.SUMMARY)) {
            vVar.D0(context.getString(C1937q.f24988G));
            return;
        }
        if (eVar.equals(e.HEADER)) {
            vVar.t0(true);
            return;
        }
        if (eVar.equals(e.ALERT)) {
            vVar.D0(context.getString(C1937q.f24992a));
            return;
        }
        if (eVar.equals(e.COMBOBOX)) {
            vVar.D0(context.getString(C1937q.f25009r));
            return;
        }
        if (eVar.equals(e.MENU)) {
            vVar.D0(context.getString(C1937q.f25013v));
            return;
        }
        if (eVar.equals(e.MENUBAR)) {
            vVar.D0(context.getString(C1937q.f25014w));
            return;
        }
        if (eVar.equals(e.MENUITEM)) {
            vVar.D0(context.getString(C1937q.f25015x));
            return;
        }
        if (eVar.equals(e.PROGRESSBAR)) {
            vVar.D0(context.getString(C1937q.f25016y));
            return;
        }
        if (eVar.equals(e.RADIOGROUP)) {
            vVar.D0(context.getString(C1937q.f25017z));
            return;
        }
        if (eVar.equals(e.SCROLLBAR)) {
            vVar.D0(context.getString(C1937q.f24983B));
            return;
        }
        if (eVar.equals(e.SPINBUTTON)) {
            vVar.D0(context.getString(C1937q.f24984C));
            return;
        }
        if (eVar.equals(e.TAB)) {
            vVar.D0(context.getString(C1937q.f24982A));
            return;
        }
        if (eVar.equals(e.TABLIST)) {
            vVar.D0(context.getString(C1937q.f24989H));
        } else if (eVar.equals(e.TIMER)) {
            vVar.D0(context.getString(C1937q.f24990I));
        } else if (eVar.equals(e.TOOLBAR)) {
            vVar.D0(context.getString(C1937q.f24991J));
        }
    }

    private static void m0(p355x0.v vVar, ReadableMap readableMap, Context context) {
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            Dynamic dynamic = readableMap.getDynamic(strNextKey);
            if (strNextKey.equals("selected") && dynamic.getType() == ReadableType.Boolean) {
                vVar.G0(dynamic.asBoolean());
            } else if (strNextKey.equals("disabled") && dynamic.getType() == ReadableType.Boolean) {
                vVar.p0(!dynamic.asBoolean());
            } else if (strNextKey.equals("checked") && dynamic.getType() == ReadableType.Boolean) {
                boolean zAsBoolean = dynamic.asBoolean();
                vVar.i0(true);
                vVar.j0(zAsBoolean);
            }
        }
    }

    @Override // J0.a
    protected int B(float f10, float f11) {
        Layout layout;
        d dVar = this.f25448r;
        if (dVar == null || dVar.c() == 0) {
            return Integer.MIN_VALUE;
        }
        View view = this.f25447q;
        if (!(view instanceof TextView)) {
            return Integer.MIN_VALUE;
        }
        TextView textView = (TextView) view;
        if (!(textView.getText() instanceof Spanned) || (layout = textView.getLayout()) == null) {
            return Integer.MIN_VALUE;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) ((f11 - textView.getTotalPaddingTop()) + textView.getScrollY())), (f10 - textView.getTotalPaddingLeft()) + textView.getScrollX());
        ClickableSpan clickableSpan = (ClickableSpan) Y(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (clickableSpan == null) {
            return Integer.MIN_VALUE;
        }
        Spanned spanned = (Spanned) textView.getText();
        d.a aVarB = this.f25448r.b(spanned.getSpanStart(clickableSpan), spanned.getSpanEnd(clickableSpan));
        if (aVarB != null) {
            return aVarB.f25461d;
        }
        return Integer.MIN_VALUE;
    }

    @Override // J0.a
    protected void C(List<Integer> list) {
        if (this.f25448r == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f25448r.c(); i10++) {
            list.add(Integer.valueOf(i10));
        }
    }

    @Override // J0.a
    protected boolean J(int i10, int i11, Bundle bundle) {
        return false;
    }

    @Override // J0.a
    protected void N(int i10, p355x0.v vVar) {
        d dVar = this.f25448r;
        if (dVar == null) {
            vVar.o0("");
            vVar.g0(new Rect(0, 0, 1, 1));
            return;
        }
        d.a aVarA = dVar.a(i10);
        if (aVarA == null) {
            vVar.o0("");
            vVar.g0(new Rect(0, 0, 1, 1));
            return;
        }
        Rect rectX = X(aVarA);
        if (rectX == null) {
            vVar.o0("");
            vVar.g0(new Rect(0, 0, 1, 1));
            return;
        }
        vVar.o0(aVarA.f25458a);
        vVar.a(16);
        vVar.g0(rectX);
        vVar.D0(this.f25447q.getResources().getString(C1937q.f25012u));
        vVar.k0(e.h(e.BUTTON));
    }

    protected <T> T Y(int i10, int i11, Class<T> cls) {
        View view = this.f25447q;
        if (!(view instanceof TextView) || !(((TextView) view).getText() instanceof Spanned)) {
            return null;
        }
        Object[] spans = ((Spanned) ((TextView) this.f25447q).getText()).getSpans(i10, i11, cls);
        if (spans.length > 0) {
            return (T) spans[0];
        }
        return null;
    }

    @Override // J0.a, androidx.core.view.C1371a
    public p355x0.w b(View view) {
        if (this.f25448r != null) {
            return super.b(view);
        }
        return null;
    }

    @Override // J0.a, androidx.core.view.C1371a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(C1934n.f24959j);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            if (dynamic != null) {
                ReadableType type = dynamic.getType();
                ReadableType readableType = ReadableType.Number;
                if (type == readableType && dynamic2 != null && dynamic2.getType() == readableType && dynamic3 != null && dynamic3.getType() == readableType) {
                    int iAsInt = dynamic.asInt();
                    int iAsInt2 = dynamic2.asInt();
                    int iAsInt3 = dynamic3.asInt();
                    if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                        return;
                    }
                    accessibilityEvent.setItemCount(iAsInt3 - iAsInt);
                    accessibilityEvent.setCurrentItemIndex(iAsInt2);
                }
            }
        }
    }

    @Override // J0.a, androidx.core.view.C1371a
    public void g(View view, p355x0.v vVar) {
        super.g(view, vVar);
        if (view.getTag(C1934n.f24958i) != null) {
            vVar.a(((Boolean) view.getTag(C1934n.f24958i)).booleanValue() ? 524288 : 262144);
        }
        e eVarF = e.f(view);
        String str = (String) view.getTag(C1934n.f24953d);
        if (eVarF != null) {
            l0(vVar, eVarF, view.getContext());
        }
        if (str != null) {
            vVar.M0(str);
        }
        Object tag = view.getTag(C1934n.f24964o);
        if (tag != null) {
            View viewA = L6.a.a(view.getRootView(), (String) tag);
            this.f25451u = viewA;
            if (viewA != null) {
                vVar.w0(viewA);
            }
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(C1934n.f24957h);
        if (readableMap != null) {
            m0(vVar, readableMap, view.getContext());
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(C1934n.f24950a);
        ReadableMap readableMap2 = (ReadableMap) view.getTag(C1934n.f24952c);
        if (readableMap2 != null) {
            vVar.n0(x0.v.f.a(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        boolean z10 = true;
        if (readableArray != null) {
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (!map.hasKey("name")) {
                    throw new IllegalArgumentException("Unknown accessibility action.");
                }
                int iIntValue = f25444v;
                String string = map.hasKey("label") ? map.getString("label") : null;
                HashMap<String, Integer> map2 = f25446x;
                if (map2.containsKey(map.getString("name"))) {
                    iIntValue = map2.get(map.getString("name")).intValue();
                } else {
                    f25444v++;
                }
                this.f25450t.put(Integer.valueOf(iIntValue), map.getString("name"));
                vVar.b(new x0.v.a(iIntValue, string));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) view.getTag(C1934n.f24959j);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey("max")) {
            Dynamic dynamic = readableMap3.getDynamic("min");
            Dynamic dynamic2 = readableMap3.getDynamic("now");
            Dynamic dynamic3 = readableMap3.getDynamic("max");
            if (dynamic != null) {
                ReadableType type = dynamic.getType();
                ReadableType readableType = ReadableType.Number;
                if (type == readableType && dynamic2 != null && dynamic2.getType() == readableType && dynamic3 != null && dynamic3.getType() == readableType) {
                    int iAsInt = dynamic.asInt();
                    int iAsInt2 = dynamic2.asInt();
                    int iAsInt3 = dynamic3.asInt();
                    if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                        vVar.C0(x0.v.g.d(0, iAsInt, iAsInt3, iAsInt2));
                    }
                }
            }
        }
        String str2 = (String) view.getTag(C1934n.f24967r);
        if (str2 != null) {
            vVar.O0(str2);
        }
        boolean z11 = TextUtils.isEmpty(vVar.s()) && TextUtils.isEmpty(vVar.A());
        if (readableArray == null && readableMap == null && tag == null && eVarF == null) {
            z10 = false;
        }
        if (z11 && z10) {
            vVar.o0(Z(view, vVar));
        }
    }

    @Override // androidx.core.view.C1371a
    public boolean j(View view, int i10, Bundle bundle) {
        if (i10 == 524288) {
            view.setTag(C1934n.f24958i, Boolean.FALSE);
        }
        if (i10 == 262144) {
            view.setTag(C1934n.f24958i, Boolean.TRUE);
        }
        if (!this.f25450t.containsKey(Integer.valueOf(i10))) {
            return super.j(view, i10, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", this.f25450t.get(Integer.valueOf(i10)));
        ReactContext reactContext = (ReactContext) view.getContext();
        if (reactContext.hasActiveReactInstance()) {
            int id2 = view.getId();
            int iE = J0.e(reactContext);
            UIManager uIManagerG = J0.g(reactContext, G6.a.a(id2));
            if (uIManagerG != null) {
                uIManagerG.getEventDispatcher().c(new b(iE, id2, writableMapCreateMap));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        e eVar = (e) view.getTag(C1934n.f24956g);
        ReadableMap readableMap = (ReadableMap) view.getTag(C1934n.f24959j);
        if (eVar != e.ADJUSTABLE) {
            return true;
        }
        if (i10 != x0.v.a.f48756q.b() && i10 != x0.v.a.f48757r.b()) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            j0(view);
        }
        return super.j(view, i10, bundle);
    }
}
