package p048cc;

import android.animation.FloatEvaluator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ExternalBoundaryValuesEvaluator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B?\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u0005\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\fJ-\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R+\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0007\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001b¨\u0006!"}, d2 = {"Lcc/a;", "Landroid/animation/FloatEvaluator;", "Lkotlin/Function1;", "", "", "Lcom/swmansion/rnscreens/transition/BoundaryValueProviderFn;", "startValueProvider", "endValueProvider", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "startValue", "b", "(Ljava/lang/Number;)Ljava/lang/Number;", "endValue", "a", "fraction", "evaluate", "(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;", "Lkotlin/jvm/functions/Function1;", "getStartValueProvider", "()Lkotlin/jvm/functions/Function1;", "getEndValueProvider", "c", "Ljava/lang/Number;", "getStartValueCache", "()Ljava/lang/Number;", "setStartValueCache", "(Ljava/lang/Number;)V", "startValueCache", "d", "getEndValueCache", "setEndValueCache", "endValueCache", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends FloatEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<Number, Float> startValueProvider;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function1<Number, Float> endValueProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Number startValueCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Number endValueCache;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Function1<? super Number, Float> startValueProvider, Function1<? super Number, Float> endValueProvider) {
        l.g(startValueProvider, "startValueProvider");
        l.g(endValueProvider, "endValueProvider");
        this.startValueProvider = startValueProvider;
        this.endValueProvider = endValueProvider;
    }

    private final Number a(Number endValue) {
        if (this.endValueCache == null) {
            this.endValueCache = this.endValueProvider.invoke(endValue);
        }
        return this.endValueCache;
    }

    private final Number b(Number startValue) {
        if (this.startValueCache == null) {
            this.startValueCache = this.startValueProvider.invoke(startValue);
        }
        return this.startValueCache;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public Float evaluate(float fraction, Number startValue, Number endValue) {
        Number numberB = b(startValue);
        Number numberA = a(endValue);
        if (numberB == null || numberA == null) {
            return null;
        }
        return super.evaluate(fraction, numberB, numberA);
    }
}
