package com.facebook.react.devsupport;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.react.C1934n;
import com.facebook.react.C1936p;
import com.facebook.react.bridge.ReactContext;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: FpsView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u00060\u001aR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/facebook/react/devsupport/D;", "Landroid/widget/FrameLayout;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "", "currentFPS", "currentJSFPS", "", "droppedUIFrames", "total4PlusFrameStutters", "Lqc/E;", "c", "(DDII)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Landroid/widget/TextView;", "q", "Landroid/widget/TextView;", "textView", "Lcom/facebook/react/modules/debug/h;", "u", "Lcom/facebook/react/modules/debug/h;", "frameCallback", "Lcom/facebook/react/devsupport/D$b;", "v", "Lcom/facebook/react/devsupport/D$b;", "fpsMonitorRunnable", "w", "b", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class D extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final TextView textView;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final com.facebook.react.modules.debug.h frameCallback;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final b fpsMonitorRunnable;

    /* JADX INFO: compiled from: FpsView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/facebook/react/devsupport/D$b;", "Ljava/lang/Runnable;", "<init>", "(Lcom/facebook/react/devsupport/D;)V", "Lqc/E;", "run", "()V", "a", "b", "", "q", "Z", "shouldStop", "", "u", "I", "totalFramesDropped", "v", "total4PlusFrameStutters", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private boolean shouldStop;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private int totalFramesDropped;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private int total4PlusFrameStutters;

        public b() {
        }

        public final void a() {
            this.shouldStop = false;
            D.this.post(this);
        }

        public final void b() {
            this.shouldStop = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.shouldStop) {
                return;
            }
            this.totalFramesDropped += D.this.frameCallback.d() - D.this.frameCallback.g();
            this.total4PlusFrameStutters += D.this.frameCallback.getFourPlusFrameStutters();
            D d10 = D.this;
            d10.c(d10.frameCallback.e(), D.this.frameCallback.f(), this.totalFramesDropped, this.total4PlusFrameStutters);
            D.this.frameCallback.j();
            D.this.postDelayed(this, 500L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(ReactContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.d(reactContext);
        View.inflate(reactContext, C1936p.f24978b, this);
        View viewFindViewById = findViewById(C1934n.f24962m);
        kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.textView = (TextView) viewFindViewById;
        this.frameCallback = new com.facebook.react.modules.debug.h(reactContext);
        this.fpsMonitorRunnable = new b();
        c(0.0d, 0.0d, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(double currentFPS, double currentJSFPS, int droppedUIFrames, int total4PlusFrameStutters) {
        kotlin.jvm.internal.H h10 = kotlin.jvm.internal.H.f38645a;
        String str = String.format(Locale.US, "UI: %.1f fps\n%d dropped so far\n%d stutters (4+) so far\nJS: %.1f fps", Arrays.copyOf(new Object[]{Double.valueOf(currentFPS), Integer.valueOf(droppedUIFrames), Integer.valueOf(total4PlusFrameStutters), Double.valueOf(currentJSFPS)}, 4));
        kotlin.jvm.internal.l.f(str, "format(...)");
        this.textView.setText(str);
        M4.a.b("ReactNative", str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.frameCallback.j();
        com.facebook.react.modules.debug.h.l(this.frameCallback, 0.0d, 1, null);
        this.fpsMonitorRunnable.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.frameCallback.n();
        this.fpsMonitorRunnable.b();
    }
}
