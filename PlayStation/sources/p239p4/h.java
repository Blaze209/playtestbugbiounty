package p239p4;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.l;
import p254q4.d;

/* JADX INFO: compiled from: PreloadTarget.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<Z> extends c<Z> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Handler f42438x = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final l f42439w;

    /* JADX INFO: compiled from: PreloadTarget.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((h) message.obj).a();
            return true;
        }
    }

    private h(l lVar, int i10, int i11) {
        super(i10, i11);
        this.f42439w = lVar;
    }

    public static <Z> h<Z> d(l lVar, int i10, int i11) {
        return new h<>(lVar, i10, i11);
    }

    void a() {
        this.f42439w.clear(this);
    }

    @Override // p239p4.j
    public void h(Z z10, d<? super Z> dVar) {
        f42438x.obtainMessage(1, this).sendToTarget();
    }

    @Override // p239p4.j
    public void j(Drawable drawable) {
    }
}
