package androidx.loader.app;

import W0.c;
import android.os.Bundle;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.T;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManager.java */
    public interface InterfaceC0229a<D> {
        c<D> a(int i10, Bundle bundle);

        void b(c<D> cVar, D d10);

        void c(c<D> cVar);
    }

    public static <T extends InterfaceC1444n & T> a b(T t10) {
        return new b(t10, t10.o());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract <D> c<D> c(int i10, Bundle bundle, InterfaceC0229a<D> interfaceC0229a);

    public abstract void d();
}
