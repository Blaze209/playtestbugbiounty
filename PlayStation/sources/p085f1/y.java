package p085f1;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HttpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class y extends w {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f32477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f32478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Map<String, List<String>> f32479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final byte[] f32480z;

    public y(int i10, String str, IOException iOException, Map<String, List<String>> map, o oVar, byte[] bArr) {
        super("Response code: " + i10, iOException, oVar, 2004, 1);
        this.f32477w = i10;
        this.f32478x = str;
        this.f32479y = map;
        this.f32480z = bArr;
    }
}
