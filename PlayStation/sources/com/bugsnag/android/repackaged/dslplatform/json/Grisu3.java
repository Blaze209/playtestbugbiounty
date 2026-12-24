package com.bugsnag.android.repackaged.dslplatform.json;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: loaded from: classes.dex */
abstract class Grisu3 {
    static final int kFastDtoaMaximalLength = 17;
    static final int minimal_target_exponent = -60;

    private static class CachedPowers {
        static final CachedPower[] CACHED_POWERS = {new CachedPower(-1865951482774665761L, -1087, -308), new CachedPower(-6093090917745768758L, -1060, -300), new CachedPower(-38366372719436721L, -1034, -292), new CachedPower(-4731433901725329908L, -1007, -284), new CachedPower(-8228041688891786180L, -980, -276), new CachedPower(-3219690930897053053L, -954, -268), new CachedPower(-7101705404292871755L, -927, -260), new CachedPower(-1541319077368263733L, -901, -252), new CachedPower(-5851220927660403859L, -874, -244), new CachedPower(-9062348037703676329L, -847, -236), new CachedPower(-4462904269766699465L, -821, -228), new CachedPower(-8027971522334779313L, -794, -220), new CachedPower(-2921563150702462265L, -768, -212), new CachedPower(-6879582898840692748L, -741, -204), new CachedPower(-1210330751515841307L, -715, -196), new CachedPower(-5604615407819967858L, -688, -188), new CachedPower(-8878612607581929669L, -661, -180), new CachedPower(-4189117143640191558L, -635, -172), new CachedPower(-7823984217374209642L, -608, -164), new CachedPower(-2617598379430861436L, -582, -156), new CachedPower(-6653111496142234890L, -555, -148), new CachedPower(-872862063775190746L, -529, -140), new CachedPower(-5353181642124984136L, -502, -132), new CachedPower(-8691279853972075893L, -475, -124), new CachedPower(-3909969587797413805L, -449, -116), new CachedPower(-7616003081050118571L, -422, -108), new CachedPower(-2307682335666372931L, -396, -100), new CachedPower(-6422206049907525489L, -369, -92), new CachedPower(-528786136287117932L, -343, -84), new CachedPower(-5096825099203863601L, -316, -76), new CachedPower(-8500279345513818773L, -289, -68), new CachedPower(-3625356651333078602L, -263, -60), new CachedPower(-7403949918844649556L, -236, -52), new CachedPower(-1991698500497491194L, -210, -44), new CachedPower(-6186779746782440749L, -183, -36), new CachedPower(-177973607073265138L, -157, -28), new CachedPower(-4835449396872013077L, -130, -20), new CachedPower(-8305539271883716404L, -103, -12), new CachedPower(-3335171328526686932L, -77, -4), new CachedPower(-7187745005283311616L, -50, 4), new CachedPower(-1669528073709551616L, -24, 12), new CachedPower(-5946744073709551616L, 3, 20), new CachedPower(-9133518327554766460L, 30, 28), new CachedPower(-4568956265895094861L, 56, 36), new CachedPower(-8106986416796705680L, 83, 44), new CachedPower(-3039304518611664792L, 109, 52), new CachedPower(-6967307053960650171L, 136, 60), new CachedPower(-1341049929119499481L, 162, 68), new CachedPower(-5702008784649933400L, 189, 76), new CachedPower(-8951176327949752869L, 216, 84), new CachedPower(-4297245513042813542L, 242, 92), new CachedPower(-7904546130479028392L, 269, 100), new CachedPower(-2737644984756826646L, 295, 108), new CachedPower(-6742553186979055798L, 322, 116), new CachedPower(-1006140569036166267L, 348, 124), new CachedPower(-5452481866653427593L, 375, 132), new CachedPower(-8765264286586255934L, 402, 140), new CachedPower(-4020214983419339459L, 428, 148), new CachedPower(-7698142301602209613L, 455, 156), new CachedPower(-2430079312244744221L, 481, 164), new CachedPower(-6513398903789220827L, 508, 172), new CachedPower(-664674077828931748L, 534, 180), new CachedPower(-5198069505264599346L, 561, 188), new CachedPower(-8575712306248138270L, 588, 196), new CachedPower(-3737760522056206171L, 614, 204), new CachedPower(-7487697328667536417L, 641, 212), new CachedPower(-2116491865831296966L, 667, 220), new CachedPower(-6279758049420528746L, 694, 228), new CachedPower(-316522074587315140L, 720, 236), new CachedPower(-4938676049251384304L, 747, 244), new CachedPower(-8382449121214030822L, 774, 252), new CachedPower(-3449775934753242068L, 800, 260), new CachedPower(-7273132090830278359L, 827, 268), new CachedPower(-1796764746270372707L, 853, 276), new CachedPower(-6041542782089432023L, 880, 284), new CachedPower(-9204148869281624187L, 907, 292), new CachedPower(-4674203974643163859L, 933, 300), new CachedPower(-8185402070463610993L, 960, 308), new CachedPower(-3156152948152813503L, 986, 316), new CachedPower(-7054365918152680535L, 1013, 324), new CachedPower(-1470777745987373095L, 1039, 332), new CachedPower(-5798663540173640085L, 1066, 340)};
        static final int CACHED_POWERS_SPACING = 8;
        static final int GRISU_CACHE_OFFSET = 308;
        static final double kD_1_LOG2_10 = 0.30102999566398114d;

