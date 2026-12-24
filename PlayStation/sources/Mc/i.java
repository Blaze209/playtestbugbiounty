package Mc;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p262qc.E;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000eJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b8&X¦\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"LMc/i;", "V", "LMc/m;", "LMc/h;", "value", "Lqc/E;", "set", "(Ljava/lang/Object;)V", "LMc/i$a;", "g", "()LMc/i$a;", "getSetter$annotations", "()V", "setter", "a", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface i<V> extends m<V>, h<V> {

    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, d2 = {"LMc/i$a;", "V", "LMc/h$a;", "Lkotlin/Function1;", "Lqc/E;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface a<V> extends h.a<V>, Function1<V, E> {
    }

    @Override // Mc.h
    a<V> g();

    void set(V value);
}
