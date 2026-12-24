package p223o3;

import kotlin.Metadata;
import p133i3.ErrorResult;
import p133i3.SuccessResult;
import p133i3.i;
import p262qc.l;

/* JADX INFO: compiled from: NoneTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lo3/a;", "Lo3/b;", "Lo3/c;", "target", "Li3/i;", "result", "<init>", "(Lo3/c;Li3/i;)V", "Lqc/E;", "a", "()V", "Lo3/c;", "b", "Li3/i;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c target;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i result;

    /* JADX INFO: renamed from: o3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NoneTransition.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo3/a$a;", "Lo3/b$a;", "<init>", "()V", "Lo3/c;", "target", "Li3/i;", "result", "Lo3/b;", "a", "(Lo3/c;Li3/i;)Lo3/b;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0469a implements b.a {
        @Override // o3.b.a
        public b a(c target, i result) {
            return new a(target, result);
        }
    }

    public a(c cVar, i iVar) {
        this.target = cVar;
        this.result = iVar;
    }

    @Override // p223o3.b
    public void a() {
        i iVar = this.result;
        if (iVar instanceof SuccessResult) {
            this.target.c(((SuccessResult) iVar).getImage());
        } else {
            if (!(iVar instanceof ErrorResult)) {
                throw new l();
            }
            this.target.d(((ErrorResult) iVar).getImage());
        }
    }
}
