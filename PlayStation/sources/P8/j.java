package P8;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class j extends f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ p f7165u;

    j(p pVar) {
        this.f7165u = pVar;
    }

    @Override // P8.f
    public final void a() {
        p pVar = this.f7165u;
        if (pVar.f7183m != null) {
            pVar.f7172b.d("Unbind from service.", new Object[0]);
            p pVar2 = this.f7165u;
            pVar2.f7171a.unbindService(pVar2.f7182l);
            this.f7165u.f7177g = false;
            this.f7165u.f7183m = null;
            this.f7165u.f7182l = null;
        }
        this.f7165u.t();
    }
}
