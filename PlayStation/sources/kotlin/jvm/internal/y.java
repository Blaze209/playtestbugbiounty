package kotlin.jvm.internal;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y extends AbstractC2919c implements Mc.l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f38661q;

    public y() {
        this.f38661q = false;
    }

    @Override // kotlin.jvm.internal.AbstractC2919c
    public Mc.c compute() {
        return this.f38661q ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            return getOwner().equals(yVar.getOwner()) && getName().equals(yVar.getName()) && getSignature().equals(yVar.getSignature()) && l.c(getBoundReceiver(), yVar.getBoundReceiver());
        }
        if (obj instanceof Mc.l) {
            return obj.equals(compute());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC2919c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Mc.l getReflected() {
        if (this.f38661q) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (Mc.l) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        Mc.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public y(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f38661q = (i10 & 2) == 2;
    }
}
