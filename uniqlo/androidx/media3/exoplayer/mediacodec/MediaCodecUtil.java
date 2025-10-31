package androidx.media3.exoplayer.mediacodec;

import a2.n;
import a2.p;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.i;
import d2.k;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.j;
import xd.t;

/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f4842a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap<a, List<androidx.media3.exoplayer.mediacodec.d>> f4843b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    public static int f4844c = -1;

    /* loaded from: classes.dex */
    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Exception exc) {
            super("Failed to query underlying media codecs", exc);
        }
    }

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f4845a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4846b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f4847c;

        public a(String str, boolean z10, boolean z11) {
            this.f4845a = str;
            this.f4846b = z10;
            this.f4847c = z11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (TextUtils.equals(this.f4845a, aVar.f4845a) && this.f4846b == aVar.f4846b && this.f4847c == aVar.f4847c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i10;
            int d5 = a0.a.d(this.f4845a, 31, 31);
            int i11 = 1231;
            if (this.f4846b) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            int i12 = (d5 + i10) * 31;
            if (!this.f4847c) {
                i11 = 1237;
            }
            return i12 + i11;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        MediaCodecInfo a(int i10);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    /* loaded from: classes.dex */
    public static final class c implements b {
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final MediaCodecInfo a(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
                return true;
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final boolean e() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements b {

        /* renamed from: a, reason: collision with root package name */
        public final int f4848a;

        /* renamed from: b, reason: collision with root package name */
        public MediaCodecInfo[] f4849b;

        public d(boolean z10, boolean z11) {
            int i10;
            if (!z10 && !z11) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            this.f4848a = i10;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final MediaCodecInfo a(int i10) {
            if (this.f4849b == null) {
                this.f4849b = new MediaCodecList(this.f4848a).getCodecInfos();
            }
            return this.f4849b[i10];
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final int d() {
            if (this.f4849b == null) {
                this.f4849b = new MediaCodecList(this.f4848a).getCodecInfos();
            }
            return this.f4849b.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.b
        public final boolean e() {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface e<T> {
        int a(T t7);
    }

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (y.f11361a < 26 && y.f11362b.equals("R9") && arrayList.size() == 1 && ((androidx.media3.exoplayer.mediacodec.d) arrayList.get(0)).f4863a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(androidx.media3.exoplayer.mediacodec.d.h("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new j(new a2.b(9), 0));
        }
        int i10 = y.f11361a;
        if (i10 < 21 && arrayList.size() > 1) {
            String str2 = ((androidx.media3.exoplayer.mediacodec.d) arrayList.get(0)).f4863a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new j(new a2.c(8), 0));
            }
        }
        if (i10 < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((androidx.media3.exoplayer.mediacodec.d) arrayList.get(0)).f4863a)) {
            arrayList.add((androidx.media3.exoplayer.mediacodec.d) arrayList.remove(0));
        }
    }

    public static String b(i iVar) {
        Pair<Integer, Integer> d5;
        if ("audio/eac3-joc".equals(iVar.f3973t)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(iVar.f3973t) && (d5 = d(iVar)) != null) {
            int intValue = ((Integer) d5.first).intValue();
            if (intValue != 16 && intValue != 256) {
                if (intValue == 512) {
                    return "video/avc";
                }
                return null;
            }
            return "video/hevc";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0362 A[Catch: NumberFormatException -> 0x0371, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x0371, blocks: (B:198:0x031a, B:200:0x032c, B:212:0x034a, B:215:0x0362), top: B:197:0x031a }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair<Integer, Integer> d(i iVar) {
        char c10;
        int i10;
        int i11;
        int i12;
        int i13;
        int parseInt;
        int parseInt2;
        int i14;
        int i15;
        int i16;
        Integer num;
        char c11;
        int i17;
        int i18;
        int i19;
        int i20;
        Integer num2;
        Integer num3;
        char c12;
        char c13;
        String str = iVar.f3970q;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        boolean equals = "video/dolby-vision".equals(iVar.f3973t);
        int i21 = 512;
        int i22 = 4;
        String str2 = iVar.f3970q;
        if (equals) {
            if (split.length < 3) {
                p.p("Ignoring malformed Dolby Vision codec string: ", str2, "MediaCodecUtil");
            } else {
                Matcher matcher = f4842a.matcher(split[1]);
                if (!matcher.matches()) {
                    p.p("Ignoring malformed Dolby Vision codec string: ", str2, "MediaCodecUtil");
                } else {
                    String group = matcher.group(1);
                    if (group != null) {
                        switch (group.hashCode()) {
                            case 1536:
                                if (group.equals("00")) {
                                    c13 = 0;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1537:
                                if (group.equals("01")) {
                                    c13 = 1;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1538:
                                if (group.equals("02")) {
                                    c13 = 2;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1539:
                                if (group.equals("03")) {
                                    c13 = 3;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1540:
                                if (group.equals("04")) {
                                    c13 = 4;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1541:
                                if (group.equals("05")) {
                                    c13 = 5;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1542:
                                if (group.equals("06")) {
                                    c13 = 6;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1543:
                                if (group.equals("07")) {
                                    c13 = 7;
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1544:
                                if (group.equals("08")) {
                                    c13 = '\b';
                                    break;
                                }
                                c13 = 65535;
                                break;
                            case 1545:
                                if (group.equals("09")) {
                                    c13 = '\t';
                                    break;
                                }
                                c13 = 65535;
                                break;
                            default:
                                c13 = 65535;
                                break;
                        }
                        switch (c13) {
                            case 0:
                                num2 = 1;
                                break;
                            case 1:
                                num2 = 2;
                                break;
                            case 2:
                                num2 = 4;
                                break;
                            case 3:
                                num2 = 8;
                                break;
                            case 4:
                                num2 = 16;
                                break;
                            case 5:
                                num2 = 32;
                                break;
                            case 6:
                                num2 = 64;
                                break;
                            case 7:
                                num2 = 128;
                                break;
                            case '\b':
                                num2 = 256;
                                break;
                            case '\t':
                                num2 = 512;
                                break;
                        }
                        if (num2 != null) {
                            p.p("Unknown Dolby Vision profile string: ", group, "MediaCodecUtil");
                        } else {
                            String str3 = split[2];
                            if (str3 != null) {
                                switch (str3.hashCode()) {
                                    case 1537:
                                        if (str3.equals("01")) {
                                            c12 = 0;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1538:
                                        if (str3.equals("02")) {
                                            c12 = 1;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1539:
                                        if (str3.equals("03")) {
                                            c12 = 2;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1540:
                                        if (str3.equals("04")) {
                                            c12 = 3;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1541:
                                        if (str3.equals("05")) {
                                            c12 = 4;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1542:
                                        if (str3.equals("06")) {
                                            c12 = 5;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1543:
                                        if (str3.equals("07")) {
                                            c12 = 6;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1544:
                                        if (str3.equals("08")) {
                                            c12 = 7;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1545:
                                        if (str3.equals("09")) {
                                            c12 = '\b';
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1567:
                                        if (str3.equals("10")) {
                                            c12 = '\t';
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1568:
                                        if (str3.equals("11")) {
                                            c12 = '\n';
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1569:
                                        if (str3.equals("12")) {
                                            c12 = 11;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1570:
                                        if (str3.equals("13")) {
                                            c12 = '\f';
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    default:
                                        c12 = 65535;
                                        break;
                                }
                                switch (c12) {
                                    case 0:
                                        num3 = 1;
                                        break;
                                    case 1:
                                        num3 = 2;
                                        break;
                                    case 2:
                                        num3 = 4;
                                        break;
                                    case 3:
                                        num3 = 8;
                                        break;
                                    case 4:
                                        num3 = 16;
                                        break;
                                    case 5:
                                        num3 = 32;
                                        break;
                                    case 6:
                                        num3 = 64;
                                        break;
                                    case 7:
                                        num3 = 128;
                                        break;
                                    case '\b':
                                        num3 = 256;
                                        break;
                                    case '\t':
                                        num3 = 512;
                                        break;
                                    case '\n':
                                        num3 = 1024;
                                        break;
                                    case 11:
                                        num3 = 2048;
                                        break;
                                    case '\f':
                                        num3 = 4096;
                                        break;
                                }
                                if (num3 != null) {
                                    p.p("Unknown Dolby Vision level string: ", str3, "MediaCodecUtil");
                                } else {
                                    return new Pair<>(num2, num3);
                                }
                            }
                            num3 = null;
                            if (num3 != null) {
                            }
                        }
                    }
                    num2 = null;
                    if (num2 != null) {
                    }
                }
            }
            return null;
        }
        String str4 = split[0];
        str4.getClass();
        switch (str4.hashCode()) {
            case 3004662:
                if (str4.equals("av01")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 3006243:
                if (str4.equals("avc1")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 3006244:
                if (str4.equals("avc2")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 3199032:
                if (str4.equals("hev1")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 3214780:
                if (str4.equals("hvc1")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 3356560:
                if (str4.equals("mp4a")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 3624515:
                if (str4.equals("vp09")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                if (split.length < 4) {
                    p.p("Ignoring malformed AV1 codec string: ", str2, "MediaCodecUtil");
                } else {
                    try {
                        int parseInt3 = Integer.parseInt(split[1]);
                        int parseInt4 = Integer.parseInt(split[2].substring(0, 2));
                        int parseInt5 = Integer.parseInt(split[3]);
                        if (parseInt3 != 0) {
                            androidx.activity.b.n("Unknown AV1 profile: ", parseInt3, "MediaCodecUtil");
                        } else if (parseInt5 != 8 && parseInt5 != 10) {
                            androidx.activity.b.n("Unknown AV1 bit depth: ", parseInt5, "MediaCodecUtil");
                        } else {
                            if (parseInt5 == 8) {
                                i10 = 1;
                            } else {
                                androidx.media3.common.e eVar = iVar.F;
                                if (eVar != null && (eVar.f3923d != null || (i11 = eVar.f3922c) == 7 || i11 == 6)) {
                                    i10 = 4096;
                                } else {
                                    i10 = 2;
                                }
                            }
                            switch (parseInt4) {
                                case 0:
                                    i12 = -1;
                                    i13 = 1;
                                    break;
                                case 1:
                                    i21 = 2;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 2:
                                    i12 = -1;
                                    i13 = 4;
                                    break;
                                case 3:
                                    i21 = 8;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 4:
                                    i21 = 16;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 5:
                                    i21 = 32;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 6:
                                    i21 = 64;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 7:
                                    i21 = 128;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 8:
                                    i21 = 256;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 9:
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 10:
                                    i21 = 1024;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 11:
                                    i12 = -1;
                                    i13 = 2048;
                                    break;
                                case 12:
                                    i12 = -1;
                                    i13 = 4096;
                                    break;
                                case 13:
                                    i21 = 8192;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 14:
                                    i21 = 16384;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 15:
                                    i21 = 32768;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 16:
                                    i21 = 65536;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 17:
                                    i21 = 131072;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 18:
                                    i21 = 262144;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 19:
                                    i21 = 524288;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 20:
                                    i21 = 1048576;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 21:
                                    i21 = 2097152;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 22:
                                    i21 = 4194304;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                case 23:
                                    i21 = 8388608;
                                    i12 = -1;
                                    i13 = i21;
                                    break;
                                default:
                                    i12 = -1;
                                    i13 = -1;
                                    break;
                            }
                            if (i13 == i12) {
                                androidx.activity.b.n("Unknown AV1 level: ", parseInt4, "MediaCodecUtil");
                            } else {
                                return new Pair<>(Integer.valueOf(i10), Integer.valueOf(i13));
                            }
                        }
                    } catch (NumberFormatException unused) {
                        p.p("Ignoring malformed AV1 codec string: ", str2, "MediaCodecUtil");
                    }
                }
                return null;
            case 1:
            case 2:
                if (split.length < 2) {
                    p.p("Ignoring malformed AVC codec string: ", str2, "MediaCodecUtil");
                } else {
                    try {
                        if (split[1].length() == 6) {
                            parseInt = Integer.parseInt(split[1].substring(0, 2), 16);
                            parseInt2 = Integer.parseInt(split[1].substring(4), 16);
                        } else if (split.length >= 3) {
                            parseInt = Integer.parseInt(split[1]);
                            parseInt2 = Integer.parseInt(split[2]);
                        } else {
                            k.f("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str2);
                        }
                        if (parseInt != 66) {
                            if (parseInt != 77) {
                                if (parseInt != 88) {
                                    if (parseInt != 100) {
                                        if (parseInt != 110) {
                                            if (parseInt != 122) {
                                                if (parseInt != 244) {
                                                    i14 = -1;
                                                } else {
                                                    i14 = 64;
                                                }
                                            } else {
                                                i14 = 32;
                                            }
                                        } else {
                                            i14 = 16;
                                        }
                                    } else {
                                        i14 = 8;
                                    }
                                } else {
                                    i14 = 4;
                                }
                            } else {
                                i14 = 2;
                            }
                        } else {
                            i14 = 1;
                        }
                        if (i14 == -1) {
                            androidx.activity.b.n("Unknown AVC profile: ", parseInt, "MediaCodecUtil");
                        } else {
                            switch (parseInt2) {
                                case 10:
                                    i21 = 1;
                                    i15 = -1;
                                    break;
                                case 11:
                                    i21 = 4;
                                    i15 = -1;
                                    break;
                                case 12:
                                    i21 = 8;
                                    i15 = -1;
                                    break;
                                case 13:
                                    i21 = 16;
                                    i15 = -1;
                                    break;
                                default:
                                    switch (parseInt2) {
                                        case 20:
                                            i21 = 32;
                                            i15 = -1;
                                            break;
                                        case 21:
                                            i21 = 64;
                                            i15 = -1;
                                            break;
                                        case 22:
                                            i21 = 128;
                                            i15 = -1;
                                            break;
                                        default:
                                            switch (parseInt2) {
                                                case 30:
                                                    i21 = 256;
                                                    i15 = -1;
                                                    break;
                                                case 31:
                                                    i15 = -1;
                                                    break;
                                                case 32:
                                                    i21 = 1024;
                                                    i15 = -1;
                                                    break;
                                                default:
                                                    switch (parseInt2) {
                                                        case 40:
                                                            i15 = -1;
                                                            i21 = 2048;
                                                            break;
                                                        case 41:
                                                            i15 = -1;
                                                            i21 = 4096;
                                                            break;
                                                        case 42:
                                                            i21 = 8192;
                                                            i15 = -1;
                                                            break;
                                                        default:
                                                            switch (parseInt2) {
                                                                case 50:
                                                                    i21 = 16384;
                                                                    i15 = -1;
                                                                    break;
                                                                case 51:
                                                                    i21 = 32768;
                                                                    i15 = -1;
                                                                    break;
                                                                case 52:
                                                                    i21 = 65536;
                                                                    i15 = -1;
                                                                    break;
                                                                default:
                                                                    i15 = -1;
                                                                    i21 = -1;
                                                                    break;
                                                            }
                                                    }
                                            }
                                    }
                            }
                            if (i21 == i15) {
                                androidx.activity.b.n("Unknown AVC level: ", parseInt2, "MediaCodecUtil");
                            } else {
                                return new Pair<>(Integer.valueOf(i14), Integer.valueOf(i21));
                            }
                        }
                    } catch (NumberFormatException unused2) {
                        p.p("Ignoring malformed AVC codec string: ", str2, "MediaCodecUtil");
                    }
                }
                return null;
            case 3:
            case 4:
                if (split.length < 4) {
                    p.p("Ignoring malformed HEVC codec string: ", str2, "MediaCodecUtil");
                } else {
                    Matcher matcher2 = f4842a.matcher(split[1]);
                    if (!matcher2.matches()) {
                        p.p("Ignoring malformed HEVC codec string: ", str2, "MediaCodecUtil");
                    } else {
                        String group2 = matcher2.group(1);
                        if ("1".equals(group2)) {
                            i16 = 1;
                        } else if ("2".equals(group2)) {
                            androidx.media3.common.e eVar2 = iVar.F;
                            if (eVar2 != null && eVar2.f3922c == 6) {
                                i16 = 4096;
                            } else {
                                i16 = 2;
                            }
                        } else {
                            p.p("Unknown HEVC profile string: ", group2, "MediaCodecUtil");
                        }
                        String str5 = split[3];
                        if (str5 != null) {
                            switch (str5.hashCode()) {
                                case 70821:
                                    if (str5.equals("H30")) {
                                        c11 = 0;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 70914:
                                    if (str5.equals("H60")) {
                                        c11 = 1;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 70917:
                                    if (str5.equals("H63")) {
                                        c11 = 2;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 71007:
                                    if (str5.equals("H90")) {
                                        c11 = 3;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 71010:
                                    if (str5.equals("H93")) {
                                        c11 = 4;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 74665:
                                    if (str5.equals("L30")) {
                                        c11 = 5;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 74758:
                                    if (str5.equals("L60")) {
                                        c11 = 6;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 74761:
                                    if (str5.equals("L63")) {
                                        c11 = 7;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 74851:
                                    if (str5.equals("L90")) {
                                        c11 = '\b';
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 74854:
                                    if (str5.equals("L93")) {
                                        c11 = '\t';
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193639:
                                    if (str5.equals("H120")) {
                                        c11 = '\n';
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193642:
                                    if (str5.equals("H123")) {
                                        c11 = 11;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193732:
                                    if (str5.equals("H150")) {
                                        c11 = '\f';
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193735:
                                    if (str5.equals("H153")) {
                                        c11 = '\r';
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193738:
                                    if (str5.equals("H156")) {
                                        c11 = 14;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193825:
                                    if (str5.equals("H180")) {
                                        c11 = 15;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193828:
                                    if (str5.equals("H183")) {
                                        c11 = 16;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2193831:
                                    if (str5.equals("H186")) {
                                        c11 = 17;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312803:
                                    if (str5.equals("L120")) {
                                        c11 = 18;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312806:
                                    if (str5.equals("L123")) {
                                        c11 = 19;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312896:
                                    if (str5.equals("L150")) {
                                        c11 = 20;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312899:
                                    if (str5.equals("L153")) {
                                        c11 = 21;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312902:
                                    if (str5.equals("L156")) {
                                        c11 = 22;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312989:
                                    if (str5.equals("L180")) {
                                        c11 = 23;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312992:
                                    if (str5.equals("L183")) {
                                        c11 = 24;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                case 2312995:
                                    if (str5.equals("L186")) {
                                        c11 = 25;
                                        break;
                                    }
                                    c11 = 65535;
                                    break;
                                default:
                                    c11 = 65535;
                                    break;
                            }
                            switch (c11) {
                                case 0:
                                    num = 2;
                                    break;
                                case 1:
                                    num = 8;
                                    break;
                                case 2:
                                    num = 32;
                                    break;
                                case 3:
                                    num = 128;
                                    break;
                                case 4:
                                    num = 512;
                                    break;
                                case 5:
                                    num = 1;
                                    break;
                                case 6:
                                    num = 4;
                                    break;
                                case 7:
                                    num = 16;
                                    break;
                                case '\b':
                                    num = 64;
                                    break;
                                case '\t':
                                    num = 256;
                                    break;
                                case '\n':
                                    num = 2048;
                                    break;
                                case 11:
                                    num = 8192;
                                    break;
                                case '\f':
                                    num = 32768;
                                    break;
                                case '\r':
                                    num = 131072;
                                    break;
                                case 14:
                                    num = 524288;
                                    break;
                                case 15:
                                    num = 2097152;
                                    break;
                                case 16:
                                    num = 8388608;
                                    break;
                                case 17:
                                    num = 33554432;
                                    break;
                                case 18:
                                    num = 1024;
                                    break;
                                case 19:
                                    num = 4096;
                                    break;
                                case 20:
                                    num = 16384;
                                    break;
                                case 21:
                                    num = 65536;
                                    break;
                                case 22:
                                    num = 262144;
                                    break;
                                case 23:
                                    num = 1048576;
                                    break;
                                case 24:
                                    num = 4194304;
                                    break;
                                case 25:
                                    num = 16777216;
                                    break;
                            }
                            if (num != null) {
                                p.p("Unknown HEVC level string: ", str5, "MediaCodecUtil");
                            } else {
                                return new Pair<>(Integer.valueOf(i16), num);
                            }
                        }
                        num = null;
                        if (num != null) {
                        }
                    }
                }
                return null;
            case 5:
                if (split.length != 3) {
                    p.p("Ignoring malformed MP4A codec string: ", str2, "MediaCodecUtil");
                } else {
                    try {
                        if ("audio/mp4a-latm".equals(n.f(Integer.parseInt(split[1], 16)))) {
                            int parseInt6 = Integer.parseInt(split[2]);
                            int i23 = 17;
                            if (parseInt6 != 17) {
                                i23 = 20;
                                if (parseInt6 != 20) {
                                    i23 = 23;
                                    if (parseInt6 != 23) {
                                        i23 = 29;
                                        if (parseInt6 != 29) {
                                            i23 = 39;
                                            if (parseInt6 != 39) {
                                                i23 = 42;
                                                if (parseInt6 != 42) {
                                                    switch (parseInt6) {
                                                        case 1:
                                                            i22 = 1;
                                                            i17 = -1;
                                                            i18 = i22;
                                                            break;
                                                        case 2:
                                                            i22 = 2;
                                                            i17 = -1;
                                                            i18 = i22;
                                                            break;
                                                        case 3:
                                                            i17 = -1;
                                                            i18 = 3;
                                                            break;
                                                        case 4:
                                                            i17 = -1;
                                                            i18 = i22;
                                                            break;
                                                        case 5:
                                                            i17 = -1;
                                                            i18 = 5;
                                                            break;
                                                        case 6:
                                                            i17 = -1;
                                                            i18 = 6;
                                                            break;
                                                        default:
                                                            i17 = -1;
                                                            i18 = -1;
                                                            break;
                                                    }
                                                    if (i18 != i17) {
                                                        return new Pair<>(Integer.valueOf(i18), 0);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i22 = i23;
                            i17 = -1;
                            i18 = i22;
                            if (i18 != i17) {
                            }
                        }
                    } catch (NumberFormatException unused3) {
                        p.p("Ignoring malformed MP4A codec string: ", str2, "MediaCodecUtil");
                    }
                }
                return null;
            case 6:
                if (split.length < 3) {
                    p.p("Ignoring malformed VP9 codec string: ", str2, "MediaCodecUtil");
                } else {
                    try {
                        int parseInt7 = Integer.parseInt(split[1]);
                        int parseInt8 = Integer.parseInt(split[2]);
                        if (parseInt7 != 0) {
                            if (parseInt7 != 1) {
                                if (parseInt7 != 2) {
                                    if (parseInt7 != 3) {
                                        i19 = -1;
                                    } else {
                                        i19 = 8;
                                    }
                                } else {
                                    i19 = 4;
                                }
                            } else {
                                i19 = 2;
                            }
                        } else {
                            i19 = 1;
                        }
                        if (i19 == -1) {
                            androidx.activity.b.n("Unknown VP9 profile: ", parseInt7, "MediaCodecUtil");
                        } else {
                            if (parseInt8 != 10) {
                                if (parseInt8 != 11) {
                                    if (parseInt8 != 20) {
                                        if (parseInt8 != 21) {
                                            if (parseInt8 != 30) {
                                                if (parseInt8 != 31) {
                                                    if (parseInt8 != 40) {
                                                        if (parseInt8 != 41) {
                                                            if (parseInt8 != 50) {
                                                                if (parseInt8 != 51) {
                                                                    switch (parseInt8) {
                                                                        case 60:
                                                                            i20 = -1;
                                                                            i21 = 2048;
                                                                            break;
                                                                        case 61:
                                                                            i20 = -1;
                                                                            i21 = 4096;
                                                                            break;
                                                                        case 62:
                                                                            i21 = 8192;
                                                                            break;
                                                                        default:
                                                                            i20 = -1;
                                                                            i21 = -1;
                                                                            break;
                                                                    }
                                                                    if (i21 != i20) {
                                                                        androidx.activity.b.n("Unknown VP9 level: ", parseInt8, "MediaCodecUtil");
                                                                    } else {
                                                                        return new Pair<>(Integer.valueOf(i19), Integer.valueOf(i21));
                                                                    }
                                                                }
                                                            } else {
                                                                i21 = 256;
                                                            }
                                                        } else {
                                                            i21 = 128;
                                                        }
                                                    } else {
                                                        i21 = 64;
                                                    }
                                                } else {
                                                    i21 = 32;
                                                }
                                            } else {
                                                i21 = 16;
                                            }
                                        } else {
                                            i21 = 8;
                                        }
                                    } else {
                                        i21 = 4;
                                    }
                                } else {
                                    i21 = 2;
                                }
                            } else {
                                i21 = 1;
                            }
                            i20 = -1;
                            if (i21 != i20) {
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        p.p("Ignoring malformed VP9 codec string: ", str2, "MediaCodecUtil");
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static synchronized List<androidx.media3.exoplayer.mediacodec.d> e(String str, boolean z10, boolean z11) {
        b cVar;
        synchronized (MediaCodecUtil.class) {
            a aVar = new a(str, z10, z11);
            HashMap<a, List<androidx.media3.exoplayer.mediacodec.d>> hashMap = f4843b;
            List<androidx.media3.exoplayer.mediacodec.d> list = hashMap.get(aVar);
            if (list != null) {
                return list;
            }
            int i10 = y.f11361a;
            if (i10 >= 21) {
                cVar = new d(z10, z11);
            } else {
                cVar = new c();
            }
            ArrayList<androidx.media3.exoplayer.mediacodec.d> f10 = f(aVar, cVar);
            if (z10 && f10.isEmpty() && 21 <= i10 && i10 <= 23) {
                f10 = f(aVar, new c());
                if (!f10.isEmpty()) {
                    k.f("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + f10.get(0).f4863a);
                }
            }
            a(str, f10);
            t q10 = t.q(f10);
            hashMap.put(aVar, q10);
            return q10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[Catch: Exception -> 0x0169, TryCatch #3 {Exception -> 0x0169, blocks: (B:3:0x0008, B:5:0x001d, B:7:0x0027, B:14:0x013a, B:15:0x0034, B:18:0x003f, B:48:0x0113, B:51:0x011b, B:53:0x0121, B:56:0x0144, B:57:0x0167), top: B:2:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<androidx.media3.exoplayer.mediacodec.d> f(a aVar, b bVar) {
        boolean z10;
        String c10;
        String str;
        String str2;
        int i10;
        boolean z11;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean b9;
        boolean c11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean isAlias;
        a aVar2 = aVar;
        b bVar2 = bVar;
        try {
            ArrayList<androidx.media3.exoplayer.mediacodec.d> arrayList = new ArrayList<>();
            String str3 = aVar2.f4845a;
            int d5 = bVar.d();
            boolean e10 = bVar.e();
            int i11 = 0;
            while (i11 < d5) {
                MediaCodecInfo a10 = bVar2.a(i11);
                int i12 = y.f11361a;
                if (i12 >= 29) {
                    isAlias = a10.isAlias();
                    if (isAlias) {
                        z10 = true;
                        if (z10) {
                            String name = a10.getName();
                            if (g(a10, name, e10, str3) && (c10 = c(a10, name, str3)) != null) {
                                try {
                                    capabilitiesForType = a10.getCapabilitiesForType(c10);
                                    b9 = bVar2.b("tunneled-playback", c10, capabilitiesForType);
                                    c11 = bVar2.c("tunneled-playback", capabilitiesForType);
                                    z12 = aVar2.f4847c;
                                } catch (Exception e11) {
                                    e = e11;
                                    str = c10;
                                    str2 = name;
                                    i10 = i11;
                                    z11 = e10;
                                }
                                if ((z12 || !c11) && (!z12 || b9)) {
                                    boolean b10 = bVar2.b("secure-playback", c10, capabilitiesForType);
                                    boolean c12 = bVar2.c("secure-playback", capabilitiesForType);
                                    boolean z16 = aVar2.f4846b;
                                    if ((z16 || !c12) && (!z16 || b10)) {
                                        if (i12 >= 29) {
                                            z14 = a10.isHardwareAccelerated();
                                            z13 = true;
                                        } else {
                                            z13 = true;
                                            z14 = !h(a10, str3);
                                        }
                                        boolean h = h(a10, str3);
                                        if (i12 >= 29) {
                                            z15 = a10.isVendor();
                                        } else {
                                            String p10 = fe.b.p(a10.getName());
                                            if (p10.startsWith("omx.google.") || p10.startsWith("c2.android.") || p10.startsWith("c2.google.")) {
                                                z13 = false;
                                            }
                                            z15 = z13;
                                        }
                                        if ((e10 && z16 == b10) || (!e10 && !z16)) {
                                            str = c10;
                                            i10 = i11;
                                            z11 = e10;
                                            try {
                                                arrayList.add(androidx.media3.exoplayer.mediacodec.d.h(name, str3, c10, capabilitiesForType, z14, h, z15, false));
                                            } catch (Exception e12) {
                                                e = e12;
                                                str2 = name;
                                                if (y.f11361a > 23 && !arrayList.isEmpty()) {
                                                    k.c("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                    i11 = i10 + 1;
                                                    aVar2 = aVar;
                                                    bVar2 = bVar;
                                                    e10 = z11;
                                                } else {
                                                    k.c("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                    throw e;
                                                }
                                            }
                                        } else {
                                            str = c10;
                                            str2 = name;
                                            i10 = i11;
                                            z11 = e10;
                                            if (!z11 && b10) {
                                                try {
                                                    arrayList.add(androidx.media3.exoplayer.mediacodec.d.h(str2 + ".secure", str3, str, capabilitiesForType, z14, h, z15, true));
                                                    return arrayList;
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    if (y.f11361a > 23) {
                                                    }
                                                    k.c("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                    throw e;
                                                }
                                            }
                                        }
                                        i11 = i10 + 1;
                                        aVar2 = aVar;
                                        bVar2 = bVar;
                                        e10 = z11;
                                    }
                                }
                            }
                        }
                        i10 = i11;
                        z11 = e10;
                        i11 = i10 + 1;
                        aVar2 = aVar;
                        bVar2 = bVar;
                        e10 = z11;
                    }
                }
                z10 = false;
                if (z10) {
                }
                i10 = i11;
                z11 = e10;
                i11 = i10 + 1;
                aVar2 = aVar;
                bVar2 = bVar;
                e10 = z11;
            }
            return arrayList;
        } catch (Exception e14) {
            throw new DecoderQueryException(e14);
        }
    }

    public static boolean g(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = y.f11361a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = y.f11362b;
            if ("a70".equals(str3) || ("Xiaomi".equals(y.f11363c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = y.f11362b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = y.f11362b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(y.f11363c))) {
            String str6 = y.f11362b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i10 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(y.f11363c)) {
            String str7 = y.f11362b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i10 <= 19 && y.f11362b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        if (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) {
            return false;
        }
        return true;
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (y.f11361a >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (n.k(str)) {
            return true;
        }
        String p10 = fe.b.p(mediaCodecInfo.getName());
        if (p10.startsWith("arc.")) {
            return false;
        }
        if (p10.startsWith("omx.google.") || p10.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((p10.startsWith("omx.sec.") && p10.contains(".sw.")) || p10.equals("omx.qcom.video.decoder.hevcswvdec") || p10.startsWith("c2.android.") || p10.startsWith("c2.google.")) {
            return true;
        }
        if (!p10.startsWith("omx.") && !p10.startsWith("c2.")) {
            return true;
        }
        return false;
    }

    public static int i() {
        androidx.media3.exoplayer.mediacodec.d dVar;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i10;
        int i11;
        if (f4844c == -1) {
            int i12 = 0;
            List<androidx.media3.exoplayer.mediacodec.d> e10 = e("video/avc", false, false);
            if (e10.isEmpty()) {
                dVar = null;
            } else {
                dVar = e10.get(0);
            }
            if (dVar != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = dVar.f4866d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int i13 = 0;
                while (i12 < length) {
                    int i14 = codecProfileLevelArr[i12].level;
                    if (i14 != 1 && i14 != 2) {
                        switch (i14) {
                            case 8:
                            case 16:
                            case 32:
                                i11 = 101376;
                                break;
                            case 64:
                                i11 = 202752;
                                break;
                            case 128:
                            case 256:
                                i11 = 414720;
                                break;
                            case 512:
                                i11 = 921600;
                                break;
                            case 1024:
                                i11 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i11 = 2097152;
                                break;
                            case 8192:
                                i11 = 2228224;
                                break;
                            case 16384:
                                i11 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i11 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i11 = 35651584;
                                break;
                            default:
                                i11 = -1;
                                break;
                        }
                    } else {
                        i11 = 25344;
                    }
                    i13 = Math.max(i11, i13);
                    i12++;
                }
                if (y.f11361a >= 21) {
                    i10 = 345600;
                } else {
                    i10 = 172800;
                }
                i12 = Math.max(i13, i10);
            }
            f4844c = i12;
        }
        return f4844c;
    }
}
