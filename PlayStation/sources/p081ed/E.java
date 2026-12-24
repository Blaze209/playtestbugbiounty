package p081ed;

import java.util.EnumMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JavaTypeQualifiersByElementType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap<EnumC2139c, w> f32115a;

    public E(EnumMap<EnumC2139c, w> defaultQualifiers) {
        l.g(defaultQualifiers, "defaultQualifiers");
        this.f32115a = defaultQualifiers;
    }

    public final w a(EnumC2139c enumC2139c) {
        return this.f32115a.get(enumC2139c);
    }

    public final EnumMap<EnumC2139c, w> b() {
        return this.f32115a;
    }
}
