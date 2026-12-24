package Pc;

import Vc.InterfaceC1162a;
import Vc.InterfaceC1186z;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b*\u00060\u0004j\u0002`\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b*\u00060\u0004j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"LPc/e1;", "", "<init>", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "LVc/d0;", "receiver", "Lqc/E;", "c", "(Ljava/lang/StringBuilder;LVc/d0;)V", "LVc/a;", "callable", "d", "(Ljava/lang/StringBuilder;LVc/a;)V", "descriptor", "", "e", "(LVc/a;)Ljava/lang/String;", "LVc/a0;", "k", "(LVc/a0;)Ljava/lang/String;", "LVc/z;", "f", "(LVc/z;)Ljava/lang/String;", "invoke", "h", "LPc/y0;", "parameter", "j", "(LPc/y0;)Ljava/lang/String;", "LMd/U;", "type", "l", "(LMd/U;)Ljava/lang/String;", "Lxd/n;", "b", "Lxd/n;", "renderer", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f7342a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final p368xd.n renderer = p368xd.n.f49717h;

    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7344a;

        static {
            int[] iArr = new int[Mc.k.a.values().length];
            try {
                iArr[Mc.k.a.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mc.k.a.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mc.k.a.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7344a = iArr;
        }
    }

    private e1() {
    }

    private final void c(StringBuilder sb2, Vc.d0 d0Var) {
        if (d0Var != null) {
            Md.U type = d0Var.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(l(type));
            sb2.append(".");
        }
    }

    private final void d(StringBuilder sb2, InterfaceC1162a interfaceC1162a) {
        Vc.d0 d0VarI = j1.i(interfaceC1162a);
        Vc.d0 d0VarJ0 = interfaceC1162a.j0();
        c(sb2, d0VarI);
        boolean z10 = (d0VarI == null || d0VarJ0 == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        c(sb2, d0VarJ0);
        if (z10) {
            sb2.append(")");
        }
    }

    private final String e(InterfaceC1162a descriptor) {
        if (descriptor instanceof Vc.a0) {
            return k((Vc.a0) descriptor);
        }
        if (descriptor instanceof InterfaceC1186z) {
            return f((InterfaceC1186z) descriptor);
        }
        throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(Vc.u0 u0Var) {
        e1 e1Var = f7342a;
        Md.U type = u0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return e1Var.l(type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(Vc.u0 u0Var) {
        e1 e1Var = f7342a;
        Md.U type = u0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return e1Var.l(type);
    }

    public final String f(InterfaceC1186z descriptor) throws IOException {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        e1 e1Var = f7342a;
        e1Var.d(sb2, descriptor);
        p368xd.n nVar = renderer;
        p323ud.f name = descriptor.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        sb2.append(nVar.T(name, true));
        List<Vc.u0> listH = descriptor.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        p277rc.y.m0(listH, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : c1.f7325q);
        sb2.append(": ");
        Md.U returnType = descriptor.getReturnType();
        kotlin.jvm.internal.l.d(returnType);
        sb2.append(e1Var.l(returnType));
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public final String h(InterfaceC1186z invoke) throws IOException {
        kotlin.jvm.internal.l.g(invoke, "invoke");
        StringBuilder sb2 = new StringBuilder();
        e1 e1Var = f7342a;
        e1Var.d(sb2, invoke);
        List<Vc.u0> listH = invoke.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        p277rc.y.m0(listH, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : d1.f7339q);
        sb2.append(" -> ");
        Md.U returnType = invoke.getReturnType();
        kotlin.jvm.internal.l.d(returnType);
        sb2.append(e1Var.l(returnType));
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public final String j(C1057y0 parameter) {
        kotlin.jvm.internal.l.g(parameter, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f7344a[parameter.getKind().ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i10 != 3) {
                throw new p262qc.l();
            }
            sb2.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb2.append(" of ");
        sb2.append(f7342a.e(parameter.n().Y()));
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public final String k(Vc.a0 descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.g0() ? "var " : "val ");
        e1 e1Var = f7342a;
        e1Var.d(sb2, descriptor);
        p368xd.n nVar = renderer;
        p323ud.f name = descriptor.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        sb2.append(nVar.T(name, true));
        sb2.append(": ");
        Md.U type = descriptor.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        sb2.append(e1Var.l(type));
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public final String l(Md.U type) {
        kotlin.jvm.internal.l.g(type, "type");
        return renderer.U(type);
    }
}
