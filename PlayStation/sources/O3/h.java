package O3;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SideLoadedTextTrackList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R2\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"LO3/h;", "", "<init>", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "LO3/g;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setTracks", "(Ljava/util/ArrayList;)V", "tracks", "b", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ArrayList<g> tracks = new ArrayList<>();

    /* JADX INFO: renamed from: O3.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SideLoadedTextTrackList.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LO3/h$a;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableArray;", "src", "LO3/h;", "a", "(Lcom/facebook/react/bridge/ReadableArray;)LO3/h;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a(ReadableArray src) {
            if (src == null) {
                return null;
            }
            h hVar = new h();
            int size = src.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = src.getMap(i10);
                if (map != null) {
                    hVar.a().add(g.INSTANCE.e(map));
                }
            }
            return hVar;
        }

        private Companion() {
        }
    }

    public final ArrayList<g> a() {
        return this.tracks;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof h)) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.tracks, ((h) other).tracks);
    }
}
