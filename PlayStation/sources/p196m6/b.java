package p196m6;

import android.view.Choreographer;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChoreographerProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lm6/b;", "", "Lm6/b$a;", "a", "()Lm6/b$a;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: ChoreographerProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lm6/b$a;", "", "Landroid/view/Choreographer$FrameCallback;", "callback", "Lqc/E;", "a", "(Landroid/view/Choreographer$FrameCallback;)V", "b", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a(Choreographer.FrameCallback callback);

        void b(Choreographer.FrameCallback callback);
    }

    a a();
}
