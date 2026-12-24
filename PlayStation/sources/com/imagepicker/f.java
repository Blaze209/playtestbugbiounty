package com.imagepicker;

import com.facebook.react.a0;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ImagePickerPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends a0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map d() {
        HashMap map = new HashMap();
        map.put("ImagePicker", new ReactModuleInfo("ImagePicker", "ImagePicker", false, false, true, false, false));
        return map;
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("ImagePicker")) {
            return new ImagePickerModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a
    public p286s6.a getReactModuleInfoProvider() {
        return new p286s6.a() { // from class: com.imagepicker.e
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return f.d();
            }
        };
    }
}
