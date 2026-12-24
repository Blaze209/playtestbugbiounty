package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Thread implements JsonStream.Streamable {
    private final ThreadInternal impl;
    private final Logger logger;

    /* JADX INFO: renamed from: com.bugsnag.android.Thread$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$lang$Thread$State;

        static {
            int[] iArr = new int[java.lang.Thread.State.values().length];
            $SwitchMap$java$lang$Thread$State = iArr;
            try {
                iArr[java.lang.Thread.State.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$lang$Thread$State[java.lang.Thread.State.BLOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$lang$Thread$State[java.lang.Thread.State.RUNNABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$lang$Thread$State[java.lang.Thread.State.TERMINATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$lang$Thread$State[java.lang.Thread.State.TIMED_WAITING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$lang$Thread$State[java.lang.Thread.State.WAITING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum State {
        NEW("NEW"),
        BLOCKED("BLOCKED"),
        RUNNABLE("RUNNABLE"),
        TERMINATED("TERMINATED"),
        TIMED_WAITING("TIMED_WAITING"),
        WAITING("WAITING"),
        UNKNOWN("UNKNOWN");

        private final String descriptor;

        State(String str) {
            this.descriptor = str;
        }

        public static State byDescriptor(String str) {
            if (str == null) {
                return UNKNOWN;
            }
            for (State state : values()) {
                if (state.getDescriptor().equals(str)) {
                    return state;
                }
            }
            return UNKNOWN;
        }

        public static State forThread(java.lang.Thread thread) {
            return getState(thread.getState());
        }

        private static State getState(java.lang.Thread.State state) {
            switch (AnonymousClass1.$SwitchMap$java$lang$Thread$State[state.ordinal()]) {
                case 1:
                    return NEW;
                case 2:
                    return BLOCKED;
                case 3:
                    return RUNNABLE;
                case 4:
                    return TERMINATED;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return TIMED_WAITING;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return WAITING;
                default:
                    return UNKNOWN;
            }
        }

        public String getDescriptor() {
            return this.descriptor;
        }
    }

    Thread(String str, String str2, ErrorType errorType, boolean z10, State state, Logger logger) {
        this.impl = new ThreadInternal(str, str2, errorType, z10, state.getDescriptor(), new Stacktrace(new ArrayList()));
        this.logger = logger;
    }

    private void logNull(String str) {
        this.logger.e("Invalid null value supplied to thread." + str + ", ignoring");
    }

    public Stackframe addStackframe(String str, String str2, long j10) {
        return this.impl.addStackframe(str, str2, j10);
    }

    public boolean getErrorReportingThread() {
        return this.impl.getIsErrorReportingThread();
    }

    public String getId() {
        return this.impl.getId();
    }

    public String getName() {
        return this.impl.getName();
    }

    public List<Stackframe> getStacktrace() {
        return this.impl.getStacktrace();
    }

    public State getState() {
        return State.byDescriptor(this.impl.getState());
    }

    public ErrorType getType() {
        return this.impl.getType();
    }

    public void setId(String str) {
        if (str != null) {
            this.impl.setId(str);
        } else {
            logNull("id");
        }
    }

    public void setName(String str) {
        if (str != null) {
            this.impl.setName(str);
        } else {
            logNull("name");
        }
    }

    public void setStacktrace(List<Stackframe> list) {
        if (CollectionUtils.containsNullElements(list)) {
            logNull("stacktrace");
        } else {
            this.impl.setStacktrace(list);
        }
    }

    public void setState(State state) {
        if (state != null) {
            this.impl.setState(state.getDescriptor());
        } else {
            logNull("state");
        }
    }

    public void setType(ErrorType errorType) {
        if (errorType != null) {
            this.impl.setType(errorType);
        } else {
            logNull("type");
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream jsonStream) {
        this.impl.toStream(jsonStream);
    }

    Thread(String str, String str2, ErrorType errorType, boolean z10, State state, Stacktrace stacktrace, Logger logger) {
        this.impl = new ThreadInternal(str, str2, errorType, z10, state.getDescriptor(), stacktrace);
        this.logger = logger;
    }

    Thread(ThreadInternal threadInternal, Logger logger) {
        this.impl = threadInternal;
        this.logger = logger;
    }
}
