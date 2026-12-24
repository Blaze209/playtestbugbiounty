package com.bugsnag.android.ndk;

import Cc.a;
import Zd.d;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.JsonStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: OpaqueValue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/bugsnag/android/ndk/OpaqueValue;", "", "json", "", "(Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "Companion", "bugsnag-plugin-android-ndk_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class OpaqueValue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int INITIAL_BUFFER_SIZE = 256;
    private static final int MAX_NDK_STRING_LENGTH = 64;
    private static final int US_ASCII_MAX_CODEPOINT = 127;
    private final String json;

    /* JADX INFO: compiled from: OpaqueValue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0001J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\f\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/ndk/OpaqueValue$Companion;", "", "()V", "INITIAL_BUFFER_SIZE", "", "MAX_NDK_STRING_LENGTH", "US_ASCII_MAX_CODEPOINT", "encode", "", "value", "isStringNDKSupported", "", "makeSafe", "bugsnag-plugin-android-ndk_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String encode(Object value) throws IOException {
            StringWriter stringWriter = new StringWriter(OpaqueValue.INITIAL_BUFFER_SIZE);
            try {
                new JsonStream(stringWriter).value(value, false);
                E e10 = E.f45250a;
                a.a(stringWriter, null);
                return stringWriter.toString();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.a(stringWriter, th);
                    throw th2;
                }
            }
        }

        public final boolean isStringNDKSupported(String value) {
            if (value.length() >= OpaqueValue.MAX_NDK_STRING_LENGTH) {
                return false;
            }
            for (int i10 = 0; i10 < value.length(); i10++) {
                if (value.charAt(i10) > OpaqueValue.US_ASCII_MAX_CODEPOINT) {
                    byte[] bytes = value.getBytes(d.UTF_8);
                    l.f(bytes, "(this as java.lang.String).getBytes(charset)");
                    return bytes.length < OpaqueValue.MAX_NDK_STRING_LENGTH;
                }
            }
            return true;
        }

        public final Object makeSafe(Object value) {
            if ((value instanceof Boolean) || (value instanceof Number)) {
                return value;
            }
            boolean z10 = value instanceof String;
            if (z10 && isStringNDKSupported((String) value)) {
                return value;
            }
            if (z10 || (value instanceof Map) || (value instanceof Collection) || (value instanceof Object[])) {
                return new OpaqueValue(encode(value));
            }
            return null;
        }

        private Companion() {
        }
    }

    public OpaqueValue(String str) {
        this.json = str;
    }

    public static final Object makeSafe(Object obj) {
        return INSTANCE.makeSafe(obj);
    }

    public final String getJson() {
        return this.json;
    }
}
