package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RootDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "line"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
final class RootDetector$checkBuildProps$1$1$1 extends kotlin.jvm.internal.n implements Function1<String, String> {
    public static final RootDetector$checkBuildProps$1$1$1 INSTANCE = new RootDetector$checkBuildProps$1$1$1();

    RootDetector$checkBuildProps$1$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String str) {
        return new Zd.j("\\s").c(str, "");
    }
}