        static class CachedPower {
            final short binaryExponent;
            final short decimalExponent;
            final long significand;

            CachedPower(long j10, short s10, short s11) {
                this.significand = j10;
                this.binaryExponent = s10;
                this.decimalExponent = s11;
            }
        }

        private CachedPowers() {
        }

        static int getCachedPower(int i10, int i11, DiyFp diyFp) {
            CachedPower cachedPower = CACHED_POWERS[((((int) Math.ceil(((double) ((i11 - i10) + 63)) * kD_1_LOG2_10)) + 307) / 8) + 1];
            diyFp.f23239f = cachedPower.significand;
            diyFp.f23238e = cachedPower.binaryExponent;
            return cachedPower.decimalExponent;
        }
    }

    private static final class DiyFp {
        private static final long k10MSBits = -18014398509481984L;
        private static final long kM32 = 4294967295L;
        static final int kSignificandSize = 64;
        static final long kUint64MSB = Long.MIN_VALUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f23239f = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23238e = 0;

        DiyFp() {
        }

        void multiply(DiyFp diyFp) {
            long j10 = this.f23239f;
            long j11 = j10 >>> 32;
            long j12 = j10 & kM32;
            long j13 = diyFp.f23239f;
            long j14 = j13 >>> 32;
            long j15 = j13 & kM32;
            long j16 = j11 * j14;
            long j17 = j14 * j12;
            long j18 = j11 * j15;
            long j19 = j16 + (j18 >>> 32) + (j17 >>> 32) + ((((((j12 * j15) >>> 32) + (j18 & kM32)) + (kM32 & j17)) + 2147483648L) >>> 32);
            this.f23238e += diyFp.f23238e + kSignificandSize;
            this.f23239f = j19;
        }

        void normalize() {
            long j10 = this.f23239f;
            int i10 = this.f23238e;
            while ((k10MSBits & j10) == 0) {
                j10 <<= 10;
                i10 -= 10;
            }
            while ((kUint64MSB & j10) == 0) {
                j10 <<= 1;
                i10--;
            }
            this.f23239f = j10;
            this.f23238e = i10;
        }

        void reset() {
            this.f23238e = 0;
            this.f23239f = 0L;
        }

        void subtract(DiyFp diyFp) {
            this.f23239f -= diyFp.f23239f;
        }

        public String toString() {
            return "[DiyFp f:" + this.f23239f + ", e:" + this.f23238e + "]";
        }
    }

    private static class DoubleHelper {
        private static final int kDenormalExponent = -1074;
        private static final int kExponentBias = 1075;
        static final long kExponentMask = 9218868437227405312L;
        static final long kHiddenBit = 4503599627370496L;
        static final long kSignificandMask = 4503599627370495L;
        private static final int kSignificandSize = 52;

