package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.JsonHelper;
import java.io.File;

/* JADX INFO: compiled from: MarshalledEventSource.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R(\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/bugsnag/android/MarshalledEventSource;", "Lkotlin/Function0;", "Lcom/bugsnag/android/Event;", "Ljava/io/File;", "eventFile", "", "apiKey", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Ljava/io/File;Ljava/lang/String;Lcom/bugsnag/android/Logger;)V", "unmarshall", "()Lcom/bugsnag/android/Event;", "invoke", "Lqc/E;", "clear", "()V", "Ljava/io/File;", "Ljava/lang/String;", "Lcom/bugsnag/android/Logger;", "<set-?>", "event", "Lcom/bugsnag/android/Event;", "getEvent", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class MarshalledEventSource implements Fc.a<Event> {
    private final String apiKey;
    private Event event;
    private final File eventFile;
    private final Logger logger;

    public MarshalledEventSource(File file, String str, Logger logger) {
        this.eventFile = file;
        this.apiKey = str;
        this.logger = logger;
    }

    private final Event unmarshall() {
        return new Event(new BugsnagEventMapper(this.logger).convertToEventImpl$bugsnag_android_core_release(JsonHelper.INSTANCE.deserialize(this.eventFile), this.apiKey), this.logger);
    }

    public final void clear() {
        this.event = null;
    }

    public final Event getEvent() {
        return this.event;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // Fc.a
    public Event invoke() {
        Event event = this.event;
        if (event != null) {
            return event;
        }
        Event eventUnmarshall = unmarshall();
        this.event = eventUnmarshall;
        return eventUnmarshall;
    }
}
