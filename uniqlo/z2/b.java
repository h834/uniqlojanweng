package z2;

import a2.n;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.i;
import androidx.media3.common.y;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.c;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import h2.d0;
import h2.f1;
import h2.g1;
import h2.j0;
import h2.p0;
import i.q;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import t2.o;
import xd.n0;
import xd.t;
import z2.a;
import z2.g;
import z2.l;

/* compiled from: MediaCodecVideoRenderer.java */
/* loaded from: classes.dex */
public final class b extends MediaCodecRenderer {

    /* renamed from: u1, reason: collision with root package name */
    public static final int[] f37868u1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: v1, reason: collision with root package name */
    public static boolean f37869v1;

    /* renamed from: w1, reason: collision with root package name */
    public static boolean f37870w1;
    public final Context K0;
    public final g L0;
    public final l.a M0;
    public final long N0;
    public final int O0;
    public final boolean P0;
    public C0543b Q0;
    public boolean R0;
    public boolean S0;
    public Surface T0;
    public z2.c U0;
    public boolean V0;
    public int W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;

    /* renamed from: a1, reason: collision with root package name */
    public long f37871a1;

    /* renamed from: b1, reason: collision with root package name */
    public long f37872b1;

    /* renamed from: c1, reason: collision with root package name */
    public long f37873c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f37874d1;

    /* renamed from: e1, reason: collision with root package name */
    public int f37875e1;

    /* renamed from: f1, reason: collision with root package name */
    public int f37876f1;

    /* renamed from: g1, reason: collision with root package name */
    public long f37877g1;

    /* renamed from: h1, reason: collision with root package name */
    public long f37878h1;

    /* renamed from: i1, reason: collision with root package name */
    public long f37879i1;

    /* renamed from: j1, reason: collision with root package name */
    public int f37880j1;

    /* renamed from: k1, reason: collision with root package name */
    public long f37881k1;

    /* renamed from: l1, reason: collision with root package name */
    public int f37882l1;

    /* renamed from: m1, reason: collision with root package name */
    public int f37883m1;

    /* renamed from: n1, reason: collision with root package name */
    public int f37884n1;

    /* renamed from: o1, reason: collision with root package name */
    public float f37885o1;

    /* renamed from: p1, reason: collision with root package name */
    public y f37886p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f37887q1;
    public int r1;

    /* renamed from: s1, reason: collision with root package name */
    public c f37888s1;
    public f t1;

    /* compiled from: MediaCodecVideoRenderer.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static boolean a(Context context) {
            Display display;
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            } else {
                display = null;
            }
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: z2.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0543b {

        /* renamed from: a, reason: collision with root package name */
        public final int f37889a;

        /* renamed from: b, reason: collision with root package name */
        public final int f37890b;

        /* renamed from: c, reason: collision with root package name */
        public final int f37891c;