        private DoubleHelper() {
        }

        static void asDiyFp(long j10, DiyFp diyFp) {
            diyFp.f23239f = significand(j10);
            diyFp.f23238e = exponent(j10);
        }

        static void asNormalizedDiyFp(long j10, DiyFp diyFp) {
            long jSignificand = significand(j10);
            int iExponent = exponent(j10);
            while ((kHiddenBit & jSignificand) == 0) {
                jSignificand <<= 1;
                iExponent--;
            }
            diyFp.f23239f = jSignificand << 11;
            diyFp.f23238e = iExponent - 11;
        }

        static int exponent(long j10) {
            return isDenormal(j10) ? kDenormalExponent : ((int) (((j10 & kExponentMask) >>> 52) & 4294967295L)) - 1075;
        }

        private static boolean isDenormal(long j10) {
            return (j10 & kExponentMask) == 0;
        }

        static void normalizedBoundaries(DiyFp diyFp, long j10, DiyFp diyFp2, DiyFp diyFp3) {
            int i10;
            asDiyFp(j10, diyFp);
            long j11 = diyFp.f23239f;
            boolean z10 = j11 == kHiddenBit;
            diyFp3.f23239f = (j11 << 1) + 1;
            diyFp3.f23238e = diyFp.f23238e - 1;
            diyFp3.normalize();
            if (!z10 || (i10 = diyFp.f23238e) == kDenormalExponent) {
                diyFp2.f23239f = (diyFp.f23239f << 1) - 1;
                diyFp2.f23238e = diyFp.f23238e - 1;
            } else {
                diyFp2.f23239f = (diyFp.f23239f << 2) - 1;
                diyFp2.f23238e = i10 - 2;
            }
            long j12 = diyFp2.f23239f;
            int i11 = diyFp2.f23238e;
            int i12 = diyFp3.f23238e;
            diyFp2.f23239f = j12 << (i11 - i12);
            diyFp2.f23238e = i12;
        }

        static long significand(long j10) {
            long j11 = kSignificandMask & j10;
            return !isDenormal(j10) ? j11 + kHiddenBit : j11;
        }
    }

    static class FastDtoa {
        static final int kTen4 = 10000;
        static final int kTen5 = 100000;
        static final int kTen6 = 1000000;
        static final int kTen7 = 10000000;
        static final int kTen8 = 100000000;
        static final int kTen9 = 1000000000;

        FastDtoa() {
        }

        static long biggestPowerTen(int i10, int i11) {
            int i12;
            int i13 = 1;
            int i14 = 0;
            switch (i11) {
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                    i12 = kTen9;
                    if (kTen9 <= i10) {
                        i13 = 9;
                    }
                    i14 = i13;
                    i13 = i12;
                case 27:
                case 28:
                case 29:
                    i12 = kTen8;
                    if (kTen8 <= i10) {
                        i13 = 8;
                    }
                    i14 = i13;
                    i13 = i12;
                case 24:
                case 25:
                case 26:
                    i12 = kTen7;
                    if (kTen7 <= i10) {
                        i13 = 7;
                    }
                    i14 = i13;
                    i13 = i12;
                case 20:
                case 21:
                case 22:
                case 23:
                    i12 = kTen6;
                    if (kTen6 <= i10) {
                        i13 = 6;
                    }
                    i14 = i13;
                    i13 = i12;
                case Grisu3.kFastDtoaMaximalLength /* 17 */:
                case 18:
                case 19:
                    i12 = kTen5;
                    if (kTen5 <= i10) {
                        i13 = 5;
                    }
                    i14 = i13;
                    i13 = i12;
                case 14:
                case 15:
                case 16:
                    i12 = kTen4;
                    if (kTen4 <= i10) {
                        i13 = 4;
                    }
                    i14 = i13;
                    i13 = i12;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                    i12 = 1000;
                    if (1000 <= i10) {
                        i13 = 3;
                    }
                    i14 = i13;
                    i13 = i12;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                case 9:
                    i12 = 100;
                    if (100 <= i10) {
                        i13 = 2;
                    }
                    i14 = i13;
                    i13 = i12;
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    i12 = 10;
                    if (10 <= i10) {
                        i14 = i13;
                        i13 = i12;
                        break;
                    }
                case 1:
                case 2:
                case 3:
                    if (1 > i10) {
                    }
                case 0:
                    i14 = -1;
                    i13 = 0;
                    break;
                default:
                    i13 = 0;
                    break;
            }
            return (((long) i13) << 32) | (((long) i14) & 4294967295L);
        }

