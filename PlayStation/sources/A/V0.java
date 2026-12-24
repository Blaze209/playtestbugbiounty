package A;

import java.util.List;

/* JADX INFO: compiled from: RequestProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface V0 {

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface b {
        Z getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    void a();

    void c();

    int d(b bVar, a aVar);

    int e(List<b> list, a aVar);

    int f(b bVar, a aVar);

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface a {
        default void onCaptureSequenceAborted(int i10) {
        }

        default void onCaptureCompleted(b bVar, InterfaceC0652z interfaceC0652z) {
        }

        default void onCaptureFailed(b bVar, r rVar) {
        }

        default void onCaptureProgressed(b bVar, InterfaceC0652z interfaceC0652z) {
        }

        default void onCaptureSequenceCompleted(int i10, long j10) {
        }

        default void onCaptureBufferLost(b bVar, long j10, int i10) {
        }

        default void onCaptureStarted(b bVar, long j10, long j11) {
        }
    }
}
