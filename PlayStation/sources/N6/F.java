package N6;

import N6.G;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSScreenManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class F<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & G<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public F(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "homeIndicatorHidden":
                ((G) this.mViewManager).setHomeIndicatorHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "gestureEnabled":
                ((G) this.mViewManager).setGestureEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "hideKeyboardOnSwipe":
                ((G) this.mViewManager).setHideKeyboardOnSwipe(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sheetCornerRadius":
                ((G) this.mViewManager).setSheetCornerRadius(t10, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case "navigationBarHidden":
                ((G) this.mViewManager).setNavigationBarHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarTranslucent":
                ((G) this.mViewManager).setStatusBarTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "stackPresentation":
                ((G) this.mViewManager).setStackPresentation(t10, (String) obj);
                break;
            case "activityState":
                ((G) this.mViewManager).setActivityState(t10, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case "statusBarColor":
                ((G) this.mViewManager).setStatusBarColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "statusBarStyle":
                ((G) this.mViewManager).setStatusBarStyle(t10, obj != null ? (String) obj : null);
                break;
            case "fullScreenSwipeShadowEnabled":
                ((G) this.mViewManager).setFullScreenSwipeShadowEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "stackAnimation":
                ((G) this.mViewManager).setStackAnimation(t10, (String) obj);
                break;
            case "navigationBarColor":
                ((G) this.mViewManager).setNavigationBarColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "screenId":
                ((G) this.mViewManager).setScreenId(t10, obj == null ? "" : (String) obj);
                break;
            case "sheetInitialDetent":
                ((G) this.mViewManager).setSheetInitialDetent(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "sheetAllowedDetents":
                ((G) this.mViewManager).setSheetAllowedDetents(t10, (ReadableArray) obj);
                break;
            case "replaceAnimation":
                ((G) this.mViewManager).setReplaceAnimation(t10, (String) obj);
                break;
            case "preventNativeDismiss":
                ((G) this.mViewManager).setPreventNativeDismiss(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarHidden":
                ((G) this.mViewManager).setStatusBarHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "fullScreenSwipeEnabled":
                ((G) this.mViewManager).setFullScreenSwipeEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "gestureResponseDistance":
                ((G) this.mViewManager).setGestureResponseDistance(t10, (ReadableMap) obj);
                break;
            case "screenOrientation":
                ((G) this.mViewManager).setScreenOrientation(t10, obj != null ? (String) obj : null);
                break;
            case "sheetLargestUndimmedDetent":
                ((G) this.mViewManager).setSheetLargestUndimmedDetent(t10, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case "transitionDuration":
                ((G) this.mViewManager).setTransitionDuration(t10, obj == null ? 500 : ((Double) obj).intValue());
                break;
            case "swipeDirection":
                ((G) this.mViewManager).setSwipeDirection(t10, (String) obj);
                break;
            case "customAnimationOnSwipe":
                ((G) this.mViewManager).setCustomAnimationOnSwipe(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "navigationBarTranslucent":
                ((G) this.mViewManager).setNavigationBarTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sheetElevation":
                ((G) this.mViewManager).setSheetElevation(t10, obj != null ? ((Double) obj).intValue() : 24);
                break;
            case "sheetGrabberVisible":
                ((G) this.mViewManager).setSheetGrabberVisible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarAnimation":
                ((G) this.mViewManager).setStatusBarAnimation(t10, obj != null ? (String) obj : null);
                break;
            case "nativeBackButtonDismissalEnabled":
                ((G) this.mViewManager).setNativeBackButtonDismissalEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sheetExpandsWhenScrolledToEdge":
                ((G) this.mViewManager).setSheetExpandsWhenScrolledToEdge(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
