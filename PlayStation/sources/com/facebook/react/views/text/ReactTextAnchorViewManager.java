package com.facebook.react.views.text;

import android.text.TextUtils;
import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.W;
import com.facebook.react.views.text.c;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ReactTextAnchorViewManager<T extends View, C extends c> extends BaseViewManager<T, C> {
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5};
    private static final String TAG = "ReactTextAnchorViewManager";

    @F6.a(name = "accessible")
    public void setAccessible(i iVar, boolean z10) {
        iVar.setFocusable(z10);
    }

    @F6.a(name = "adjustsFontSizeToFit")
    public void setAdjustFontSizeToFit(i iVar, boolean z10) {
        iVar.setAdjustFontSizeToFit(z10);
    }

    @F6.a(name = "android_hyphenationFrequency")
    public void setAndroidHyphenationFrequency(i iVar, String str) {
        if (str == null || str.equals("none")) {
            iVar.setHyphenationFrequency(0);
            return;
        }
        if (str.equals("full")) {
            iVar.setHyphenationFrequency(2);
            return;
        }
        if (str.equals("normal")) {
            iVar.setHyphenationFrequency(1);
            return;
        }
        M4.a.J("ReactNative", "Invalid android_hyphenationFrequency: " + str);
        iVar.setHyphenationFrequency(0);
    }

    @F6.b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public void setBorderColor(i iVar, int i10, Integer num) {
        C1941a.q(iVar, K6.m.ALL, num);
    }

    @F6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public void setBorderRadius(i iVar, int i10, float f10) {
        C1941a.r(iVar, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(f10, W.POINT));
    }

    @F6.a(name = "borderStyle")
    public void setBorderStyle(i iVar, String str) {
        C1941a.s(iVar, str == null ? null : K6.f.d(str));
    }

    @F6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public void setBorderWidth(i iVar, int i10, float f10) {
        C1941a.t(iVar, K6.m.values()[i10], Float.valueOf(f10));
    }

    @F6.a(name = "dataDetectorType")
    public void setDataDetectorType(i iVar, String str) {
        if (str != null) {
            switch (str) {
                case "phoneNumber":
                    iVar.setLinkifyMask(4);
                    break;
                case "all":
                    iVar.setLinkifyMask(15);
                    break;
                case "link":
                    iVar.setLinkifyMask(1);
                    break;
                case "email":
                    iVar.setLinkifyMask(2);
                    break;
            }
            return;
        }
        iVar.setLinkifyMask(0);
    }

    @F6.a(defaultBoolean = false, name = "disabled")
    public void setDisabled(i iVar, boolean z10) {
        iVar.setEnabled(!z10);
    }

    @F6.a(name = "ellipsizeMode")
    public void setEllipsizeMode(i iVar, String str) {
        if (str == null || str.equals("tail")) {
            iVar.setEllipsizeLocation(TextUtils.TruncateAt.END);
            return;
        }
        if (str.equals("head")) {
            iVar.setEllipsizeLocation(TextUtils.TruncateAt.START);
            return;
        }
        if (str.equals("middle")) {
            iVar.setEllipsizeLocation(TextUtils.TruncateAt.MIDDLE);
            return;
        }
        if (str.equals("clip")) {
            iVar.setEllipsizeLocation(null);
            return;
        }
        M4.a.J("ReactNative", "Invalid ellipsizeMode: " + str);
        iVar.setEllipsizeLocation(TextUtils.TruncateAt.END);
    }

    @F6.a(name = "fontSize")
    public void setFontSize(i iVar, float f10) {
        iVar.setFontSize(f10);
    }

    @F6.a(defaultBoolean = true, name = "includeFontPadding")
    public void setIncludeFontPadding(i iVar, boolean z10) {
        iVar.setIncludeFontPadding(z10);
    }

    @F6.a(defaultFloat = 0.0f, name = "letterSpacing")
    public void setLetterSpacing(i iVar, float f10) {
        iVar.setLetterSpacing(f10);
    }

    @F6.a(name = "onInlineViewLayout")
    public void setNotifyOnInlineViewLayout(i iVar, boolean z10) {
        iVar.setNotifyOnInlineViewLayout(z10);
    }

    @F6.a(defaultInt = Integer.MAX_VALUE, name = "numberOfLines")
    public void setNumberOfLines(i iVar, int i10) {
        iVar.setNumberOfLines(i10);
    }

    @F6.a(name = "selectable")
    public void setSelectable(i iVar, boolean z10) {
        iVar.setTextIsSelectable(z10);
    }

    @F6.a(customType = "Color", name = "selectionColor")
    public void setSelectionColor(i iVar, Integer num) {
        if (num == null) {
            iVar.setHighlightColor(a.c(iVar.getContext()));
        } else {
            iVar.setHighlightColor(num.intValue());
        }
    }

    @F6.a(name = "textAlignVertical")
    public void setTextAlignVertical(i iVar, String str) {
        if (str == null || "auto".equals(str)) {
            iVar.setGravityVertical(0);
            return;
        }
        if ("top".equals(str)) {
            iVar.setGravityVertical(48);
            return;
        }
        if ("bottom".equals(str)) {
            iVar.setGravityVertical(80);
            return;
        }
        if ("center".equals(str)) {
            iVar.setGravityVertical(16);
            return;
        }
        M4.a.J("ReactNative", "Invalid textAlignVertical: " + str);
        iVar.setGravityVertical(0);
    }
}
