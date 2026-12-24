package androidx.media;

import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17277d;

    static class a implements AudioAttributesImpl.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f17278a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f17279b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17280c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f17281d = -1;

        a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private a a(int i10) {
            switch (i10) {
                case 0:
                    this.f17279b = 1;
                    break;
                case 1:
                    this.f17279b = 4;
                    break;
                case 2:
                    this.f17279b = 4;
                    break;
                case 3:
                    this.f17279b = 2;
                    break;
                case 4:
                    this.f17279b = 4;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    this.f17279b = 4;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    this.f17279b = 1;
                    this.f17280c |= 4;
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    this.f17280c = 1 | this.f17280c;
                    this.f17279b = 4;
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    this.f17279b = 4;
                    break;
                case 9:
                    this.f17279b = 4;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    this.f17279b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i10 + " for AudioAttributesCompat");
                    break;
            }
            this.f17278a = AudioAttributesImplBase.e(i10);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl b() {
            return new AudioAttributesImplBase(this.f17279b, this.f17280c, this.f17278a, this.f17281d);
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a c(int i10) {
            if (i10 == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f17281d = i10;
            return a(i10);
        }
    }

    public AudioAttributesImplBase() {
        this.f17274a = 0;
        this.f17275b = 0;
        this.f17276c = 0;
        this.f17277d = -1;
    }

    static int e(int i10) {
        switch (i10) {
            case 0:
                return 2;
            case 1:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 5;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 2;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 3;
            case 9:
            default:
                return 0;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 11;
        }
    }

    public int a() {
        return this.f17275b;
    }

    public int b() {
        int i10 = this.f17276c;
        int iC = c();
        if (iC == 6) {
            i10 |= 4;
        } else if (iC == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f17277d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f17276c, this.f17274a);
    }

    public int d() {
        return this.f17274a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f17275b == audioAttributesImplBase.a() && this.f17276c == audioAttributesImplBase.b() && this.f17274a == audioAttributesImplBase.d() && this.f17277d == audioAttributesImplBase.f17277d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17275b), Integer.valueOf(this.f17276c), Integer.valueOf(this.f17274a), Integer.valueOf(this.f17277d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f17277d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f17277d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f17274a));
        sb2.append(" content=");
        sb2.append(this.f17275b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f17276c).toUpperCase());
        return sb2.toString();
    }

    AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f17275b = i10;
        this.f17276c = i11;
        this.f17274a = i12;
        this.f17277d = i13;
    }
}