        static boolean digitGen(FastDtoaBuilder fastDtoaBuilder, int i10) {
            DiyFp diyFp = fastDtoaBuilder.scaled_boundary_minus;
            DiyFp diyFp2 = fastDtoaBuilder.scaled_w;
            DiyFp diyFp3 = fastDtoaBuilder.scaled_boundary_plus;
            DiyFp diyFp4 = fastDtoaBuilder.too_low;
            diyFp4.f23239f = diyFp.f23239f - 1;
            diyFp4.f23238e = diyFp.f23238e;
            DiyFp diyFp5 = fastDtoaBuilder.too_high;
            diyFp5.f23239f = diyFp3.f23239f + 1;
            diyFp5.f23238e = diyFp3.f23238e;
            DiyFp diyFp6 = fastDtoaBuilder.unsafe_interval;
            diyFp6.f23239f = diyFp5.f23239f;
            diyFp6.f23238e = diyFp5.f23238e;
            diyFp6.subtract(diyFp4);
            DiyFp diyFp7 = fastDtoaBuilder.one;
            int i11 = diyFp2.f23238e;
            long j10 = 1 << (-i11);
            diyFp7.f23239f = j10;
            diyFp7.f23238e = i11;
            long j11 = diyFp5.f23239f;
            int i12 = (int) ((j11 >>> (-i11)) & 4294967295L);
            long j12 = j11 & (j10 - 1);
            long jBiggestPowerTen = biggestPowerTen(i12, 64 - (-i11));
            int i13 = (int) ((jBiggestPowerTen >>> 32) & 4294967295L);
            int i14 = ((int) (jBiggestPowerTen & 4294967295L)) + 1;
            while (i14 > 0) {
                fastDtoaBuilder.append((byte) ((i12 / i13) + 48));
                i12 %= i13;
                i14--;
                long j13 = (((long) i12) << (-diyFp7.f23238e)) + j12;
                if (j13 < diyFp6.f23239f) {
                    fastDtoaBuilder.point = (fastDtoaBuilder.end - i10) + i14;
                    DiyFp diyFp8 = fastDtoaBuilder.minus_round;
                    diyFp8.f23239f = diyFp5.f23239f;
                    diyFp8.f23238e = diyFp5.f23238e;
                    diyFp8.subtract(diyFp2);
                    return roundWeed(fastDtoaBuilder, diyFp8.f23239f, diyFp6.f23239f, j13, ((long) i13) << (-diyFp7.f23238e), 1L);
                }
                i13 /= 10;
            }
            long j14 = 1;
            do {
                long j15 = j12 * 5;
                j14 *= 5;
                diyFp6.f23239f *= 5;
                diyFp6.f23238e++;
                diyFp7.f23239f >>>= 1;
                int i15 = diyFp7.f23238e + 1;
                diyFp7.f23238e = i15;
                fastDtoaBuilder.append((byte) (((int) ((j15 >>> (-i15)) & 4294967295L)) + 48));
                j12 = j15 & (diyFp7.f23239f - 1);
                i14--;
            } while (j12 >= diyFp6.f23239f);
            fastDtoaBuilder.point = (fastDtoaBuilder.end - i10) + i14;
            DiyFp diyFp9 = fastDtoaBuilder.minus_round;
            diyFp9.f23239f = diyFp5.f23239f;
            diyFp9.f23238e = diyFp5.f23238e;
            diyFp9.subtract(diyFp2);
            return roundWeed(fastDtoaBuilder, diyFp9.f23239f * j14, diyFp6.f23239f, j12, diyFp7.f23239f, j14);
        }

