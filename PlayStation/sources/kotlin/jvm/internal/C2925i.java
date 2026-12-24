package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2925i extends AbstractC2919c implements InterfaceC2924h, Mc.g {
    private final int arity;
    private final int flags;

    public C2925i(int i10) {
        this(i10, AbstractC2919c.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC2919c
    protected Mc.c computeReflected() {
        return D.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2925i) {
            C2925i c2925i = (C2925i) obj;
            return getName().equals(c2925i.getName()) && getSignature().equals(c2925i.getSignature()) && this.flags == c2925i.flags && this.arity == c2925i.arity && l.c(getBoundReceiver(), c2925i.getBoundReceiver()) && l.c(getOwner(), c2925i.getOwner());
        }
        if (obj instanceof Mc.g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC2924h
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // Mc.g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // Mc.g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // Mc.g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // Mc.g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        Mc.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C2925i(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC2919c
    public Mc.g getReflected() {
        return (Mc.g) super.getReflected();
    }

    public C2925i(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
