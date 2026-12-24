package p057d5;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ForwardingControllerListener.java */
/* JADX INFO: loaded from: classes.dex */
public class f<INFO> implements d<INFO> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<d<? super INFO>> f31006q = new ArrayList(2);

    private synchronized void d(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    public synchronized void a(d<? super INFO> dVar) {
        this.f31006q.add(dVar);
    }

    @Override // p057d5.d
    public void b(String str, INFO info) {
        int size = this.f31006q.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d<? super INFO> dVar = this.f31006q.get(i10);
                if (dVar != null) {
                    dVar.b(str, info);
                }
            } catch (Exception e10) {
                d("InternalListener exception in onIntermediateImageSet", e10);
            }
        }
    }

    public synchronized void c() {
        this.f31006q.clear();
    }

    @Override // p057d5.d
    public synchronized void g(String str, INFO info, Animatable animatable) {
        int size = this.f31006q.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d<? super INFO> dVar = this.f31006q.get(i10);
                if (dVar != null) {
                    dVar.g(str, info, animatable);
                }
            } catch (Exception e10) {
                d("InternalListener exception in onFinalImageSet", e10);
            }
        }
    }

    @Override // p057d5.d
    public synchronized void k(String str, Throwable th) {
        int size = this.f31006q.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d<? super INFO> dVar = this.f31006q.get(i10);
                if (dVar != null) {
                    dVar.k(str, th);
                }
            } catch (Exception e10) {
                d("InternalListener exception in onFailure", e10);
            }
        }
    }

    @Override // p057d5.d
    public synchronized void m(String str) {
        int size = this.f31006q.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d<? super INFO> dVar = this.f31006q.get(i10);
                if (dVar != null) {
                    dVar.m(str);
                }
            } catch (Exception e10) {
                d("InternalListener exception in onRelease", e10);
            }
        }
    }

    @Override // p057d5.d
    public synchronized void p(String str, Object obj) {
        int size = this.f31006q.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d<? super INFO> dVar = this.f31006q.get(i10);
                if (dVar != null) {
                    dVar.p(str, obj);
                }
            } catch (Exception e10) {
                d("InternalListener exception in onSubmit", e10);
            }
        }
    }

    @Override // p057d5.d
    public void q(String str, Throwable th) {
        int size = this.f31006q.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d<? super INFO> dVar = this.f31006q.get(i10);
                if (dVar != null) {
                    dVar.q(str, th);
                }
            } catch (Exception e10) {
                d("InternalListener exception in onIntermediateImageFailed", e10);
            }
        }
    }
}
