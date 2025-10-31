package q3;

import a0.f;
import ac.g;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.g;
import androidx.media3.common.i;
import b3.a;
import b3.a0;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.g0;
import b3.k;
import b3.n;
import b3.o;
import b3.p;
import b3.w;
import com.facebook.stetho.dumpapp.Framer;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import d2.l;
import d2.q;
import d2.y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import q3.a;
import xd.t;

/* compiled from: MatroskaExtractor.java */
/* loaded from: classes.dex */
public final class d implements n {

    /* renamed from: c0, reason: collision with root package name */
    public static final byte[] f28030c0 = {Framer.STDOUT_FRAME_PREFIX, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: d0, reason: collision with root package name */
    public static final byte[] f28031d0 = y.C("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] e0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: f0, reason: collision with root package name */
    public static final byte[] f28032f0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    public static final UUID g0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: h0, reason: collision with root package name */
    public static final Map<String, Integer> f28033h0;
    public long A;
    public long B;
    public l C;
    public l D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public long R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public int Y;
    public byte Z;

    /* renamed from: a, reason: collision with root package name */
    public final c f28034a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f28035a0;

    /* renamed from: b, reason: collision with root package name */
    public final e f28036b;

    /* renamed from: b0, reason: collision with root package name */
    public p f28037b0;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray<b> f28038c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f28039d;

    /* renamed from: e, reason: collision with root package name */
    public final q f28040e;

    /* renamed from: f, reason: collision with root package name */
    public final q f28041f;

    /* renamed from: g, reason: collision with root package name */
    public final q f28042g;
    public final q h;

    /* renamed from: i, reason: collision with root package name */
    public final q f28043i;

    /* renamed from: j, reason: collision with root package name */
    public final q f28044j;

    /* renamed from: k, reason: collision with root package name */
    public final q f28045k;

    /* renamed from: l, reason: collision with root package name */
    public final q f28046l;

    /* renamed from: m, reason: collision with root package name */
    public final q f28047m;

    /* renamed from: n, reason: collision with root package name */
    public final q f28048n;

    /* renamed from: o, reason: collision with root package name */
    public ByteBuffer f28049o;

    /* renamed from: p, reason: collision with root package name */
    public long f28050p;

    /* renamed from: q, reason: collision with root package name */
    public long f28051q;

    /* renamed from: r, reason: collision with root package name */
    public long f28052r;

    /* renamed from: s, reason: collision with root package name */
    public long f28053s;

    /* renamed from: t, reason: collision with root package name */
    public long f28054t;
    public b u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f28055v;

    /* renamed from: w, reason: collision with root package name */
    public int f28056w;

    /* renamed from: x, reason: collision with root package name */
    public long f28057x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f28058y;

    /* renamed from: z, reason: collision with root package name */
    public long f28059z;

    /* compiled from: MatroskaExtractor.java */
    /* loaded from: classes.dex */
    public final class a implements q3.b {
        public a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:365:0x087a, code lost:
        
            if (r0.o() == r1.getLeastSignificantBits()) goto L488;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:103:0x054a. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:112:0x08d7  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x08f0  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x08ff  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0acc  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x090b  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x0a41  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x0a43  */
        /* JADX WARN: Removed duplicated region for block: B:216:0x08f2  */
        /* JADX WARN: Removed duplicated region for block: B:355:0x0881  */
        /* JADX WARN: Removed duplicated region for block: B:358:0x08a8  */
        /* JADX WARN: Type inference failed for: r0v113 */
        /* JADX WARN: Type inference failed for: r0v114, types: [java.lang.Exception] */
        /* JADX WARN: Type inference failed for: r2v36 */
        /* JADX WARN: Type inference failed for: r2v38 */
        /* JADX WARN: Type inference failed for: r2v48 */
        /* JADX WARN: Type inference failed for: r2v49, types: [java.lang.Exception] */
        /* JADX WARN: Type inference failed for: r2v50, types: [int] */
        /* JADX WARN: Type inference failed for: r2v51 */
        /* JADX WARN: Type inference failed for: r2v66 */
        /* JADX WARN: Type inference failed for: r2v68 */
        /* JADX WARN: Type inference failed for: r2v69 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r6v41 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(int i10) {
            Object obj;
            char c10;
            Object obj2;
            boolean z10;
            b bVar;
            d dVar;
            char c11;
            b bVar2;
            int i11;
            int i12;
            List<byte[]> singletonList;
            boolean z11;
            int v4;
            ArrayList arrayList;
            String str;
            int i13;
            String str2;
            int i14;
            List<byte[]> list;
            ?? r22;
            Pair pair;
            List<byte[]> list2;
            List<byte[]> w10;
            String str3;
            List<byte[]> list3;
            String str4;
            String str5;
            String str6;
            String str7;
            List<byte[]> list4;
            int i15;
            String str8;
            int i16;
            i.a aVar;
            int i17;
            float f10;
            androidx.media3.common.e eVar;
            int i18;
            int i19;
            byte[] bArr;
            int i20;
            String str9;
            k a10;
            d0 bVar3;
            int i21;
            int i22;
            d dVar2 = d.this;
            g.j(dVar2.f28037b0);
            SparseArray<b> sparseArray = dVar2.f28038c;
            if (i10 != 160) {
                if (i10 != 174) {
                    if (i10 != 19899) {
                        if (i10 != 25152) {
                            if (i10 != 28032) {
                                if (i10 != 357149030) {
                                    if (i10 != 374648427) {
                                        if (i10 == 475249515) {
                                            if (!dVar2.f28055v) {
                                                p pVar = dVar2.f28037b0;
                                                l lVar = dVar2.C;
                                                l lVar2 = dVar2.D;
                                                if (dVar2.f28051q != -1 && dVar2.f28054t != -9223372036854775807L && lVar != null && (i21 = lVar.f11327a) != 0 && lVar2 != null && lVar2.f11327a == i21) {
                                                    int[] iArr = new int[i21];
                                                    long[] jArr = new long[i21];
                                                    long[] jArr2 = new long[i21];
                                                    long[] jArr3 = new long[i21];
                                                    for (int i23 = 0; i23 < i21; i23++) {
                                                        jArr3[i23] = lVar.b(i23);
                                                        jArr[i23] = lVar2.b(i23) + dVar2.f28051q;
                                                    }
                                                    int i24 = 0;
                                                    while (true) {
                                                        i22 = i21 - 1;
                                                        if (i24 >= i22) {
                                                            break;
                                                        }
                                                        int i25 = i24 + 1;
                                                        iArr[i24] = (int) (jArr[i25] - jArr[i24]);
                                                        jArr2[i24] = jArr3[i25] - jArr3[i24];
                                                        i24 = i25;
                                                    }
                                                    iArr[i22] = (int) ((dVar2.f28051q + dVar2.f28050p) - jArr[i22]);
                                                    long j10 = dVar2.f28054t - jArr3[i22];
                                                    jArr2[i22] = j10;
                                                    if (j10 <= 0) {
                                                        d2.k.f("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j10);
                                                        iArr = Arrays.copyOf(iArr, i22);
                                                        jArr = Arrays.copyOf(jArr, i22);
                                                        jArr2 = Arrays.copyOf(jArr2, i22);
                                                        jArr3 = Arrays.copyOf(jArr3, i22);
                                                    }
                                                    bVar3 = new b3.g(iArr, jArr, jArr2, jArr3);
                                                } else {
                                                    bVar3 = new d0.b(dVar2.f28054t);
                                                }
                                                pVar.l(bVar3);
                                                dVar2.f28055v = true;
                                            }
                                            dVar2.C = null;
                                            dVar2.D = null;
                                            return;
                                        }
                                        return;
                                    }
                                    if (sparseArray.size() != 0) {
                                        dVar2.f28037b0.o();
                                        return;
                                    }
                                    throw ParserException.a("No valid tracks were found", null);
                                }
                                if (dVar2.f28052r == -9223372036854775807L) {
                                    dVar2.f28052r = 1000000L;
                                }
                                long j11 = dVar2.f28053s;
                                if (j11 != -9223372036854775807L) {
                                    dVar2.f28054t = dVar2.l(j11);
                                    return;
                                }
                                return;
                            }
                            dVar2.d(i10);
                            b bVar4 = dVar2.u;
                            if (bVar4.h && bVar4.f28068i != null) {
                                throw ParserException.a("Combining encryption and compression is not supported", null);
                            }
                            return;
                        }
                        dVar2.d(i10);
                        b bVar5 = dVar2.u;
                        if (bVar5.h) {
                            f0.a aVar2 = bVar5.f28069j;
                            if (aVar2 != null) {
                                bVar5.f28071l = new androidx.media3.common.g(new g.b(a2.g.f147a, null, "video/webm", aVar2.f6470b));
                                return;
                            }
                            throw ParserException.a("Encrypted Track found but ContentEncKeyID was not found", null);
                        }
                        return;
                    }
                    int i26 = dVar2.f28056w;
                    if (i26 != -1) {
                        long j12 = dVar2.f28057x;
                        if (j12 != -1) {
                            if (i26 == 475249515) {
                                dVar2.f28059z = j12;
                                return;
                            }
                            return;
                        }
                    }
                    throw ParserException.a("Mandatory element SeekID or SeekPosition not found", null);
                }
                b bVar6 = dVar2.u;
                ac.g.j(bVar6);
                String str10 = bVar6.f28062b;
                if (str10 != null) {
                    Object obj3 = "V_MS/VFW/FOURCC";
                    Object obj4 = "A_MPEG/L3";
                    switch (str10.hashCode()) {
                        case -2095576542:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals("V_MPEG4/ISO/AP")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -2095575984:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals(obj)) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1985379776:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals("A_MS/ACM")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1784763192:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals("A_TRUEHD")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1730367663:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals("A_VORBIS")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1482641358:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals("A_MPEG/L2")) {
                                c10 = 5;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1482641357:
                            obj2 = obj4;
                            if (!str10.equals(obj2)) {
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                c10 = 65535;
                                break;
                            } else {
                                c10 = 6;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                        case -1373388978:
                            if (!str10.equals(obj3)) {
                                obj3 = obj3;
                                obj = "V_MPEG4/ISO/SP";
                                c10 = 65535;
                                break;
                            } else {
                                c10 = 7;
                                obj3 = obj3;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                        case -933872740:
                            obj = "V_MPEG4/ISO/SP";
                            if (str10.equals("S_DVBSUB")) {
                                c10 = '\b';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -538363189:
                            if (str10.equals("V_MPEG4/ISO/ASP")) {
                                c10 = '\t';
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case -538363109:
                            if (str10.equals("V_MPEG4/ISO/AVC")) {
                                c10 = '\n';
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case -425012669:
                            if (str10.equals("S_VOBSUB")) {
                                c10 = 11;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case -356037306:
                            if (str10.equals("A_DTS/LOSSLESS")) {
                                c10 = '\f';
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 62923557:
                            if (str10.equals("A_AAC")) {
                                c10 = '\r';
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 62923603:
                            if (str10.equals("A_AC3")) {
                                c10 = 14;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 62927045:
                            if (str10.equals("A_DTS")) {
                                obj = "V_MPEG4/ISO/SP";
                                c10 = 15;
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 82318131:
                            if (str10.equals("V_AV1")) {
                                c10 = 16;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 82338133:
                            if (str10.equals("V_VP8")) {
                                c10 = 17;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 82338134:
                            if (str10.equals("V_VP9")) {
                                c10 = 18;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 99146302:
                            if (str10.equals("S_HDMV/PGS")) {
                                c10 = 19;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 444813526:
                            if (str10.equals("V_THEORA")) {
                                c10 = 20;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 542569478:
                            if (str10.equals("A_DTS/EXPRESS")) {
                                c10 = 21;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 635596514:
                            if (str10.equals("A_PCM/FLOAT/IEEE")) {
                                c10 = 22;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 725948237:
                            if (str10.equals("A_PCM/INT/BIG")) {
                                c10 = 23;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 725957860:
                            if (str10.equals("A_PCM/INT/LIT")) {
                                obj = "V_MPEG4/ISO/SP";
                                c10 = 24;
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 738597099:
                            if (str10.equals("S_TEXT/ASS")) {
                                obj = "V_MPEG4/ISO/SP";
                                c10 = 25;
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 855502857:
                            if (str10.equals("V_MPEGH/ISO/HEVC")) {
                                c10 = 26;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 1045209816:
                            if (str10.equals("S_TEXT/WEBVTT")) {
                                c10 = 27;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 1422270023:
                            if (str10.equals("S_TEXT/UTF8")) {
                                c10 = 28;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 1809237540:
                            if (str10.equals("V_MPEG2")) {
                                c10 = 29;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 1950749482:
                            if (str10.equals("A_EAC3")) {
                                c10 = 30;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 1950789798:
                            if (str10.equals("A_FLAC")) {
                                c10 = 31;
                                obj2 = obj4;
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        case 1951062397:
                            if (str10.equals("A_OPUS")) {
                                obj2 = obj4;
                                c10 = ' ';
                                obj4 = obj2;
                                obj = "V_MPEG4/ISO/SP";
                                break;
                            }
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                        default:
                            obj = "V_MPEG4/ISO/SP";
                            c10 = 65535;
                            break;
                    }
                    switch (c10) {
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
                            z10 = true;
                            break;
                        default:
                            z10 = false;
                            break;
                    }
                    if (z10) {
                        p pVar2 = dVar2.f28037b0;
                        int i27 = bVar6.f28063c;
                        String str11 = bVar6.f28062b;
                        str11.getClass();
                        switch (str11.hashCode()) {
                            case -2095576542:
                                if (str11.equals("V_MPEG4/ISO/AP")) {
                                    c11 = 0;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -2095575984:
                                if (str11.equals(obj)) {
                                    c11 = 1;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1985379776:
                                if (str11.equals("A_MS/ACM")) {
                                    c11 = 2;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1784763192:
                                if (str11.equals("A_TRUEHD")) {
                                    c11 = 3;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1730367663:
                                if (str11.equals("A_VORBIS")) {
                                    c11 = 4;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1482641358:
                                if (str11.equals("A_MPEG/L2")) {
                                    c11 = 5;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1482641357:
                                if (str11.equals(obj4)) {
                                    c11 = 6;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1373388978:
                                if (str11.equals(obj3)) {
                                    c11 = 7;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -933872740:
                                if (str11.equals("S_DVBSUB")) {
                                    c11 = '\b';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -538363189:
                                if (str11.equals("V_MPEG4/ISO/ASP")) {
                                    c11 = '\t';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -538363109:
                                if (str11.equals("V_MPEG4/ISO/AVC")) {
                                    c11 = '\n';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -425012669:
                                if (str11.equals("S_VOBSUB")) {
                                    c11 = 11;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -356037306:
                                if (str11.equals("A_DTS/LOSSLESS")) {
                                    c11 = '\f';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 62923557:
                                if (str11.equals("A_AAC")) {
                                    c11 = '\r';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 62923603:
                                if (str11.equals("A_AC3")) {
                                    c11 = 14;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 62927045:
                                if (str11.equals("A_DTS")) {
                                    c11 = 15;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 82318131:
                                if (str11.equals("V_AV1")) {
                                    c11 = 16;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 82338133:
                                if (str11.equals("V_VP8")) {
                                    c11 = 17;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 82338134:
                                if (str11.equals("V_VP9")) {
                                    c11 = 18;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 99146302:
                                if (str11.equals("S_HDMV/PGS")) {
                                    c11 = 19;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 444813526:
                                if (str11.equals("V_THEORA")) {
                                    c11 = 20;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 542569478:
                                if (str11.equals("A_DTS/EXPRESS")) {
                                    c11 = 21;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 635596514:
                                if (str11.equals("A_PCM/FLOAT/IEEE")) {
                                    c11 = 22;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 725948237:
                                if (str11.equals("A_PCM/INT/BIG")) {
                                    c11 = 23;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 725957860:
                                if (str11.equals("A_PCM/INT/LIT")) {
                                    c11 = 24;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 738597099:
                                if (str11.equals("S_TEXT/ASS")) {
                                    c11 = 25;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 855502857:
                                if (str11.equals("V_MPEGH/ISO/HEVC")) {
                                    c11 = 26;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1045209816:
                                if (str11.equals("S_TEXT/WEBVTT")) {
                                    c11 = 27;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1422270023:
                                if (str11.equals("S_TEXT/UTF8")) {
                                    c11 = 28;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1809237540:
                                if (str11.equals("V_MPEG2")) {
                                    c11 = 29;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1950749482:
                                if (str11.equals("A_EAC3")) {
                                    c11 = 30;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1950789798:
                                if (str11.equals("A_FLAC")) {
                                    c11 = 31;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1951062397:
                                if (str11.equals("A_OPUS")) {
                                    c11 = ' ';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            default:
                                c11 = 65535;
                                break;
                        }
                        String str12 = "video/x-unknown";
                        switch (c11) {
                            case 0:
                            case 1:
                            case '\t':
                                bVar2 = bVar6;
                                i11 = 1;
                                i12 = 3;
                                byte[] bArr2 = bVar2.f28070k;
                                if (bArr2 == null) {
                                    singletonList = null;
                                } else {
                                    singletonList = Collections.singletonList(bArr2);
                                }
                                str12 = "video/mp4v-es";
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null && (a10 = k.a(new q(bVar2.N))) != null) {
                                    str7 = a10.f6519a;
                                    str3 = "video/dolby-vision";
                                }
                                int i28 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                int i29 = i28 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                    aVar.f4000x = bVar2.O;
                                    aVar.f4001y = bVar2.Q;
                                    aVar.f4002z = v4;
                                } else if (a2.n.m(str3)) {
                                    if (bVar2.f28076q == 0) {
                                        int i30 = bVar2.f28074o;
                                        i17 = -1;
                                        if (i30 == -1) {
                                            i30 = bVar2.f28072m;
                                        }
                                        bVar2.f28074o = i30;
                                        int i31 = bVar2.f28075p;
                                        if (i31 == -1) {
                                            i31 = bVar2.f28073n;
                                        }
                                        bVar2.f28075p = i31;
                                    } else {
                                        i17 = -1;
                                    }
                                    if (bVar2.f28074o != i17 && (i20 = bVar2.f28075p) != i17) {
                                        f10 = (bVar2.f28073n * r0) / (bVar2.f28072m * i20);
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (bVar2.f28082x) {
                                        if (bVar2.D != -1.0f && bVar2.E != -1.0f && bVar2.F != -1.0f && bVar2.G != -1.0f && bVar2.H != -1.0f && bVar2.I != -1.0f && bVar2.J != -1.0f && bVar2.K != -1.0f && bVar2.L != -1.0f && bVar2.M != -1.0f) {
                                            bArr = new byte[25];
                                            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                            order.put((byte) 0);
                                            order.putShort((short) ((bVar2.D * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.E * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.F * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.G * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.H * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.I * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.J * 50000.0f) + 0.5f));
                                            order.putShort((short) ((bVar2.K * 50000.0f) + 0.5f));
                                            order.putShort((short) (bVar2.L + 0.5f));
                                            order.putShort((short) (bVar2.M + 0.5f));
                                            order.putShort((short) bVar2.B);
                                            order.putShort((short) bVar2.C);
                                        } else {
                                            bArr = null;
                                        }
                                        eVar = new androidx.media3.common.e(bVar2.f28083y, bArr, bVar2.A, bVar2.f28084z);
                                    } else {
                                        eVar = null;
                                    }
                                    String str13 = bVar2.f28061a;
                                    if (str13 != null) {
                                        Map<String, Integer> map = d.f28033h0;
                                        if (map.containsKey(str13)) {
                                            i18 = map.get(bVar2.f28061a).intValue();
                                            if (bVar2.f28077r == 0 && Float.compare(bVar2.f28078s, 0.0f) == 0 && Float.compare(bVar2.f28079t, 0.0f) == 0) {
                                                if (Float.compare(bVar2.u, 0.0f) != 0) {
                                                    i19 = 0;
                                                } else if (Float.compare(bVar2.f28079t, 90.0f) == 0) {
                                                    i19 = 90;
                                                } else if (Float.compare(bVar2.f28079t, -180.0f) != 0 && Float.compare(bVar2.f28079t, 180.0f) != 0) {
                                                    if (Float.compare(bVar2.f28079t, -90.0f) == 0) {
                                                        i19 = 270;
                                                    }
                                                } else {
                                                    i19 = 180;
                                                }
                                                aVar.f3993p = bVar2.f28072m;
                                                aVar.f3994q = bVar2.f28073n;
                                                aVar.f3997t = f10;
                                                aVar.f3996s = i19;
                                                aVar.u = bVar2.f28080v;
                                                aVar.f3998v = bVar2.f28081w;
                                                aVar.f3999w = eVar;
                                                i11 = 2;
                                            }
                                            i19 = i18;
                                            aVar.f3993p = bVar2.f28072m;
                                            aVar.f3994q = bVar2.f28073n;
                                            aVar.f3997t = f10;
                                            aVar.f3996s = i19;
                                            aVar.u = bVar2.f28080v;
                                            aVar.f3998v = bVar2.f28081w;
                                            aVar.f3999w = eVar;
                                            i11 = 2;
                                        }
                                    }
                                    i18 = i17;
                                    if (bVar2.f28077r == 0) {
                                        if (Float.compare(bVar2.u, 0.0f) != 0) {
                                        }
                                        aVar.f3993p = bVar2.f28072m;
                                        aVar.f3994q = bVar2.f28073n;
                                        aVar.f3997t = f10;
                                        aVar.f3996s = i19;
                                        aVar.u = bVar2.f28080v;
                                        aVar.f3998v = bVar2.f28081w;
                                        aVar.f3999w = eVar;
                                        i11 = 2;
                                    }
                                    i19 = i18;
                                    aVar.f3993p = bVar2.f28072m;
                                    aVar.f3994q = bVar2.f28073n;
                                    aVar.f3997t = f10;
                                    aVar.f3996s = i19;
                                    aVar.u = bVar2.f28080v;
                                    aVar.f3998v = bVar2.f28081w;
                                    aVar.f3999w = eVar;
                                    i11 = 2;
                                } else {
                                    if (!"application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    i11 = i12;
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null && !d.f28033h0.containsKey(str9)) {
                                    aVar.f3980b = bVar2.f28061a;
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11 = aVar.a();
                                f0 t7 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7;
                                t7.c(a11);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 2:
                                bVar2 = bVar6;
                                i12 = 3;
                                q qVar = new q(bVar2.a(bVar2.f28062b));
                                try {
                                    int n10 = qVar.n();
                                    i11 = 1;
                                    if (n10 != 1) {
                                        if (n10 == 65534) {
                                            qVar.G(24);
                                            long o10 = qVar.o();
                                            UUID uuid = d.g0;
                                            if (o10 == uuid.getMostSignificantBits()) {
                                                break;
                                            }
                                        }
                                        z11 = false;
                                        if (!z11) {
                                            v4 = y.v(bVar2.P);
                                            if (v4 == 0) {
                                                d2.k.f("MatroskaExtractor", "Unsupported PCM bit depth: " + bVar2.P + ". Setting mimeType to audio/x-unknown");
                                            }
                                            str3 = "audio/raw";
                                            list3 = null;
                                            str6 = null;
                                            str7 = str6;
                                            list4 = list3;
                                            i15 = -1;
                                            if (bVar2.N != null) {
                                                str7 = a10.f6519a;
                                                str3 = "video/dolby-vision";
                                                break;
                                            }
                                            int i282 = (bVar2.V ? 1 : 0) | 0;
                                            if (bVar2.U) {
                                            }
                                            int i292 = i282 | i16;
                                            aVar = new i.a();
                                            if (a2.n.k(str3)) {
                                            }
                                            str9 = bVar2.f28061a;
                                            if (str9 != null) {
                                                aVar.f3980b = bVar2.f28061a;
                                                break;
                                            }
                                            aVar.b(i27);
                                            aVar.f3988k = str3;
                                            aVar.f3989l = i15;
                                            aVar.f3981c = bVar2.W;
                                            aVar.f3982d = i292;
                                            aVar.f3990m = list4;
                                            aVar.h = str7;
                                            aVar.f3991n = bVar2.f28071l;
                                            i a112 = aVar.a();
                                            f0 t72 = pVar2.t(bVar2.f28063c, i11);
                                            bVar2.X = t72;
                                            t72.c(a112);
                                            sparseArray.put(bVar2.f28063c, bVar2);
                                            dVar = dVar2;
                                            bVar = null;
                                            break;
                                        } else {
                                            d2.k.f("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                        }
                                        str12 = "audio/x-unknown";
                                        singletonList = null;
                                        str5 = null;
                                        str8 = str5;
                                        list = singletonList;
                                        str2 = str12;
                                        i14 = -1;
                                        str7 = str8;
                                        list4 = list;
                                        i15 = i14;
                                        str3 = str2;
                                        v4 = -1;
                                        if (bVar2.N != null) {
                                        }
                                        int i2822 = (bVar2.V ? 1 : 0) | 0;
                                        if (bVar2.U) {
                                        }
                                        int i2922 = i2822 | i16;
                                        aVar = new i.a();
                                        if (a2.n.k(str3)) {
                                        }
                                        str9 = bVar2.f28061a;
                                        if (str9 != null) {
                                        }
                                        aVar.b(i27);
                                        aVar.f3988k = str3;
                                        aVar.f3989l = i15;
                                        aVar.f3981c = bVar2.W;
                                        aVar.f3982d = i2922;
                                        aVar.f3990m = list4;
                                        aVar.h = str7;
                                        aVar.f3991n = bVar2.f28071l;
                                        i a1122 = aVar.a();
                                        f0 t722 = pVar2.t(bVar2.f28063c, i11);
                                        bVar2.X = t722;
                                        t722.c(a1122);
                                        sparseArray.put(bVar2.f28063c, bVar2);
                                        dVar = dVar2;
                                        bVar = null;
                                    }
                                    z11 = true;
                                    if (!z11) {
                                    }
                                    str12 = "audio/x-unknown";
                                    singletonList = null;
                                    str5 = null;
                                    str8 = str5;
                                    list = singletonList;
                                    str2 = str12;
                                    i14 = -1;
                                    str7 = str8;
                                    list4 = list;
                                    i15 = i14;
                                    str3 = str2;
                                    v4 = -1;
                                    if (bVar2.N != null) {
                                    }
                                    int i28222 = (bVar2.V ? 1 : 0) | 0;
                                    if (bVar2.U) {
                                    }
                                    int i29222 = i28222 | i16;
                                    aVar = new i.a();
                                    if (a2.n.k(str3)) {
                                    }
                                    str9 = bVar2.f28061a;
                                    if (str9 != null) {
                                    }
                                    aVar.b(i27);
                                    aVar.f3988k = str3;
                                    aVar.f3989l = i15;
                                    aVar.f3981c = bVar2.W;
                                    aVar.f3982d = i29222;
                                    aVar.f3990m = list4;
                                    aVar.h = str7;
                                    aVar.f3991n = bVar2.f28071l;
                                    i a11222 = aVar.a();
                                    f0 t7222 = pVar2.t(bVar2.f28063c, i11);
                                    bVar2.X = t7222;
                                    t7222.c(a11222);
                                    sparseArray.put(bVar2.f28063c, bVar2);
                                    dVar = dVar2;
                                    bVar = null;
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    throw ParserException.a("Error parsing MS/ACM codec private", null);
                                }
                                break;
                            case 3:
                                bVar2 = bVar6;
                                i12 = 3;
                                bVar2.T = new g0();
                                str12 = "audio/true-hd";
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222 = i282222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222 = aVar.a();
                                f0 t72222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222;
                                t72222.c(a112222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 4:
                                bVar2 = bVar6;
                                byte[] a12 = bVar2.a(bVar2.f28062b);
                                try {
                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                    a12 = 0;
                                }
                                try {
                                    if (a12[0] == 2) {
                                        int i32 = 0;
                                        int i33 = 1;
                                        while (true) {
                                            int i34 = a12[i33] & 255;
                                            if (i34 == 255) {
                                                i32 += 255;
                                                i33++;
                                            } else {
                                                int i35 = i33 + 1;
                                                int i36 = i32 + i34;
                                                int i37 = 0;
                                                while (true) {
                                                    int i38 = a12[i35] & 255;
                                                    if (i38 == 255) {
                                                        i37 += 255;
                                                        i35++;
                                                    } else {
                                                        int i39 = i35 + 1;
                                                        int i40 = i37 + i38;
                                                        if (a12[i39] == 1) {
                                                            byte[] bArr3 = new byte[i36];
                                                            System.arraycopy(a12, i39, bArr3, 0, i36);
                                                            int i41 = i39 + i36;
                                                            i12 = 3;
                                                            if (a12[i41] == 3) {
                                                                int i42 = i41 + i40;
                                                                if (a12[i42] == 5) {
                                                                    byte[] bArr4 = new byte[a12.length - i42];
                                                                    System.arraycopy(a12, i42, bArr4, 0, a12.length - i42);
                                                                    arrayList = new ArrayList(2);
                                                                    arrayList.add(bArr3);
                                                                    arrayList.add(bArr4);
                                                                    str = "audio/vorbis";
                                                                    i13 = 8192;
                                                                    int i43 = i13;
                                                                    list = arrayList;
                                                                    str2 = str;
                                                                    i14 = i43;
                                                                    str8 = null;
                                                                    i11 = 1;
                                                                    str7 = str8;
                                                                    list4 = list;
                                                                    i15 = i14;
                                                                    str3 = str2;
                                                                    v4 = -1;
                                                                    if (bVar2.N != null) {
                                                                    }
                                                                    int i2822222 = (bVar2.V ? 1 : 0) | 0;
                                                                    if (bVar2.U) {
                                                                    }
                                                                    int i2922222 = i2822222 | i16;
                                                                    aVar = new i.a();
                                                                    if (a2.n.k(str3)) {
                                                                    }
                                                                    str9 = bVar2.f28061a;
                                                                    if (str9 != null) {
                                                                    }
                                                                    aVar.b(i27);
                                                                    aVar.f3988k = str3;
                                                                    aVar.f3989l = i15;
                                                                    aVar.f3981c = bVar2.W;
                                                                    aVar.f3982d = i2922222;
                                                                    aVar.f3990m = list4;
                                                                    aVar.h = str7;
                                                                    aVar.f3991n = bVar2.f28071l;
                                                                    i a1122222 = aVar.a();
                                                                    f0 t722222 = pVar2.t(bVar2.f28063c, i11);
                                                                    bVar2.X = t722222;
                                                                    t722222.c(a1122222);
                                                                    sparseArray.put(bVar2.f28063c, bVar2);
                                                                    dVar = dVar2;
                                                                    bVar = null;
                                                                    break;
                                                                } else {
                                                                    throw ParserException.a("Error parsing vorbis codec private", null);
                                                                }
                                                            } else {
                                                                throw ParserException.a("Error parsing vorbis codec private", null);
                                                            }
                                                        } else {
                                                            throw ParserException.a("Error parsing vorbis codec private", null);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        throw ParserException.a("Error parsing vorbis codec private", null);
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                    throw ParserException.a("Error parsing vorbis codec private", a12);
                                }
                                break;
                            case 5:
                                bVar2 = bVar6;
                                str2 = "audio/mpeg-L2";
                                i14 = 4096;
                                list = null;
                                i12 = 3;
                                str8 = null;
                                i11 = 1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222 = i28222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222 = aVar.a();
                                f0 t7222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222;
                                t7222222.c(a11222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 6:
                                bVar2 = bVar6;
                                str2 = "audio/mpeg";
                                i14 = 4096;
                                list = null;
                                i12 = 3;
                                str8 = null;
                                i11 = 1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222 = i282222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222 = aVar.a();
                                f0 t72222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222;
                                t72222222.c(a112222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 7:
                                bVar2 = bVar6;
                                q qVar2 = new q(bVar2.a(bVar2.f28062b));
                                try {
                                    qVar2.H(16);
                                    long l10 = qVar2.l();
                                    r22 = (l10 > 1482049860L ? 1 : (l10 == 1482049860L ? 0 : -1));
                                    try {
                                        if (r22 == 0) {
                                            r22 = 0;
                                            pair = new Pair("video/divx", null);
                                        } else if (l10 == 859189832) {
                                            r22 = 0;
                                            pair = new Pair("video/3gpp", null);
                                        } else {
                                            if (l10 == 826496599) {
                                                byte[] bArr5 = qVar2.f11343a;
                                                for (int i44 = qVar2.f11344b + 20; i44 < bArr5.length - 4; i44++) {
                                                    if (bArr5[i44] == 0 && bArr5[i44 + 1] == 0 && bArr5[i44 + 2] == 1) {
                                                        if (bArr5[i44 + 3] == 15) {
                                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr5, i44, bArr5.length)));
                                                            str12 = (String) pair.first;
                                                            list2 = (List) pair.second;
                                                            singletonList = list2;
                                                            i11 = 1;
                                                            i12 = 3;
                                                            str5 = null;
                                                            str8 = str5;
                                                            list = singletonList;
                                                            str2 = str12;
                                                            i14 = -1;
                                                            str7 = str8;
                                                            list4 = list;
                                                            i15 = i14;
                                                            str3 = str2;
                                                            v4 = -1;
                                                            if (bVar2.N != null) {
                                                            }
                                                            int i2822222222 = (bVar2.V ? 1 : 0) | 0;
                                                            if (bVar2.U) {
                                                            }
                                                            int i2922222222 = i2822222222 | i16;
                                                            aVar = new i.a();
                                                            if (a2.n.k(str3)) {
                                                            }
                                                            str9 = bVar2.f28061a;
                                                            if (str9 != null) {
                                                            }
                                                            aVar.b(i27);
                                                            aVar.f3988k = str3;
                                                            aVar.f3989l = i15;
                                                            aVar.f3981c = bVar2.W;
                                                            aVar.f3982d = i2922222222;
                                                            aVar.f3990m = list4;
                                                            aVar.h = str7;
                                                            aVar.f3991n = bVar2.f28071l;
                                                            i a1122222222 = aVar.a();
                                                            f0 t722222222 = pVar2.t(bVar2.f28063c, i11);
                                                            bVar2.X = t722222222;
                                                            t722222222.c(a1122222222);
                                                            sparseArray.put(bVar2.f28063c, bVar2);
                                                            dVar = dVar2;
                                                            bVar = null;
                                                            break;
                                                        }
                                                    }
                                                }
                                                throw ParserException.a("Failed to find FourCC VC1 initialization data", null);
                                            }
                                            d2.k.f("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                            pair = new Pair("video/x-unknown", null);
                                            str12 = (String) pair.first;
                                            list2 = (List) pair.second;
                                            singletonList = list2;
                                            i11 = 1;
                                            i12 = 3;
                                            str5 = null;
                                            str8 = str5;
                                            list = singletonList;
                                            str2 = str12;
                                            i14 = -1;
                                            str7 = str8;
                                            list4 = list;
                                            i15 = i14;
                                            str3 = str2;
                                            v4 = -1;
                                            if (bVar2.N != null) {
                                            }
                                            int i28222222222 = (bVar2.V ? 1 : 0) | 0;
                                            if (bVar2.U) {
                                            }
                                            int i29222222222 = i28222222222 | i16;
                                            aVar = new i.a();
                                            if (a2.n.k(str3)) {
                                            }
                                            str9 = bVar2.f28061a;
                                            if (str9 != null) {
                                            }
                                            aVar.b(i27);
                                            aVar.f3988k = str3;
                                            aVar.f3989l = i15;
                                            aVar.f3981c = bVar2.W;
                                            aVar.f3982d = i29222222222;
                                            aVar.f3990m = list4;
                                            aVar.h = str7;
                                            aVar.f3991n = bVar2.f28071l;
                                            i a11222222222 = aVar.a();
                                            f0 t7222222222 = pVar2.t(bVar2.f28063c, i11);
                                            bVar2.X = t7222222222;
                                            t7222222222.c(a11222222222);
                                            sparseArray.put(bVar2.f28063c, bVar2);
                                            dVar = dVar2;
                                            bVar = null;
                                        }
                                        str12 = (String) pair.first;
                                        list2 = (List) pair.second;
                                        singletonList = list2;
                                        i11 = 1;
                                        i12 = 3;
                                        str5 = null;
                                        str8 = str5;
                                        list = singletonList;
                                        str2 = str12;
                                        i14 = -1;
                                        str7 = str8;
                                        list4 = list;
                                        i15 = i14;
                                        str3 = str2;
                                        v4 = -1;
                                        if (bVar2.N != null) {
                                        }
                                        int i282222222222 = (bVar2.V ? 1 : 0) | 0;
                                        if (bVar2.U) {
                                        }
                                        int i292222222222 = i282222222222 | i16;
                                        aVar = new i.a();
                                        if (a2.n.k(str3)) {
                                        }
                                        str9 = bVar2.f28061a;
                                        if (str9 != null) {
                                        }
                                        aVar.b(i27);
                                        aVar.f3988k = str3;
                                        aVar.f3989l = i15;
                                        aVar.f3981c = bVar2.W;
                                        aVar.f3982d = i292222222222;
                                        aVar.f3990m = list4;
                                        aVar.h = str7;
                                        aVar.f3991n = bVar2.f28071l;
                                        i a112222222222 = aVar.a();
                                        f0 t72222222222 = pVar2.t(bVar2.f28063c, i11);
                                        bVar2.X = t72222222222;
                                        t72222222222.c(a112222222222);
                                        sparseArray.put(bVar2.f28063c, bVar2);
                                        dVar = dVar2;
                                        bVar = null;
                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                        throw ParserException.a("Error parsing FourCC private data", r22);
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                    r22 = 0;
                                }
                                break;
                            case '\b':
                                bVar2 = bVar6;
                                byte[] bArr6 = new byte[4];
                                System.arraycopy(bVar2.a(bVar2.f28062b), 0, bArr6, 0, 4);
                                w10 = t.w(bArr6);
                                str12 = "application/dvbsubs";
                                list2 = w10;
                                singletonList = list2;
                                i11 = 1;
                                i12 = 3;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222 = i2822222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222 = aVar.a();
                                f0 t722222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222;
                                t722222222222.c(a1122222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case '\n':
                                bVar2 = bVar6;
                                b3.d a13 = b3.d.a(new q(bVar2.a(bVar2.f28062b)));
                                bVar2.Y = a13.f6435b;
                                str3 = "video/avc";
                                list3 = a13.f6434a;
                                str4 = a13.f6439f;
                                str6 = str4;
                                v4 = -1;
                                i11 = 1;
                                i12 = 3;
                                str7 = str6;
                                list4 = list3;
                                i15 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222 = i28222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222 = aVar.a();
                                f0 t7222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222;
                                t7222222222222.c(a11222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 11:
                                bVar2 = bVar6;
                                w10 = t.w(bVar2.a(bVar2.f28062b));
                                str12 = "application/vobsub";
                                list2 = w10;
                                singletonList = list2;
                                i11 = 1;
                                i12 = 3;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222 = i282222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222 = aVar.a();
                                f0 t72222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222;
                                t72222222222222.c(a112222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case '\f':
                                bVar2 = bVar6;
                                str12 = "audio/vnd.dts.hd";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222 = i2822222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222 = aVar.a();
                                f0 t722222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222;
                                t722222222222222.c(a1122222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case '\r':
                                bVar2 = bVar6;
                                singletonList = Collections.singletonList(bVar2.a(bVar2.f28062b));
                                byte[] bArr7 = bVar2.f28070k;
                                a.C0070a c12 = b3.a.c(new d2.p(bArr7, bArr7.length), false);
                                bVar2.Q = c12.f6387a;
                                bVar2.O = c12.f6388b;
                                str12 = "audio/mp4a-latm";
                                str5 = c12.f6389c;
                                i11 = 1;
                                i12 = 3;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222222 = i28222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222222 = aVar.a();
                                f0 t7222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222222;
                                t7222222222222222.c(a11222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 14:
                                bVar2 = bVar6;
                                str12 = "audio/ac3";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222222 = i282222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222222 = aVar.a();
                                f0 t72222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222222;
                                t72222222222222222.c(a112222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 15:
                            case 21:
                                bVar2 = bVar6;
                                str12 = "audio/vnd.dts";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222222 = i2822222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222222 = aVar.a();
                                f0 t722222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222222;
                                t722222222222222222.c(a1122222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 16:
                                bVar2 = bVar6;
                                str12 = "video/av01";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222222222 = i28222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222222222 = aVar.a();
                                f0 t7222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222222222;
                                t7222222222222222222.c(a11222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 17:
                                bVar2 = bVar6;
                                str12 = "video/x-vnd.on2.vp8";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222222222 = i282222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222222222 = aVar.a();
                                f0 t72222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222222222;
                                t72222222222222222222.c(a112222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 18:
                                bVar2 = bVar6;
                                str12 = "video/x-vnd.on2.vp9";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222222222 = i2822222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222222222 = aVar.a();
                                f0 t722222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222222222;
                                t722222222222222222222.c(a1122222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 19:
                                bVar2 = bVar6;
                                str12 = "application/pgs";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222222222222 = i28222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222222222222 = aVar.a();
                                f0 t7222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222222222222;
                                t7222222222222222222222.c(a11222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 20:
                                bVar2 = bVar6;
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222222222222 = i282222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222222222222 = aVar.a();
                                f0 t72222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222222222222;
                                t72222222222222222222222.c(a112222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 22:
                                bVar2 = bVar6;
                                if (bVar2.P == 32) {
                                    v4 = 4;
                                    i11 = 1;
                                    i12 = 3;
                                    str3 = "audio/raw";
                                    list3 = null;
                                    str6 = null;
                                    str7 = str6;
                                    list4 = list3;
                                    i15 = -1;
                                    if (bVar2.N != null) {
                                    }
                                    int i2822222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                    if (bVar2.U) {
                                    }
                                    int i2922222222222222222222222 = i2822222222222222222222222 | i16;
                                    aVar = new i.a();
                                    if (a2.n.k(str3)) {
                                    }
                                    str9 = bVar2.f28061a;
                                    if (str9 != null) {
                                    }
                                    aVar.b(i27);
                                    aVar.f3988k = str3;
                                    aVar.f3989l = i15;
                                    aVar.f3981c = bVar2.W;
                                    aVar.f3982d = i2922222222222222222222222;
                                    aVar.f3990m = list4;
                                    aVar.h = str7;
                                    aVar.f3991n = bVar2.f28071l;
                                    i a1122222222222222222222222 = aVar.a();
                                    f0 t722222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                    bVar2.X = t722222222222222222222222;
                                    t722222222222222222222222.c(a1122222222222222222222222);
                                    sparseArray.put(bVar2.f28063c, bVar2);
                                    dVar = dVar2;
                                    bVar = null;
                                    break;
                                } else {
                                    d2.k.f("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + bVar2.P + ". Setting mimeType to audio/x-unknown");
                                    i11 = 1;
                                    i12 = 3;
                                    str12 = "audio/x-unknown";
                                    singletonList = null;
                                    str5 = null;
                                    str8 = str5;
                                    list = singletonList;
                                    str2 = str12;
                                    i14 = -1;
                                    str7 = str8;
                                    list4 = list;
                                    i15 = i14;
                                    str3 = str2;
                                    v4 = -1;
                                    if (bVar2.N != null) {
                                    }
                                    int i28222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                    if (bVar2.U) {
                                    }
                                    int i29222222222222222222222222 = i28222222222222222222222222 | i16;
                                    aVar = new i.a();
                                    if (a2.n.k(str3)) {
                                    }
                                    str9 = bVar2.f28061a;
                                    if (str9 != null) {
                                    }
                                    aVar.b(i27);
                                    aVar.f3988k = str3;
                                    aVar.f3989l = i15;
                                    aVar.f3981c = bVar2.W;
                                    aVar.f3982d = i29222222222222222222222222;
                                    aVar.f3990m = list4;
                                    aVar.h = str7;
                                    aVar.f3991n = bVar2.f28071l;
                                    i a11222222222222222222222222 = aVar.a();
                                    f0 t7222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                    bVar2.X = t7222222222222222222222222;
                                    t7222222222222222222222222.c(a11222222222222222222222222);
                                    sparseArray.put(bVar2.f28063c, bVar2);
                                    dVar = dVar2;
                                    bVar = null;
                                }
                                break;
                            case 23:
                                bVar2 = bVar6;
                                int i45 = bVar2.P;
                                if (i45 == 8) {
                                    v4 = 3;
                                } else if (i45 == 16) {
                                    v4 = 268435456;
                                } else {
                                    d2.k.f("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + bVar2.P + ". Setting mimeType to audio/x-unknown");
                                    i11 = 1;
                                    i12 = 3;
                                    str12 = "audio/x-unknown";
                                    singletonList = null;
                                    str5 = null;
                                    str8 = str5;
                                    list = singletonList;
                                    str2 = str12;
                                    i14 = -1;
                                    str7 = str8;
                                    list4 = list;
                                    i15 = i14;
                                    str3 = str2;
                                    v4 = -1;
                                    if (bVar2.N != null) {
                                    }
                                    int i282222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                    if (bVar2.U) {
                                    }
                                    int i292222222222222222222222222 = i282222222222222222222222222 | i16;
                                    aVar = new i.a();
                                    if (a2.n.k(str3)) {
                                    }
                                    str9 = bVar2.f28061a;
                                    if (str9 != null) {
                                    }
                                    aVar.b(i27);
                                    aVar.f3988k = str3;
                                    aVar.f3989l = i15;
                                    aVar.f3981c = bVar2.W;
                                    aVar.f3982d = i292222222222222222222222222;
                                    aVar.f3990m = list4;
                                    aVar.h = str7;
                                    aVar.f3991n = bVar2.f28071l;
                                    i a112222222222222222222222222 = aVar.a();
                                    f0 t72222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                    bVar2.X = t72222222222222222222222222;
                                    t72222222222222222222222222.c(a112222222222222222222222222);
                                    sparseArray.put(bVar2.f28063c, bVar2);
                                    dVar = dVar2;
                                    bVar = null;
                                    break;
                                }
                                i11 = 1;
                                i12 = 3;
                                str3 = "audio/raw";
                                list3 = null;
                                str6 = null;
                                str7 = str6;
                                list4 = list3;
                                i15 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222222222222222 = i2822222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222222222222222 = aVar.a();
                                f0 t722222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222222222222222;
                                t722222222222222222222222222.c(a1122222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 24:
                                bVar2 = bVar6;
                                v4 = y.v(bVar2.P);
                                if (v4 == 0) {
                                    d2.k.f("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + bVar2.P + ". Setting mimeType to audio/x-unknown");
                                    i11 = 1;
                                    i12 = 3;
                                    str12 = "audio/x-unknown";
                                    singletonList = null;
                                    str5 = null;
                                    str8 = str5;
                                    list = singletonList;
                                    str2 = str12;
                                    i14 = -1;
                                    str7 = str8;
                                    list4 = list;
                                    i15 = i14;
                                    str3 = str2;
                                    v4 = -1;
                                    if (bVar2.N != null) {
                                    }
                                    int i28222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                    if (bVar2.U) {
                                    }
                                    int i29222222222222222222222222222 = i28222222222222222222222222222 | i16;
                                    aVar = new i.a();
                                    if (a2.n.k(str3)) {
                                    }
                                    str9 = bVar2.f28061a;
                                    if (str9 != null) {
                                    }
                                    aVar.b(i27);
                                    aVar.f3988k = str3;
                                    aVar.f3989l = i15;
                                    aVar.f3981c = bVar2.W;
                                    aVar.f3982d = i29222222222222222222222222222;
                                    aVar.f3990m = list4;
                                    aVar.h = str7;
                                    aVar.f3991n = bVar2.f28071l;
                                    i a11222222222222222222222222222 = aVar.a();
                                    f0 t7222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                    bVar2.X = t7222222222222222222222222222;
                                    t7222222222222222222222222222.c(a11222222222222222222222222222);
                                    sparseArray.put(bVar2.f28063c, bVar2);
                                    dVar = dVar2;
                                    bVar = null;
                                    break;
                                }
                                i11 = 1;
                                i12 = 3;
                                str3 = "audio/raw";
                                list3 = null;
                                str6 = null;
                                str7 = str6;
                                list4 = list3;
                                i15 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222222222222222222 = i282222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222222222222222222 = aVar.a();
                                f0 t72222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222222222222222222;
                                t72222222222222222222222222222.c(a112222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 25:
                                bVar2 = bVar6;
                                w10 = t.x(d.f28031d0, bVar2.a(bVar2.f28062b));
                                str12 = "text/x-ssa";
                                list2 = w10;
                                singletonList = list2;
                                i11 = 1;
                                i12 = 3;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222222222222222222 = i2822222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222222222222222222 = aVar.a();
                                f0 t722222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222222222222222222;
                                t722222222222222222222222222222.c(a1122222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 26:
                                bVar2 = bVar6;
                                w a14 = w.a(new q(bVar2.a(bVar2.f28062b)));
                                bVar2.Y = a14.f6545b;
                                str3 = "video/hevc";
                                list3 = a14.f6544a;
                                str4 = a14.f6550g;
                                str6 = str4;
                                v4 = -1;
                                i11 = 1;
                                i12 = 3;
                                str7 = str6;
                                list4 = list3;
                                i15 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222222222222222222222 = i28222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222222222222222222222 = aVar.a();
                                f0 t7222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222222222222222222222;
                                t7222222222222222222222222222222.c(a11222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 27:
                                bVar2 = bVar6;
                                str12 = "text/vtt";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222222222222222222222 = i282222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222222222222222222222 = aVar.a();
                                f0 t72222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222222222222222222222;
                                t72222222222222222222222222222222.c(a112222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 28:
                                bVar2 = bVar6;
                                str12 = "application/x-subrip";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222222222222222222222 = i2822222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222222222222222222222 = aVar.a();
                                f0 t722222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222222222222222222222;
                                t722222222222222222222222222222222.c(a1122222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 29:
                                bVar2 = bVar6;
                                str12 = "video/mpeg2";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222222222222222222222222 = i28222222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222222222222222222222222 = aVar.a();
                                f0 t7222222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222222222222222222222222;
                                t7222222222222222222222222222222222.c(a11222222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 30:
                                bVar2 = bVar6;
                                str12 = "audio/eac3";
                                i12 = 3;
                                i11 = 1;
                                singletonList = null;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i282222222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i292222222222222222222222222222222222 = i282222222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i292222222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a112222222222222222222222222222222222 = aVar.a();
                                f0 t72222222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t72222222222222222222222222222222222;
                                t72222222222222222222222222222222222.c(a112222222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case 31:
                                bVar2 = bVar6;
                                w10 = Collections.singletonList(bVar2.a(bVar2.f28062b));
                                str12 = "audio/flac";
                                list2 = w10;
                                singletonList = list2;
                                i11 = 1;
                                i12 = 3;
                                str5 = null;
                                str8 = str5;
                                list = singletonList;
                                str2 = str12;
                                i14 = -1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i2822222222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i2922222222222222222222222222222222222 = i2822222222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i2922222222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a1122222222222222222222222222222222222 = aVar.a();
                                f0 t722222222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t722222222222222222222222222222222222;
                                t722222222222222222222222222222222222.c(a1122222222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            case ' ':
                                arrayList = new ArrayList(3);
                                bVar2 = bVar6;
                                arrayList.add(bVar2.a(bVar2.f28062b));
                                ByteBuffer allocate = ByteBuffer.allocate(8);
                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                arrayList.add(allocate.order(byteOrder).putLong(bVar2.R).array());
                                arrayList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(bVar2.S).array());
                                str = "audio/opus";
                                i13 = 5760;
                                i12 = 3;
                                int i432 = i13;
                                list = arrayList;
                                str2 = str;
                                i14 = i432;
                                str8 = null;
                                i11 = 1;
                                str7 = str8;
                                list4 = list;
                                i15 = i14;
                                str3 = str2;
                                v4 = -1;
                                if (bVar2.N != null) {
                                }
                                int i28222222222222222222222222222222222222 = (bVar2.V ? 1 : 0) | 0;
                                if (bVar2.U) {
                                }
                                int i29222222222222222222222222222222222222 = i28222222222222222222222222222222222222 | i16;
                                aVar = new i.a();
                                if (a2.n.k(str3)) {
                                }
                                str9 = bVar2.f28061a;
                                if (str9 != null) {
                                }
                                aVar.b(i27);
                                aVar.f3988k = str3;
                                aVar.f3989l = i15;
                                aVar.f3981c = bVar2.W;
                                aVar.f3982d = i29222222222222222222222222222222222222;
                                aVar.f3990m = list4;
                                aVar.h = str7;
                                aVar.f3991n = bVar2.f28071l;
                                i a11222222222222222222222222222222222222 = aVar.a();
                                f0 t7222222222222222222222222222222222222 = pVar2.t(bVar2.f28063c, i11);
                                bVar2.X = t7222222222222222222222222222222222222;
                                t7222222222222222222222222222222222222.c(a11222222222222222222222222222222222222);
                                sparseArray.put(bVar2.f28063c, bVar2);
                                dVar = dVar2;
                                bVar = null;
                                break;
                            default:
                                throw ParserException.a("Unrecognized codec identifier.", null);
                        }
                    } else {
                        bVar = null;
                        dVar = dVar2;
                    }
                    dVar.u = bVar;
                    return;
                }
                throw ParserException.a("CodecId is missing in TrackEntry element", null);
            }
            if (dVar2.G == 2) {
                b bVar7 = sparseArray.get(dVar2.M);
                bVar7.X.getClass();
                if (dVar2.R > 0 && "A_OPUS".equals(bVar7.f28062b)) {
                    byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(dVar2.R).array();
                    q qVar3 = dVar2.f28048n;
                    qVar3.getClass();
                    qVar3.E(array, array.length);
                }
                int i46 = 0;
                for (int i47 = 0; i47 < dVar2.K; i47++) {
                    i46 += dVar2.L[i47];
                }
                int i48 = 0;
                while (i48 < dVar2.K) {
                    long j13 = dVar2.H + ((bVar7.f28065e * i48) / CloseCodes.NORMAL_CLOSURE);
                    int i49 = dVar2.O;
                    if (i48 == 0 && !dVar2.Q) {
                        i49 |= 1;
                    }
                    int i50 = dVar2.L[i48];
                    int i51 = i46 - i50;
                    dVar2.e(bVar7, j13, i49, i50, i51);
                    i48++;
                    i46 = i51;
                }
                dVar2.G = 0;
            }
        }
    }

    /* compiled from: MatroskaExtractor.java */
    /* loaded from: classes.dex */
    public static final class b {
        public byte[] N;
        public g0 T;
        public boolean U;
        public f0 X;
        public int Y;

        /* renamed from: a, reason: collision with root package name */
        public String f28061a;

        /* renamed from: b, reason: collision with root package name */
        public String f28062b;

        /* renamed from: c, reason: collision with root package name */
        public int f28063c;

        /* renamed from: d, reason: collision with root package name */
        public int f28064d;

        /* renamed from: e, reason: collision with root package name */
        public int f28065e;

        /* renamed from: f, reason: collision with root package name */
        public int f28066f;

        /* renamed from: g, reason: collision with root package name */
        public int f28067g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public byte[] f28068i;

        /* renamed from: j, reason: collision with root package name */
        public f0.a f28069j;

        /* renamed from: k, reason: collision with root package name */
        public byte[] f28070k;

        /* renamed from: l, reason: collision with root package name */
        public androidx.media3.common.g f28071l;

        /* renamed from: m, reason: collision with root package name */
        public int f28072m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f28073n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f28074o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f28075p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f28076q = 0;

        /* renamed from: r, reason: collision with root package name */
        public int f28077r = -1;

        /* renamed from: s, reason: collision with root package name */
        public float f28078s = 0.0f;

        /* renamed from: t, reason: collision with root package name */
        public float f28079t = 0.0f;
        public float u = 0.0f;

        /* renamed from: v, reason: collision with root package name */
        public byte[] f28080v = null;

        /* renamed from: w, reason: collision with root package name */
        public int f28081w = -1;

        /* renamed from: x, reason: collision with root package name */
        public boolean f28082x = false;

        /* renamed from: y, reason: collision with root package name */
        public int f28083y = -1;

        /* renamed from: z, reason: collision with root package name */
        public int f28084z = -1;
        public int A = -1;
        public int B = CloseCodes.NORMAL_CLOSURE;
        public int C = HttpStatus.HTTP_OK;
        public float D = -1.0f;
        public float E = -1.0f;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public int O = 1;
        public int P = -1;
        public int Q = 8000;
        public long R = 0;
        public long S = 0;
        public boolean V = true;
        public String W = "eng";

        public final byte[] a(String str) {
            byte[] bArr = this.f28070k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.a("Missing CodecPrivate for codec " + str, null);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090", 180, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f28033h0 = Collections.unmodifiableMap(hashMap);
    }

    public d(int i10) {
        boolean z10;
        q3.a aVar = new q3.a();
        this.f28051q = -1L;
        this.f28052r = -9223372036854775807L;
        this.f28053s = -9223372036854775807L;
        this.f28054t = -9223372036854775807L;
        this.f28059z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f28034a = aVar;
        aVar.f28024d = new a();
        if ((i10 & 1) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f28039d = z10;
        this.f28036b = new e();
        this.f28038c = new SparseArray<>();
        this.f28042g = new q(4);
        this.h = new q(ByteBuffer.allocate(4).putInt(-1).array());
        this.f28043i = new q(4);
        this.f28040e = new q(a0.f6390a);
        this.f28041f = new q(4);
        this.f28044j = new q();
        this.f28045k = new q();
        this.f28046l = new q(8);
        this.f28047m = new q();
        this.f28048n = new q();
        this.L = new int[1];
    }

    public static byte[] i(long j10, long j11, String str) {
        boolean z10;
        if (j10 != -9223372036854775807L) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - ((i10 * 3600) * 1000000);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - ((i11 * 60) * 1000000);
        int i12 = (int) (j13 / 1000000);
        return y.C(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (i12 * 1000000)) / j11))));
    }

    public final void b(int i10) {
        if (this.C != null && this.D != null) {
            return;
        }
        throw ParserException.a("Element " + i10 + " must be in a Cues", null);
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f28037b0 = pVar;
    }

    public final void d(int i10) {
        if (this.u != null) {
            return;
        }
        throw ParserException.a("Element " + i10 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5 A[EDGE_INSN: B:50:0x00d5->B:49:0x00d5 BREAK  A[LOOP:0: B:42:0x00c4->B:46:0x00d2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(b bVar, long j10, int i10, int i11, int i12) {
        char c10;
        byte[] i13;
        int i14;
        int i15;
        int i16;
        g0 g0Var = bVar.T;
        if (g0Var != null) {
            g0Var.b(bVar.X, j10, i10, i11, i12, bVar.f28069j);
        } else {
            if ("S_TEXT/UTF8".equals(bVar.f28062b) || "S_TEXT/ASS".equals(bVar.f28062b) || "S_TEXT/WEBVTT".equals(bVar.f28062b)) {
                if (this.K > 1) {
                    d2.k.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.I;
                    if (j11 == -9223372036854775807L) {
                        d2.k.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = bVar.f28062b;
                        q qVar = this.f28045k;
                        byte[] bArr = qVar.f11343a;
                        str.getClass();
                        int hashCode = str.hashCode();
                        if (hashCode != 738597099) {
                            if (hashCode != 1045209816) {
                                if (hashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                                    c10 = 2;
                                    if (c10 == 0) {
                                        if (c10 != 1) {
                                            if (c10 == 2) {
                                                i13 = i(j11, 1000L, "%02d:%02d:%02d,%03d");
                                                i14 = 19;
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        } else {
                                            i13 = i(j11, 1000L, "%02d:%02d:%02d.%03d");
                                            i14 = 25;
                                        }
                                    } else {
                                        i13 = i(j11, 10000L, "%01d:%02d:%02d:%02d");
                                        i14 = 21;
                                    }
                                    System.arraycopy(i13, 0, bArr, i14, i13.length);
                                    i15 = qVar.f11344b;
                                    while (true) {
                                        if (i15 >= qVar.f11345c) {
                                            break;
                                        }
                                        if (qVar.f11343a[i15] == 0) {
                                            qVar.F(i15);
                                            break;
                                        }
                                        i15++;
                                    }
                                    bVar.X.a(qVar.f11345c, qVar);
                                    i16 = i11 + qVar.f11345c;
                                    if ((i10 & 268435456) != 0) {
                                        int i17 = this.K;
                                        q qVar2 = this.f28048n;
                                        if (i17 > 1) {
                                            qVar2.D(0);
                                        } else {
                                            int i18 = qVar2.f11345c;
                                            bVar.X.d(i18, qVar2);
                                            i16 += i18;
                                        }
                                    }
                                    bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
                                }
                                c10 = 65535;
                                if (c10 == 0) {
                                }
                                System.arraycopy(i13, 0, bArr, i14, i13.length);
                                i15 = qVar.f11344b;
                                while (true) {
                                    if (i15 >= qVar.f11345c) {
                                    }
                                    i15++;
                                }
                                bVar.X.a(qVar.f11345c, qVar);
                                i16 = i11 + qVar.f11345c;
                                if ((i10 & 268435456) != 0) {
                                }
                                bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
                            } else {
                                if (str.equals("S_TEXT/WEBVTT")) {
                                    c10 = 1;
                                    if (c10 == 0) {
                                    }
                                    System.arraycopy(i13, 0, bArr, i14, i13.length);
                                    i15 = qVar.f11344b;
                                    while (true) {
                                        if (i15 >= qVar.f11345c) {
                                        }
                                        i15++;
                                    }
                                    bVar.X.a(qVar.f11345c, qVar);
                                    i16 = i11 + qVar.f11345c;
                                    if ((i10 & 268435456) != 0) {
                                    }
                                    bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
                                }
                                c10 = 65535;
                                if (c10 == 0) {
                                }
                                System.arraycopy(i13, 0, bArr, i14, i13.length);
                                i15 = qVar.f11344b;
                                while (true) {
                                    if (i15 >= qVar.f11345c) {
                                    }
                                    i15++;
                                }
                                bVar.X.a(qVar.f11345c, qVar);
                                i16 = i11 + qVar.f11345c;
                                if ((i10 & 268435456) != 0) {
                                }
                                bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
                            }
                        } else {
                            if (str.equals("S_TEXT/ASS")) {
                                c10 = 0;
                                if (c10 == 0) {
                                }
                                System.arraycopy(i13, 0, bArr, i14, i13.length);
                                i15 = qVar.f11344b;
                                while (true) {
                                    if (i15 >= qVar.f11345c) {
                                    }
                                    i15++;
                                }
                                bVar.X.a(qVar.f11345c, qVar);
                                i16 = i11 + qVar.f11345c;
                                if ((i10 & 268435456) != 0) {
                                }
                                bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
                            }
                            c10 = 65535;
                            if (c10 == 0) {
                            }
                            System.arraycopy(i13, 0, bArr, i14, i13.length);
                            i15 = qVar.f11344b;
                            while (true) {
                                if (i15 >= qVar.f11345c) {
                                }
                                i15++;
                            }
                            bVar.X.a(qVar.f11345c, qVar);
                            i16 = i11 + qVar.f11345c;
                            if ((i10 & 268435456) != 0) {
                            }
                            bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
                        }
                    }
                }
            }
            i16 = i11;
            if ((i10 & 268435456) != 0) {
            }
            bVar.X.b(j10, i10, i16, i12, bVar.f28069j);
        }
        this.F = true;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.B = -9223372036854775807L;
        this.G = 0;
        q3.a aVar = (q3.a) this.f28034a;
        aVar.f28025e = 0;
        aVar.f28022b.clear();
        e eVar = aVar.f28023c;
        eVar.f28087b = 0;
        eVar.f28088c = 0;
        e eVar2 = this.f28036b;
        eVar2.f28087b = 0;
        eVar2.f28088c = 0;
        k();
        int i10 = 0;
        while (true) {
            SparseArray<b> sparseArray = this.f28038c;
            if (i10 < sparseArray.size()) {
                g0 g0Var = sparseArray.valueAt(i10).T;
                if (g0Var != null) {
                    g0Var.f6480b = false;
                    g0Var.f6481c = 0;
                }
                i10++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a2, code lost:
    
        if (r2 == r4) goto L36;
     */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(o oVar) {
        boolean z10 = true;
        l lVar = new l(1);
        b3.i iVar = (b3.i) oVar;
        long j10 = iVar.f6499c;
        long j11 = 1024;
        if (j10 != -1 && j10 <= 1024) {
            j11 = j10;
        }
        int i10 = (int) j11;
        iVar.d(((q) lVar.f11328b).f11343a, 0, 4, false);
        lVar.f11327a = 4;
        for (long w10 = ((q) lVar.f11328b).w(); w10 != 440786851; w10 = ((w10 << 8) & (-256)) | (((q) lVar.f11328b).f11343a[0] & 255)) {
            int i11 = lVar.f11327a + 1;
            lVar.f11327a = i11;
            if (i11 == i10) {
                return false;
            }
            iVar.d(((q) lVar.f11328b).f11343a, 0, 1, false);
        }
        long c10 = lVar.c(iVar);
        long j12 = lVar.f11327a;
        if (c10 != Long.MIN_VALUE && (j10 == -1 || j12 + c10 < j10)) {
            while (true) {
                long j13 = lVar.f11327a;
                long j14 = j12 + c10;
                if (j13 < j14) {
                    if (lVar.c(iVar) == Long.MIN_VALUE) {
                        return false;
                    }
                    long c11 = lVar.c(iVar);
                    if (c11 < 0 || c11 > 2147483647L) {
                        return false;
                    }
                    if (c11 != 0) {
                        int i12 = (int) c11;
                        iVar.k(i12, false);
                        lVar.f11327a += i12;
                    }
                }
            }
        }
        z10 = false;
        return z10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x01f2, code lost:
    
        r5 = true;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0942, code lost:
    
        if (r5 == false) goto L501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0944, code lost:
    
        r6 = r38.getPosition();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x094a, code lost:
    
        if (r37.f28058y == false) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x094c, code lost:
    
        r37.A = r6;
        r39.f6433a = r37.f28059z;
        r37.f28058y = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0965, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0968, code lost:
    
        if (r4 == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x096a, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0472, code lost:
    
        throw androidx.media3.common.ParserException.a("EBML lacing sample size out of range.", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0957, code lost:
    
        if (r37.f28055v == false) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0959, code lost:
    
        r3 = r37.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x095f, code lost:
    
        if (r3 == (-1)) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0961, code lost:
    
        r39.f6433a = r3;
        r37.A = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0967, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0733, code lost:
    
        throw androidx.media3.common.ParserException.a("DocTypeReadVersion " + r10 + " not supported", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0983, code lost:
    
        if (r5 != false) goto L477;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0985, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0986, code lost:
    
        r1 = r37.f28038c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x098c, code lost:
    
        if (r3 >= r1.size()) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x098e, code lost:
    
        r1 = r1.valueAt(r3);
        r1.X.getClass();
        r2 = r1.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x099b, code lost:
    
        if (r2 == null) goto L527;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x099d, code lost:
    
        r2.a(r1.X, r1.f28069j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x09a4, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x09a7, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x09a9, code lost:
    
        return 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        byte[] bArr;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String str;
        boolean z14;
        d dVar;
        long j10;
        int i11;
        int i12;
        double longBitsToDouble;
        long j11;
        byte[] bArr2;
        boolean z15;
        boolean z16 = false;
        this.F = false;
        boolean z17 = true;
        boolean z18 = true;
        while (true) {
            int i13 = -1;
            if (z18 && !this.F) {
                q3.a aVar = (q3.a) this.f28034a;
                ac.g.j(aVar.f28024d);
                boolean z19 = z16;
                while (true) {
                    ArrayDeque<a.C0379a> arrayDeque = aVar.f28022b;
                    a.C0379a peek = arrayDeque.peek();
                    if (peek != null && oVar.getPosition() >= peek.f28029b) {
                        ((a) aVar.f28024d).a(arrayDeque.pop().f28028a);
                        z11 = z19;
                    } else {
                        int i14 = aVar.f28025e;
                        int i15 = 4;
                        byte[] bArr3 = aVar.f28021a;
                        e eVar = aVar.f28023c;
                        if (i14 == 0) {
                            long b9 = eVar.b(oVar, z17, z19, 4);
                            if (b9 == -2) {
                                oVar.i();
                                while (true) {
                                    oVar.l(bArr3, z19 ? 1 : 0, i15);
                                    byte b10 = bArr3[z19 ? 1 : 0];
                                    int i16 = z19 ? 1 : 0;
                                    while (true) {
                                        if (i16 < 8) {
                                            bArr2 = bArr3;
                                            long j12 = e.f28085d[i16] & b10;
                                            i16++;
                                            if (j12 == 0) {
                                                bArr3 = bArr2;
                                            }
                                        } else {
                                            bArr2 = bArr3;
                                            i16 = i13;
                                        }
                                    }
                                    if (i16 != i13 && i16 <= 4) {
                                        bArr = bArr2;
                                        int a10 = (int) e.a(bArr, i16, z19);
                                        d.this.getClass();
                                        if (a10 != 357149030 && a10 != 524531317 && a10 != 475249515 && a10 != 374648427) {
                                            z15 = z19 ? 1 : 0;
                                        } else {
                                            z15 = true;
                                        }
                                        if (z15) {
                                            oVar.j(i16);
                                            j11 = a10;
                                            z17 = true;
                                        }
                                    } else {
                                        bArr = bArr2;
                                    }
                                    oVar.j(1);
                                    bArr3 = bArr;
                                    i15 = 4;
                                }
                            } else {
                                bArr = bArr3;
                                j11 = b9;
                            }
                            if (j11 == -1) {
                                z18 = z19 ? 1 : 0;
                                boolean z20 = z19;
                            } else {
                                aVar.f28026f = (int) j11;
                                aVar.f28025e = z17 ? 1 : 0;
                            }
                        } else {
                            bArr = bArr3;
                        }
                        if (aVar.f28025e == z17) {
                            aVar.f28027g = eVar.b(oVar, z19, z17, 8);
                            aVar.f28025e = 2;
                        }
                        q3.b bVar = aVar.f28024d;
                        int i17 = aVar.f28026f;
                        d.this.getClass();
                        switch (i17) {
                            case 131:
                            case 136:
                            case 155:
                            case 159:
                            case 176:
                            case 179:
                            case 186:
                            case 215:
                            case 231:
                            case 238:
                            case 241:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 30114:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                i10 = 2;
                                break;
                            case 134:
                            case 17026:
                            case 21358:
                            case 2274716:
                                i10 = 3;
                                break;
                            case 160:
                            case 166:
                            case 174:
                            case 183:
                            case 187:
                            case 224:
                            case 225:
                            case 16868:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                i10 = 1;
                                break;
                            case 161:
                            case 163:
                            case 165:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                i10 = 4;
                                break;
                            case 181:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                i10 = 5;
                                break;
                            default:
                                i10 = z19 ? 1 : 0;
                                break;
                        }
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 != 3) {
                                        if (i10 != 4) {
                                            if (i10 == 5) {
                                                long j13 = aVar.f28027g;
                                                if (j13 != 4 && j13 != 8) {
                                                    throw ParserException.a("Invalid float size: " + aVar.f28027g, null);
                                                }
                                                q3.b bVar2 = aVar.f28024d;
                                                int i18 = aVar.f28026f;
                                                int i19 = (int) j13;
                                                oVar.readFully(bArr, z19 ? 1 : 0, i19);
                                                long j14 = 0;
                                                for (int i20 = z19 ? 1 : 0; i20 < i19; i20++) {
                                                    j14 = (bArr[i20] & 255) | (j14 << 8);
                                                }
                                                if (i19 == 4) {
                                                    longBitsToDouble = Float.intBitsToFloat((int) j14);
                                                } else {
                                                    longBitsToDouble = Double.longBitsToDouble(j14);
                                                }
                                                d dVar2 = d.this;
                                                if (i18 != 181) {
                                                    if (i18 != 17545) {
                                                        switch (i18) {
                                                            case 21969:
                                                                dVar2.d(i18);
                                                                dVar2.u.D = (float) longBitsToDouble;
                                                                break;
                                                            case 21970:
                                                                dVar2.d(i18);
                                                                dVar2.u.E = (float) longBitsToDouble;
                                                                break;
                                                            case 21971:
                                                                dVar2.d(i18);
                                                                dVar2.u.F = (float) longBitsToDouble;
                                                                break;
                                                            case 21972:
                                                                dVar2.d(i18);
                                                                dVar2.u.G = (float) longBitsToDouble;
                                                                break;
                                                            case 21973:
                                                                dVar2.d(i18);
                                                                dVar2.u.H = (float) longBitsToDouble;
                                                                break;
                                                            case 21974:
                                                                dVar2.d(i18);
                                                                dVar2.u.I = (float) longBitsToDouble;
                                                                break;
                                                            case 21975:
                                                                dVar2.d(i18);
                                                                dVar2.u.J = (float) longBitsToDouble;
                                                                break;
                                                            case 21976:
                                                                dVar2.d(i18);
                                                                dVar2.u.K = (float) longBitsToDouble;
                                                                break;
                                                            case 21977:
                                                                dVar2.d(i18);
                                                                dVar2.u.L = (float) longBitsToDouble;
                                                                break;
                                                            case 21978:
                                                                dVar2.d(i18);
                                                                dVar2.u.M = (float) longBitsToDouble;
                                                                break;
                                                            default:
                                                                switch (i18) {
                                                                    case 30323:
                                                                        dVar2.d(i18);
                                                                        dVar2.u.f28078s = (float) longBitsToDouble;
                                                                        break;
                                                                    case 30324:
                                                                        dVar2.d(i18);
                                                                        dVar2.u.f28079t = (float) longBitsToDouble;
                                                                        break;
                                                                    case 30325:
                                                                        dVar2.d(i18);
                                                                        dVar2.u.u = (float) longBitsToDouble;
                                                                        break;
                                                                    default:
                                                                        dVar2.getClass();
                                                                        break;
                                                                }
                                                        }
                                                    } else {
                                                        dVar2.f28053s = (long) longBitsToDouble;
                                                    }
                                                } else {
                                                    dVar2.d(i18);
                                                    dVar2.u.Q = (int) longBitsToDouble;
                                                }
                                                aVar.f28025e = z19 ? 1 : 0;
                                                z11 = z19;
                                            } else {
                                                throw ParserException.a("Invalid element type " + i10, null);
                                            }
                                        } else {
                                            q3.b bVar3 = aVar.f28024d;
                                            int i21 = aVar.f28026f;
                                            int i22 = (int) aVar.f28027g;
                                            d dVar3 = d.this;
                                            SparseArray<b> sparseArray = dVar3.f28038c;
                                            if (i21 != 161 && i21 != 163) {
                                                if (i21 != 165) {
                                                    if (i21 != 16877) {
                                                        if (i21 != 16981) {
                                                            if (i21 != 18402) {
                                                                if (i21 != 21419) {
                                                                    if (i21 != 25506) {
                                                                        if (i21 == 30322) {
                                                                            dVar3.d(i21);
                                                                            byte[] bArr4 = new byte[i22];
                                                                            dVar3.u.f28080v = bArr4;
                                                                            oVar.readFully(bArr4, z19 ? 1 : 0, i22);
                                                                            z14 = z19;
                                                                        } else {
                                                                            throw ParserException.a("Unexpected id: " + i21, null);
                                                                        }
                                                                    } else {
                                                                        dVar3.d(i21);
                                                                        byte[] bArr5 = new byte[i22];
                                                                        dVar3.u.f28070k = bArr5;
                                                                        oVar.readFully(bArr5, z19 ? 1 : 0, i22);
                                                                        z14 = z19;
                                                                    }
                                                                } else {
                                                                    q qVar = dVar3.f28043i;
                                                                    Arrays.fill(qVar.f11343a, z19 ? (byte) 1 : (byte) 0);
                                                                    oVar.readFully(qVar.f11343a, 4 - i22, i22);
                                                                    qVar.G(z19 ? 1 : 0);
                                                                    dVar3.f28056w = (int) qVar.w();
                                                                    z14 = z19;
                                                                }
                                                            } else {
                                                                byte[] bArr6 = new byte[i22];
                                                                oVar.readFully(bArr6, z19 ? 1 : 0, i22);
                                                                dVar3.d(i21);
                                                                dVar3.u.f28069j = new f0.a(1, bArr6, z19 ? 1 : 0, z19 ? 1 : 0);
                                                                z14 = z19;
                                                            }
                                                        } else {
                                                            dVar3.d(i21);
                                                            byte[] bArr7 = new byte[i22];
                                                            dVar3.u.f28068i = bArr7;
                                                            oVar.readFully(bArr7, z19 ? 1 : 0, i22);
                                                            z14 = z19;
                                                        }
                                                    } else {
                                                        dVar3.d(i21);
                                                        b bVar4 = dVar3.u;
                                                        int i23 = bVar4.f28067g;
                                                        if (i23 != 1685485123 && i23 != 1685480259) {
                                                            oVar.j(i22);
                                                            z14 = z19;
                                                        } else {
                                                            byte[] bArr8 = new byte[i22];
                                                            bVar4.N = bArr8;
                                                            oVar.readFully(bArr8, z19 ? 1 : 0, i22);
                                                            z14 = z19;
                                                        }
                                                    }
                                                } else {
                                                    z14 = z19;
                                                    if (dVar3.G == 2) {
                                                        b bVar5 = sparseArray.get(dVar3.M);
                                                        if (dVar3.P == 4 && "V_VP9".equals(bVar5.f28062b)) {
                                                            q qVar2 = dVar3.f28048n;
                                                            qVar2.D(i22);
                                                            oVar.readFully(qVar2.f11343a, z19 ? 1 : 0, i22);
                                                            z14 = z19;
                                                        } else {
                                                            oVar.j(i22);
                                                            z14 = z19;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i24 = dVar3.G;
                                                q qVar3 = dVar3.f28042g;
                                                if (i24 == 0) {
                                                    e eVar2 = dVar3.f28036b;
                                                    dVar3.M = (int) eVar2.b(oVar, z19, true, 8);
                                                    dVar3.N = eVar2.f28088c;
                                                    dVar3.I = -9223372036854775807L;
                                                    dVar3.G = 1;
                                                    qVar3.D(z19 ? 1 : 0);
                                                }
                                                b bVar6 = sparseArray.get(dVar3.M);
                                                if (bVar6 == null) {
                                                    oVar.j(i22 - dVar3.N);
                                                    dVar3.G = z19 ? 1 : 0;
                                                    z14 = z19;
                                                } else {
                                                    bVar6.X.getClass();
                                                    if (dVar3.G == 1) {
                                                        dVar3.j(oVar, 3);
                                                        int i25 = (qVar3.f11343a[2] & 6) >> 1;
                                                        if (i25 == 0) {
                                                            dVar3.K = 1;
                                                            int[] iArr = dVar3.L;
                                                            if (iArr == null) {
                                                                iArr = new int[1];
                                                            } else if (iArr.length < 1) {
                                                                iArr = new int[Math.max(iArr.length * 2, 1)];
                                                            }
                                                            dVar3.L = iArr;
                                                            iArr[z19 ? 1 : 0] = (i22 - dVar3.N) - 3;
                                                        } else {
                                                            dVar3.j(oVar, 4);
                                                            int i26 = (qVar3.f11343a[3] & 255) + 1;
                                                            dVar3.K = i26;
                                                            int[] iArr2 = dVar3.L;
                                                            if (iArr2 == null) {
                                                                iArr2 = new int[i26];
                                                            } else if (iArr2.length < i26) {
                                                                iArr2 = new int[Math.max(iArr2.length * 2, i26)];
                                                            }
                                                            dVar3.L = iArr2;
                                                            if (i25 == 2) {
                                                                int i27 = (i22 - dVar3.N) - 4;
                                                                int i28 = dVar3.K;
                                                                Arrays.fill(iArr2, z19 ? 1 : 0, i28, i27 / i28);
                                                            } else {
                                                                int i29 = 1;
                                                                if (i25 == 1) {
                                                                    int i30 = z19 ? 1 : 0;
                                                                    int i31 = 4;
                                                                    int i32 = i30;
                                                                    while (true) {
                                                                        int i33 = dVar3.K - 1;
                                                                        if (i32 < i33) {
                                                                            dVar3.L[i32] = z19 ? 1 : 0;
                                                                            while (true) {
                                                                                i31 += i29;
                                                                                dVar3.j(oVar, i31);
                                                                                int i34 = qVar3.f11343a[i31 - 1] & 255;
                                                                                int[] iArr3 = dVar3.L;
                                                                                i11 = iArr3[i32] + i34;
                                                                                iArr3[i32] = i11;
                                                                                if (i34 != 255) {
                                                                                    break;
                                                                                }
                                                                                i29 = 1;
                                                                            }
                                                                            i30 += i11;
                                                                            i32++;
                                                                            i29 = 1;
                                                                        } else {
                                                                            dVar3.L[i33] = ((i22 - dVar3.N) - i31) - i30;
                                                                        }
                                                                    }
                                                                } else if (i25 == 3) {
                                                                    int i35 = z19 ? 1 : 0;
                                                                    int i36 = 4;
                                                                    int i37 = i35;
                                                                    int i38 = z19;
                                                                    while (true) {
                                                                        int i39 = dVar3.K - 1;
                                                                        if (i35 < i39) {
                                                                            dVar3.L[i35] = i38;
                                                                            i36++;
                                                                            dVar3.j(oVar, i36);
                                                                            int i40 = i36 - 1;
                                                                            if (qVar3.f11343a[i40] != 0) {
                                                                                int i41 = i38;
                                                                                while (true) {
                                                                                    if (i41 < 8) {
                                                                                        int i42 = 1 << (7 - i41);
                                                                                        if ((qVar3.f11343a[i40] & i42) != 0) {
                                                                                            int i43 = i36 + i41;
                                                                                            dVar3.j(oVar, i43);
                                                                                            dVar = dVar3;
                                                                                            j10 = (~i42) & qVar3.f11343a[i40] & 255;
                                                                                            int i44 = i40 + 1;
                                                                                            while (i44 < i43) {
                                                                                                j10 = (j10 << 8) | (qVar3.f11343a[i44] & 255);
                                                                                                i44++;
                                                                                                i41 = i41;
                                                                                                i43 = i43;
                                                                                            }
                                                                                            int i45 = i43;
                                                                                            int i46 = i41;
                                                                                            if (i35 > 0) {
                                                                                                j10 -= (1 << ((i46 * 7) + 6)) - 1;
                                                                                            }
                                                                                            i36 = i45;
                                                                                        } else {
                                                                                            i41++;
                                                                                        }
                                                                                    } else {
                                                                                        dVar = dVar3;
                                                                                        j10 = 0;
                                                                                    }
                                                                                }
                                                                                if (j10 >= -2147483648L && j10 <= 2147483647L) {
                                                                                    int i47 = (int) j10;
                                                                                    dVar3 = dVar;
                                                                                    int[] iArr4 = dVar3.L;
                                                                                    if (i35 != 0) {
                                                                                        i47 += iArr4[i35 - 1];
                                                                                    }
                                                                                    iArr4[i35] = i47;
                                                                                    i37 += i47;
                                                                                    i35++;
                                                                                    i38 = 0;
                                                                                }
                                                                            } else {
                                                                                throw ParserException.a("No valid varint length mask found", null);
                                                                            }
                                                                        } else {
                                                                            dVar3.L[i39] = ((i22 - dVar3.N) - i36) - i37;
                                                                        }
                                                                    }
                                                                } else {
                                                                    throw ParserException.a("Unexpected lacing value: " + i25, null);
                                                                }
                                                            }
                                                        }
                                                        byte[] bArr9 = qVar3.f11343a;
                                                        dVar3.H = dVar3.l((bArr9[1] & 255) | (bArr9[0] << 8)) + dVar3.B;
                                                        if (bVar6.f28064d != 2 && (i21 != 163 || (qVar3.f11343a[2] & 128) != 128)) {
                                                            i12 = 0;
                                                        } else {
                                                            i12 = 1;
                                                        }
                                                        dVar3.O = i12;
                                                        dVar3.G = 2;
                                                        dVar3.J = 0;
                                                    }
                                                    if (i21 == 163) {
                                                        while (true) {
                                                            int i48 = dVar3.J;
                                                            if (i48 < dVar3.K) {
                                                                dVar3.e(bVar6, ((dVar3.J * bVar6.f28065e) / CloseCodes.NORMAL_CLOSURE) + dVar3.H, dVar3.O, dVar3.m(oVar, bVar6, dVar3.L[i48], false), 0);
                                                                dVar3.J++;
                                                            } else {
                                                                z14 = false;
                                                                dVar3.G = 0;
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            int i49 = dVar3.J;
                                                            if (i49 < dVar3.K) {
                                                                int[] iArr5 = dVar3.L;
                                                                iArr5[i49] = dVar3.m(oVar, bVar6, iArr5[i49], true);
                                                                dVar3.J++;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar.f28025e = z14 ? 1 : 0;
                                            z11 = z14;
                                        }
                                    } else {
                                        long j15 = aVar.f28027g;
                                        if (j15 <= 2147483647L) {
                                            q3.b bVar7 = aVar.f28024d;
                                            int i50 = aVar.f28026f;
                                            int i51 = (int) j15;
                                            if (i51 == 0) {
                                                str = "";
                                            } else {
                                                byte[] bArr10 = new byte[i51];
                                                oVar.readFully(bArr10, 0, i51);
                                                while (i51 > 0) {
                                                    int i52 = i51 - 1;
                                                    if (bArr10[i52] == 0) {
                                                        i51 = i52;
                                                    } else {
                                                        str = new String(bArr10, 0, i51);
                                                    }
                                                }
                                                str = new String(bArr10, 0, i51);
                                            }
                                            d dVar4 = d.this;
                                            dVar4.getClass();
                                            if (i50 != 134) {
                                                if (i50 != 17026) {
                                                    if (i50 != 21358) {
                                                        if (i50 == 2274716) {
                                                            dVar4.d(i50);
                                                            dVar4.u.W = str;
                                                        }
                                                    } else {
                                                        dVar4.d(i50);
                                                        dVar4.u.f28061a = str;
                                                    }
                                                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                                    throw ParserException.a("DocType " + str + " not supported", null);
                                                }
                                            } else {
                                                dVar4.d(i50);
                                                dVar4.u.f28062b = str;
                                            }
                                            z11 = false;
                                            aVar.f28025e = 0;
                                        } else {
                                            throw ParserException.a("String element size: " + aVar.f28027g, null);
                                        }
                                    }
                                } else {
                                    long j16 = aVar.f28027g;
                                    if (j16 <= 8) {
                                        q3.b bVar8 = aVar.f28024d;
                                        int i53 = aVar.f28026f;
                                        int i54 = (int) j16;
                                        oVar.readFully(bArr, 0, i54);
                                        long j17 = 0;
                                        for (int i55 = 0; i55 < i54; i55++) {
                                            j17 = (j17 << 8) | (bArr[i55] & 255);
                                        }
                                        d dVar5 = d.this;
                                        dVar5.getClass();
                                        if (i53 != 20529) {
                                            if (i53 != 20530) {
                                                switch (i53) {
                                                    case 131:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28064d = (int) j17;
                                                        break;
                                                    case 136:
                                                        dVar5.d(i53);
                                                        b bVar9 = dVar5.u;
                                                        if (j17 == 1) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        bVar9.V = z12;
                                                        break;
                                                    case 155:
                                                        dVar5.I = dVar5.l(j17);
                                                        break;
                                                    case 159:
                                                        dVar5.d(i53);
                                                        dVar5.u.O = (int) j17;
                                                        break;
                                                    case 176:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28072m = (int) j17;
                                                        break;
                                                    case 179:
                                                        dVar5.b(i53);
                                                        dVar5.C.a(dVar5.l(j17));
                                                        break;
                                                    case 186:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28073n = (int) j17;
                                                        break;
                                                    case 215:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28063c = (int) j17;
                                                        break;
                                                    case 231:
                                                        dVar5.B = dVar5.l(j17);
                                                        break;
                                                    case 238:
                                                        dVar5.P = (int) j17;
                                                        break;
                                                    case 241:
                                                        if (!dVar5.E) {
                                                            dVar5.b(i53);
                                                            dVar5.D.a(j17);
                                                            dVar5.E = true;
                                                            break;
                                                        }
                                                        break;
                                                    case 251:
                                                        dVar5.Q = true;
                                                        break;
                                                    case 16871:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28067g = (int) j17;
                                                        break;
                                                    case 16980:
                                                        if (j17 != 3) {
                                                            throw ParserException.a("ContentCompAlgo " + j17 + " not supported", null);
                                                        }
                                                        break;
                                                    case 17029:
                                                        if (j17 < 1 || j17 > 2) {
                                                        }
                                                        break;
                                                    case 17143:
                                                        if (j17 != 1) {
                                                            throw ParserException.a("EBMLReadVersion " + j17 + " not supported", null);
                                                        }
                                                        break;
                                                    case 18401:
                                                        if (j17 != 5) {
                                                            throw ParserException.a("ContentEncAlgo " + j17 + " not supported", null);
                                                        }
                                                        break;
                                                    case 18408:
                                                        if (j17 != 1) {
                                                            throw ParserException.a("AESSettingsCipherMode " + j17 + " not supported", null);
                                                        }
                                                        break;
                                                    case 21420:
                                                        dVar5.f28057x = j17 + dVar5.f28051q;
                                                        break;
                                                    case 21432:
                                                        int i56 = (int) j17;
                                                        dVar5.d(i53);
                                                        if (i56 != 0) {
                                                            if (i56 != 1) {
                                                                if (i56 != 3) {
                                                                    if (i56 == 15) {
                                                                        dVar5.u.f28081w = 3;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    dVar5.u.f28081w = 1;
                                                                    break;
                                                                }
                                                            } else {
                                                                dVar5.u.f28081w = 2;
                                                                break;
                                                            }
                                                        } else {
                                                            dVar5.u.f28081w = 0;
                                                            break;
                                                        }
                                                        break;
                                                    case 21680:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28074o = (int) j17;
                                                        break;
                                                    case 21682:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28076q = (int) j17;
                                                        break;
                                                    case 21690:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28075p = (int) j17;
                                                        break;
                                                    case 21930:
                                                        dVar5.d(i53);
                                                        b bVar10 = dVar5.u;
                                                        if (j17 == 1) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                        bVar10.U = z13;
                                                        break;
                                                    case 21998:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28066f = (int) j17;
                                                        break;
                                                    case 22186:
                                                        dVar5.d(i53);
                                                        dVar5.u.R = j17;
                                                        break;
                                                    case 22203:
                                                        dVar5.d(i53);
                                                        dVar5.u.S = j17;
                                                        break;
                                                    case 25188:
                                                        dVar5.d(i53);
                                                        dVar5.u.P = (int) j17;
                                                        break;
                                                    case 30114:
                                                        dVar5.R = j17;
                                                        break;
                                                    case 30321:
                                                        dVar5.d(i53);
                                                        int i57 = (int) j17;
                                                        if (i57 != 0) {
                                                            if (i57 != 1) {
                                                                if (i57 != 2) {
                                                                    if (i57 == 3) {
                                                                        dVar5.u.f28077r = 3;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    dVar5.u.f28077r = 2;
                                                                    break;
                                                                }
                                                            } else {
                                                                dVar5.u.f28077r = 1;
                                                                break;
                                                            }
                                                        } else {
                                                            dVar5.u.f28077r = 0;
                                                            break;
                                                        }
                                                        break;
                                                    case 2352003:
                                                        dVar5.d(i53);
                                                        dVar5.u.f28065e = (int) j17;
                                                        break;
                                                    case 2807729:
                                                        dVar5.f28052r = j17;
                                                        break;
                                                    default:
                                                        switch (i53) {
                                                            case 21945:
                                                                dVar5.d(i53);
                                                                int i58 = (int) j17;
                                                                if (i58 != 1) {
                                                                    if (i58 == 2) {
                                                                        dVar5.u.A = 1;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    dVar5.u.A = 2;
                                                                    break;
                                                                }
                                                                break;
                                                            case 21946:
                                                                dVar5.d(i53);
                                                                int b11 = androidx.media3.common.e.b((int) j17);
                                                                if (b11 != -1) {
                                                                    dVar5.u.f28084z = b11;
                                                                    break;
                                                                }
                                                                break;
                                                            case 21947:
                                                                dVar5.d(i53);
                                                                dVar5.u.f28082x = true;
                                                                int a11 = androidx.media3.common.e.a((int) j17);
                                                                if (a11 != -1) {
                                                                    dVar5.u.f28083y = a11;
                                                                    break;
                                                                }
                                                                break;
                                                            case 21948:
                                                                dVar5.d(i53);
                                                                dVar5.u.B = (int) j17;
                                                                break;
                                                            case 21949:
                                                                dVar5.d(i53);
                                                                dVar5.u.C = (int) j17;
                                                                break;
                                                        }
                                                }
                                            } else if (j17 != 1) {
                                                throw ParserException.a("ContentEncodingScope " + j17 + " not supported", null);
                                            }
                                        } else if (j17 != 0) {
                                            throw ParserException.a("ContentEncodingOrder " + j17 + " not supported", null);
                                        }
                                        z11 = false;
                                        aVar.f28025e = 0;
                                    } else {
                                        throw ParserException.a("Invalid integer size: " + aVar.f28027g, null);
                                    }
                                }
                            } else {
                                long position = oVar.getPosition();
                                arrayDeque.push(new a.C0379a(aVar.f28026f, aVar.f28027g + position));
                                q3.b bVar11 = aVar.f28024d;
                                int i59 = aVar.f28026f;
                                long j18 = aVar.f28027g;
                                d dVar6 = d.this;
                                ac.g.j(dVar6.f28037b0);
                                if (i59 != 160) {
                                    if (i59 != 174) {
                                        if (i59 != 187) {
                                            if (i59 != 19899) {
                                                if (i59 != 20533) {
                                                    if (i59 != 21968) {
                                                        if (i59 != 408125543) {
                                                            if (i59 != 475249515) {
                                                                if (i59 == 524531317 && !dVar6.f28055v) {
                                                                    if (dVar6.f28039d && dVar6.f28059z != -1) {
                                                                        dVar6.f28058y = true;
                                                                    } else {
                                                                        dVar6.f28037b0.l(new d0.b(dVar6.f28054t));
                                                                        dVar6.f28055v = true;
                                                                    }
                                                                }
                                                            } else {
                                                                dVar6.C = new l(0);
                                                                dVar6.D = new l(0);
                                                            }
                                                        } else {
                                                            long j19 = dVar6.f28051q;
                                                            if (j19 != -1 && j19 != position) {
                                                                throw ParserException.a("Multiple Segment elements not supported", null);
                                                            }
                                                            dVar6.f28051q = position;
                                                            dVar6.f28050p = j18;
                                                        }
                                                    } else {
                                                        dVar6.d(i59);
                                                        dVar6.u.f28082x = true;
                                                    }
                                                } else {
                                                    dVar6.d(i59);
                                                    dVar6.u.h = true;
                                                }
                                            } else {
                                                dVar6.f28056w = -1;
                                                dVar6.f28057x = -1L;
                                            }
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                            dVar6.E = false;
                                        }
                                    } else {
                                        z10 = false;
                                        dVar6.u = new b();
                                    }
                                } else {
                                    z10 = false;
                                    dVar6.Q = false;
                                    dVar6.R = 0L;
                                }
                                aVar.f28025e = z10 ? 1 : 0;
                                z11 = z10;
                            }
                        } else {
                            oVar.j((int) aVar.f28027g);
                            aVar.f28025e = 0;
                            i13 = -1;
                            z17 = true;
                            z19 = 0;
                        }
                    }
                }
            }
            z17 = true;
            z16 = false;
        }
    }

    public final void j(o oVar, int i10) {
        q qVar = this.f28042g;
        if (qVar.f11345c >= i10) {
            return;
        }
        byte[] bArr = qVar.f11343a;
        if (bArr.length < i10) {
            qVar.a(Math.max(bArr.length * 2, i10));
        }
        byte[] bArr2 = qVar.f11343a;
        int i11 = qVar.f11345c;
        oVar.readFully(bArr2, i11, i10 - i11);
        qVar.F(i10);
    }

    public final void k() {
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = 0;
        this.Z = (byte) 0;
        this.f28035a0 = false;
        this.f28044j.D(0);
    }

    public final long l(long j10) {
        long j11 = this.f28052r;
        if (j11 != -9223372036854775807L) {
            return y.Q(j10, j11, 1000L);
        }
        throw ParserException.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final int m(o oVar, b bVar, int i10, boolean z10) {
        int e10;
        int e11;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        if ("S_TEXT/UTF8".equals(bVar.f28062b)) {
            n(oVar, f28030c0, i10);
            int i12 = this.T;
            k();
            return i12;
        }
        if ("S_TEXT/ASS".equals(bVar.f28062b)) {
            n(oVar, e0, i10);
            int i13 = this.T;
            k();
            return i13;
        }
        if ("S_TEXT/WEBVTT".equals(bVar.f28062b)) {
            n(oVar, f28032f0, i10);
            int i14 = this.T;
            k();
            return i14;
        }
        f0 f0Var = bVar.X;
        boolean z14 = this.V;
        boolean z15 = true;
        q qVar = this.f28044j;
        if (!z14) {
            boolean z16 = bVar.h;
            q qVar2 = this.f28042g;
            if (z16) {
                this.O &= -1073741825;
                int i15 = 128;
                if (!this.W) {
                    oVar.readFully(qVar2.f11343a, 0, 1);
                    this.S++;
                    byte b9 = qVar2.f11343a[0];
                    if ((b9 & 128) != 128) {
                        this.Z = b9;
                        this.W = true;
                    } else {
                        throw ParserException.a("Extension bit is set in signal byte", null);
                    }
                }
                byte b10 = this.Z;
                if ((b10 & 1) == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if ((b10 & 2) == 2) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    this.O |= 1073741824;
                    if (!this.f28035a0) {
                        q qVar3 = this.f28046l;
                        oVar.readFully(qVar3.f11343a, 0, 8);
                        this.S += 8;
                        this.f28035a0 = true;
                        byte[] bArr = qVar2.f11343a;
                        if (!z13) {
                            i15 = 0;
                        }
                        bArr[0] = (byte) (i15 | 8);
                        qVar2.G(0);
                        f0Var.d(1, qVar2);
                        this.T++;
                        qVar3.G(0);
                        f0Var.d(8, qVar3);
                        this.T += 8;
                    }
                    if (z13) {
                        if (!this.X) {
                            oVar.readFully(qVar2.f11343a, 0, 1);
                            this.S++;
                            qVar2.G(0);
                            this.Y = qVar2.v();
                            this.X = true;
                        }
                        int i16 = this.Y * 4;
                        qVar2.D(i16);
                        oVar.readFully(qVar2.f11343a, 0, i16);
                        this.S += i16;
                        short s10 = (short) ((this.Y / 2) + 1);
                        int i17 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f28049o;
                        if (byteBuffer == null || byteBuffer.capacity() < i17) {
                            this.f28049o = ByteBuffer.allocate(i17);
                        }
                        this.f28049o.position(0);
                        this.f28049o.putShort(s10);
                        int i18 = 0;
                        int i19 = 0;
                        while (true) {
                            i11 = this.Y;
                            if (i18 >= i11) {
                                break;
                            }
                            int y10 = qVar2.y();
                            if (i18 % 2 == 0) {
                                this.f28049o.putShort((short) (y10 - i19));
                            } else {
                                this.f28049o.putInt(y10 - i19);
                            }
                            i18++;
                            i19 = y10;
                        }
                        int i20 = (i10 - this.S) - i19;
                        if (i11 % 2 == 1) {
                            this.f28049o.putInt(i20);
                        } else {
                            this.f28049o.putShort((short) i20);
                            this.f28049o.putInt(0);
                        }
                        byte[] array = this.f28049o.array();
                        q qVar4 = this.f28047m;
                        qVar4.E(array, i17);
                        f0Var.d(i17, qVar4);
                        this.T += i17;
                    }
                }
            } else {
                byte[] bArr2 = bVar.f28068i;
                if (bArr2 != null) {
                    qVar.E(bArr2, bArr2.length);
                }
            }
            if ("A_OPUS".equals(bVar.f28062b)) {
                z11 = z10;
            } else if (bVar.f28066f > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                this.O |= 268435456;
                this.f28048n.D(0);
                int i21 = (qVar.f11345c + i10) - this.S;
                qVar2.D(4);
                byte[] bArr3 = qVar2.f11343a;
                bArr3[0] = (byte) ((i21 >> 24) & 255);
                bArr3[1] = (byte) ((i21 >> 16) & 255);
                bArr3[2] = (byte) ((i21 >> 8) & 255);
                bArr3[3] = (byte) (i21 & 255);
                f0Var.d(4, qVar2);
                this.T += 4;
            }
            this.V = true;
        }
        int i22 = i10 + qVar.f11345c;
        if (!"V_MPEG4/ISO/AVC".equals(bVar.f28062b) && !"V_MPEGH/ISO/HEVC".equals(bVar.f28062b)) {
            if (bVar.T != null) {
                if (qVar.f11345c != 0) {
                    z15 = false;
                }
                ac.g.i(z15);
                bVar.T.c(oVar);
            }
            while (true) {
                int i23 = this.S;
                if (i23 >= i22) {
                    break;
                }
                int i24 = i22 - i23;
                int i25 = qVar.f11345c - qVar.f11344b;
                if (i25 > 0) {
                    e11 = Math.min(i24, i25);
                    f0Var.a(e11, qVar);
                } else {
                    e11 = f0Var.e(oVar, i24, false);
                }
                this.S += e11;
                this.T += e11;
            }
        } else {
            q qVar5 = this.f28041f;
            byte[] bArr4 = qVar5.f11343a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i26 = bVar.Y;
            int i27 = 4 - i26;
            while (this.S < i22) {
                int i28 = this.U;
                if (i28 == 0) {
                    int min = Math.min(i26, qVar.f11345c - qVar.f11344b);
                    oVar.readFully(bArr4, i27 + min, i26 - min);
                    if (min > 0) {
                        qVar.d(bArr4, i27, min);
                    }
                    this.S += i26;
                    qVar5.G(0);
                    this.U = qVar5.y();
                    q qVar6 = this.f28040e;
                    qVar6.G(0);
                    f0Var.a(4, qVar6);
                    this.T += 4;
                } else {
                    int i29 = qVar.f11345c - qVar.f11344b;
                    if (i29 > 0) {
                        e10 = Math.min(i28, i29);
                        f0Var.a(e10, qVar);
                    } else {
                        e10 = f0Var.e(oVar, i28, false);
                    }
                    this.S += e10;
                    this.T += e10;
                    this.U -= e10;
                }
            }
        }
        if ("A_VORBIS".equals(bVar.f28062b)) {
            q qVar7 = this.h;
            qVar7.G(0);
            f0Var.a(4, qVar7);
            this.T += 4;
        }
        int i30 = this.T;
        k();
        return i30;
    }

    public final void n(o oVar, byte[] bArr, int i10) {
        int length = bArr.length + i10;
        q qVar = this.f28045k;
        byte[] bArr2 = qVar.f11343a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i10);
            qVar.E(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        oVar.readFully(qVar.f11343a, bArr.length, i10);
        qVar.G(0);
        qVar.F(length);
    }

    @Override // b3.n
    public final void a() {
    }
}
