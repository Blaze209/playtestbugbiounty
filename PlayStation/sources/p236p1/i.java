package p236p1;

import java.io.IOException;

/* JADX INFO: compiled from: SampleQueueMappingException.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends IOException {
    public i(String str) {
        super("Unable to bind a sample queue to TrackGroup with MIME type " + str + ".");
    }
}
