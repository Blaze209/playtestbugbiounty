package O0;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiTextWatcher.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f6413A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final EditText f6414q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f6415u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.emoji2.text.e.AbstractC0218e f6416v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6417w = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6418x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6419y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6420z;

    /* JADX INFO: compiled from: EmojiTextWatcher.java */
    static class a extends androidx.emoji2.text.e.AbstractC0218e implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Reference<EditText> f6421q;

        a(EditText editText) {
            this.f6421q = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.AbstractC0218e
        public void b() {
            Handler handler;
            super.b();
            EditText editText = this.f6421q.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.b(this.f6421q.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f6414q = editText;
        this.f6415u = z10;
    }

    static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        return (this.f6419y && (this.f6415u || androidx.emoji2.text.e.i())) ? false : true;
    }

    androidx.emoji2.text.e.AbstractC0218e a() {
        if (this.f6416v == null) {
            this.f6416v = new a(this.f6414q);
        }
        return this.f6416v;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f6414q.isInEditMode() || d()) {
            return;
        }
        int i10 = this.f6420z;
        int i11 = this.f6413A;
        if (i11 > 0) {
            int iE = androidx.emoji2.text.e.c().e();
            if (iE != 0) {
                if (iE == 1) {
                    androidx.emoji2.text.e.c().s(editable, i10, i10 + i11, this.f6417w, this.f6418x);
                    return;
                } else if (iE != 3) {
                    return;
                }
            }
            androidx.emoji2.text.e.c().t(a());
        }
    }

    public void c(boolean z10) {
        if (this.f6419y != z10) {
            if (this.f6416v != null) {
                androidx.emoji2.text.e.c().v(this.f6416v);
            }
            this.f6419y = z10;
            if (z10) {
                b(this.f6414q, androidx.emoji2.text.e.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f6420z = i10;
        this.f6413A = i12;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
