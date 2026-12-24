package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f14354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f14355b;

    /* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    B(TextView textView) {
        this.f14354a = (TextView) p340w0.f.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f14355b;
        return textClassifier == null ? a.a(this.f14354a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f14355b = textClassifier;
    }
}
