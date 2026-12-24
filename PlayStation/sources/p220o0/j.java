package p220o0;

import java.util.Arrays;

/* JADX INFO: compiled from: HelperWidget.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends e implements i {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public e[] f41490w0 = new e[4];

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f41491x0 = 0;

    @Override // p220o0.i
    public void a() {
        this.f41491x0 = 0;
        Arrays.fill(this.f41490w0, (Object) null);
    }

    @Override // p220o0.i
    public void b(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i10 = this.f41491x0 + 1;
        e[] eVarArr = this.f41490w0;
        if (i10 > eVarArr.length) {
            this.f41490w0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f41490w0;
        int i11 = this.f41491x0;
        eVarArr2[i11] = eVar;
        this.f41491x0 = i11 + 1;
    }

    @Override // p220o0.i
    public void c(f fVar) {
    }
}
