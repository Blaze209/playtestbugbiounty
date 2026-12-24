package com.swmansion.rnscreens;

import android.app.Activity;
import com.facebook.react.bridge.ReactContext;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScreenFragmentWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/swmansion/rnscreens/B;", "Lcom/swmansion/rnscreens/i;", "Lcom/swmansion/rnscreens/x;", "Lcom/swmansion/rnscreens/v;", "container", "Lqc/E;", "n", "(Lcom/swmansion/rnscreens/v;)V", "c", "q", "()V", "", "b", "()Z", "Landroid/app/Activity;", "e", "()Landroid/app/Activity;", "Lcom/facebook/react/bridge/ReactContext;", "i", "()Lcom/facebook/react/bridge/ReactContext;", "Lcom/swmansion/rnscreens/t;", "j", "()Lcom/swmansion/rnscreens/t;", "setScreen", "(Lcom/swmansion/rnscreens/t;)V", "screen", "", "m", "()Ljava/util/List;", "childScreenContainers", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface B extends InterfaceC2091i, InterfaceC2105x {
    boolean b();

    void c(C2103v container);

    Activity e();

    ReactContext i();

    C2101t j();

    List<C2103v> m();

    void n(C2103v container);

    void q();
}
