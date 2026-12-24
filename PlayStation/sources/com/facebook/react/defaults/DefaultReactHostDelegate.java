package com.facebook.react.defaults;

import com.facebook.jni.annotations.DoNotStrip;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: DefaultReactHostDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@DoNotStrip
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00050\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/defaults/DefaultReactHostDelegate;", "Lcom/facebook/react/runtime/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "Lqc/E;", "a", "(Ljava/lang/Exception;)V", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "exceptionHandler", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultReactHostDelegate implements com.facebook.react.runtime.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<Exception, E> exceptionHandler;

    @Override // com.facebook.react.runtime.a
    public void a(Exception error) {
        l.g(error, "error");
        this.exceptionHandler.invoke(error);
    }
}
