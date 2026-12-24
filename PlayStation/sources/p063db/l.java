package p063db;

/* JADX INFO: compiled from: WebSocketListenerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements k {
    @Override // p063db.k
    public boolean f(g gVar, int i10, Throwable th) {
        int[] iArr = {1001, 1002, 4002, 4003};
        for (int i11 = 0; i11 < 4; i11++) {
            if (i10 == iArr[i11]) {
                return false;
            }
        }
        return true;
    }
}
