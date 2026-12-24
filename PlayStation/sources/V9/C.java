package V9;

import android.media.Image;
import android.util.Log;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p213n8.AbstractC3022l;
import p213n8.InterfaceC3016f;
import p213n8.InterfaceC3017g;
import p213n8.InterfaceC3018h;
import p277rc.C3181o;

/* JADX INFO: compiled from: CodeScannerPipeline.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"LV9/C;", "Ljava/io/Closeable;", "Landroidx/camera/core/f$a;", "LV9/a$c;", "configuration", "LV9/j$b;", "callback", "<init>", "(LV9/a$c;LV9/j$b;)V", "Landroidx/camera/core/n;", "imageProxy", "Lqc/E;", "c", "(Landroidx/camera/core/n;)V", "close", "()V", "q", "LV9/a$c;", "getConfiguration", "()LV9/a$c;", "u", "LV9/j$b;", "getCallback", "()LV9/j$b;", "LL9/a;", "v", "LL9/a;", "scanner", "w", "a", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C implements Closeable, androidx.camera.core.f.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final CameraConfiguration.CodeScanner configuration;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final C1146j.b callback;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final L9.a scanner;

    public C(CameraConfiguration.CodeScanner configuration, C1146j.b callback) {
        kotlin.jvm.internal.l.g(configuration, "configuration");
        kotlin.jvm.internal.l.g(callback, "callback");
        this.configuration = configuration;
        this.callback = callback;
        List<X9.d> listA = configuration.a();
        ArrayList arrayList = new ArrayList(C3181o.w(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((X9.d) it.next()).e()));
        }
        L9.b.a aVar = new L9.b.a();
        int iIntValue = ((Number) arrayList.get(0)).intValue();
        int[] iArrO0 = C3181o.O0(arrayList);
        L9.b bVarA = aVar.b(iIntValue, Arrays.copyOf(iArrO0, iArrO0.length)).a();
        kotlin.jvm.internal.l.f(bVarA, "build(...)");
        this.scanner = L9.c.a(bVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E I(C c10, P9.a aVar, List list) {
        kotlin.jvm.internal.l.d(list);
        if (!list.isEmpty()) {
            c10.callback.f(list, new CodeScannerFrame(aVar.j(), aVar.f()));
        }
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(C c10, Exception error) {
        kotlin.jvm.internal.l.g(error, "error");
        Log.e("CodeScannerPipeline", "Failed to process Image!", error);
        c10.callback.onError(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(androidx.camera.core.n nVar, AbstractC3022l it) {
        kotlin.jvm.internal.l.g(it, "it");
        nVar.close();
    }

    @Override // androidx.camera.core.f.a
    public void c(final androidx.camera.core.n imageProxy) throws U {
        kotlin.jvm.internal.l.g(imageProxy, "imageProxy");
        Image imageI1 = imageProxy.i1();
        if (imageI1 == null) {
            throw new U();
        }
        try {
            final P9.a aVarA = P9.a.a(imageI1, imageProxy.l().a());
            kotlin.jvm.internal.l.f(aVarA, "fromMediaImage(...)");
            AbstractC3022l<List<M9.a>> abstractC3022lU = this.scanner.U(aVarA);
            final Function1 function1 = new Function1() { // from class: V9.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C.I(this.f10017q, aVarA, (List) obj);
                }
            };
            abstractC3022lU.g(new InterfaceC3018h() { // from class: V9.z
                @Override // p213n8.InterfaceC3018h
                public final void onSuccess(Object obj) {
                    C.S(function1, obj);
                }
            }).e(new InterfaceC3017g() { // from class: V9.A
                @Override // p213n8.InterfaceC3017g
                public final void onFailure(Exception exc) {
                    C.T(this.f9848a, exc);
                }
            }).c(new InterfaceC3016f() { // from class: V9.B
                @Override // p213n8.InterfaceC3016f
                public final void a(AbstractC3022l abstractC3022l) {
                    C.b0(imageProxy, abstractC3022l);
                }
            });
        } catch (Throwable th) {
            Log.e("CodeScannerPipeline", "Failed to process Image!", th);
            imageProxy.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.scanner.close();
    }
}
