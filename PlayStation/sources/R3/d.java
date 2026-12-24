package R3;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReactNativeVideoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR&\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0010j\b\u0012\u0004\u0012\u00020\u0004`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R&\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0010j\b\u0012\u0004\u0012\u00020\u0001`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0016"}, d2 = {"LR3/d;", "LR3/c;", "<init>", "()V", "", "newInstance", "Lqc/E;", "e", "(Ljava/lang/Object;)V", "f", "", "id", "player", "b", "(Ljava/lang/String;Ljava/lang/Object;)V", "a", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "instanceList", "pluginList", "c", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile d f7700d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Object> instanceList = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ArrayList<c> pluginList = new ArrayList<>();

    /* JADX INFO: renamed from: R3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReactNativeVideoManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LR3/d$a;", "", "<init>", "()V", "LR3/d;", "a", "()LR3/d;", "", "TAG", "Ljava/lang/String;", "instance", "LR3/d;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            d dVar = d.f7700d;
            if (dVar == null) {
                synchronized (this) {
                    dVar = d.f7700d;
                    if (dVar == null) {
                        dVar = new d();
                        d.f7700d = dVar;
                    }
                }
            }
            return dVar;
        }

        private Companion() {
        }
    }

    @Override // R3.c
    public void a(String id2, Object player) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(player, "player");
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(id2, player);
        }
    }

    @Override // R3.c
    public void b(String id2, Object player) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(player, "player");
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(id2, player);
        }
    }

    public final void e(Object newInstance) {
        kotlin.jvm.internal.l.g(newInstance, "newInstance");
        if (this.instanceList.size() > 2) {
            Q3.a.a("ReactNativeVideoManager", "multiple Video displayed ?");
        }
        this.instanceList.add(newInstance);
    }

    public final void f(Object newInstance) {
        kotlin.jvm.internal.l.g(newInstance, "newInstance");
        this.instanceList.remove(newInstance);
    }
}
