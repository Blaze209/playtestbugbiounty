package O0;

import android.annotation.SuppressLint;
import android.text.Editable;

/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f6397a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f6398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f6399c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f6399c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f6398b == null) {
            synchronized (f6397a) {
                try {
                    if (f6398b == null) {
                        f6398b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6398b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f6399c;
        return cls != null ? M0.d.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
