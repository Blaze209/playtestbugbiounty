package Id;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Id.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0750b implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0751c f4010q;

    public C0750b(AbstractC0751c abstractC0751c) {
        this.f4010q = abstractC0751c;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC0751c.f(this.f4010q, (p323ud.c) obj);
    }
}
