package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleOverlayHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class t {
    private static androidx.core.os.h a(androidx.core.os.h hVar, androidx.core.os.h hVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < hVar.f() + hVar2.f()) {
            Locale localeC = i10 < hVar.f() ? hVar.c(i10) : hVar2.c(i10 - hVar.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i10++;
        }
        return androidx.core.os.h.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static androidx.core.os.h b(androidx.core.os.h hVar, androidx.core.os.h hVar2) {
        return (hVar == null || hVar.e()) ? androidx.core.os.h.d() : a(hVar, hVar2);
    }
}
