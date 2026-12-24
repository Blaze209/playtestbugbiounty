package K6;

import android.content.Context;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.uimanager.LengthPercentage;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: K6.e, reason: from toString */
/* JADX INFO: compiled from: BorderRadiusStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J-\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020$HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u00106R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u00106R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00102\u001a\u0004\b=\u00104\"\u0004\b>\u00106R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00102\u001a\u0004\b@\u00104\"\u0004\bA\u00106R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00102\u001a\u0004\bC\u00104\"\u0004\bD\u00106R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00102\u001a\u0004\bF\u00104\"\u0004\bG\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00102\u001a\u0004\bI\u00104\"\u0004\bJ\u00106R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u00102\u001a\u0004\bL\u00104\"\u0004\bM\u00106R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00102\u001a\u0004\bO\u00104\"\u0004\bP\u00106R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u00102\u001a\u0004\bR\u00104\"\u0004\bS\u00106R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u00102\u001a\u0004\bU\u00104\"\u0004\bV\u00106¨\u0006W"}, d2 = {"LK6/e;", "", "Lcom/facebook/react/uimanager/V;", "uniform", "topLeft", "topRight", "bottomLeft", "bottomRight", "topStart", "topEnd", "bottomStart", "bottomEnd", "startStart", "startEnd", "endStart", "endEnd", "<init>", "(Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;Lcom/facebook/react/uimanager/V;)V", "LK6/j;", "", Snapshot.WIDTH, Snapshot.HEIGHT, "LK6/i;", "a", "(LK6/j;LK6/j;LK6/j;LK6/j;FF)LK6/i;", "LK6/d;", "property", "value", "Lqc/E;", "e", "(LK6/d;Lcom/facebook/react/uimanager/V;)V", "b", "(LK6/d;)Lcom/facebook/react/uimanager/V;", "", "c", "()Z", "", "layoutDirection", "Landroid/content/Context;", "context", "d", "(ILandroid/content/Context;FF)LK6/i;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/facebook/react/uimanager/V;", "getUniform", "()Lcom/facebook/react/uimanager/V;", "setUniform", "(Lcom/facebook/react/uimanager/V;)V", "getTopLeft", "setTopLeft", "getTopRight", "setTopRight", "getBottomLeft", "setBottomLeft", "getBottomRight", "setBottomRight", "f", "getTopStart", "setTopStart", "g", "getTopEnd", "setTopEnd", "h", "getBottomStart", "setBottomStart", "i", "getBottomEnd", "setBottomEnd", "j", "getStartStart", "setStartStart", "k", "getStartEnd", "setStartEnd", "l", "getEndStart", "setEndStart", "m", "getEndEnd", "setEndEnd", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BorderRadiusStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage uniform;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage topLeft;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage topRight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage bottomLeft;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage bottomRight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage topStart;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage topEnd;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage bottomStart;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage bottomEnd;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage startStart;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage startEnd;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage endStart;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private LengthPercentage endEnd;

    /* JADX INFO: renamed from: K6.e$a */
    /* JADX INFO: compiled from: BorderRadiusStyle.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4930a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.BORDER_RADIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BORDER_TOP_LEFT_RADIUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.BORDER_TOP_RIGHT_RADIUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.BORDER_BOTTOM_LEFT_RADIUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.BORDER_BOTTOM_RIGHT_RADIUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.BORDER_TOP_START_RADIUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d.BORDER_TOP_END_RADIUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[d.BORDER_BOTTOM_START_RADIUS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[d.BORDER_BOTTOM_END_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[d.BORDER_START_START_RADIUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[d.BORDER_START_END_RADIUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[d.BORDER_END_START_RADIUS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[d.BORDER_END_END_RADIUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f4930a = iArr;
        }
    }

    public BorderRadiusStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    private final ComputedBorderRadius a(CornerRadii topLeft, CornerRadii topRight, CornerRadii bottomLeft, CornerRadii bottomRight, float width, float height) {
        float horizontal = topLeft.getHorizontal() + bottomLeft.getHorizontal();
        float vertical = topLeft.getVertical() + topRight.getVertical();
        float horizontal2 = topRight.getHorizontal() + bottomRight.getHorizontal();
        float vertical2 = bottomLeft.getVertical() + bottomRight.getVertical();
        float fMin = horizontal > 0.0f ? Math.min(1.0f, height / horizontal) : 0.0f;
        float fMin2 = vertical > 0.0f ? Math.min(1.0f, width / vertical) : 0.0f;
        float fMin3 = horizontal2 > 0.0f ? Math.min(1.0f, height / horizontal2) : 0.0f;
        float fMin4 = vertical2 > 0.0f ? Math.min(1.0f, width / vertical2) : 0.0f;
        return new ComputedBorderRadius(new CornerRadii(topLeft.getHorizontal() * Math.min(fMin2, fMin), topLeft.getVertical() * Math.min(fMin2, fMin)), new CornerRadii(topRight.getHorizontal() * Math.min(fMin2, fMin3), topRight.getVertical() * Math.min(fMin2, fMin3)), new CornerRadii(bottomLeft.getHorizontal() * Math.min(fMin4, fMin), bottomLeft.getVertical() * Math.min(fMin4, fMin)), new CornerRadii(bottomRight.getHorizontal() * Math.min(fMin4, fMin3), bottomRight.getVertical() * Math.min(fMin4, fMin3)));
    }

    public final LengthPercentage b(d property) {
        kotlin.jvm.internal.l.g(property, "property");
        switch (a.f4930a[property.ordinal()]) {
            case 1:
                return this.uniform;
            case 2:
                return this.topLeft;
            case 3:
                return this.topRight;
            case 4:
                return this.bottomLeft;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return this.bottomRight;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return this.topStart;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return this.topEnd;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return this.bottomStart;
            case 9:
                return this.bottomEnd;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return this.startStart;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return this.startEnd;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return this.endStart;
            case 13:
                return this.endEnd;
            default:
                throw new p262qc.l();
        }
    }

    public final boolean c() {
        return (this.uniform == null && this.topLeft == null && this.topRight == null && this.bottomLeft == null && this.bottomRight == null && this.topStart == null && this.topEnd == null && this.bottomStart == null && this.bottomEnd == null && this.startStart == null && this.startEnd == null && this.endStart == null && this.endEnd == null) ? false : true;
    }

    public final ComputedBorderRadius d(int layoutDirection, Context context, float width, float height) {
        CornerRadii cornerRadiiB;
        CornerRadii cornerRadiiB2;
        CornerRadii cornerRadiiB3;
        CornerRadii cornerRadiiB4;
        CornerRadii cornerRadiiB5;
        CornerRadii cornerRadiiB6;
        CornerRadii cornerRadiiB7;
        CornerRadii cornerRadiiB8;
        CornerRadii cornerRadiiB9;
        CornerRadii cornerRadiiB10;
        CornerRadii cornerRadiiB11;
        CornerRadii cornerRadiiB12;
        kotlin.jvm.internal.l.g(context, "context");
        CornerRadii cornerRadii = new CornerRadii(0.0f, 0.0f);
        if (layoutDirection == 0) {
            LengthPercentage lengthPercentage = this.startStart;
            if (lengthPercentage == null && (lengthPercentage = this.topStart) == null && (lengthPercentage = this.topLeft) == null) {
                lengthPercentage = this.uniform;
            }
            CornerRadii cornerRadii2 = (lengthPercentage == null || (cornerRadiiB4 = lengthPercentage.b(width, height)) == null) ? cornerRadii : cornerRadiiB4;
            LengthPercentage lengthPercentage2 = this.endStart;
            if (lengthPercentage2 == null && (lengthPercentage2 = this.topEnd) == null && (lengthPercentage2 = this.topRight) == null) {
                lengthPercentage2 = this.uniform;
            }
            CornerRadii cornerRadii3 = (lengthPercentage2 == null || (cornerRadiiB3 = lengthPercentage2.b(width, height)) == null) ? cornerRadii : cornerRadiiB3;
            LengthPercentage lengthPercentage3 = this.startEnd;
            if (lengthPercentage3 == null && (lengthPercentage3 = this.bottomStart) == null && (lengthPercentage3 = this.bottomLeft) == null) {
                lengthPercentage3 = this.uniform;
            }
            CornerRadii cornerRadii4 = (lengthPercentage3 == null || (cornerRadiiB2 = lengthPercentage3.b(width, height)) == null) ? cornerRadii : cornerRadiiB2;
            LengthPercentage lengthPercentage4 = this.endEnd;
            if (lengthPercentage4 == null && (lengthPercentage4 = this.bottomEnd) == null && (lengthPercentage4 = this.bottomRight) == null) {
                lengthPercentage4 = this.uniform;
            }
            return a(cornerRadii2, cornerRadii3, cornerRadii4, (lengthPercentage4 == null || (cornerRadiiB = lengthPercentage4.b(width, height)) == null) ? cornerRadii : cornerRadiiB, width, height);
        }
        if (layoutDirection != 1) {
            throw new IllegalArgumentException("Expected?.resolved layout direction");
        }
        if (com.facebook.react.modules.i18nmanager.a.INSTANCE.a().d(context)) {
            LengthPercentage lengthPercentage5 = this.endStart;
            if (lengthPercentage5 == null && (lengthPercentage5 = this.topEnd) == null && (lengthPercentage5 = this.topRight) == null) {
                lengthPercentage5 = this.uniform;
            }
            CornerRadii cornerRadii5 = (lengthPercentage5 == null || (cornerRadiiB12 = lengthPercentage5.b(width, height)) == null) ? cornerRadii : cornerRadiiB12;
            LengthPercentage lengthPercentage6 = this.startStart;
            if (lengthPercentage6 == null && (lengthPercentage6 = this.topStart) == null && (lengthPercentage6 = this.topLeft) == null) {
                lengthPercentage6 = this.uniform;
            }
            CornerRadii cornerRadii6 = (lengthPercentage6 == null || (cornerRadiiB11 = lengthPercentage6.b(width, height)) == null) ? cornerRadii : cornerRadiiB11;
            LengthPercentage lengthPercentage7 = this.endEnd;
            if (lengthPercentage7 == null && (lengthPercentage7 = this.bottomStart) == null && (lengthPercentage7 = this.bottomRight) == null) {
                lengthPercentage7 = this.uniform;
            }
            CornerRadii cornerRadii7 = (lengthPercentage7 == null || (cornerRadiiB10 = lengthPercentage7.b(width, height)) == null) ? cornerRadii : cornerRadiiB10;
            LengthPercentage lengthPercentage8 = this.startEnd;
            if (lengthPercentage8 == null && (lengthPercentage8 = this.bottomEnd) == null && (lengthPercentage8 = this.bottomLeft) == null) {
                lengthPercentage8 = this.uniform;
            }
            return a(cornerRadii5, cornerRadii6, cornerRadii7, (lengthPercentage8 == null || (cornerRadiiB9 = lengthPercentage8.b(width, height)) == null) ? cornerRadii : cornerRadiiB9, width, height);
        }
        LengthPercentage lengthPercentage9 = this.endStart;
        if (lengthPercentage9 == null && (lengthPercentage9 = this.topEnd) == null && (lengthPercentage9 = this.topLeft) == null) {
            lengthPercentage9 = this.uniform;
        }
        CornerRadii cornerRadii8 = (lengthPercentage9 == null || (cornerRadiiB8 = lengthPercentage9.b(width, height)) == null) ? cornerRadii : cornerRadiiB8;
        LengthPercentage lengthPercentage10 = this.startStart;
        if (lengthPercentage10 == null && (lengthPercentage10 = this.topStart) == null && (lengthPercentage10 = this.topRight) == null) {
            lengthPercentage10 = this.uniform;
        }
        CornerRadii cornerRadii9 = (lengthPercentage10 == null || (cornerRadiiB7 = lengthPercentage10.b(width, height)) == null) ? cornerRadii : cornerRadiiB7;
        LengthPercentage lengthPercentage11 = this.endEnd;
        if (lengthPercentage11 == null && (lengthPercentage11 = this.bottomStart) == null && (lengthPercentage11 = this.bottomLeft) == null) {
            lengthPercentage11 = this.uniform;
        }
        CornerRadii cornerRadii10 = (lengthPercentage11 == null || (cornerRadiiB6 = lengthPercentage11.b(width, height)) == null) ? cornerRadii : cornerRadiiB6;
        LengthPercentage lengthPercentage12 = this.startEnd;
        if (lengthPercentage12 == null && (lengthPercentage12 = this.bottomEnd) == null && (lengthPercentage12 = this.bottomRight) == null) {
            lengthPercentage12 = this.uniform;
        }
        return a(cornerRadii8, cornerRadii9, cornerRadii10, (lengthPercentage12 == null || (cornerRadiiB5 = lengthPercentage12.b(width, height)) == null) ? cornerRadii : cornerRadiiB5, width, height);
    }

    public final void e(d property, LengthPercentage value) {
        kotlin.jvm.internal.l.g(property, "property");
        switch (a.f4930a[property.ordinal()]) {
            case 1:
                this.uniform = value;
                return;
            case 2:
                this.topLeft = value;
                return;
            case 3:
                this.topRight = value;
                return;
            case 4:
                this.bottomLeft = value;
                return;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                this.bottomRight = value;
                return;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                this.topStart = value;
                return;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                this.topEnd = value;
                return;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                this.bottomStart = value;
                return;
            case 9:
                this.bottomEnd = value;
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                this.startStart = value;
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                this.startEnd = value;
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                this.endStart = value;
                return;
            case 13:
                this.endEnd = value;
                return;
            default:
                throw new p262qc.l();
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderRadiusStyle)) {
            return false;
        }
        BorderRadiusStyle borderRadiusStyle = (BorderRadiusStyle) other;
        return kotlin.jvm.internal.l.c(this.uniform, borderRadiusStyle.uniform) && kotlin.jvm.internal.l.c(this.topLeft, borderRadiusStyle.topLeft) && kotlin.jvm.internal.l.c(this.topRight, borderRadiusStyle.topRight) && kotlin.jvm.internal.l.c(this.bottomLeft, borderRadiusStyle.bottomLeft) && kotlin.jvm.internal.l.c(this.bottomRight, borderRadiusStyle.bottomRight) && kotlin.jvm.internal.l.c(this.topStart, borderRadiusStyle.topStart) && kotlin.jvm.internal.l.c(this.topEnd, borderRadiusStyle.topEnd) && kotlin.jvm.internal.l.c(this.bottomStart, borderRadiusStyle.bottomStart) && kotlin.jvm.internal.l.c(this.bottomEnd, borderRadiusStyle.bottomEnd) && kotlin.jvm.internal.l.c(this.startStart, borderRadiusStyle.startStart) && kotlin.jvm.internal.l.c(this.startEnd, borderRadiusStyle.startEnd) && kotlin.jvm.internal.l.c(this.endStart, borderRadiusStyle.endStart) && kotlin.jvm.internal.l.c(this.endEnd, borderRadiusStyle.endEnd);
    }

    public int hashCode() {
        LengthPercentage lengthPercentage = this.uniform;
        int iHashCode = (lengthPercentage == null ? 0 : lengthPercentage.hashCode()) * 31;
        LengthPercentage lengthPercentage2 = this.topLeft;
        int iHashCode2 = (iHashCode + (lengthPercentage2 == null ? 0 : lengthPercentage2.hashCode())) * 31;
        LengthPercentage lengthPercentage3 = this.topRight;
        int iHashCode3 = (iHashCode2 + (lengthPercentage3 == null ? 0 : lengthPercentage3.hashCode())) * 31;
        LengthPercentage lengthPercentage4 = this.bottomLeft;
        int iHashCode4 = (iHashCode3 + (lengthPercentage4 == null ? 0 : lengthPercentage4.hashCode())) * 31;
        LengthPercentage lengthPercentage5 = this.bottomRight;
        int iHashCode5 = (iHashCode4 + (lengthPercentage5 == null ? 0 : lengthPercentage5.hashCode())) * 31;
        LengthPercentage lengthPercentage6 = this.topStart;
        int iHashCode6 = (iHashCode5 + (lengthPercentage6 == null ? 0 : lengthPercentage6.hashCode())) * 31;
        LengthPercentage lengthPercentage7 = this.topEnd;
        int iHashCode7 = (iHashCode6 + (lengthPercentage7 == null ? 0 : lengthPercentage7.hashCode())) * 31;
        LengthPercentage lengthPercentage8 = this.bottomStart;
        int iHashCode8 = (iHashCode7 + (lengthPercentage8 == null ? 0 : lengthPercentage8.hashCode())) * 31;
        LengthPercentage lengthPercentage9 = this.bottomEnd;
        int iHashCode9 = (iHashCode8 + (lengthPercentage9 == null ? 0 : lengthPercentage9.hashCode())) * 31;
        LengthPercentage lengthPercentage10 = this.startStart;
        int iHashCode10 = (iHashCode9 + (lengthPercentage10 == null ? 0 : lengthPercentage10.hashCode())) * 31;
        LengthPercentage lengthPercentage11 = this.startEnd;
        int iHashCode11 = (iHashCode10 + (lengthPercentage11 == null ? 0 : lengthPercentage11.hashCode())) * 31;
        LengthPercentage lengthPercentage12 = this.endStart;
        int iHashCode12 = (iHashCode11 + (lengthPercentage12 == null ? 0 : lengthPercentage12.hashCode())) * 31;
        LengthPercentage lengthPercentage13 = this.endEnd;
        return iHashCode12 + (lengthPercentage13 != null ? lengthPercentage13.hashCode() : 0);
    }

    public String toString() {
        return "BorderRadiusStyle(uniform=" + this.uniform + ", topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ", topStart=" + this.topStart + ", topEnd=" + this.topEnd + ", bottomStart=" + this.bottomStart + ", bottomEnd=" + this.bottomEnd + ", startStart=" + this.startStart + ", startEnd=" + this.startEnd + ", endStart=" + this.endStart + ", endEnd=" + this.endEnd + ")";
    }

    public BorderRadiusStyle(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13) {
        this.uniform = lengthPercentage;
        this.topLeft = lengthPercentage2;
        this.topRight = lengthPercentage3;
        this.bottomLeft = lengthPercentage4;
        this.bottomRight = lengthPercentage5;
        this.topStart = lengthPercentage6;
        this.topEnd = lengthPercentage7;
        this.bottomStart = lengthPercentage8;
        this.bottomEnd = lengthPercentage9;
        this.startStart = lengthPercentage10;
        this.startEnd = lengthPercentage11;
        this.endStart = lengthPercentage12;
        this.endEnd = lengthPercentage13;
    }

    public /* synthetic */ BorderRadiusStyle(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : lengthPercentage, (i10 & 2) != 0 ? null : lengthPercentage2, (i10 & 4) != 0 ? null : lengthPercentage3, (i10 & 8) != 0 ? null : lengthPercentage4, (i10 & 16) != 0 ? null : lengthPercentage5, (i10 & 32) != 0 ? null : lengthPercentage6, (i10 & 64) != 0 ? null : lengthPercentage7, (i10 & 128) != 0 ? null : lengthPercentage8, (i10 & 256) != 0 ? null : lengthPercentage9, (i10 & 512) != 0 ? null : lengthPercentage10, (i10 & 1024) != 0 ? null : lengthPercentage11, (i10 & 2048) != 0 ? null : lengthPercentage12, (i10 & 4096) == 0 ? lengthPercentage13 : null);
    }
}