        public C0543b(int i10, int i11, int i12) {
            this.f37889a = i10;
            this.f37890b = i11;
            this.f37891c = i12;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    /* loaded from: classes.dex */
    public final class c implements c.InterfaceC0048c, Handler.Callback {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f37892a;

        public c(androidx.media3.exoplayer.mediacodec.c cVar) {
            Handler k10 = d2.y.k(this);
            this.f37892a = k10;
            cVar.c(this, k10);
        }

        public final void a(long j10) {
            b bVar = b.this;
            if (this == bVar.f37888s1 && bVar.O != null) {
                if (j10 == Long.MAX_VALUE) {
                    bVar.D0 = true;
                    return;
                }
                try {
                    bVar.z0(j10);
                    bVar.I0();
                    bVar.F0.f15247e++;
                    bVar.H0();
                    bVar.i0(j10);
                } catch (ExoPlaybackException e10) {
                    bVar.E0 = e10;
                }
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i10 = message.arg1;
            int i11 = message.arg2;
            int i12 = d2.y.f11361a;
            a(((i10 & 4294967295L) << 32) | (4294967295L & i11));
            return true;
        }
    }

    public b(Context context, androidx.media3.exoplayer.mediacodec.b bVar, boolean z10, Handler handler, d0.b bVar2) {
        super(2, bVar, z10, 30.0f);
        this.N0 = 5000L;
        this.O0 = 50;
        Context applicationContext = context.getApplicationContext();
        this.K0 = applicationContext;
        this.L0 = new g(applicationContext);
        this.M0 = new l.a(handler, bVar2);
        this.P0 = "NVIDIA".equals(d2.y.f11363c);
        this.f37872b1 = -9223372036854775807L;
        this.f37882l1 = -1;
        this.f37883m1 = -1;
        this.f37885o1 = -1.0f;
        this.W0 = 1;
        this.r1 = 0;
        this.f37886p1 = null;
    }

    public static boolean B0(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (b.class) {
            if (!f37869v1) {
                f37870w1 = C0();
                f37869v1 = true;
            }
        }
        return f37870w1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0844, code lost:
    
        if (r0.equals("PGN528") == false) goto L91;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x089b. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean C0() {
        boolean z10;
        boolean z11;
        int i10 = d2.y.f11361a;
        char c10 = 7;
        if (i10 <= 28) {
            String str = d2.y.f11362b;
            str.getClass();
            switch (str.hashCode()) {
                case -1339091551:
                    if (str.equals("dangal")) {
                        z11 = false;
                        break;
                    }
                    z11 = -1;
                    break;
                case -1220081023:
                    if (str.equals("dangalFHD")) {
                        z11 = true;
                        break;
                    }
                    z11 = -1;
                    break;
                case -1220066608:
                    if (str.equals("dangalUHD")) {
                        z11 = 2;
                        break;
                    }
                    z11 = -1;
                    break;
                case -1012436106:
                    if (str.equals("oneday")) {
                        z11 = 3;
                        break;
                    }
                    z11 = -1;
                    break;
                case -760312546:
                    if (str.equals("aquaman")) {
                        z11 = 4;
                        break;
                    }
                    z11 = -1;
                    break;
                case -64886864:
                    if (str.equals("magnolia")) {
                        z11 = 5;
                        break;
                    }
                    z11 = -1;
                    break;
                case 3415681:
                    if (str.equals("once")) {
                        z11 = 6;
                        break;
                    }
                    z11 = -1;
                    break;
                case 825323514:
                    if (str.equals("machuca")) {
                        z11 = 7;
                        break;
                    }
                    z11 = -1;
                    break;
                default:
                    z11 = -1;
                    break;
            }
            switch (z11) {
                case false:
                case true:
                case true:
                case true:
                case true:
                case true:
                case true:
                case true:
                    return true;
            }
        }
        if (i10 <= 27 && "HWEML".equals(d2.y.f11362b)) {
            return true;
        }
        String str2 = d2.y.f11364d;
        str2.getClass();
        switch (str2.hashCode()) {
            case -349662828:
                if (str2.equals("AFTJMST12")) {
                    z10 = false;
                    break;
                }
                z10 = -1;
                break;
            case -321033677:
                if (str2.equals("AFTKMST12")) {
                    z10 = true;
                    break;
                }
                z10 = -1;
                break;
            case 2006354:
                if (str2.equals("AFTA")) {
                    z10 = 2;
                    break;
                }
                z10 = -1;
                break;
            case 2006367:
                if (str2.equals("AFTN")) {
                    z10 = 3;
                    break;
                }
                z10 = -1;
                break;
            case 2006371:
                if (str2.equals("AFTR")) {
                    z10 = 4;
                    break;
                }
                z10 = -1;
                break;
            case 1785421873:
                if (str2.equals("AFTEU011")) {
                    z10 = 5;
                    break;
                }
                z10 = -1;
                break;
            case 1785421876:
                if (str2.equals("AFTEU014")) {
                    z10 = 6;
                    break;
                }
                z10 = -1;
                break;
            case 1798172390:
                if (str2.equals("AFTSO001")) {
                    z10 = 7;
                    break;
                }
                z10 = -1;
                break;
            case 2119412532:
                if (str2.equals("AFTEUFF014")) {
                    z10 = 8;
                    break;
                }
                z10 = -1;
                break;
            default:
                z10 = -1;
                break;
        }
        switch (z10) {
            case false:
            case true:
            case true:
            case true:
            case true:
            case true:
            case true:
            case true:
            case true:
                return true;
            default:
                if (i10 <= 26) {
                    String str3 = d2.y.f11362b;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            if (str3.equals("GIONEE_SWW1609")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -2144781185:
                            if (str3.equals("GIONEE_SWW1627")) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -2144781160:
                            if (str3.equals("GIONEE_SWW1631")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -2097309513:
                            if (str3.equals("K50a40")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -2022874474:
                            if (str3.equals("CP8676_I02")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1978993182:
                            if (str3.equals("NX541J")) {
                                c10 = 5;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1978990237:
                            if (str3.equals("NX573J")) {
                                c10 = 6;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1936688988:
                            break;
                        case -1936688066:
                            if (str3.equals("PGN610")) {
                                c10 = '\b';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1936688065:
                            if (str3.equals("PGN611")) {
                                c10 = '\t';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1931988508:
                            if (str3.equals("AquaPowerM")) {
                                c10 = '\n';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1885099851:
                            if (str3.equals("RAIJIN")) {
                                c10 = 11;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1696512866:
                            if (str3.equals("XT1663")) {
                                c10 = '\f';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1680025915:
                            if (str3.equals("ComioS1")) {
                                c10 = '\r';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1615810839:
                            if (str3.equals("Phantom6")) {
                                c10 = 14;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1600724499:
                            if (str3.equals("pacificrim")) {
                                c10 = 15;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1554255044:
                            if (str3.equals("vernee_M5")) {
                                c10 = 16;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1481772737:
                            if (str3.equals("panell_dl")) {
                                c10 = 17;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1481772730:
                            if (str3.equals("panell_ds")) {
                                c10 = 18;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1481772729:
                            if (str3.equals("panell_dt")) {
                                c10 = 19;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1320080169:
                            if (str3.equals("GiONEE_GBL7319")) {
                                c10 = 20;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1217592143:
                            if (str3.equals("BRAVIA_ATV2")) {
                                c10 = 21;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1180384755:
                            if (str3.equals("iris60")) {
                                c10 = 22;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1139198265:
                            if (str3.equals("Slate_Pro")) {
                                c10 = 23;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1052835013:
                            if (str3.equals("namath")) {
                                c10 = 24;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -993250464:
                            if (str3.equals("A10-70F")) {
                                c10 = 25;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -993250458:
                            if (str3.equals("A10-70L")) {
                                c10 = 26;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -965403638:
                            if (str3.equals("s905x018")) {
                                c10 = 27;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -958336948:
                            if (str3.equals("ELUGA_Ray_X")) {
                                c10 = 28;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -879245230:
                            if (str3.equals("tcl_eu")) {
                                c10 = 29;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -842500323:
                            if (str3.equals("nicklaus_f")) {
                                c10 = 30;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -821392978:
                            if (str3.equals("A7000-a")) {
                                c10 = 31;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -797483286:
                            if (str3.equals("SVP-DTV15")) {
                                c10 = ' ';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -794946968:
                            if (str3.equals("watson")) {
                                c10 = '!';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -788334647:
                            if (str3.equals("whyred")) {
                                c10 = '\"';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -782144577:
                            if (str3.equals("OnePlus5T")) {
                                c10 = '#';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -575125681:
                            if (str3.equals("GiONEE_CBL7513")) {
                                c10 = '$';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -521118391:
                            if (str3.equals("GIONEE_GBL7360")) {
                                c10 = '%';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -430914369:
                            if (str3.equals("Pixi4-7_3G")) {
                                c10 = '&';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -290434366:
                            if (str3.equals("taido_row")) {
                                c10 = '\'';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -282781963:
                            if (str3.equals("BLACK-1X")) {
                                c10 = '(';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -277133239:
                            if (str3.equals("Z12_PRO")) {
                                c10 = ')';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -173639913:
                            if (str3.equals("ELUGA_A3_Pro")) {
                                c10 = '*';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -56598463:
                            if (str3.equals("woods_fn")) {
                                c10 = '+';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2126:
                            if (str3.equals("C1")) {
                                c10 = ',';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2564:
                            if (str3.equals("Q5")) {
                                c10 = '-';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2715:
                            if (str3.equals("V1")) {
                                c10 = '.';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2719:
                            if (str3.equals("V5")) {
                                c10 = '/';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3091:
                            if (str3.equals("b5")) {
                                c10 = '0';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3483:
                            if (str3.equals("mh")) {
                                c10 = '1';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 73405:
                            if (str3.equals("JGZ")) {
                                c10 = '2';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 75537:
                            if (str3.equals("M04")) {
                                c10 = '3';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 75739:
                            if (str3.equals("M5c")) {
                                c10 = '4';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 76779:
                            if (str3.equals("MX6")) {
                                c10 = '5';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 78669:
                            if (str3.equals("P85")) {
                                c10 = '6';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 79305:
                            if (str3.equals("PLE")) {
                                c10 = '7';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 80618:
                            if (str3.equals("QX1")) {
                                c10 = '8';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 88274:
                            if (str3.equals("Z80")) {
                                c10 = '9';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 98846:
                            if (str3.equals("cv1")) {
                                c10 = ':';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 98848:
                            if (str3.equals("cv3")) {
                                c10 = ';';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 99329:
                            if (str3.equals("deb")) {
                                c10 = '<';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 101481:
                            if (str3.equals("flo")) {
                                c10 = '=';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1513190:
                            if (str3.equals("1601")) {
                                c10 = '>';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1514184:
                            if (str3.equals("1713")) {
                                c10 = '?';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1514185:
                            if (str3.equals("1714")) {
                                c10 = '@';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2133089:
                            if (str3.equals("F01H")) {
                                c10 = 'A';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2133091:
                            if (str3.equals("F01J")) {
                                c10 = 'B';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2133120:
                            if (str3.equals("F02H")) {
                                c10 = 'C';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2133151:
                            if (str3.equals("F03H")) {
                                c10 = 'D';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2133182:
                            if (str3.equals("F04H")) {
                                c10 = 'E';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2133184:
                            if (str3.equals("F04J")) {
                                c10 = 'F';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2436959:
                            if (str3.equals("P681")) {
                                c10 = 'G';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2463773:
                            if (str3.equals("Q350")) {
                                c10 = 'H';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2464648:
                            if (str3.equals("Q427")) {
                                c10 = 'I';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2689555:
                            if (str3.equals("XE2X")) {
                                c10 = 'J';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3154429:
                            if (str3.equals("fugu")) {
                                c10 = 'K';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3284551:
                            if (str3.equals("kate")) {
                                c10 = 'L';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3351335:
                            if (str3.equals("mido")) {
                                c10 = 'M';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3386211:
                            if (str3.equals("p212")) {
                                c10 = 'N';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 41325051:
                            if (str3.equals("MEIZU_M5")) {
                                c10 = 'O';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 51349633:
                            if (str3.equals("601LV")) {
                                c10 = 'P';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 51350594:
                            if (str3.equals("602LV")) {
                                c10 = 'Q';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 55178625:
                            if (str3.equals("Aura_Note_2")) {
                                c10 = 'R';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 61542055:
                            if (str3.equals("A1601")) {
                                c10 = 'S';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 65355429:
                            if (str3.equals("E5643")) {
                                c10 = 'T';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66214468:
                            if (str3.equals("F3111")) {
                                c10 = 'U';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66214470:
                            if (str3.equals("F3113")) {
                                c10 = 'V';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66214473:
                            if (str3.equals("F3116")) {
                                c10 = 'W';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66215429:
                            if (str3.equals("F3211")) {
                                c10 = 'X';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66215431:
                            if (str3.equals("F3213")) {
                                c10 = 'Y';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66215433:
                            if (str3.equals("F3215")) {
                                c10 = 'Z';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 66216390:
                            if (str3.equals("F3311")) {
                                c10 = '[';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 76402249:
                            if (str3.equals("PRO7S")) {
                                c10 = '\\';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 76404105:
                            if (str3.equals("Q4260")) {
                                c10 = ']';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 76404911:
                            if (str3.equals("Q4310")) {
                                c10 = '^';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 80963634:
                            if (str3.equals("V23GB")) {
                                c10 = '_';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 82882791:
                            if (str3.equals("X3_HK")) {
                                c10 = '`';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 98715550:
                            if (str3.equals("i9031")) {
                                c10 = 'a';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 101370885:
                            if (str3.equals("l5460")) {
                                c10 = 'b';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 102844228:
                            if (str3.equals("le_x6")) {
                                c10 = 'c';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 165221241:
                            if (str3.equals("A2016a40")) {
                                c10 = 'd';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 182191441:
                            if (str3.equals("CPY83_I00")) {
                                c10 = 'e';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 245388979:
                            if (str3.equals("marino_f")) {
                                c10 = 'f';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 287431619:
                            if (str3.equals("griffin")) {
                                c10 = 'g';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 307593612:
                            if (str3.equals("A7010a48")) {
                                c10 = 'h';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 308517133:
                            if (str3.equals("A7020a48")) {
                                c10 = 'i';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 316215098:
                            if (str3.equals("TB3-730F")) {
                                c10 = 'j';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 316215116:
                            if (str3.equals("TB3-730X")) {
                                c10 = 'k';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 316246811:
                            if (str3.equals("TB3-850F")) {
                                c10 = 'l';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 316246818:
                            if (str3.equals("TB3-850M")) {
                                c10 = 'm';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 407160593:
                            if (str3.equals("Pixi5-10_4G")) {
                                c10 = 'n';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 507412548:
                            if (str3.equals("QM16XE_U")) {
                                c10 = 'o';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 793982701:
                            if (str3.equals("GIONEE_WBL5708")) {
                                c10 = 'p';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 794038622:
                            if (str3.equals("GIONEE_WBL7365")) {
                                c10 = 'q';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 794040393:
                            if (str3.equals("GIONEE_WBL7519")) {
                                c10 = 'r';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 835649806:
                            if (str3.equals("manning")) {
                                c10 = 's';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 917340916:
                            if (str3.equals("A7000plus")) {
                                c10 = 't';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 958008161:
                            if (str3.equals("j2xlteins")) {
                                c10 = 'u';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1060579533:
                            if (str3.equals("panell_d")) {
                                c10 = 'v';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1150207623:
                            if (str3.equals("LS-5017")) {
                                c10 = 'w';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1176899427:
                            if (str3.equals("itel_S41")) {
                                c10 = 'x';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1280332038:
                            if (str3.equals("hwALE-H")) {
                                c10 = 'y';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1306947716:
                            if (str3.equals("EverStar_S")) {
                                c10 = 'z';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1349174697:
                            if (str3.equals("htc_e56ml_dtul")) {
                                c10 = '{';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1522194893:
                            if (str3.equals("woods_f")) {
                                c10 = '|';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1691543273:
                            if (str3.equals("CPH1609")) {
                                c10 = '}';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1691544261:
                            if (str3.equals("CPH1715")) {
                                c10 = '~';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1709443163:
                            if (str3.equals("iball8735_9806")) {
                                c10 = 127;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1865889110:
                            if (str3.equals("santoni")) {
                                c10 = 128;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1906253259:
                            if (str3.equals("PB2-670M")) {
                                c10 = 129;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1977196784:
                            if (str3.equals("Infinix-X572")) {
                                c10 = 130;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2006372676:
                            if (str3.equals("BRAVIA_ATV3_4K")) {
                                c10 = 131;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2019281702:
                            if (str3.equals("DM-01K")) {
                                c10 = 132;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2029784656:
                            if (str3.equals("HWBLN-H")) {
                                c10 = 133;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2030379515:
                            if (str3.equals("HWCAM-H")) {
                                c10 = 134;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2033393791:
                            if (str3.equals("ASUS_X00AD_2")) {
                                c10 = 135;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2047190025:
                            if (str3.equals("ELUGA_Note")) {
                                c10 = 136;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2047252157:
                            if (str3.equals("ELUGA_Prim")) {
                                c10 = 137;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2048319463:
                            if (str3.equals("HWVNS-H")) {
                                c10 = 138;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 2048855701:
                            if (str3.equals("HWWAS-H")) {
                                c10 = 139;
                                break;
                            }
                            c10 = 65535;
                            break;
                        default:
                            c10 = 65535;
                            break;
                    }
                    switch (c10) {
                        default:
                            str2.getClass();
                            if (!str2.equals("JSN-L21")) {
                            }
                            break;
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case ' ':
                        case '!':
                        case '\"':
                        case '#':
                        case '$':
                        case '%':
                        case '&':
                        case '\'':
                        case '(':
                        case ')':
                        case '*':
                        case '+':
                        case ',':
                        case '-':
                        case '.':
                        case '/':
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                        case ':':
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                        case '?':
                        case '@':
                        case 'A':
                        case 'B':
                        case 'C':
                        case 'D':
                        case 'E':
                        case 'F':
                        case 'G':
                        case 'H':
                        case 'I':
                        case 'J':
                        case 'K':
                        case 'L':
                        case 'M':
                        case 'N':
                        case 'O':
                        case 'P':
                        case 'Q':
                        case 'R':
                        case 'S':
                        case 'T':
                        case 'U':
                        case 'V':
                        case 'W':
                        case 'X':
                        case 'Y':
                        case 'Z':
                        case '[':
                        case '\\':
                        case ']':
                        case '^':
                        case '_':
                        case '`':
                        case 'a':
                        case 'b':
                        case 'c':
                        case 'd':
                        case 'e':
                        case 'f':
                        case 'g':
                        case 'h':
                        case 'i':
                        case 'j':
                        case 'k':
                        case 'l':
                        case 'm':
                        case 'n':
                        case 'o':
                        case 'p':
                        case 'q':
                        case 'r':
                        case 's':
                        case 't':
                        case 'u':
                        case 'v':
                        case 'w':
                        case 'x':
                        case 'y':
                        case 'z':
                        case '{':
                        case '|':
                        case '}':
                        case '~':
                        case ModuleDescriptor.MODULE_VERSION /* 127 */:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0070, code lost:
    
        if (r4.equals("video/hevc") == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int D0(androidx.media3.common.i iVar, androidx.media3.exoplayer.mediacodec.d dVar) {
        int i10;
        int intValue;
        int i11 = iVar.f3977y;
        if (i11 == -1 || (i10 = iVar.f3978z) == -1) {
            return -1;
        }
        String str = iVar.f3973t;
        char c10 = 2;
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> d5 = MediaCodecUtil.d(iVar);
            if (d5 != null && ((intValue = ((Integer) d5.first).intValue()) == 512 || intValue == 1 || intValue == 2)) {
                str = "video/avc";
            } else {
                str = "video/hevc";
            }
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1662735862:
                if (str.equals("video/av01")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -1662541442:
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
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
            case 1:
            case 3:
            case 5:
                return ((i11 * i10) * 3) / 4;
            case 2:
                return Math.max(2097152, ((i11 * i10) * 3) / 4);
            case 4:
                String str2 = d2.y.f11364d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(d2.y.f11363c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && dVar.f4868f)))) {
                    return -1;
                }
                return (((((((i10 + 16) - 1) / 16) * (((i11 + 16) - 1) / 16)) * 16) * 16) * 3) / 4;
            case 6:
                return ((i11 * i10) * 3) / 8;
            default:
                return -1;
        }
    }

    public static t E0(Context context, androidx.media3.exoplayer.mediacodec.e eVar, androidx.media3.common.i iVar, boolean z10, boolean z11) {
        String str = iVar.f3973t;
        if (str == null) {
            t.b bVar = t.f35504b;
            return n0.f35468e;
        }
        List<androidx.media3.exoplayer.mediacodec.d> a10 = eVar.a(str, z10, z11);
        String b9 = MediaCodecUtil.b(iVar);
        if (b9 == null) {
            return t.q(a10);
        }
        List<androidx.media3.exoplayer.mediacodec.d> a11 = eVar.a(b9, z10, z11);
        if (d2.y.f11361a >= 26 && "video/dolby-vision".equals(iVar.f3973t) && !a11.isEmpty() && !a.a(context)) {
            return t.q(a11);
        }
        t.b bVar2 = t.f35504b;
        t.a aVar = new t.a();
        aVar.d(a10);
        aVar.d(a11);
        return aVar.e();
    }

    public static int F0(androidx.media3.common.i iVar, androidx.media3.exoplayer.mediacodec.d dVar) {
        if (iVar.u != -1) {
            List<byte[]> list = iVar.f3974v;
            int size = list.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                i10 += list.get(i11).length;
            }
            return iVar.u + i10;
        }
        return D0(iVar, dVar);
    }

    public final void A0() {
        androidx.media3.exoplayer.mediacodec.c cVar;
        this.X0 = false;
        if (d2.y.f11361a >= 23 && this.f37887q1 && (cVar = this.O) != null) {
            this.f37888s1 = new c(cVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e
    public final void B() {
        l.a aVar = this.M0;
        this.f37886p1 = null;
        A0();
        this.V0 = false;
        this.f37888s1 = null;
        int i10 = 7;
        try {
            super.B();
            h2.f fVar = this.F0;
            aVar.getClass();
            synchronized (fVar) {
            }
            Handler handler = aVar.f37955a;
            if (handler != null) {
                handler.post(new s1.a(i10, aVar, fVar));
            }
        } catch (Throwable th2) {
            h2.f fVar2 = this.F0;
            aVar.getClass();
            synchronized (fVar2) {
                Handler handler2 = aVar.f37955a;
                if (handler2 != null) {
                    handler2.post(new s1.a(i10, aVar, fVar2));
                }
                throw th2;
            }
        }
    }

    @Override // h2.e
    public final void C(boolean z10, boolean z11) {
        boolean z12;
        this.F0 = new h2.f();
        g1 g1Var = this.f15232c;
        g1Var.getClass();
        boolean z13 = g1Var.f15263a;
        if (z13 && this.r1 == 0) {
            z12 = false;
        } else {
            z12 = true;
        }
        ac.g.i(z12);
        if (this.f37887q1 != z13) {
            this.f37887q1 = z13;
            o0();
        }
        h2.f fVar = this.F0;
        l.a aVar = this.M0;
        Handler handler = aVar.f37955a;
        if (handler != null) {
            handler.post(new q(7, aVar, fVar));
        }
        this.Y0 = z11;
        this.Z0 = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e
    public final void D(long j10, boolean z10) {
        super.D(j10, z10);
        A0();
        g gVar = this.L0;
        gVar.f37929m = 0L;
        gVar.f37932p = -1L;
        gVar.f37930n = -1L;
        long j11 = -9223372036854775807L;
        this.f37877g1 = -9223372036854775807L;
        this.f37871a1 = -9223372036854775807L;
        this.f37875e1 = 0;
        if (z10) {
            long j12 = this.N0;
            if (j12 > 0) {
                j11 = SystemClock.elapsedRealtime() + j12;
            }
            this.f37872b1 = j11;
            return;
        }
        this.f37872b1 = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h2.e
    public final void E() {
        try {
            try {
                M();
                o0();
            } finally {
                DrmSession.e(this.I, null);
                this.I = null;
            }
        } finally {
            z2.c cVar = this.U0;
            if (cVar != null) {
                if (this.T0 == cVar) {
                    this.T0 = null;
                }
                cVar.release();
                this.U0 = null;
            }
        }
    }

    @Override // h2.e
    public final void F() {
        this.f37874d1 = 0;
        this.f37873c1 = SystemClock.elapsedRealtime();
        this.f37878h1 = SystemClock.elapsedRealtime() * 1000;
        this.f37879i1 = 0L;
        this.f37880j1 = 0;
        g gVar = this.L0;
        gVar.f37921d = true;
        gVar.f37929m = 0L;
        gVar.f37932p = -1L;
        gVar.f37930n = -1L;
        g.b bVar = gVar.f37919b;
        if (bVar != null) {
            g.e eVar = gVar.f37920c;
            eVar.getClass();
            eVar.f37939b.sendEmptyMessage(1);
            bVar.a(new a1.g(gVar, 3));
        }
        gVar.c(false);
    }

    @Override // h2.e
    public final void G() {
        this.f37872b1 = -9223372036854775807L;
        G0();
        final int i10 = this.f37880j1;
        if (i10 != 0) {
            final long j10 = this.f37879i1;
            final l.a aVar = this.M0;
            Handler handler = aVar.f37955a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z2.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a aVar2 = aVar;
                        aVar2.getClass();
                        int i11 = d2.y.f11361a;
                        aVar2.f37956b.e(i10, j10);
                    }
                });
            }
            this.f37879i1 = 0L;
            this.f37880j1 = 0;
        }
        g gVar = this.L0;
        gVar.f37921d = false;
        g.b bVar = gVar.f37919b;
        if (bVar != null) {
            bVar.b();
            g.e eVar = gVar.f37920c;
            eVar.getClass();
            eVar.f37939b.sendEmptyMessage(2);
        }
        gVar.a();
    }

    public final void G0() {
        if (this.f37874d1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            final long j10 = elapsedRealtime - this.f37873c1;
            final int i10 = this.f37874d1;
            final l.a aVar = this.M0;
            Handler handler = aVar.f37955a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z2.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a aVar2 = aVar;
                        aVar2.getClass();
                        int i11 = d2.y.f11361a;
                        aVar2.f37956b.j(i10, j10);
                    }
                });
            }
            this.f37874d1 = 0;
            this.f37873c1 = elapsedRealtime;
        }
    }

    public final void H0() {
        this.Z0 = true;
        if (!this.X0) {
            this.X0 = true;
            Surface surface = this.T0;
            l.a aVar = this.M0;
            Handler handler = aVar.f37955a;
            if (handler != null) {
                handler.post(new i(aVar, surface, SystemClock.elapsedRealtime()));
            }
            this.V0 = true;
        }
    }

    public final void I0() {
        int i10 = this.f37882l1;
        if (i10 != -1 || this.f37883m1 != -1) {
            y yVar = this.f37886p1;
            if (yVar == null || yVar.f4322a != i10 || yVar.f4323b != this.f37883m1 || yVar.f4324c != this.f37884n1 || yVar.f4325d != this.f37885o1) {
                y yVar2 = new y(this.f37885o1, this.f37882l1, this.f37883m1, this.f37884n1);
                this.f37886p1 = yVar2;
                l.a aVar = this.M0;
                Handler handler = aVar.f37955a;
                if (handler != null) {
                    handler.post(new l0.g(5, aVar, yVar2));
                }
            }
        }
    }

    public final void J0(androidx.media3.exoplayer.mediacodec.c cVar, int i10) {
        I0();
        mp.t.c("releaseOutputBuffer");
        cVar.k(i10, true);
        mp.t.o();
        this.f37878h1 = SystemClock.elapsedRealtime() * 1000;
        this.F0.f15247e++;
        this.f37875e1 = 0;
        H0();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final h2.g K(androidx.media3.exoplayer.mediacodec.d dVar, androidx.media3.common.i iVar, androidx.media3.common.i iVar2) {
        int i10;
        h2.g b9 = dVar.b(iVar, iVar2);
        C0543b c0543b = this.Q0;
        int i11 = c0543b.f37889a;
        int i12 = iVar2.f3977y;
        int i13 = b9.f15260e;
        if (i12 > i11 || iVar2.f3978z > c0543b.f37890b) {
            i13 |= 256;
        }
        if (F0(iVar2, dVar) > this.Q0.f37891c) {
            i13 |= 64;
        }
        int i14 = i13;
        String str = dVar.f4863a;
        if (i14 != 0) {
            i10 = 0;
        } else {
            i10 = b9.f15259d;
        }
        return new h2.g(str, iVar, iVar2, i10, i14);
    }

    public final void K0(androidx.media3.exoplayer.mediacodec.c cVar, int i10, long j10) {
        I0();
        mp.t.c("releaseOutputBuffer");
        cVar.f(i10, j10);
        mp.t.o();
        this.f37878h1 = SystemClock.elapsedRealtime() * 1000;
        this.F0.f15247e++;
        this.f37875e1 = 0;
        H0();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final MediaCodecDecoderException L(IllegalStateException illegalStateException, androidx.media3.exoplayer.mediacodec.d dVar) {
        return new MediaCodecVideoDecoderException(illegalStateException, dVar, this.T0);
    }

    public final boolean L0(androidx.media3.exoplayer.mediacodec.d dVar) {
        boolean z10;
        if (d2.y.f11361a < 23 || this.f37887q1 || B0(dVar.f4863a)) {
            return false;
        }
        if (dVar.f4868f) {
            Context context = this.K0;
            int i10 = z2.c.f37894d;
            synchronized (z2.c.class) {
                if (!z2.c.f37895e) {
                    z2.c.f37894d = z2.c.a(context);
                    z2.c.f37895e = true;
                }
                if (z2.c.f37894d != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public final void M0(androidx.media3.exoplayer.mediacodec.c cVar, int i10) {
        mp.t.c("skipVideoBuffer");
        cVar.k(i10, false);
        mp.t.o();
        this.F0.f15248f++;
    }

    public final void N0(int i10, int i11) {
        h2.f fVar = this.F0;
        fVar.h += i10;
        int i12 = i10 + i11;
        fVar.f15249g += i12;
        this.f37874d1 += i12;
        int i13 = this.f37875e1 + i12;
        this.f37875e1 = i13;
        fVar.f15250i = Math.max(i13, fVar.f15250i);
        int i14 = this.O0;
        if (i14 > 0 && this.f37874d1 >= i14) {
            G0();
        }
    }

    public final void O0(long j10) {
        h2.f fVar = this.F0;
        fVar.f15252k += j10;
        fVar.f15253l++;
        this.f37879i1 += j10;
        this.f37880j1++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean T() {
        if (this.f37887q1 && d2.y.f11361a < 23) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float U(float f10, androidx.media3.common.i[] iVarArr) {
        float f11 = -1.0f;
        for (androidx.media3.common.i iVar : iVarArr) {
            float f12 = iVar.A;
            if (f12 != -1.0f) {
                f11 = Math.max(f11, f12);
            }
        }
        if (f11 == -1.0f) {
            return -1.0f;
        }
        return f11 * f10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final ArrayList V(androidx.media3.exoplayer.mediacodec.e eVar, androidx.media3.common.i iVar, boolean z10) {
        t E0 = E0(this.K0, eVar, iVar, z10, this.f37887q1);
        Pattern pattern = MediaCodecUtil.f4842a;
        ArrayList arrayList = new ArrayList(E0);
        Collections.sort(arrayList, new p2.j(new a1.c(iVar, 6), 0));
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final c.a X(androidx.media3.exoplayer.mediacodec.d dVar, androidx.media3.common.i iVar, MediaCrypto mediaCrypto, float f10) {
        String str;
        int i10;
        int i11;
        androidx.media3.common.e eVar;
        C0543b c0543b;
        boolean z10;
        int i12;
        int i13;
        Point point;
        float f11;
        int i14;
        int i15;
        Point point2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i16;
        boolean z11;
        int i17;
        boolean z12;
        Pair<Integer, Integer> d5;
        int D0;
        z2.c cVar = this.U0;
        if (cVar != null && cVar.f37896a != dVar.f4868f) {
            if (this.T0 == cVar) {
                this.T0 = null;
            }
            cVar.release();
            this.U0 = null;
        }
        String str2 = dVar.f4865c;
        androidx.media3.common.i[] iVarArr = this.f15237p;
        iVarArr.getClass();
        int i18 = iVar.f3977y;
        int F0 = F0(iVar, dVar);
        int length = iVarArr.length;
        float f12 = iVar.A;
        int i19 = iVar.f3977y;
        androidx.media3.common.e eVar2 = iVar.F;
        int i20 = iVar.f3978z;
        if (length == 1) {
            if (F0 != -1 && (D0 = D0(iVar, dVar)) != -1) {
                F0 = Math.min((int) (F0 * 1.5f), D0);
            }
            c0543b = new C0543b(i18, i20, F0);
            str = str2;
            i10 = i20;
            i11 = i19;
            eVar = eVar2;
        } else {
            int length2 = iVarArr.length;
            int i21 = i20;
            int i22 = 0;
            boolean z13 = false;
            while (i22 < length2) {
                androidx.media3.common.i iVar2 = iVarArr[i22];
                androidx.media3.common.i[] iVarArr2 = iVarArr;
                if (eVar2 != null && iVar2.F == null) {
                    i.a aVar = new i.a(iVar2);
                    aVar.f3999w = eVar2;
                    iVar2 = new androidx.media3.common.i(aVar);
                }
                if (dVar.b(iVar, iVar2).f15259d != 0) {
                    int i23 = iVar2.f3978z;
                    i16 = length2;
                    int i24 = iVar2.f3977y;
                    if (i24 != -1 && i23 != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    z13 |= z11;
                    int max = Math.max(i18, i24);
                    i21 = Math.max(i21, i23);
                    i18 = max;
                    F0 = Math.max(F0, F0(iVar2, dVar));
                } else {
                    i16 = length2;
                }
                i22++;
                iVarArr = iVarArr2;
                length2 = i16;
            }
            if (z13) {
                d2.k.f("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i18 + "x" + i21);
                if (i20 > i19) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i12 = i20;
                } else {
                    i12 = i19;
                }
                if (z10) {
                    i13 = i19;
                } else {
                    i13 = i20;
                }
                eVar = eVar2;
                i10 = i20;
                float f13 = i13 / i12;
                int[] iArr = f37868u1;
                str = str2;
                i11 = i19;
                int i25 = 0;
                while (i25 < 9) {
                    int i26 = iArr[i25];
                    int[] iArr2 = iArr;
                    int i27 = (int) (i26 * f13);
                    if (i26 <= i12 || i27 <= i13) {
                        break;
                    }
                    int i28 = i12;
                    int i29 = i13;
                    if (d2.y.f11361a >= 21) {
                        if (z10) {
                            i15 = i27;
                        } else {
                            i15 = i26;
                        }
                        if (!z10) {
                            i26 = i27;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = dVar.f4866d;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            f11 = f13;
                            point2 = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            f11 = f13;
                            point2 = new Point((((i15 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i26 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
                        }
                        if (dVar.f(point2.x, point2.y, f12)) {
                            point = point2;
                            break;
                        }
                        i25++;
                        iArr = iArr2;
                        i12 = i28;
                        i13 = i29;
                        f13 = f11;
                    } else {
                        f11 = f13;
                        try {
                            int i30 = (((i26 + 16) - 1) / 16) * 16;
                            int i31 = (((i27 + 16) - 1) / 16) * 16;
                            if (i30 * i31 <= MediaCodecUtil.i()) {
                                if (z10) {
                                    i14 = i31;
                                } else {
                                    i14 = i30;
                                }
                                if (!z10) {
                                    i30 = i31;
                                }
                                point = new Point(i14, i30);
                            } else {
                                i25++;
                                iArr = iArr2;
                                i12 = i28;
                                i13 = i29;
                                f13 = f11;
                            }
                        } catch (MediaCodecUtil.DecoderQueryException unused) {
                        }
                    }
                }
                point = null;
                if (point != null) {
                    i18 = Math.max(i18, point.x);
                    i21 = Math.max(i21, point.y);
                    i.a aVar2 = new i.a(iVar);
                    aVar2.f3993p = i18;
                    aVar2.f3994q = i21;
                    F0 = Math.max(F0, D0(new androidx.media3.common.i(aVar2), dVar));
                    d2.k.f("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i18 + "x" + i21);
                }
            } else {
                str = str2;
                i10 = i20;
                i11 = i19;
                eVar = eVar2;
            }
            c0543b = new C0543b(i18, i21, F0);
        }
        this.Q0 = c0543b;
        if (this.f37887q1) {
            i17 = this.r1;
        } else {
            i17 = 0;
        }
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i11);
        mediaFormat.setInteger("height", i10);
        aj.t.a0(mediaFormat, iVar.f3974v);
        if (f12 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f12);
        }
        aj.t.V(mediaFormat, "rotation-degrees", iVar.B);
        if (eVar != null) {
            androidx.media3.common.e eVar3 = eVar;
            aj.t.V(mediaFormat, "color-transfer", eVar3.f3922c);
            aj.t.V(mediaFormat, "color-standard", eVar3.f3920a);
            aj.t.V(mediaFormat, "color-range", eVar3.f3921b);
            byte[] bArr = eVar3.f3923d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(iVar.f3973t) && (d5 = MediaCodecUtil.d(iVar)) != null) {
            aj.t.V(mediaFormat, "profile", ((Integer) d5.first).intValue());
        }
        mediaFormat.setInteger("max-width", c0543b.f37889a);
        mediaFormat.setInteger("max-height", c0543b.f37890b);
        aj.t.V(mediaFormat, "max-input-size", c0543b.f37891c);
        if (d2.y.f11361a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (this.P0) {
            z12 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z12 = true;
        }
        if (i17 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z12);
            mediaFormat.setInteger("audio-session-id", i17);
        }
        if (this.T0 == null) {
            if (L0(dVar)) {
                if (this.U0 == null) {
                    this.U0 = z2.c.b(this.K0, dVar.f4868f);
                }
                this.T0 = this.U0;
            } else {
                throw new IllegalStateException();
            }
        }
        return new c.a(dVar, mediaFormat, iVar, this.T0, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void Y(DecoderInputBuffer decoderInputBuffer) {
        if (!this.S0) {
            return;
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f4393f;
        byteBuffer.getClass();
        if (byteBuffer.remaining() >= 7) {
            byte b9 = byteBuffer.get();
            short s10 = byteBuffer.getShort();
            short s11 = byteBuffer.getShort();
            byte b10 = byteBuffer.get();
            byte b11 = byteBuffer.get();
            byteBuffer.position(0);
            if (b9 == -75 && s10 == 60 && s11 == 1 && b10 == 4) {
                if (b11 == 0 || b11 == 1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    androidx.media3.exoplayer.mediacodec.c cVar = this.O;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    cVar.e(bundle);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e1
    public final boolean b() {
        z2.c cVar;
        if (super.b() && (this.X0 || (((cVar = this.U0) != null && this.T0 == cVar) || this.O == null || this.f37887q1))) {
            this.f37872b1 = -9223372036854775807L;
            return true;
        }
        if (this.f37872b1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f37872b1) {
            return true;
        }
        this.f37872b1 = -9223372036854775807L;
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void c0(Exception exc) {
        d2.k.d("MediaCodecVideoRenderer", "Video codec error", exc);
        l.a aVar = this.M0;
        Handler handler = aVar.f37955a;
        if (handler != null) {
            handler.post(new m2.a(3, aVar, exc));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void d0(final String str, final long j10, final long j11) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        final l.a aVar = this.M0;
        Handler handler = aVar.f37955a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: z2.k
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    long j12 = j10;
                    long j13 = j11;
                    l lVar = l.a.this.f37956b;
                    int i10 = d2.y.f11361a;
                    lVar.v(j12, j13, str2);
                }
            });
        }
        this.R0 = B0(str);
        androidx.media3.exoplayer.mediacodec.d dVar = this.V;
        dVar.getClass();
        boolean z10 = false;
        if (d2.y.f11361a >= 29 && "video/x-vnd.on2.vp9".equals(dVar.f4864b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = dVar.f4866d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i10].profile == 16384) {
                    z10 = true;
                    break;
                }
                i10++;
            }
        }
        this.S0 = z10;
        if (d2.y.f11361a >= 23 && this.f37887q1) {
            androidx.media3.exoplayer.mediacodec.c cVar = this.O;
            cVar.getClass();
            this.f37888s1 = new c(cVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void e0(String str) {
        l.a aVar = this.M0;
        Handler handler = aVar.f37955a;
        if (handler != null) {
            handler.post(new q(8, aVar, str));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final h2.g f0(j0 j0Var) {
        h2.g f02 = super.f0(j0Var);
        androidx.media3.common.i iVar = (androidx.media3.common.i) j0Var.f15337c;
        l.a aVar = this.M0;
        Handler handler = aVar.f37955a;
        if (handler != null) {
            handler.post(new p0(1, aVar, iVar, f02));
        }
        return f02;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void g0(androidx.media3.common.i iVar, MediaFormat mediaFormat) {
        boolean z10;
        int integer;
        int integer2;
        androidx.media3.exoplayer.mediacodec.c cVar = this.O;
        if (cVar != null) {
            cVar.l(this.W0);
        }
        if (this.f37887q1) {
            this.f37882l1 = iVar.f3977y;
            this.f37883m1 = iVar.f3978z;
        } else {
            mediaFormat.getClass();
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
            } else {
                integer = mediaFormat.getInteger("width");
            }
            this.f37882l1 = integer;
            if (z10) {
                integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                integer2 = mediaFormat.getInteger("height");
            }
            this.f37883m1 = integer2;
        }
        float f10 = iVar.C;
        this.f37885o1 = f10;
        int i10 = d2.y.f11361a;
        int i11 = iVar.B;
        if (i10 >= 21) {
            if (i11 == 90 || i11 == 270) {
                int i12 = this.f37882l1;
                this.f37882l1 = this.f37883m1;
                this.f37883m1 = i12;
                this.f37885o1 = 1.0f / f10;
            }
        } else {
            this.f37884n1 = i11;
        }
        g gVar = this.L0;
        gVar.f37923f = iVar.A;
        z2.a aVar = gVar.f37918a;
        aVar.f37856a.c();
        aVar.f37857b.c();
        aVar.f37858c = false;
        aVar.f37859d = -9223372036854775807L;
        aVar.f37860e = 0;
        gVar.b();
    }

    @Override // h2.e1, h2.f1
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void i0(long j10) {
        super.i0(j10);
        if (!this.f37887q1) {
            this.f37876f1--;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void j0() {
        A0();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void k0(DecoderInputBuffer decoderInputBuffer) {
        boolean z10 = this.f37887q1;
        if (!z10) {
            this.f37876f1++;
        }
        if (d2.y.f11361a < 23 && z10) {
            long j10 = decoderInputBuffer.f4392e;
            z0(j10);
            I0();
            this.F0.f15247e++;
            H0();
            i0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e1
    public final void m(float f10, float f11) {
        super.m(f10, f11);
        g gVar = this.L0;
        gVar.f37925i = f10;
        gVar.f37929m = 0L;
        gVar.f37932p = -1L;
        gVar.f37930n = -1L;
        gVar.c(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r1 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0133, code lost:
    
        if (r1 != false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0161  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m0(long j10, long j11, androidx.media3.exoplayer.mediacodec.c cVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, androidx.media3.common.i iVar) {
        boolean z12;
        boolean z13;
        boolean z14;
        long j13;
        long j14;
        long j15;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        long j16;
        long j17;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        int i13;
        cVar.getClass();
        if (this.f37871a1 == -9223372036854775807L) {
            this.f37871a1 = j10;
        }
        if (j12 != this.f37877g1) {
            g gVar = this.L0;
            long j18 = gVar.f37930n;
            if (j18 != -1) {
                gVar.f37932p = j18;
                gVar.f37933q = gVar.f37931o;
            }
            gVar.f37929m++;
            long j19 = j12 * 1000;
            z2.a aVar = gVar.f37918a;
            aVar.f37856a.b(j19);
            if (aVar.f37856a.a()) {
                aVar.f37858c = false;
            } else if (aVar.f37859d != -9223372036854775807L) {
                if (aVar.f37858c) {
                    a.C0542a c0542a = aVar.f37857b;
                    long j20 = c0542a.f37864d;
                    if (j20 == 0) {
                        z26 = false;
                    } else {
                        z26 = c0542a.f37867g[(int) ((j20 - 1) % 15)];
                    }
                }
                aVar.f37857b.c();
                aVar.f37857b.b(aVar.f37859d);
                aVar.f37858c = true;
                aVar.f37857b.b(j19);
            }
            if (aVar.f37858c && aVar.f37857b.a()) {
                a.C0542a c0542a2 = aVar.f37856a;
                aVar.f37856a = aVar.f37857b;
                aVar.f37857b = c0542a2;
                aVar.f37858c = false;
            }
            aVar.f37859d = j19;
            if (aVar.f37856a.a()) {
                i13 = 0;
            } else {
                i13 = aVar.f37860e + 1;
            }
            aVar.f37860e = i13;
            gVar.b();
            this.f37877g1 = j12;
        }
        long j21 = this.G0.f4840b;
        long j22 = j12 - j21;
        if (z10 && !z11) {
            M0(cVar, i10);
            return true;
        }
        double d5 = this.M;
        if (this.f15235f == 2) {
            z12 = true;
        } else {
            z12 = false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j23 = (long) ((j12 - j10) / d5);
        if (z12) {
            j23 -= elapsedRealtime - j11;
        }
        if (this.T0 == this.U0) {
            if (j23 < -30000) {
                z25 = true;
            } else {
                z25 = false;
            }
            if (!z25) {
                return false;
            }
            M0(cVar, i10);
            O0(j23);
            return true;
        }
        long j24 = elapsedRealtime - this.f37878h1;
        if (this.Z0 ? !this.X0 : !(!z12 && !this.Y0)) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (this.f37872b1 == -9223372036854775807L && j10 >= j21) {
            if (!z13) {
                if (z12) {
                    if (j23 < -30000) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z23 && j24 > 100000) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                }
            }
            z14 = true;
            if (!z14) {
                long nanoTime = System.nanoTime();
                f fVar = this.t1;
                if (fVar != null) {
                    fVar.e(j22, nanoTime, iVar, this.Q);
                }
                if (d2.y.f11361a >= 21) {
                    K0(cVar, i10, nanoTime);
                } else {
                    J0(cVar, i10);
                }
                O0(j23);
                return true;
            }
            if (!z12 || j10 == this.f37871a1) {
                return false;
            }
            long nanoTime2 = System.nanoTime();
            long j25 = (j23 * 1000) + nanoTime2;
            g gVar2 = this.L0;
            if (gVar2.f37932p != -1 && gVar2.f37918a.a()) {
                z2.a aVar2 = gVar2.f37918a;
                if (aVar2.a()) {
                    a.C0542a c0542a3 = aVar2.f37856a;
                    long j26 = c0542a3.f37865e;
                    if (j26 == 0) {
                        j17 = 0;
                    } else {
                        j17 = c0542a3.f37866f / j26;
                    }
                } else {
                    j17 = -9223372036854775807L;
                }
                j13 = nanoTime2;
                long j27 = gVar2.f37933q + (((float) ((gVar2.f37929m - gVar2.f37932p) * j17)) / gVar2.f37925i);
                if (Math.abs(j25 - j27) <= 20000000) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if (z22) {
                    j25 = j27;
                } else {
                    gVar2.f37929m = 0L;
                    gVar2.f37932p = -1L;
                    gVar2.f37930n = -1L;
                }
            } else {
                j13 = nanoTime2;
            }
            gVar2.f37930n = gVar2.f37929m;
            gVar2.f37931o = j25;
            g.e eVar = gVar2.f37920c;
            if (eVar != null && gVar2.f37927k != -9223372036854775807L) {
                long j28 = eVar.f37938a;
                if (j28 != -9223372036854775807L) {
                    long j29 = gVar2.f37927k;
                    long j30 = (((j25 - j28) / j29) * j29) + j28;
                    if (j25 <= j30) {
                        j16 = j30 - j29;
                    } else {
                        j16 = j30;
                        j30 = j29 + j30;
                    }
                    if (j30 - j25 >= j25 - j16) {
                        j30 = j16;
                    }
                    long j31 = j30 - gVar2.f37928l;
                    j14 = j13;
                    j25 = j31;
                    j15 = (j25 - j14) / 1000;
                    if (this.f37872b1 == -9223372036854775807L) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (j15 >= -500000) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (!z16 && !z11) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        o oVar = this.f15236i;
                        oVar.getClass();
                        int o10 = oVar.o(j10 - this.f15238q);
                        if (o10 == 0) {
                            z21 = false;
                        } else {
                            if (z15) {
                                h2.f fVar2 = this.F0;
                                fVar2.f15246d += o10;
                                fVar2.f15248f += this.f37876f1;
                            } else {
                                this.F0.f15251j++;
                                N0(o10, this.f37876f1);
                            }
                            if (R()) {
                                a0();
                            }
                            z21 = true;
                        }
                        if (z21) {
                            return false;
                        }
                    }
                    if (j15 >= -30000) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (!z18 && !z11) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (!z19) {
                        if (z15) {
                            M0(cVar, i10);
                            z20 = true;
                        } else {
                            mp.t.c("dropVideoBuffer");
                            cVar.k(i10, false);
                            mp.t.o();
                            z20 = true;
                            N0(0, 1);
                        }
                        O0(j15);
                        return z20;
                    }
                    if (d2.y.f11361a >= 21) {
                        if (j15 < 50000) {
                            if (j25 == this.f37881k1) {
                                M0(cVar, i10);
                            } else {
                                f fVar3 = this.t1;
                                if (fVar3 != null) {
                                    fVar3.e(j22, j25, iVar, this.Q);
                                }
                                K0(cVar, i10, j25);
                            }
                            O0(j15);
                            this.f37881k1 = j25;
                            return true;
                        }
                        return false;
                    }
                    if (j15 < 30000) {
                        if (j15 > 11000) {
                            try {
                                Thread.sleep((j15 - 10000) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        f fVar4 = this.t1;
                        if (fVar4 != null) {
                            fVar4.e(j22, j25, iVar, this.Q);
                        }
                        J0(cVar, i10);
                        O0(j15);
                        return true;
                    }
                    return false;
                }
            }
            j14 = j13;
            j15 = (j25 - j14) / 1000;
            if (this.f37872b1 == -9223372036854775807L) {
            }
            if (j15 >= -500000) {
            }
            if (!z16) {
            }
            z17 = false;
            if (z17) {
            }
            if (j15 >= -30000) {
            }
            if (!z18) {
            }
            z19 = false;
            if (!z19) {
            }
        }
        z14 = false;
        if (!z14) {
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void q0() {
        super.q0();
        this.f37876f1 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.view.Surface] */
    @Override // h2.e, h2.c1.b
    public final void r(int i10, Object obj) {
        z2.c cVar;
        Handler handler;
        z2.c cVar2;
        long j10;
        Handler handler2;
        int intValue;
        int i11 = 5;
        g gVar = this.L0;
        if (i10 != 1) {
            if (i10 != 7) {
                if (i10 != 10) {
                    if (i10 != 4) {
                        if (i10 == 5 && gVar.f37926j != (intValue = ((Integer) obj).intValue())) {
                            gVar.f37926j = intValue;
                            gVar.c(true);
                            return;
                        }
                        return;
                    }
                    int intValue2 = ((Integer) obj).intValue();
                    this.W0 = intValue2;
                    androidx.media3.exoplayer.mediacodec.c cVar3 = this.O;
                    if (cVar3 != null) {
                        cVar3.l(intValue2);
                        return;
                    }
                    return;
                }
                int intValue3 = ((Integer) obj).intValue();
                if (this.r1 != intValue3) {
                    this.r1 = intValue3;
                    if (this.f37887q1) {
                        o0();
                        return;
                    }
                    return;
                }
                return;
            }
            this.t1 = (f) obj;
            return;
        }
        if (obj instanceof Surface) {
            cVar = (Surface) obj;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            z2.c cVar4 = this.U0;
            if (cVar4 != null) {
                cVar = cVar4;
            } else {
                androidx.media3.exoplayer.mediacodec.d dVar = this.V;
                if (dVar != null && L0(dVar)) {
                    cVar = z2.c.b(this.K0, dVar.f4868f);
                    this.U0 = cVar;
                }
            }
        }
        Surface surface = this.T0;
        l.a aVar = this.M0;
        if (surface != cVar) {
            this.T0 = cVar;
            gVar.getClass();
            if (cVar instanceof z2.c) {
                cVar2 = null;
            } else {
                cVar2 = cVar;
            }
            if (gVar.f37922e != cVar2) {
                gVar.a();
                gVar.f37922e = cVar2;
                gVar.c(true);
            }
            this.V0 = false;
            int i12 = this.f15235f;
            androidx.media3.exoplayer.mediacodec.c cVar5 = this.O;
            if (cVar5 != null) {
                if (d2.y.f11361a >= 23 && cVar != null && !this.R0) {
                    cVar5.n(cVar);
                } else {
                    o0();
                    a0();
                }
            }
            if (cVar != null && cVar != this.U0) {
                y yVar = this.f37886p1;
                if (yVar != null && (handler2 = aVar.f37955a) != null) {
                    handler2.post(new l0.g(i11, aVar, yVar));
                }
                A0();
                if (i12 == 2) {
                    long j11 = this.N0;
                    if (j11 > 0) {
                        j10 = SystemClock.elapsedRealtime() + j11;
                    } else {
                        j10 = -9223372036854775807L;
                    }
                    this.f37872b1 = j10;
                    return;
                }
                return;
            }
            this.f37886p1 = null;
            A0();
            return;
        }
        if (cVar != null && cVar != this.U0) {
            y yVar2 = this.f37886p1;
            if (yVar2 != null && (handler = aVar.f37955a) != null) {
                handler.post(new l0.g(i11, aVar, yVar2));
            }
            if (this.V0) {
                Surface surface2 = this.T0;
                Handler handler3 = aVar.f37955a;
                if (handler3 != null) {
                    handler3.post(new i(aVar, surface2, SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean u0(androidx.media3.exoplayer.mediacodec.d dVar) {
        if (this.T0 == null && !L0(dVar)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int w0(androidx.media3.exoplayer.mediacodec.e eVar, androidx.media3.common.i iVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (!n.m(iVar.f3973t)) {
            return f1.k(0, 0, 0);
        }
        if (iVar.f3975w != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Context context = this.K0;
        t E0 = E0(context, eVar, iVar, z10, false);
        if (z10 && E0.isEmpty()) {
            E0 = E0(context, eVar, iVar, false, false);
        }
        if (E0.isEmpty()) {
            return f1.k(1, 0, 0);
        }
        int i15 = iVar.O;
        if (i15 != 0 && i15 != 2) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            return f1.k(2, 0, 0);
        }
        androidx.media3.exoplayer.mediacodec.d dVar = (androidx.media3.exoplayer.mediacodec.d) E0.get(0);
        boolean d5 = dVar.d(iVar);
        if (!d5) {
            for (int i16 = 1; i16 < E0.size(); i16++) {
                androidx.media3.exoplayer.mediacodec.d dVar2 = (androidx.media3.exoplayer.mediacodec.d) E0.get(i16);
                if (dVar2.d(iVar)) {
                    z12 = false;
                    d5 = true;
                    dVar = dVar2;
                    break;
                }
            }
        }
        z12 = true;
        if (d5) {
            i10 = 4;
        } else {
            i10 = 3;
        }
        if (dVar.e(iVar)) {
            i11 = 16;
        } else {
            i11 = 8;
        }
        if (dVar.f4869g) {
            i12 = 64;
        } else {
            i12 = 0;
        }
        if (z12) {
            i13 = 128;
        } else {
            i13 = 0;
        }
        if (d2.y.f11361a >= 26 && "video/dolby-vision".equals(iVar.f3973t) && !a.a(context)) {
            i13 = 256;
        }
        if (d5) {
            t E02 = E0(context, eVar, iVar, z10, true);
            if (!E02.isEmpty()) {
                Pattern pattern = MediaCodecUtil.f4842a;
                ArrayList arrayList = new ArrayList(E02);
                Collections.sort(arrayList, new p2.j(new a1.c(iVar, 6), 0));
                androidx.media3.exoplayer.mediacodec.d dVar3 = (androidx.media3.exoplayer.mediacodec.d) arrayList.get(0);
                if (dVar3.d(iVar) && dVar3.e(iVar)) {
                    i14 = 32;
                }
            }
        }
        return i10 | i11 | i14 | i12 | i13;
    }
}
