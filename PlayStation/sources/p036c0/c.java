package p036c0;

import A.InterfaceC0628m0;
import android.util.Range;
import android.util.Size;
import p003a0.k;

/* JADX INFO: compiled from: EncoderProfilesUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static InterfaceC0628m0.c a(InterfaceC0628m0.c cVar, Size size, Range<Integer> range) {
        return InterfaceC0628m0.c.a(cVar.e(), cVar.i(), k.e(cVar.c(), cVar.b(), cVar.b(), cVar.f(), cVar.f(), size.getWidth(), cVar.k(), size.getHeight(), cVar.h(), range), cVar.f(), size.getWidth(), size.getHeight(), cVar.j(), cVar.b(), cVar.d(), cVar.g());
    }

    public static InterfaceC0628m0.c b(InterfaceC0628m0 interfaceC0628m0) {
        if (interfaceC0628m0 == null || interfaceC0628m0.d().isEmpty()) {
            return null;
        }
        return interfaceC0628m0.d().get(0);
    }
}
