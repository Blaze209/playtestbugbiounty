package com.facebook.react.bridge;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@p042c6.a
public class ReactCxxErrorHandler {
    private static Method mHandleErrorFunc;
    private static Object mObject;

    @p042c6.a
    private static void handleError(String str) {
        if (mHandleErrorFunc != null) {
            try {
                mHandleErrorFunc.invoke(mObject, new Exception(str));
            } catch (Exception e10) {
                M4.a.n("ReactCxxErrorHandler", "Failed to invoke error handler function", e10);
            }
        }
    }

    @p042c6.a
    public static void setHandleErrorFunc(Object obj, Method method) {
        mObject = obj;
        mHandleErrorFunc = method;
    }
}
