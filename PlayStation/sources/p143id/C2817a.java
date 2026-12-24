package p143id;

import kotlin.jvm.functions.Function1;
import p188ld.r;

/* JADX INFO: renamed from: id.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2817a implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2818b f37178q;

    public C2817a(C2818b c2818b) {
        this.f37178q = c2818b;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(C2818b.h(this.f37178q, (r) obj));
    }
}
