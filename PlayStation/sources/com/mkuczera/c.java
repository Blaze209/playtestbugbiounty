package com.mkuczera;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: VibrateFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Map<String, b> f29178a;

    static {
        HashMap map = new HashMap();
        f29178a = map;
        map.put("impactLight", new f(new long[]{0, 20}));
        f29178a.put("impactMedium", new f(new long[]{0, 40}));
        f29178a.put("impactHeavy", new f(new long[]{0, 60}));
        f29178a.put("notificationSuccess", new f(new long[]{0, 40, 60, 20}));
        f29178a.put("notificationWarning", new f(new long[]{0, 20, 60, 40}));
        f29178a.put("notificationError", new f(new long[]{0, 20, 40, 30, 40, 40}));
        f29178a.put("rigid", new f(new long[]{0, 30}));
        f29178a.put("soft", new f(new long[]{0, 10}));
        f29178a.put("clockTick", new g(4));
        f29178a.put("contextClick", new g(6));
        f29178a.put("keyboardPress", new g(3));
        f29178a.put("keyboardRelease", new g(7));
        f29178a.put("keyboardTap", new g(3));
        f29178a.put("longPress", new g(0));
        f29178a.put("textHandleMove", new g(9));
        f29178a.put("virtualKey", new g(1));
        f29178a.put("virtualKeyRelease", new g(8));
        f29178a.put("effectClick", new e(0));
        f29178a.put("effectDoubleClick", new e(1));
        f29178a.put("effectHeavyClick", new e(5));
        f29178a.put("effectTick", new e(2));
    }

    public static b a(String str) {
        return f29178a.get(str);
    }
}