        static boolean roundWeed(FastDtoaBuilder fastDtoaBuilder, long j10, long j11, long j12, long j13, long j14) {
            long j15 = j10 - j14;
            long j16 = j10 + j14;
            long j17 = j12;
            while (j17 < j15 && j11 - j17 >= j13) {
                long j18 = j17 + j13;
                if (j18 >= j15 && j15 - j17 < j18 - j15) {
                    break;
                }
                fastDtoaBuilder.decreaseLast();
                j17 = j18;
            }
            if (j17 < j16 && j11 - j17 >= j13) {
                long j19 = j17 + j13;
                if (j19 < j16 || j16 - j17 > j19 - j16) {
                    return false;
                }
            }
            return 2 * j14 <= j17 && j17 <= j11 - (4 * j14);
        }
    }

    static class FastDtoaBuilder {
        static final byte[] digits = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57};
        private int point;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final DiyFp f23240v = new DiyFp();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final DiyFp f23241w = new DiyFp();
        private final DiyFp boundary_minus = new DiyFp();
        private final DiyFp boundary_plus = new DiyFp();
        private final DiyFp ten_mk = new DiyFp();
        private final DiyFp scaled_w = new DiyFp();
        private final DiyFp scaled_boundary_minus = new DiyFp();
        private final DiyFp scaled_boundary_plus = new DiyFp();
        private final DiyFp too_low = new DiyFp();
        private final DiyFp too_high = new DiyFp();
        private final DiyFp unsafe_interval = new DiyFp();
        private final DiyFp one = new DiyFp();
        private final DiyFp minus_round = new DiyFp();
        private final byte[] chars = new byte[27];
        private int end = 0;

        FastDtoaBuilder() {
        }

        private void toExponentialFormat(int i10, int i11) {
            byte b10;
            int i12 = this.end;
            if (i12 - i10 > 1) {
                int i13 = i10 + 1;
                byte[] bArr = this.chars;
                System.arraycopy(bArr, i13, bArr, i10 + 2, i12 - i13);
                this.chars[i13] = 46;
                this.end++;
            }
            byte[] bArr2 = this.chars;
            int i14 = this.end;
            int i15 = i14 + 1;
            this.end = i15;
            bArr2[i14] = 69;
            int i16 = i11 - 1;
            if (i16 < 0) {
                i16 = -i16;
                b10 = 45;
            } else {
                b10 = 43;
            }
            int i17 = i14 + 2;
            this.end = i17;
            bArr2[i15] = b10;
            if (i16 > 99) {
                i17 = i14 + 4;
            } else if (i16 > 9) {
                i17 = i14 + 3;
            }
            this.end = i17 + 1;
            while (true) {
                int i18 = i17 - 1;
                this.chars[i17] = digits[i16 % 10];
                i16 /= 10;
                if (i16 == 0) {
                    return;
                } else {
                    i17 = i18;
                }
            }
        }

        private void toFixedFormat(int i10, int i11) {
            int i12 = this.point;
            int i13 = this.end;
            if (i12 < i13) {
                if (i11 <= 0) {
                    int i14 = 2 - i11;
                    for (int i15 = i13 + i10; i15 >= i10; i15--) {
                        byte[] bArr = this.chars;
                        bArr[i15 + i14] = bArr[i15];
                    }
                    byte[] bArr2 = this.chars;
                    bArr2[i10] = 48;
                    bArr2[i10 + 1] = 46;
                    if (i11 < 0) {
                        int i16 = i10 + 2;
                        int i17 = i16 - i11;
                        while (i16 < i17) {
                            this.chars[i16] = 48;
                            i16++;
                        }
                    }
                    this.end += i14;
                    return;
                }
                while (true) {
                    int i18 = this.point;
                    if (i13 < i18) {
                        this.chars[i18] = 46;
                        this.end++;
                        return;
                    } else {
                        byte[] bArr3 = this.chars;
                        bArr3[i13 + 1] = bArr3[i13];
                        i13--;
                    }
                }
            } else {
                if (i12 <= i13) {
                    byte[] bArr4 = this.chars;
                    bArr4[i13] = 46;
                    bArr4[i13 + 1] = 48;
                    this.end = i13 + 2;
                    return;
                }
                while (true) {
                    int i19 = this.point;
                    if (i13 >= i19) {
                        int i20 = this.end;
                        int i21 = i20 + (i19 - i20);
                        this.end = i21;
                        byte[] bArr5 = this.chars;
                        bArr5[i21] = 46;
                        bArr5[i21 + 1] = 48;
                        this.end = i21 + 2;
                        return;
                    }
                    this.chars[i13] = 48;
                    i13++;
                }
            }
        }

