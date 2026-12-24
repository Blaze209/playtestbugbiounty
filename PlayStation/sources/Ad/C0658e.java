package Ad;

import Md.AbstractC0880f0;
import Vc.I;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Arrays;

/* JADX INFO: renamed from: Ad.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0658e extends r<Character> {
    public C0658e(char c10) {
        super(Character.valueOf(c10));
    }

    private final String c(char c10) {
        switch (c10) {
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return "\\b";
            case '\t':
                return "\\t";
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return "\\n";
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            default:
                return e(c10) ? String.valueOf(c10) : "?";
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return "\\f";
            case '\r':
                return "\\r";
        }
    }

    private final boolean e(char c10) {
        byte type = (byte) Character.getType(c10);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0U = module.q().u();
        kotlin.jvm.internal.l.f(abstractC0880f0U, "getCharType(...)");
        return abstractC0880f0U;
    }

    @Override // Ad.g
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(b().charValue()), c(b().charValue())}, 2));
        kotlin.jvm.internal.l.f(str, "format(...)");
        return str;
    }
}
