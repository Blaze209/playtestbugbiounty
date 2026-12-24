package p101g1;

import p085f1.o;

/* JADX INFO: compiled from: CacheKeyFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f33731a = new h() { // from class: g1.g
        @Override // p101g1.h
        public final String b(o oVar) {
            return h.c(oVar);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ String c(o oVar) {
        String str = oVar.f32416i;
        return str != null ? str : oVar.f32408a.toString();
    }

    String b(o oVar);
}
