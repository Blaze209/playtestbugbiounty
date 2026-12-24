package p125ha;

import A0.a;
import android.content.ClipData;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.core.view.C1377d;
import androidx.core.view.C1382f0;
import androidx.core.view.N;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.textinput.j;
import p340w0.g;

/* JADX INFO: compiled from: ChatTextInput.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends j {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f36672m0;

    public c(Context context) {
        super(context);
        this.f36672m0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean f0(ClipData.Item item) {
        return item.getUri() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ C1377d g0(View view, C1377d c1377d) {
        ReactContext reactContext;
        EventDispatcher eventDispatcherC;
        Pair<C1377d, C1377d> pairI = c1377d.i(new g() { // from class: ha.b
            @Override // p340w0.g
            public final boolean test(Object obj) {
                return c.f0((ClipData.Item) obj);
            }
        });
        C1377d c1377d2 = (C1377d) pairI.first;
        C1377d c1377d3 = (C1377d) pairI.second;
        if (c1377d2 != null) {
            String string = c1377d2.f() != null ? c1377d2.f().toString() : null;
            if (string != null && (eventDispatcherC = J0.c((reactContext = (ReactContext) getContext()), getId())) != null) {
                eventDispatcherC.c(new d(J0.e(reactContext), getId(), string));
            }
        }
        return c1377d3;
    }

    @Override // com.facebook.react.views.textinput.j, androidx.appcompat.widget.C1357l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (!this.f36672m0) {
            return inputConnectionOnCreateInputConnection;
        }
        a.c(editorInfo, new String[]{"image/gif"});
        if (inputConnectionOnCreateInputConnection != null) {
            return A0.c.c(this, inputConnectionOnCreateInputConnection, editorInfo);
        }
        return null;
    }

    public void setOnChangeGifImage(boolean z10) {
        this.f36672m0 = z10;
        if (z10) {
            C1382f0.C0(this, new String[]{"image/gif"}, new N() { // from class: ha.a
                @Override // androidx.core.view.N
                public final C1377d a(View view, C1377d c1377d) {
                    return this.f36671a.g0(view, c1377d);
                }
            });
        } else {
            C1382f0.C0(this, null, null);
        }
    }
}
