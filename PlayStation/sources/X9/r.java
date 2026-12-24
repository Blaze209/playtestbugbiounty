package X9;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: ShutterType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"LX9/r;", "LX9/h;", "", "", "unionValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "q", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "u", "v", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum r implements h {
    PHOTO("photo"),
    SNAPSHOT("snapshot");


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10877x = p382yc.a.a(d());

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String unionValue;

    r(String str) {
        this.unionValue = str;
    }

    @Override // X9.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getUnionValue() {
        return this.unionValue;
    }
}
