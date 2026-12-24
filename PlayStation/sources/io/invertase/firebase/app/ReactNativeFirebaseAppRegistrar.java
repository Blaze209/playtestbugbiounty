package io.invertase.firebase.app;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import p029b9.C1738c;
import p334v9.h;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class ReactNativeFirebaseAppRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1738c<?>> getComponents() {
        return Collections.singletonList(h.b("react-native-firebase", ReactNativeFirebaseVersion.VERSION));
    }
}
