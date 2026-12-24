package N6;

import N6.r;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNCAndroidDialogPickerManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0944q<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & r<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0944q(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "blur":
                ((r) this.mViewManager).blur(t10);
                break;
            case "focus":
                ((r) this.mViewManager).focus(t10);
                break;
            case "setNativeSelected":
                ((r) this.mViewManager).setNativeSelected(t10, readableArray.getInt(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "dropdownIconColor":
                ((r) this.mViewManager).setDropdownIconColor(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "dropdownIconRippleColor":
                ((r) this.mViewManager).setDropdownIconRippleColor(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "enabled":
                ((r) this.mViewManager).setEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "numberOfLines":
                ((r) this.mViewManager).setNumberOfLines(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "prompt":
                ((r) this.mViewManager).setPrompt(t10, obj == null ? null : (String) obj);
                break;
            case "color":
                ((r) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "items":
                ((r) this.mViewManager).setItems(t10, (ReadableArray) obj);
                break;
            case "selected":
                ((r) this.mViewManager).setSelected(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "backgroundColor":
                this.mViewManager.setBackgroundColor(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
