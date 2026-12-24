package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f16257a;

    j(Object obj) {
        this.f16257a = (LocaleList) obj;
    }

    @Override // androidx.core.os.i
    public String a() {
        return this.f16257a.toLanguageTags();
    }

    @Override // androidx.core.os.i
    public Object b() {
        return this.f16257a;
    }

    public boolean equals(Object obj) {
        return this.f16257a.equals(((i) obj).b());
    }

    @Override // androidx.core.os.i
    public Locale get(int i10) {
        return this.f16257a.get(i10);
    }

    public int hashCode() {
        return this.f16257a.hashCode();
    }

    @Override // androidx.core.os.i
    public boolean isEmpty() {
        return this.f16257a.isEmpty();
    }

    @Override // androidx.core.os.i
    public int size() {
        return this.f16257a.size();
    }

    public String toString() {
        return this.f16257a.toString();
    }
}
