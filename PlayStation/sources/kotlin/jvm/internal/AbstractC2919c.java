package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2919c implements Mc.c, Serializable {
    public static final Object NO_RECEIVER = a.f38650q;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient Mc.c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.c$a */
    /* JADX INFO: compiled from: CallableReference.java */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final a f38650q = new a();

        private a() {
        }
    }

    public AbstractC2919c() {
        this(NO_RECEIVER);
    }

    @Override // Mc.c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // Mc.c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public Mc.c compute() {
        Mc.c cVar = this.reflected;
        if (cVar != null) {
            return cVar;
        }
        Mc.c cVarComputeReflected = computeReflected();
        this.reflected = cVarComputeReflected;
        return cVarComputeReflected;
    }

    protected abstract Mc.c computeReflected();

    @Override // Mc.b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // Mc.c
    public String getName() {
        return this.name;
    }

    public Mc.f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? D.c(cls) : D.b(cls);
    }

    @Override // Mc.c
    public List<Mc.k> getParameters() {
        return getReflected().getParameters();
    }

    protected Mc.c getReflected() {
        Mc.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute;
        }
        throw new Ec.b();
    }

    @Override // Mc.c
    public Mc.o getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // Mc.c
    public List<Mc.p> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // Mc.c
    public Mc.s getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // Mc.c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // Mc.c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // Mc.c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // Mc.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected AbstractC2919c(Object obj) {
        this(obj, null, null, null, false);
    }

    protected AbstractC2919c(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
