package Ee;

import De.f;
import De.h;
import De.l;
import android.os.Looper;

/* JADX INFO: compiled from: DefaultAndroidMainThreadSupport.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements h {
    @Override // De.h
    public l a(De.c cVar) {
        return new f(cVar, Looper.getMainLooper(), 10);
    }

    @Override // De.h
    public boolean b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
