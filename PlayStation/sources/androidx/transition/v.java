package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    public View f21020b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f21019a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<AbstractC1698k> f21021c = new ArrayList<>();

    @Deprecated
    public v() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f21020b == vVar.f21020b && this.f21019a.equals(vVar.f21019a);
    }

    public int hashCode() {
        return (this.f21020b.hashCode() * 31) + this.f21019a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f21020b + "\n") + "    values:";
        for (String str2 : this.f21019a.keySet()) {
            str = str + "    " + str2 + ": " + this.f21019a.get(str2) + "\n";
        }
        return str;
    }

    public v(View view) {
        this.f21020b = view;
    }
}
