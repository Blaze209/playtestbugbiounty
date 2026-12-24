package N6;

import N6.K0;
import android.view.View;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: compiled from: RNSVGSvgViewAndroidManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class J0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & K0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public J0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2064426617:
                if (str.equals("bbHeight")) {
                    b10 = 0;
                }
                break;
            case -1989576717:
                if (str.equals("borderRightColor")) {
                    b10 = 1;
                }
                break;
            case -1697814026:
                if (str.equals("backfaceVisibility")) {
                    b10 = 2;
                }
                break;
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b10 = 3;
                }
                break;
            case -1470826662:
                if (str.equals("borderTopColor")) {
                    b10 = 4;
                }
                break;
            case -1308858324:
                if (str.equals("borderBottomColor")) {
                    b10 = 5;
                }
                break;
            case -1228066334:
                if (str.equals(Snapshot.BORDER_TOP_LEFT_RADIUS)) {
                    b10 = 6;
                }
                break;
            case -1141400650:
                if (str.equals("accessible")) {
                    b10 = 7;
                }
                break;
            case -1122140597:
                if (str.equals("borderTopStartRadius")) {
                    b10 = 8;
                }
                break;
            case -867333731:
                if (str.equals("borderBottomStartRadius")) {
                    b10 = 9;
                }
                break;
            case -679581037:
                if (str.equals("hasTVPreferredFocus")) {
                    b10 = 10;
                }
                break;
            case -631506969:
                if (str.equals("nextFocusDown")) {
                    b10 = 11;
                }
                break;
            case -631278772:
                if (str.equals("nextFocusLeft")) {
                    b10 = 12;
                }
                break;
            case -483490364:
                if (str.equals("borderTopEndRadius")) {
                    b10 = 13;
                }
                break;
            case -329721498:
                if (str.equals("bbWidth")) {
                    b10 = 14;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b10 = 15;
                }
                break;
            case -252105751:
                if (str.equals("removeClippedSubviews")) {
                    b10 = 16;
                }
                break;
            case -242276144:
                if (str.equals("borderLeftColor")) {
                    b10 = 17;
                }
                break;
            case -223134121:
                if (str.equals("borderStartEndRadius")) {
                    b10 = 18;
                }
                break;
            case -148030058:
                if (str.equals("borderBottomEndRadius")) {
                    b10 = 19;
                }
                break;
            case -109689771:
                if (str.equals("nativeForegroundAndroid")) {
                    b10 = 20;
                }
                break;
            case -27894242:
                if (str.equals("borderStartStartRadius")) {
                    b10 = 21;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b10 = 22;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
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
            case 240482938:
                if (str.equals("vbWidth")) {
                    b10 = 26;
                }
                break;
            case 306963138:
                if (str.equals("borderBlockStartColor")) {
                    b10 = 27;
                }
                break;
            case 333432965:
                if (str.equals(Snapshot.BORDER_TOP_RIGHT_RADIUS)) {
                    b10 = 28;
                }
                break;
            case 503397728:
                if (str.equals("nextFocusForward")) {
                    b10 = 29;
                }
                break;
            case 581268560:
                if (str.equals(Snapshot.BORDER_BOTTOM_LEFT_RADIUS)) {
                    b10 = 30;
                }
                break;
            case 588239831:
                if (str.equals(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)) {
                    b10 = 31;
                }
                break;
            case 660795168:
                if (str.equals("nextFocusUp")) {
                    b10 = 32;
                }
                break;
            case 684610594:
                if (str.equals("borderBlockColor")) {
                    b10 = 33;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b10 = JsonWriter.QUOTE;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b10 = 35;
                }
                break;
            case 762983977:
                if (str.equals("borderBlockEndColor")) {
                    b10 = 36;
                }
                break;
            case 910681861:
                if (str.equals("borderEndStartRadius")) {
                    b10 = 37;
                }
                break;
            case 926871597:
                if (str.equals("hitSlop")) {
                    b10 = 38;
                }
                break;
            case 1220735892:
                if (str.equals("borderEndColor")) {
                    b10 = 39;
                }
                break;
            case 1349188574:
                if (str.equals(Snapshot.BORDER_RADIUS)) {
                    b10 = 40;
                }
                break;
            case 1629011506:
                if (str.equals("focusable")) {
                    b10 = 41;
                }
                break;
            case 1667773924:
                if (str.equals("needsOffscreenAlphaCompositing")) {
                    b10 = 42;
                }
                break;
            case 1735382270:
                if (str.equals("borderEndEndRadius")) {
                    b10 = 43;
                }
                break;
            case 1747724810:
                if (str.equals("nativeBackgroundAndroid")) {
                    b10 = JsonWriter.COMMA;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b10 = 45;
                }
                break;
            case 1910855543:
                if (str.equals("nextFocusRight")) {
                    b10 = 46;
                }
                break;
            case 2119889261:
                if (str.equals("borderStartColor")) {
                    b10 = 47;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((K0) this.mViewManager).setBbHeight(t10, new DynamicFromObject(obj));
                break;
            case 1:
                ((K0) this.mViewManager).setBorderRightColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 2:
                ((K0) this.mViewManager).setBackfaceVisibility(t10, obj != null ? (String) obj : null);
                break;
            case 3:
                ((K0) this.mViewManager).setVbHeight(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 4:
                ((K0) this.mViewManager).setBorderTopColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                ((K0) this.mViewManager).setBorderBottomColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                ((K0) this.mViewManager).setBorderTopLeftRadius(t10, new DynamicFromObject(obj));
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                ((K0) this.mViewManager).setAccessible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                ((K0) this.mViewManager).setBorderTopStartRadius(t10, new DynamicFromObject(obj));
                break;
            case 9:
                ((K0) this.mViewManager).setBorderBottomStartRadius(t10, new DynamicFromObject(obj));
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                ((K0) this.mViewManager).setHasTVPreferredFocus(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                ((K0) this.mViewManager).setNextFocusDown(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                ((K0) this.mViewManager).setNextFocusLeft(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 13:
                ((K0) this.mViewManager).setBorderTopEndRadius(t10, new DynamicFromObject(obj));
                break;
            case 14:
                ((K0) this.mViewManager).setBbWidth(t10, new DynamicFromObject(obj));
                break;
            case 15:
                ((K0) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case 16:
                ((K0) this.mViewManager).setRemoveClippedSubviews(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 17:
                ((K0) this.mViewManager).setBorderLeftColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 18:
                ((K0) this.mViewManager).setBorderStartEndRadius(t10, new DynamicFromObject(obj));
                break;
            case 19:
                ((K0) this.mViewManager).setBorderBottomEndRadius(t10, new DynamicFromObject(obj));
                break;
            case 20:
                ((K0) this.mViewManager).setNativeForegroundAndroid(t10, (ReadableMap) obj);
                break;
            case 21:
                ((K0) this.mViewManager).setBorderStartStartRadius(t10, new DynamicFromObject(obj));
                break;
            case 22:
                ((K0) this.mViewManager).setMinX(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 23:
                ((K0) this.mViewManager).setMinY(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 24:
                ((K0) this.mViewManager).setAlign(t10, obj != null ? (String) obj : null);
                break;
            case 25:
                ((K0) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 26:
                ((K0) this.mViewManager).setVbWidth(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 27:
                ((K0) this.mViewManager).setBorderBlockStartColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 28:
                ((K0) this.mViewManager).setBorderTopRightRadius(t10, new DynamicFromObject(obj));
                break;
            case 29:
                ((K0) this.mViewManager).setNextFocusForward(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((K0) this.mViewManager).setBorderBottomLeftRadius(t10, new DynamicFromObject(obj));
                break;
            case 31:
                ((K0) this.mViewManager).setBorderBottomRightRadius(t10, new DynamicFromObject(obj));
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                ((K0) this.mViewManager).setNextFocusUp(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 33:
                ((K0) this.mViewManager).setBorderBlockColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 34:
                ((K0) this.mViewManager).setBorderColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 35:
                ((K0) this.mViewManager).setBorderStyle(t10, obj != null ? (String) obj : null);
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                ((K0) this.mViewManager).setBorderBlockEndColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 37:
                ((K0) this.mViewManager).setBorderEndStartRadius(t10, new DynamicFromObject(obj));
                break;
            case 38:
                ((K0) this.mViewManager).setHitSlop(t10, new DynamicFromObject(obj));
                break;
            case 39:
                ((K0) this.mViewManager).setBorderEndColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case 40:
                ((K0) this.mViewManager).setBorderRadius(t10, new DynamicFromObject(obj));
                break;
            case 41:
                ((K0) this.mViewManager).setFocusable(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 42:
                ((K0) this.mViewManager).setNeedsOffscreenAlphaCompositing(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 43:
                ((K0) this.mViewManager).setBorderEndEndRadius(t10, new DynamicFromObject(obj));
                break;
            case 44:
                ((K0) this.mViewManager).setNativeBackgroundAndroid(t10, (ReadableMap) obj);
                break;
            case 45:
                ((K0) this.mViewManager).setMeetOrSlice(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 46:
                ((K0) this.mViewManager).setNextFocusRight(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 47:
                ((K0) this.mViewManager).setBorderStartColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
