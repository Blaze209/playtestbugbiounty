package O0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6408a;

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f6409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f6410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6411c = true;

        a(TextView textView) {
            this.f6409a = textView;
            this.f6410b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f6410b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f6410b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> g(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayG = g(inputFilterArr);
            if (sparseArrayG.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayG.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayG.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f6409a.setFilters(a(this.f6409a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // O0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f6411c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // O0.f.b
        public boolean b() {
            return this.f6411c;
        }

        @Override // O0.f.b
        void c(boolean z10) {
            if (z10) {
                l();
            }
        }

        @Override // O0.f.b
        void d(boolean z10) {
            this.f6411c = z10;
            l();
            k();
        }

        @Override // O0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f6411c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z10) {
            this.f6411c = z10;
        }

        void l() {
            this.f6409a.setTransformationMethod(e(this.f6409a.getTransformationMethod()));
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    static class b {
        b() {
        }

        InputFilter[] a(InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        void c(boolean z10) {
            throw null;
        }

        void d(boolean z10) {
            throw null;
        }

        TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f6412a;

        c(TextView textView) {
            this.f6412a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.e.i();
        }

        @Override // O0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f6412a.a(inputFilterArr);
        }

        @Override // O0.f.b
        public boolean b() {
            return this.f6412a.b();
        }

        @Override // O0.f.b
        void c(boolean z10) {
            if (f()) {
                return;
            }
            this.f6412a.c(z10);
        }

        @Override // O0.f.b
        void d(boolean z10) {
            if (f()) {
                this.f6412a.i(z10);
            } else {
                this.f6412a.d(z10);
            }
        }

        @Override // O0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f6412a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z10) {
        p340w0.f.h(textView, "textView cannot be null");
        if (z10) {
            this.f6408a = new a(textView);
        } else {
            this.f6408a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f6408a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f6408a.b();
    }

    public void c(boolean z10) {
        this.f6408a.c(z10);
    }

    public void d(boolean z10) {
        this.f6408a.d(z10);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f6408a.e(transformationMethod);
    }
}
