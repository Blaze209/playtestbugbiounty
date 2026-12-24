package O0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6393a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6394b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EditText f6395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f6396d;

    public a(EditText editText, boolean z10) {
        p340w0.f.h(editText, "editText cannot be null");
        this.f6395c = editText;
        g gVar = new g(editText, z10);
        this.f6396d = gVar;
        editText.addTextChangedListener(gVar);
        editText.setEditableFactory(b.getInstance());
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return inputConnection instanceof c ? inputConnection : new c(this.f6395c, inputConnection, editorInfo);
    }

    public void c(boolean z10) {
        this.f6396d.c(z10);
    }
}
