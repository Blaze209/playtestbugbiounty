package Vb;

import android.animation.Animator;
import com.swmansion.rnscreens.V;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0003\u000b\u0017\u0015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"LVb/e;", "Landroid/animation/Animator$AnimatorListener;", "Lcom/swmansion/rnscreens/V;", "wrapper", "LVb/i;", "eventEmitter", "LVb/e$a;", "animationType", "<init>", "(Lcom/swmansion/rnscreens/V;LVb/i;LVb/e$a;)V", "Lqc/E;", "a", "()V", "Landroid/animation/Animator;", "animation", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "Lcom/swmansion/rnscreens/V;", "b", "LVb/i;", "c", "LVb/e$a;", "LVb/e$c;", "d", "LVb/e$c;", "currentState", "e", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final V wrapper;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i eventEmitter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a animationType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private c currentState;

    /* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LVb/e$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        ENTER,
        EXIT;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f10037w = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LVb/e$c;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum c {
        INITIALIZED,
        START_DISPATCHED,
        END_DISPATCHED;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f10042x = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10044b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.START_DISPATCHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.END_DISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10043a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[a.EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f10044b = iArr2;
        }
    }

    public e(V wrapper, i iVar, a animationType) {
        kotlin.jvm.internal.l.g(wrapper, "wrapper");
        kotlin.jvm.internal.l.g(animationType, "animationType");
        this.wrapper = wrapper;
        this.eventEmitter = iVar;
        this.animationType = animationType;
        this.currentState = c.INITIALIZED;
    }

    private final void a() {
        c cVar;
        int i10 = d.f10043a[this.currentState.ordinal()];
        if (i10 == 1) {
            cVar = c.START_DISPATCHED;
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new p262qc.l();
            }
            cVar = c.END_DISPATCHED;
        }
        this.currentState = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        if (this.currentState == c.START_DISPATCHED) {
            a();
            animation.removeListener(this);
            int i10 = d.f10044b[this.animationType.ordinal()];
            if (i10 == 1) {
                i iVar = this.eventEmitter;
                if (iVar != null) {
                    iVar.a();
                }
            } else {
                if (i10 != 2) {
                    throw new p262qc.l();
                }
                i iVar2 = this.eventEmitter;
                if (iVar2 != null) {
                    iVar2.b();
                }
            }
            boolean z10 = this.animationType == a.EXIT;
            i iVar3 = this.eventEmitter;
            if (iVar3 != null) {
                iVar3.e(1.0f, z10, z10);
            }
            this.wrapper.j().e();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        if (this.currentState == c.INITIALIZED) {
            a();
            int i10 = d.f10044b[this.animationType.ordinal()];
            if (i10 == 1) {
                i iVar = this.eventEmitter;
                if (iVar != null) {
                    iVar.c();
                }
            } else {
                if (i10 != 2) {
                    throw new p262qc.l();
                }
                i iVar2 = this.eventEmitter;
                if (iVar2 != null) {
                    iVar2.d();
                }
            }
            boolean z10 = this.animationType == a.EXIT;
            i iVar3 = this.eventEmitter;
            if (iVar3 != null) {
                iVar3.e(0.0f, z10, z10);
            }
        }
    }
}
