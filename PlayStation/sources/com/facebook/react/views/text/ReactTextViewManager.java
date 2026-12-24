package com.facebook.react.views.text;

import android.content.Context;
import android.text.Spannable;
import com.facebook.react.C1934n;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1954g0;
import com.facebook.react.uimanager.C1979t0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.N;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ReactTextViewManager.REACT_CLASS)
public class ReactTextViewManager extends ReactTextAnchorViewManager<i, g> implements N {
    public static final String REACT_CLASS = "RCTText";
    private static final String TAG = "ReactTextViewManager";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_HASH = 2;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    protected j mReactTextViewManagerCallback;

    public ReactTextViewManager() {
        this(null);
    }

    private Object getReactTextUpdate(i iVar, C1979t0 c1979t0, com.facebook.react.common.mapbuffer.a aVar) {
        com.facebook.react.common.mapbuffer.a aVarK = aVar.k(0);
        com.facebook.react.common.mapbuffer.a aVarK2 = aVar.k(1);
        Spannable spannableG = o.g(iVar.getContext(), aVarK, null);
        iVar.setSpanned(spannableG);
        try {
            iVar.setMinimumFontSize((float) aVarK2.getDouble(6));
            return new h(spannableG, -1, false, o.j(aVarK, spannableG, iVar.getGravityHorizontal()), m.m(aVarK2.getString(2)), m.h(c1979t0, iVar.getJustificationMode()));
        } catch (IllegalArgumentException e10) {
            M4.a.o(TAG, "Paragraph Attributes: %s", aVarK2 != null ? aVarK2.toString() : "<empty>");
            throw e10;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(p058d6.d.e("topTextLayout", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onTextLayout"), "topInlineViewLayout", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onInlineViewLayout")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<g> getShadowNodeClass() {
        return g.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, com.facebook.react.common.mapbuffer.a aVar3, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, float[] fArr) {
        return o.n(context, aVar, aVar2, f10, pVar, f11, pVar2, null, fArr);
    }

    @Override // com.facebook.react.uimanager.N
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @F6.a(name = "overflow")
    public void setOverflow(i iVar, String str) {
        iVar.setOverflow(str);
    }

    public ReactTextViewManager(j jVar) {
        setupViewRecycling();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public g createShadowNodeInstance() {
        return new g(null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public i createViewInstance(D0 d10) {
        return new i(d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(i iVar) {
        super.onAfterUpdateTransaction(iVar);
        iVar.x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public i prepareToRecycleView(D0 d10, i iVar) {
        i iVar2 = (i) super.prepareToRecycleView(d10, iVar);
        if (iVar2 != null) {
            iVar2.v();
            setSelectionColor(iVar2, null);
        }
        return iVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(i iVar, int i10, int i11, int i12, int i13) {
        iVar.setPadding(i10, i11, i12, i13);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(i iVar, Object obj) {
        p196m6.c cVar = new p196m6.c("ReactTextViewManager.updateExtraData");
        try {
            h hVar = (h) obj;
            Spannable text = hVar.getText();
            if (hVar.getContainsImages()) {
                T6.q.g(text, iVar);
            }
            iVar.setText(hVar);
            T6.g[] gVarArr = (T6.g[]) text.getSpans(0, hVar.getText().length(), T6.g.class);
            if (gVarArr.length > 0) {
                iVar.setTag(C1934n.f24955f, new C1954g0.d(gVarArr, text));
                C1954g0.i0(iVar, iVar.isFocusable(), iVar.getImportantForAccessibility());
            }
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(i iVar, C1979t0 c1979t0, C0 c10) {
        p196m6.c cVar = new p196m6.c("ReactTextViewManager.updateState");
        try {
            ReadableMapBuffer stateDataMapBuffer = c10.getStateDataMapBuffer();
            if (stateDataMapBuffer == null) {
                cVar.close();
                return null;
            }
            Object reactTextUpdate = getReactTextUpdate(iVar, c1979t0, stateDataMapBuffer);
            cVar.close();
            return reactTextUpdate;
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public g createShadowNodeInstance(j jVar) {
        return new g(jVar);
    }
}
