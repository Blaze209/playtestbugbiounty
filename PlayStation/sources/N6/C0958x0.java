package N6;

import N6.y0;
import android.view.View;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: renamed from: N6.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGMarkerManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0958x0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & y0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0958x0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b10 = 0;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b10 = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b10 = 2;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b10 = 3;
                }
                break;
            case -1008621499:
                if (str.equals("orient")) {
                    b10 = 4;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b10 = 5;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b10 = 6;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b10 = 7;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b10 = 8;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b10 = 9;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b10 = 10;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b10 = 11;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b10 = 12;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b10 = 13;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b10 = 14;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b10 = 15;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b10 = 16;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b10 = 17;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b10 = 18;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    b10 = 19;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b10 = 20;
                }
                break;
            case 3496485:
                if (str.equals("refX")) {
                    b10 = 21;
                }
                break;
            case 3496486:
                if (str.equals("refY")) {
                    b10 = 22;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b10 = 23;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    b10 = 24;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b10 = 25;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b10 = 26;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b10 = 27;
                }
                break;
            case 218785621:
                if (str.equals("markerUnits")) {
                    b10 = 28;
                }
                break;
            case 220478892:
                if (str.equals("markerWidth")) {
                    b10 = 29;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    b10 = 30;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b10 = 31;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b10 = 32;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b10 = 33;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b10 = JsonWriter.QUOTE;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b10 = 35;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b10 = 36;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b10 = 37;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b10 = 38;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b10 = 39;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b10 = 40;
                }
                break;
            case 2106883585:
                if (str.equals("markerHeight")) {
                    b10 = 41;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((y0) this.mViewManager).setVbHeight(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 1:
                ((y0) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case 2:
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((y0) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case 4:
                ((y0) this.mViewManager).setOrient(t10, obj != null ? (String) obj : null);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                ((y0) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                ((y0) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                ((y0) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                ((y0) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case 9:
                ((y0) this.mViewManager).setFontWeight(t10, new DynamicFromObject(obj));
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                ((y0) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                ((y0) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                ((y0) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case 13:
                ((y0) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((y0) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 15:
                ((y0) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case 16:
                ((y0) this.mViewManager).setFont(t10, new DynamicFromObject(obj));
                break;
            case 17:
                ((y0) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case 18:
                ((y0) this.mViewManager).setMinX(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 19:
                ((y0) this.mViewManager).setMinY(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 20:
                ((y0) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case 21:
                ((y0) this.mViewManager).setRefX(t10, new DynamicFromObject(obj));
                break;
            case 22:
                ((y0) this.mViewManager).setRefY(t10, new DynamicFromObject(obj));
                break;
            case 23:
                ((y0) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 24:
                ((y0) this.mViewManager).setAlign(t10, obj != null ? (String) obj : null);
                break;
            case 25:
                ((y0) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 26:
                ((y0) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((y0) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case 28:
                ((y0) this.mViewManager).setMarkerUnits(t10, obj != null ? (String) obj : null);
                break;
            case 29:
                ((y0) this.mViewManager).setMarkerWidth(t10, new DynamicFromObject(obj));
                break;
            case 30:
                ((y0) this.mViewManager).setVbWidth(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 31:
                ((y0) this.mViewManager).setFontSize(t10, new DynamicFromObject(obj));
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                ((y0) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case 33:
                ((y0) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case 34:
                ((y0) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 35:
                ((y0) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                ((y0) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case 37:
                ((y0) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 38:
                ((y0) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 39:
                ((y0) this.mViewManager).setMeetOrSlice(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((y0) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            case 41:
                ((y0) this.mViewManager).setMarkerHeight(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
