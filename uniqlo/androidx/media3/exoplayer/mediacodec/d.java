package androidx.media3.exoplayer.mediacodec;

import a2.n;
import a2.p;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.i;
import d2.k;
import d2.y;
import h2.g;
import java.util.List;

/* compiled from: MediaCodecInfo.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f4863a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4864b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4865c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f4866d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4867e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4868f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f4869g;
    public final boolean h;

    /* compiled from: MediaCodecInfo.java */
    /* loaded from: classes.dex */
    public static final class a {
        /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d5) {
            boolean z10;
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
                String str = y.f11362b;
                if (!str.equals("sabrina") && !str.equals("boreal")) {
                    String str2 = y.f11364d;
                    if (!str2.startsWith("Lenovo TB-X605") && !str2.startsWith("Lenovo TB-X606") && !str2.startsWith("Lenovo TB-X616")) {
                        z10 = false;
                        if (!z10) {
                            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i10, i11, (int) d5);
                            for (int i12 = 0; i12 < supportedPerformancePoints.size(); i12++) {
                                if (supportedPerformancePoints.get(i12).covers(performancePoint)) {
                                    return 2;
                                }
                            }
                            return 1;
                        }
                    }
                }
                z10 = true;
                if (!z10) {
                }
            }
            return 0;
        }
    }

    public d(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12) {
        str.getClass();
        this.f4863a = str;
        this.f4864b = str2;
        this.f4865c = str3;
        this.f4866d = codecCapabilities;
        this.f4869g = z10;
        this.f4867e = z11;
        this.f4868f = z12;
        this.h = n.m(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d5) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i12 = y.f11361a;
        Point point = new Point((((i10 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i11 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
        int i13 = point.x;
        int i14 = point.y;
        if (d5 != -1.0d && d5 >= 1.0d) {
            return videoCapabilities.areSizeAndRateSupported(i13, i14, Math.floor(d5));
        }
        return videoCapabilities.isSizeSupported(i13, i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r11 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        if (d2.y.f11361a < 21) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r11.isFeatureSupported("secure-playback") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r15 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d h(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        boolean z15;
        boolean z16;
        if (codecCapabilities != null) {
            int i10 = y.f11361a;
            if (i10 >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback")) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                if (i10 <= 22) {
                    String str4 = y.f11364d;
                    if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                        z16 = true;
                        if (!z16) {
                            z14 = true;
                            if (codecCapabilities != null && (y.f11361a < 21 || !codecCapabilities.isFeatureSupported("tunneled-playback"))) {
                            }
                            boolean z17 = true;
                            return new d(str, str2, str3, codecCapabilities, z10, z14, z17);
                        }
                    }
                }
                z16 = false;
                if (!z16) {
                }
            }
        }
        z14 = false;
        if (codecCapabilities != null) {
        }
        boolean z172 = true;
        return new d(str, str2, str3, codecCapabilities, z10, z14, z172);
    }

    public final g b(i iVar, i iVar2) {
        int i10;
        int i11;
        boolean z10 = false;
        if (!y.a(iVar.f3973t, iVar2.f3973t)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        if (this.h) {
            if (iVar.B != iVar2.B) {
                i10 |= 1024;
            }
            if (!this.f4867e && (iVar.f3977y != iVar2.f3977y || iVar.f3978z != iVar2.f3978z)) {
                i10 |= 512;
            }
            if (!y.a(iVar.F, iVar2.F)) {
                i10 |= 2048;
            }
            if (y.f11364d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f4863a)) {
                z10 = true;
            }
            if (z10 && !iVar.c(iVar2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                String str = this.f4863a;
                if (iVar.c(iVar2)) {
                    i11 = 3;
                } else {
                    i11 = 2;
                }
                return new g(str, iVar, iVar2, i11, 0);
            }
        } else {
            if (iVar.G != iVar2.G) {
                i10 |= 4096;
            }
            if (iVar.H != iVar2.H) {
                i10 |= 8192;
            }
            if (iVar.I != iVar2.I) {
                i10 |= 16384;
            }
            String str2 = this.f4864b;
            if (i10 == 0 && "audio/mp4a-latm".equals(str2)) {
                Pair<Integer, Integer> d5 = MediaCodecUtil.d(iVar);
                Pair<Integer, Integer> d10 = MediaCodecUtil.d(iVar2);
                if (d5 != null && d10 != null) {
                    int intValue = ((Integer) d5.first).intValue();
                    int intValue2 = ((Integer) d10.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new g(this.f4863a, iVar, iVar2, 3, 0);
                    }
                }
            }
            if (!iVar.c(iVar2)) {
                i10 |= 32;
            }
            if ("audio/opus".equals(str2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new g(this.f4863a, iVar, iVar2, 1, 0);
            }
        }
        return new g(this.f4863a, iVar, iVar2, 0, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0102 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(i iVar, boolean z10) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        boolean z11;
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair<Integer, Integer> d5 = MediaCodecUtil.d(iVar);
        if (d5 == null) {
            return true;
        }
        int intValue = ((Integer) d5.first).intValue();
        int intValue2 = ((Integer) d5.second).intValue();
        boolean equals = "video/dolby-vision".equals(iVar.f3973t);
        int i11 = 8;
        String str = this.f4864b;
        if (equals) {
            if ("video/avc".equals(str)) {
                intValue = 8;
            } else if ("video/hevc".equals(str)) {
                intValue = 2;
            }
            intValue2 = 0;
        }
        if (!this.h && intValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4866d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (y.f11361a <= 23 && "video/x-vnd.on2.vp9".equals(str) && codecProfileLevelArr.length == 0) {
            if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null) {
                i10 = videoCapabilities.getBitrateRange().getUpper().intValue();
            } else {
                i10 = 0;
            }
            if (i10 >= 180000000) {
                i11 = 1024;
            } else if (i10 >= 120000000) {
                i11 = 512;
            } else if (i10 >= 60000000) {
                i11 = 256;
            } else if (i10 >= 30000000) {
                i11 = 128;
            } else if (i10 >= 18000000) {
                i11 = 64;
            } else if (i10 >= 12000000) {
                i11 = 32;
            } else if (i10 >= 7200000) {
                i11 = 16;
            } else if (i10 < 3600000) {
                if (i10 >= 1800000) {
                    i11 = 4;
                } else if (i10 >= 800000) {
                    i11 = 2;
                } else {
                    i11 = 1;
                }
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i11;
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
            if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z10)) {
                if ("video/hevc".equals(str) && 2 == intValue) {
                    String str2 = y.f11362b;
                    if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                        z11 = true;
                        if (z11) {
                            return true;
                        }
                    }
                }
                z11 = false;
                if (z11) {
                }
            }
        }
        g("codec.profileLevel, " + iVar.f3970q + ", " + this.f4865c);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(i iVar) {
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        String str = iVar.f3973t;
        String str2 = this.f4864b;
        boolean z13 = false;
        if (!str2.equals(str) && !str2.equals(MediaCodecUtil.b(iVar))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || !c(iVar, true)) {
            return false;
        }
        if (this.h) {
            int i12 = iVar.f3977y;
            if (i12 <= 0 || (i11 = iVar.f3978z) <= 0) {
                return true;
            }
            if (y.f11361a >= 21) {
                return f(i12, i11, iVar.A);
            }
            if (i12 * i11 <= MediaCodecUtil.i()) {
                z13 = true;
            }
            if (!z13) {
                g("legacyFrameSize, " + i12 + "x" + i11);
            }
            return z13;
        }
        int i13 = y.f11361a;
        if (i13 >= 21) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4866d;
            int i14 = iVar.H;
            if (i14 != -1) {
                if (codecCapabilities == null) {
                    g("sampleRate.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        g("sampleRate.aCaps");
                    } else if (!audioCapabilities.isSampleRateSupported(i14)) {
                        g("sampleRate.support, " + i14);
                    } else {
                        z12 = true;
                        if (!z12) {
                            return false;
                        }
                    }
                }
                z12 = false;
                if (!z12) {
                }
            }
            int i15 = iVar.G;
            if (i15 != -1) {
                if (codecCapabilities == null) {
                    g("channelCount.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        g("channelCount.aCaps");
                    } else {
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && ((i13 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                            if ("audio/ac3".equals(str2)) {
                                i10 = 6;
                            } else if ("audio/eac3".equals(str2)) {
                                i10 = 16;
                            } else {
                                i10 = 30;
                            }
                            k.f("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f4863a + ", [" + maxInputChannelCount + " to " + i10 + "]");
                            maxInputChannelCount = i10;
                        }
                        if (maxInputChannelCount < i15) {
                            g("channelCount.support, " + i15);
                        } else {
                            z11 = true;
                            if (!z11) {
                                return false;
                            }
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                }
            }
        }
        return true;
    }

    public final boolean e(i iVar) {
        if (this.h) {
            return this.f4867e;
        }
        Pair<Integer, Integer> d5 = MediaCodecUtil.d(iVar);
        if (d5 != null && ((Integer) d5.first).intValue() == 42) {
            return true;
        }
        return false;
    }

    public final boolean f(int i10, int i11, double d5) {
        boolean z10;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4866d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        if (y.f11361a >= 29) {
            int a10 = a.a(videoCapabilities, i10, i11, d5);
            if (a10 == 2) {
                return true;
            }
            if (a10 == 1) {
                StringBuilder j10 = androidx.activity.b.j("sizeAndRate.cover, ", i10, "x", i11, "@");
                j10.append(d5);
                g(j10.toString());
                return false;
            }
        }
        if (!a(videoCapabilities, i10, i11, d5)) {
            if (i10 < i11) {
                String str = this.f4863a;
                if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(y.f11362b)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && a(videoCapabilities, i11, i10, d5)) {
                    StringBuilder j11 = androidx.activity.b.j("sizeAndRate.rotated, ", i10, "x", i11, "@");
                    j11.append(d5);
                    StringBuilder n10 = p.n("AssumedSupport [", j11.toString(), "] [", str, ", ");
                    n10.append(this.f4864b);
                    n10.append("] [");
                    n10.append(y.f11365e);
                    n10.append("]");
                    k.b("MediaCodecInfo", n10.toString());
                }
            }
            StringBuilder j12 = androidx.activity.b.j("sizeAndRate.support, ", i10, "x", i11, "@");
            j12.append(d5);
            g(j12.toString());
            return false;
        }
        return true;
    }

    public final void g(String str) {
        StringBuilder o10 = a0.f.o("NoSupport [", str, "] [");
        o10.append(this.f4863a);
        o10.append(", ");
        o10.append(this.f4864b);
        o10.append("] [");
        o10.append(y.f11365e);
        o10.append("]");
        k.b("MediaCodecInfo", o10.toString());
    }

    public final String toString() {
        return this.f4863a;
    }
}