        void append(byte b10) {
            byte[] bArr = this.chars;
            int i10 = this.end;
            this.end = i10 + 1;
            bArr[i10] = b10;
        }

        int copyTo(byte[] bArr, int i10) {
            int i11 = 0;
            while (true) {
                int i12 = this.end;
                if (i11 >= i12) {
                    return i12;
                }
                bArr[i11 + i10] = this.chars[i11];
                i11++;
            }
        }

        void decreaseLast() {
            byte[] bArr = this.chars;
            int i10 = this.end - 1;
            bArr[i10] = (byte) (bArr[i10] - 1);
        }

        int initialize(long j10) {
            DoubleHelper.asNormalizedDiyFp(j10, this.f23241w);
            this.boundary_minus.reset();
            this.boundary_plus.reset();
            DoubleHelper.normalizedBoundaries(this.f23240v, j10, this.boundary_minus, this.boundary_plus);
            this.ten_mk.reset();
            int cachedPower = CachedPowers.getCachedPower(this.f23241w.f23238e + 64, Grisu3.minimal_target_exponent, this.ten_mk);
            DiyFp diyFp = this.scaled_w;
            DiyFp diyFp2 = this.f23241w;
            diyFp.f23239f = diyFp2.f23239f;
            diyFp.f23238e = diyFp2.f23238e;
            diyFp.multiply(this.ten_mk);
            DiyFp diyFp3 = this.scaled_boundary_minus;
            DiyFp diyFp4 = this.boundary_minus;
            diyFp3.f23239f = diyFp4.f23239f;
            diyFp3.f23238e = diyFp4.f23238e;
            diyFp3.multiply(this.ten_mk);
            DiyFp diyFp5 = this.scaled_boundary_plus;
            DiyFp diyFp6 = this.boundary_plus;
            diyFp5.f23239f = diyFp6.f23239f;
            diyFp5.f23238e = diyFp6.f23238e;
            diyFp5.multiply(this.ten_mk);
            return cachedPower;
        }

        void reset() {
            this.end = 0;
        }

        public String toString() {
            return "[chars:" + new String(this.chars, 0, this.end) + ", point:" + this.point + "]";
        }

        public void write(int i10) {
            int i11 = this.point - i10;
            if (i11 < -5 || i11 > 21) {
                toExponentialFormat(i10, i11);
            } else {
                toFixedFormat(i10, i11);
            }
        }
    }

    Grisu3() {
    }

    public static boolean tryConvert(double d10, FastDtoaBuilder fastDtoaBuilder) {
        long jDoubleToLongBits;
        int i10;
        fastDtoaBuilder.reset();
        if (d10 < 0.0d) {
            fastDtoaBuilder.append((byte) 45);
            jDoubleToLongBits = Double.doubleToLongBits(-d10);
            i10 = 1;
        } else {
            jDoubleToLongBits = Double.doubleToLongBits(d10);
            i10 = 0;
        }
        if (!FastDtoa.digitGen(fastDtoaBuilder, fastDtoaBuilder.initialize(jDoubleToLongBits))) {
            return false;
        }
        fastDtoaBuilder.write(i10);
        return true;
    }
}
