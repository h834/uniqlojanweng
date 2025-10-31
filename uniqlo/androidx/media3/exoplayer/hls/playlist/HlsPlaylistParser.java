package androidx.media3.exoplayer.hls.playlist;

import a2.n;
import ag.x;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.g;
import androidx.media3.common.i;
import androidx.media3.common.m;
import androidx.media3.exoplayer.hls.playlist.c;
import androidx.media3.exoplayer.hls.playlist.d;
import androidx.media3.exoplayer.upstream.c;
import d2.k;
import d2.w;
import d2.y;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n2.o;
import s3.h;
import xd.t;

/* loaded from: classes.dex */
public final class HlsPlaylistParser implements c.a<o2.c> {

    /* renamed from: a, reason: collision with root package name */
    public final d f4716a;

    /* renamed from: b, reason: collision with root package name */
    public final c f4717b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f4694c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f4695d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f4696e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f4697f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f4698g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    public static final Pattern h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f4699i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f4700j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f4701k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f4702l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f4703m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f4704n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f4705o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f4706p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f4707q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f4708r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f4709s = b("CAN-SKIP-DATERANGES");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f4710t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f4711v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w, reason: collision with root package name */
    public static final Pattern f4712w = b("CAN-BLOCK-RELOAD");

    /* renamed from: x, reason: collision with root package name */
    public static final Pattern f4713x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y, reason: collision with root package name */
    public static final Pattern f4714y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z, reason: collision with root package name */
    public static final Pattern f4715z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern A = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern B = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern I = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern L = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern N = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern O = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern P = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern Q = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern T = b("AUTOSELECT");
    public static final Pattern U = b("DEFAULT");
    public static final Pattern V = b("FORCED");
    public static final Pattern W = b("INDEPENDENT");
    public static final Pattern X = b("GAP");
    public static final Pattern Y = b("PRECISE");
    public static final Pattern Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: a0, reason: collision with root package name */
    public static final Pattern f4692a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: b0, reason: collision with root package name */
    public static final Pattern f4693b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* loaded from: classes.dex */
    public static final class DeltaUpdateException extends IOException {
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final BufferedReader f4718a;

        /* renamed from: b, reason: collision with root package name */
        public final Queue<String> f4719b;

        /* renamed from: c, reason: collision with root package name */
        public String f4720c;

        public a(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
            this.f4719b = arrayDeque;
            this.f4718a = bufferedReader;
        }

        public final boolean a() {
            String trim;
            if (this.f4720c != null) {
                return true;
            }
            Queue<String> queue = this.f4719b;
            if (!queue.isEmpty()) {
                String poll = queue.poll();
                poll.getClass();
                this.f4720c = poll;
                return true;
            }
            do {
                String readLine = this.f4718a.readLine();
                this.f4720c = readLine;
                if (readLine != null) {
                    trim = readLine.trim();
                    this.f4720c = trim;
                } else {
                    return false;
                }
            } while (trim.isEmpty());
            return true;
        }

        public final String b() {
            if (a()) {
                String str = this.f4720c;
                this.f4720c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public HlsPlaylistParser(d dVar, c cVar) {
        this.f4716a = dVar;
        this.f4717b = cVar;
    }

    public static Pattern b(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static g c(String str, g.b[] bVarArr) {
        g.b[] bVarArr2 = new g.b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            g.b bVar = bVarArr[i10];
            bVarArr2[i10] = new g.b(bVar.f3933b, bVar.f3934c, bVar.f3935d, null);
        }
        return new g(str, true, bVarArr2);
    }

    public static g.b d(String str, String str2, HashMap hashMap) {
        String k10 = k(str, J, "1", hashMap);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = K;
        if (equals) {
            String l10 = l(str, pattern, hashMap);
            return new g.b(a2.g.f150d, null, "video/mp4", Base64.decode(l10.substring(l10.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new g.b(a2.g.f150d, null, "hls", y.C(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(k10)) {
            return null;
        }
        String l11 = l(str, pattern, hashMap);
        byte[] decode = Base64.decode(l11.substring(l11.indexOf(44)), 0);
        UUID uuid = a2.g.f151e;
        return new g.b(uuid, null, "video/mp4", h.a(uuid, null, decode));
    }

    public static int e(String str, Pattern pattern) {
        return Integer.parseInt(l(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c f(d dVar, c cVar, a aVar, String str) {
        boolean z10;
        List list;
        long j10;
        long j11;
        long j12;
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        String str3;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        boolean z11;
        int i10;
        String str4;
        ArrayList arrayList3;
        int i11;
        String hexString;
        long j13;
        HashMap hashMap5;
        long j14;
        boolean z12;
        g gVar;
        c.C0046c c0046c;
        String hexString2;
        boolean z13;
        long j15;
        String hexString3;
        long j16;
        String str5;
        String str6;
        boolean z14 = dVar.f25545c;
        HashMap hashMap6 = new HashMap();
        HashMap hashMap7 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        c.e eVar = new c.e(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str7 = "";
        c cVar2 = cVar;
        d dVar2 = dVar;
        boolean z15 = z14;
        c.e eVar2 = eVar;
        String str8 = "";
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        long j20 = 0;
        long j21 = 0;
        long j22 = 0;
        long j23 = 0;
        long j24 = 0;
        long j25 = -1;
        int i12 = 0;
        long j26 = -9223372036854775807L;
        boolean z16 = false;
        boolean z17 = false;
        int i13 = 0;
        int i14 = 1;
        long j27 = -9223372036854775807L;
        long j28 = -9223372036854775807L;
        boolean z18 = false;
        g gVar2 = null;
        g gVar3 = null;
        boolean z19 = false;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        int i15 = 0;
        boolean z20 = false;
        c.C0046c c0046c2 = null;
        ArrayList arrayList8 = arrayList5;
        c.a aVar2 = null;
        while (aVar.a()) {
            String b9 = aVar.b();
            if (b9.startsWith("#EXT")) {
                arrayList7.add(b9);
            }
            if (b9.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String l10 = l(b9, f4707q, hashMap6);
                if ("VOD".equals(l10)) {
                    i12 = 1;
                } else if ("EVENT".equals(l10)) {
                    i12 = 2;
                }
            } else if (b9.equals("#EXT-X-I-FRAMES-ONLY")) {
                z20 = true;
            } else if (b9.startsWith("#EXT-X-START")) {
                double parseDouble = Double.parseDouble(l(b9, C, Collections.emptyMap()));
                z16 = h(b9, Y);
                j26 = (long) (parseDouble * 1000000.0d);
                i12 = i12;
            } else {
                int i16 = i12;
                if (b9.startsWith("#EXT-X-SERVER-CONTROL")) {
                    double i17 = i(b9, f4708r);
                    if (i17 == -9.223372036854776E18d) {
                        j10 = -9223372036854775807L;
                    } else {
                        j10 = (long) (i17 * 1000000.0d);
                    }
                    boolean h10 = h(b9, f4709s);
                    double i18 = i(b9, u);
                    if (i18 == -9.223372036854776E18d) {
                        j11 = -9223372036854775807L;
                    } else {
                        j11 = (long) (i18 * 1000000.0d);
                    }
                    double i19 = i(b9, f4711v);
                    if (i19 == -9.223372036854776E18d) {
                        j12 = -9223372036854775807L;
                    } else {
                        j12 = (long) (i19 * 1000000.0d);
                    }
                    eVar2 = new c.e(j10, h10, j11, j12, h(b9, f4712w));
                } else if (b9.startsWith("#EXT-X-PART-INF")) {
                    j28 = (long) (Double.parseDouble(l(b9, f4705o, Collections.emptyMap())) * 1000000.0d);
                } else {
                    boolean startsWith = b9.startsWith("#EXT-X-MAP");
                    Pattern pattern = E;
                    arrayList2 = arrayList7;
                    Pattern pattern2 = K;
                    if (startsWith) {
                        String l11 = l(b9, pattern2, hashMap6);
                        String k10 = k(b9, pattern, null, hashMap6);
                        if (k10 != null) {
                            int i20 = y.f11361a;
                            String[] split = k10.split("@", -1);
                            j25 = Long.parseLong(split[0]);
                            if (split.length > 1) {
                                j19 = Long.parseLong(split[1]);
                            }
                        }
                        if (j25 == -1) {
                            j19 = 0;
                        }
                        if (str10 != null && str9 == null) {
                            throw ParserException.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                        }
                        c0046c2 = new c.C0046c(j19, j25, l11, str10, str9);
                        if (j25 != -1) {
                            j19 += j25;
                        }
                        i12 = i16;
                        j25 = -1;
                        arrayList7 = arrayList2;
                    } else {
                        HashMap hashMap8 = hashMap7;
                        c.a aVar3 = aVar2;
                        if (b9.startsWith("#EXT-X-TARGETDURATION")) {
                            j27 = e(b9, f4703m) * 1000000;
                        } else if (b9.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                            j18 = Long.parseLong(l(b9, f4713x, Collections.emptyMap()));
                            arrayList = arrayList6;
                            str2 = str7;
                            j20 = j18;
                            str3 = str11;
                            aVar2 = aVar3;
                            hashMap = hashMap8;
                            hashMap2 = hashMap;
                            arrayList6 = arrayList;
                            str11 = str3;
                            i12 = i16;
                            arrayList7 = arrayList2;
                            hashMap7 = hashMap2;
                            str7 = str2;
                        } else if (b9.startsWith("#EXT-X-VERSION")) {
                            i14 = e(b9, f4706p);
                        } else {
                            if (b9.startsWith("#EXT-X-DEFINE")) {
                                String k11 = k(b9, f4692a0, null, hashMap6);
                                if (k11 != null) {
                                    String str12 = dVar2.f4793l.get(k11);
                                    if (str12 != null) {
                                        hashMap6.put(k11, str12);
                                    }
                                } else {
                                    hashMap6.put(l(b9, P, hashMap6), l(b9, Z, hashMap6));
                                }
                                hashMap3 = hashMap6;
                                arrayList = arrayList6;
                                str2 = str7;
                                str3 = str11;
                                hashMap4 = hashMap8;
                            } else if (b9.startsWith("#EXTINF")) {
                                j23 = new BigDecimal(l(b9, f4714y, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
                                str8 = k(b9, f4715z, str7, hashMap6);
                            } else {
                                if (b9.startsWith("#EXT-X-SKIP")) {
                                    int e10 = e(b9, f4710t);
                                    if (cVar2 != null && arrayList4.isEmpty()) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    ac.g.i(z11);
                                    int i21 = y.f11361a;
                                    int i22 = (int) (j18 - cVar2.f4753k);
                                    int i23 = e10 + i22;
                                    if (i22 >= 0 && i23 <= cVar2.f4760r.size()) {
                                        while (i22 < i23) {
                                            c.C0046c c0046c3 = (c.C0046c) cVar2.f4760r.get(i22);
                                            String str13 = str7;
                                            if (j18 != cVar2.f4753k) {
                                                int i24 = (cVar2.f4752j - i13) + c0046c3.f4772d;
                                                ArrayList arrayList9 = new ArrayList();
                                                long j29 = j22;
                                                int i25 = 0;
                                                while (true) {
                                                    t tVar = c0046c3.u;
                                                    i10 = i23;
                                                    if (i25 >= tVar.size()) {
                                                        break;
                                                    }
                                                    c.a aVar4 = (c.a) tVar.get(i25);
                                                    arrayList9.add(new c.a(aVar4.f4769a, aVar4.f4770b, aVar4.f4771c, i24, j29, aVar4.f4774f, aVar4.f4775i, aVar4.f4776p, aVar4.f4777q, aVar4.f4778r, aVar4.f4779s, aVar4.f4764t, aVar4.u));
                                                    j29 += aVar4.f4771c;
                                                    i25++;
                                                    i23 = i10;
                                                    str13 = str13;
                                                    arrayList6 = arrayList6;
                                                }
                                                str4 = str13;
                                                arrayList3 = arrayList6;
                                                c0046c3 = new c.C0046c(c0046c3.f4769a, c0046c3.f4770b, c0046c3.f4768t, c0046c3.f4771c, i24, j22, c0046c3.f4774f, c0046c3.f4775i, c0046c3.f4776p, c0046c3.f4777q, c0046c3.f4778r, c0046c3.f4779s, arrayList9);
                                            } else {
                                                i10 = i23;
                                                str4 = str13;
                                                arrayList3 = arrayList6;
                                            }
                                            arrayList4.add(c0046c3);
                                            j22 += c0046c3.f4771c;
                                            long j30 = c0046c3.f4778r;
                                            if (j30 != -1) {
                                                j19 = c0046c3.f4777q + j30;
                                            }
                                            String str14 = c0046c3.f4776p;
                                            if (str14 == null || !str14.equals(Long.toHexString(j20))) {
                                                str9 = str14;
                                            }
                                            j20++;
                                            i22++;
                                            int i26 = c0046c3.f4772d;
                                            c.C0046c c0046c4 = c0046c3.f4770b;
                                            g gVar4 = c0046c3.f4774f;
                                            cVar2 = cVar;
                                            i15 = i26;
                                            str10 = c0046c3.f4775i;
                                            c0046c2 = c0046c4;
                                            gVar3 = gVar4;
                                            i23 = i10;
                                            j21 = j22;
                                            str7 = str4;
                                            arrayList6 = arrayList3;
                                        }
                                        str2 = str7;
                                        dVar2 = dVar;
                                        cVar2 = cVar;
                                        arrayList = arrayList6;
                                        str3 = str11;
                                        aVar2 = aVar3;
                                        hashMap2 = hashMap8;
                                    } else {
                                        throw new DeltaUpdateException();
                                    }
                                } else {
                                    ArrayList arrayList10 = arrayList6;
                                    str2 = str7;
                                    if (b9.startsWith("#EXT-X-KEY")) {
                                        String l12 = l(b9, H, hashMap6);
                                        String k12 = k(b9, I, "identity", hashMap6);
                                        if ("NONE".equals(l12)) {
                                            treeMap.clear();
                                            str5 = null;
                                        } else {
                                            String k13 = k(b9, L, null, hashMap6);
                                            if ("identity".equals(k12)) {
                                                if ("AES-128".equals(l12)) {
                                                    str10 = l(b9, pattern2, hashMap6);
                                                    str9 = k13;
                                                    dVar2 = dVar;
                                                    cVar2 = cVar;
                                                    i12 = i16;
                                                    arrayList7 = arrayList2;
                                                    hashMap7 = hashMap8;
                                                    aVar2 = aVar3;
                                                    str7 = str2;
                                                    arrayList6 = arrayList10;
                                                }
                                            } else {
                                                String str15 = str11;
                                                if (str15 == null) {
                                                    if (!"SAMPLE-AES-CENC".equals(l12) && !"SAMPLE-AES-CTR".equals(l12)) {
                                                        str6 = "cbcs";
                                                    } else {
                                                        str6 = "cenc";
                                                    }
                                                    str11 = str6;
                                                } else {
                                                    str11 = str15;
                                                }
                                                g.b d5 = d(b9, k12, hashMap6);
                                                if (d5 != null) {
                                                    treeMap.put(k12, d5);
                                                    str5 = k13;
                                                }
                                            }
                                            str9 = k13;
                                            str10 = null;
                                            dVar2 = dVar;
                                            cVar2 = cVar;
                                            i12 = i16;
                                            arrayList7 = arrayList2;
                                            hashMap7 = hashMap8;
                                            aVar2 = aVar3;
                                            str7 = str2;
                                            arrayList6 = arrayList10;
                                        }
                                        str9 = str5;
                                        gVar3 = null;
                                        str10 = null;
                                        dVar2 = dVar;
                                        cVar2 = cVar;
                                        i12 = i16;
                                        arrayList7 = arrayList2;
                                        hashMap7 = hashMap8;
                                        aVar2 = aVar3;
                                        str7 = str2;
                                        arrayList6 = arrayList10;
                                    } else {
                                        str3 = str11;
                                        if (b9.startsWith("#EXT-X-BYTERANGE")) {
                                            String l13 = l(b9, D, hashMap6);
                                            int i27 = y.f11361a;
                                            String[] split2 = l13.split("@", -1);
                                            j25 = Long.parseLong(split2[0]);
                                            if (split2.length > 1) {
                                                j19 = Long.parseLong(split2[1]);
                                            }
                                        } else if (b9.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i13 = Integer.parseInt(b9.substring(b9.indexOf(58) + 1));
                                            dVar2 = dVar;
                                            cVar2 = cVar;
                                            aVar2 = aVar3;
                                            arrayList = arrayList10;
                                            z17 = true;
                                            hashMap2 = hashMap8;
                                        } else if (b9.equals("#EXT-X-DISCONTINUITY")) {
                                            i15++;
                                        } else {
                                            if (b9.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j17 == 0) {
                                                    j17 = y.K(y.N(b9.substring(b9.indexOf(58) + 1))) - j22;
                                                } else {
                                                    arrayList = arrayList10;
                                                }
                                            } else if (b9.equals("#EXT-X-GAP")) {
                                                dVar2 = dVar;
                                                cVar2 = cVar;
                                                aVar2 = aVar3;
                                                arrayList = arrayList10;
                                                z19 = true;
                                                hashMap2 = hashMap8;
                                            } else if (b9.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                dVar2 = dVar;
                                                cVar2 = cVar;
                                                aVar2 = aVar3;
                                                arrayList = arrayList10;
                                                z15 = true;
                                                hashMap2 = hashMap8;
                                            } else if (b9.equals("#EXT-X-ENDLIST")) {
                                                dVar2 = dVar;
                                                cVar2 = cVar;
                                                aVar2 = aVar3;
                                                arrayList = arrayList10;
                                                z18 = true;
                                                hashMap2 = hashMap8;
                                            } else if (b9.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long j31 = j(b9, A);
                                                Matcher matcher = B.matcher(b9);
                                                if (matcher.find()) {
                                                    String group = matcher.group(1);
                                                    group.getClass();
                                                    i11 = Integer.parseInt(group);
                                                } else {
                                                    i11 = -1;
                                                }
                                                c.b bVar = new c.b(Uri.parse(w.c(str, l(b9, pattern2, hashMap6))), j31, i11);
                                                arrayList = arrayList10;
                                                arrayList.add(bVar);
                                            } else {
                                                arrayList = arrayList10;
                                                if (b9.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                    if (aVar3 == null && "PART".equals(l(b9, N, hashMap6))) {
                                                        String l14 = l(b9, pattern2, hashMap6);
                                                        long j32 = j(b9, F);
                                                        long j33 = j(b9, G);
                                                        if (str10 == null) {
                                                            hexString3 = null;
                                                        } else if (str9 != null) {
                                                            hexString3 = str9;
                                                        } else {
                                                            hexString3 = Long.toHexString(j20);
                                                        }
                                                        if (gVar3 == null && !treeMap.isEmpty()) {
                                                            g.b[] bVarArr = (g.b[]) treeMap.values().toArray(new g.b[0]);
                                                            g gVar5 = new g(str3, true, bVarArr);
                                                            if (gVar2 == null) {
                                                                gVar2 = c(str3, bVarArr);
                                                            }
                                                            gVar3 = gVar5;
                                                        }
                                                        if (j32 != -1 && j33 == -1) {
                                                            aVar2 = aVar3;
                                                        } else {
                                                            if (j32 != -1) {
                                                                j16 = j32;
                                                            } else {
                                                                j16 = 0;
                                                            }
                                                            aVar2 = new c.a(l14, c0046c2, 0L, i15, j21, gVar3, str10, hexString3, j16, j33, false, false, true);
                                                        }
                                                        dVar2 = dVar;
                                                        cVar2 = cVar;
                                                        hashMap2 = hashMap8;
                                                    }
                                                } else if (b9.startsWith("#EXT-X-PART")) {
                                                    if (str10 == null) {
                                                        hexString2 = null;
                                                    } else if (str9 != null) {
                                                        hexString2 = str9;
                                                    } else {
                                                        hexString2 = Long.toHexString(j20);
                                                    }
                                                    String l15 = l(b9, pattern2, hashMap6);
                                                    long parseDouble2 = (long) (Double.parseDouble(l(b9, f4704n, Collections.emptyMap())) * 1000000.0d);
                                                    boolean h11 = h(b9, W);
                                                    if (z15 && arrayList8.isEmpty()) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    boolean z21 = h11 | z13;
                                                    boolean h12 = h(b9, X);
                                                    String k14 = k(b9, pattern, null, hashMap6);
                                                    if (k14 != null) {
                                                        int i28 = y.f11361a;
                                                        String[] split3 = k14.split("@", -1);
                                                        j15 = Long.parseLong(split3[0]);
                                                        if (split3.length > 1) {
                                                            j24 = Long.parseLong(split3[1]);
                                                        }
                                                    } else {
                                                        j15 = -1;
                                                    }
                                                    if (j15 == -1) {
                                                        j24 = 0;
                                                    }
                                                    if (gVar3 == null && !treeMap.isEmpty()) {
                                                        g.b[] bVarArr2 = (g.b[]) treeMap.values().toArray(new g.b[0]);
                                                        g gVar6 = new g(str3, true, bVarArr2);
                                                        if (gVar2 == null) {
                                                            gVar2 = c(str3, bVarArr2);
                                                        }
                                                        gVar3 = gVar6;
                                                    }
                                                    arrayList8.add(new c.a(l15, c0046c2, parseDouble2, i15, j21, gVar3, str10, hexString2, j24, j15, h12, z21, false));
                                                    j21 += parseDouble2;
                                                    if (j15 != -1) {
                                                        j24 += j15;
                                                    }
                                                    dVar2 = dVar;
                                                    cVar2 = cVar;
                                                    arrayList6 = arrayList;
                                                    str11 = str3;
                                                    i12 = i16;
                                                    arrayList7 = arrayList2;
                                                    hashMap7 = hashMap8;
                                                    aVar2 = aVar3;
                                                    str7 = str2;
                                                } else if (!b9.startsWith("#")) {
                                                    if (str10 == null) {
                                                        hexString = null;
                                                    } else if (str9 != null) {
                                                        hexString = str9;
                                                    } else {
                                                        hexString = Long.toHexString(j20);
                                                    }
                                                    long j34 = j20 + 1;
                                                    String m4 = m(b9, hashMap6);
                                                    c.C0046c c0046c5 = (c.C0046c) hashMap8.get(m4);
                                                    if (j25 == -1) {
                                                        j13 = 0;
                                                    } else {
                                                        if (z20 && c0046c2 == null && c0046c5 == null) {
                                                            c0046c5 = new c.C0046c(0L, j19, m4, null, null);
                                                            hashMap8.put(m4, c0046c5);
                                                        }
                                                        j13 = j19;
                                                    }
                                                    if (gVar3 == null && !treeMap.isEmpty()) {
                                                        hashMap5 = hashMap6;
                                                        j14 = j34;
                                                        z12 = false;
                                                        g.b[] bVarArr3 = (g.b[]) treeMap.values().toArray(new g.b[0]);
                                                        gVar = new g(str3, true, bVarArr3);
                                                        if (gVar2 == null) {
                                                            gVar2 = c(str3, bVarArr3);
                                                        }
                                                    } else {
                                                        hashMap5 = hashMap6;
                                                        j14 = j34;
                                                        z12 = false;
                                                        gVar = gVar3;
                                                    }
                                                    if (c0046c2 != null) {
                                                        c0046c = c0046c2;
                                                    } else {
                                                        c0046c = c0046c5;
                                                    }
                                                    arrayList4.add(new c.C0046c(m4, c0046c, str8, j23, i15, j22, gVar, str10, hexString, j13, j25, z19, arrayList8));
                                                    j21 = j22 + j23;
                                                    arrayList8 = new ArrayList();
                                                    if (j25 != -1) {
                                                        j13 += j25;
                                                    }
                                                    j19 = j13;
                                                    dVar2 = dVar;
                                                    cVar2 = cVar;
                                                    z19 = z12;
                                                    str11 = str3;
                                                    gVar3 = gVar;
                                                    hashMap7 = hashMap8;
                                                    i12 = i16;
                                                    j23 = 0;
                                                    j25 = -1;
                                                    j22 = j21;
                                                    hashMap6 = hashMap5;
                                                    j20 = j14;
                                                    arrayList7 = arrayList2;
                                                    aVar2 = aVar3;
                                                    str7 = str2;
                                                    str8 = str7;
                                                    arrayList6 = arrayList;
                                                }
                                            }
                                            hashMap3 = hashMap6;
                                            hashMap4 = hashMap8;
                                        }
                                        dVar2 = dVar;
                                        cVar2 = cVar;
                                        aVar2 = aVar3;
                                        arrayList = arrayList10;
                                        hashMap2 = hashMap8;
                                    }
                                }
                                arrayList6 = arrayList;
                                str11 = str3;
                                i12 = i16;
                                arrayList7 = arrayList2;
                                hashMap7 = hashMap2;
                                str7 = str2;
                            }
                            dVar2 = dVar;
                            cVar2 = cVar;
                            arrayList6 = arrayList;
                            str11 = str3;
                            hashMap7 = hashMap4;
                            i12 = i16;
                            hashMap6 = hashMap3;
                            arrayList7 = arrayList2;
                            aVar2 = aVar3;
                            str7 = str2;
                        }
                        arrayList = arrayList6;
                        str2 = str7;
                        str3 = str11;
                        aVar2 = aVar3;
                        hashMap = hashMap8;
                        hashMap2 = hashMap;
                        arrayList6 = arrayList;
                        str11 = str3;
                        i12 = i16;
                        arrayList7 = arrayList2;
                        hashMap7 = hashMap2;
                        str7 = str2;
                    }
                }
                hashMap = hashMap7;
                arrayList = arrayList6;
                arrayList2 = arrayList7;
                str2 = str7;
                str3 = str11;
                hashMap2 = hashMap;
                arrayList6 = arrayList;
                str11 = str3;
                i12 = i16;
                arrayList7 = arrayList2;
                hashMap7 = hashMap2;
                str7 = str2;
            }
        }
        int i29 = i12;
        c.a aVar5 = aVar2;
        ArrayList arrayList11 = arrayList6;
        ArrayList arrayList12 = arrayList7;
        HashMap hashMap9 = new HashMap();
        for (int i30 = 0; i30 < arrayList11.size(); i30++) {
            c.b bVar2 = (c.b) arrayList11.get(i30);
            long j35 = bVar2.f4766b;
            if (j35 == -1) {
                j35 = (j18 + arrayList4.size()) - (arrayList8.isEmpty() ? 1L : 0L);
            }
            int i31 = bVar2.f4767c;
            if (i31 == -1 && j28 != -9223372036854775807L) {
                if (arrayList8.isEmpty()) {
                    list = ((c.C0046c) aj.t.N(arrayList4)).u;
                } else {
                    list = arrayList8;
                }
                i31 = list.size() - 1;
                Uri uri = bVar2.f4765a;
                hashMap9.put(uri, new c.b(uri, j35, i31));
            }
            Uri uri2 = bVar2.f4765a;
            hashMap9.put(uri2, new c.b(uri2, j35, i31));
        }
        if (aVar5 != null) {
            arrayList8.add(aVar5);
        }
        if (j17 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new c(i29, str, arrayList12, j26, z16, j17, z17, i13, j18, i14, j27, j28, z15, z18, z10, gVar2, arrayList4, arrayList8, eVar2, hashMap9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v13, types: [int] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    public static d g(a aVar, String str) {
        ArrayList arrayList;
        String str2;
        int i10;
        int i11;
        Uri d5;
        char c10;
        i iVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        d.b bVar;
        String str3;
        ArrayList arrayList4;
        i iVar2;
        i iVar3;
        int parseInt;
        String str4;
        d.b bVar2;
        String str5;
        d.b bVar3;
        HashSet hashSet;
        HashMap hashMap;
        boolean z10;
        int i12;
        ArrayList arrayList5;
        int i13;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i14;
        int i15;
        ArrayList arrayList9;
        float f10;
        Uri d10;
        HashMap hashMap2;
        String str6;
        String str7 = str;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            boolean a10 = aVar.a();
            Pattern pattern = K;
            String str8 = "application/x-mpegURL";
            boolean z13 = z11;
            Pattern pattern2 = P;
            if (a10) {
                String b9 = aVar.b();
                ArrayList arrayList18 = arrayList14;
                if (b9.startsWith("#EXT")) {
                    arrayList17.add(b9);
                }
                boolean startsWith = b9.startsWith("#EXT-X-I-FRAME-STREAM-INF");
                ArrayList arrayList19 = arrayList17;
                if (b9.startsWith("#EXT-X-DEFINE")) {
                    hashMap4.put(l(b9, pattern2, hashMap4), l(b9, Z, hashMap4));
                } else if (b9.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    z11 = true;
                    arrayList9 = arrayList15;
                    arrayList8 = arrayList11;
                    arrayList7 = arrayList12;
                    arrayList6 = arrayList13;
                    arrayList5 = arrayList16;
                    hashMap2 = hashMap3;
                    hashMap3 = hashMap2;
                    arrayList14 = arrayList18;
                    arrayList17 = arrayList19;
                    arrayList16 = arrayList5;
                    arrayList13 = arrayList6;
                    arrayList12 = arrayList7;
                    arrayList11 = arrayList8;
                    arrayList15 = arrayList9;
                } else if (b9.startsWith("#EXT-X-MEDIA")) {
                    arrayList15.add(b9);
                } else if (b9.startsWith("#EXT-X-SESSION-KEY")) {
                    g.b d11 = d(b9, k(b9, I, "identity", hashMap4), hashMap4);
                    if (d11 != null) {
                        String l10 = l(b9, H, hashMap4);
                        if (!"SAMPLE-AES-CENC".equals(l10) && !"SAMPLE-AES-CTR".equals(l10)) {
                            str6 = "cbcs";
                        } else {
                            str6 = "cenc";
                        }
                        arrayList16.add(new g(str6, true, d11));
                    }
                } else if (b9.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = b9.contains("CLOSED-CAPTIONS=NONE") | z12;
                    if (startsWith) {
                        i12 = 16384;
                    } else {
                        i12 = 0;
                    }
                    int e10 = e(b9, h);
                    Matcher matcher = f4694c.matcher(b9);
                    if (matcher.find()) {
                        arrayList5 = arrayList16;
                        String group = matcher.group(1);
                        group.getClass();
                        i13 = Integer.parseInt(group);
                    } else {
                        arrayList5 = arrayList16;
                        i13 = -1;
                    }
                    arrayList6 = arrayList13;
                    String k10 = k(b9, f4700j, null, hashMap4);
                    arrayList7 = arrayList12;
                    String k11 = k(b9, f4701k, null, hashMap4);
                    if (k11 != null) {
                        int i16 = y.f11361a;
                        arrayList8 = arrayList11;
                        String[] split = k11.split("x", -1);
                        i14 = Integer.parseInt(split[0]);
                        i15 = Integer.parseInt(split[1]);
                        if (i14 <= 0 || i15 <= 0) {
                            i15 = -1;
                            i14 = -1;
                        }
                    } else {
                        arrayList8 = arrayList11;
                        i14 = -1;
                        i15 = -1;
                    }
                    arrayList9 = arrayList15;
                    String k12 = k(b9, f4702l, null, hashMap4);
                    if (k12 != null) {
                        f10 = Float.parseFloat(k12);
                    } else {
                        f10 = -1.0f;
                    }
                    HashMap hashMap5 = hashMap3;
                    String k13 = k(b9, f4695d, null, hashMap4);
                    String k14 = k(b9, f4696e, null, hashMap4);
                    String k15 = k(b9, f4697f, null, hashMap4);
                    String k16 = k(b9, f4698g, null, hashMap4);
                    if (startsWith) {
                        d10 = w.d(str7, l(b9, pattern, hashMap4));
                    } else if (aVar.a()) {
                        d10 = w.d(str7, m(aVar.b(), hashMap4));
                    } else {
                        throw ParserException.b("#EXT-X-STREAM-INF must be followed by another line", null);
                    }
                    i.a aVar2 = new i.a();
                    aVar2.b(arrayList10.size());
                    aVar2.f3987j = "application/x-mpegURL";
                    aVar2.h = k10;
                    aVar2.f3984f = i13;
                    aVar2.f3985g = e10;
                    aVar2.f3993p = i14;
                    aVar2.f3994q = i15;
                    aVar2.f3995r = f10;
                    aVar2.f3983e = i12;
                    arrayList10.add(new d.b(d10, new i(aVar2), k13, k14, k15, k16));
                    hashMap2 = hashMap5;
                    ArrayList arrayList20 = (ArrayList) hashMap2.get(d10);
                    if (arrayList20 == null) {
                        arrayList20 = new ArrayList();
                        hashMap2.put(d10, arrayList20);
                    }
                    arrayList20.add(new o.b(k13, k14, k15, i13, e10, k16));
                    z11 = z13;
                    z12 = contains;
                    hashMap3 = hashMap2;
                    arrayList14 = arrayList18;
                    arrayList17 = arrayList19;
                    arrayList16 = arrayList5;
                    arrayList13 = arrayList6;
                    arrayList12 = arrayList7;
                    arrayList11 = arrayList8;
                    arrayList15 = arrayList9;
                }
                z11 = z13;
                arrayList9 = arrayList15;
                arrayList8 = arrayList11;
                arrayList7 = arrayList12;
                arrayList6 = arrayList13;
                arrayList5 = arrayList16;
                hashMap2 = hashMap3;
                hashMap3 = hashMap2;
                arrayList14 = arrayList18;
                arrayList17 = arrayList19;
                arrayList16 = arrayList5;
                arrayList13 = arrayList6;
                arrayList12 = arrayList7;
                arrayList11 = arrayList8;
                arrayList15 = arrayList9;
            } else {
                ArrayList arrayList21 = arrayList15;
                ArrayList arrayList22 = arrayList11;
                ArrayList arrayList23 = arrayList12;
                ArrayList arrayList24 = arrayList13;
                ArrayList arrayList25 = arrayList14;
                ArrayList arrayList26 = arrayList17;
                ArrayList arrayList27 = arrayList16;
                HashMap hashMap6 = hashMap3;
                ArrayList arrayList28 = new ArrayList();
                HashSet hashSet2 = new HashSet();
                int i17 = 0;
                while (i17 < arrayList10.size()) {
                    d.b bVar4 = (d.b) arrayList10.get(i17);
                    if (hashSet2.add(bVar4.f4798a)) {
                        i iVar4 = bVar4.f4799b;
                        if (iVar4.f3971r == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ac.g.i(z10);
                        ArrayList arrayList29 = (ArrayList) hashMap6.get(bVar4.f4798a);
                        arrayList29.getClass();
                        m mVar = new m(new o(null, null, arrayList29));
                        i.a aVar3 = new i.a(iVar4);
                        aVar3.f3986i = mVar;
                        hashSet = hashSet2;
                        hashMap = hashMap6;
                        arrayList28.add(new d.b(bVar4.f4798a, new i(aVar3), bVar4.f4800c, bVar4.f4801d, bVar4.f4802e, bVar4.f4803f));
                    } else {
                        hashSet = hashSet2;
                        hashMap = hashMap6;
                    }
                    i17++;
                    hashSet2 = hashSet;
                    hashMap6 = hashMap;
                }
                int i18 = 0;
                ArrayList arrayList30 = null;
                i iVar5 = null;
                while (i18 < arrayList21.size()) {
                    String str9 = (String) arrayList21.get(i18);
                    String l11 = l(str9, Q, hashMap4);
                    String l12 = l(str9, pattern2, hashMap4);
                    i.a aVar4 = new i.a();
                    aVar4.f3979a = x.h(l11, ":", l12);
                    aVar4.f3980b = l12;
                    aVar4.f3987j = str8;
                    boolean h10 = h(str9, U);
                    Pattern pattern3 = pattern2;
                    boolean z14 = h10;
                    if (h(str9, V)) {
                        z14 = (h10 ? 1 : 0) | 2;
                    }
                    ?? r52 = z14;
                    if (h(str9, T)) {
                        r52 = (z14 ? 1 : 0) | 4;
                    }
                    aVar4.f3982d = r52;
                    String k17 = k(str9, R, null, hashMap4);
                    if (TextUtils.isEmpty(k17)) {
                        i11 = 0;
                        str2 = str8;
                    } else {
                        int i19 = y.f11361a;
                        str2 = str8;
                        String[] split2 = k17.split(",", -1);
                        if (y.j("public.accessibility.describes-video", split2)) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        if (y.j("public.accessibility.transcribes-spoken-dialog", split2)) {
                            i10 |= 4096;
                        }
                        if (y.j("public.accessibility.describes-music-and-sound", split2)) {
                            i10 |= 1024;
                        }
                        if (y.j("public.easy-to-read", split2)) {
                            i11 = i10 | 8192;
                        } else {
                            i11 = i10;
                        }
                    }
                    aVar4.f3983e = i11;
                    aVar4.f3981c = k(str9, O, null, hashMap4);
                    String k18 = k(str9, pattern, null, hashMap4);
                    if (k18 == null) {
                        d5 = null;
                    } else {
                        d5 = w.d(str7, k18);
                    }
                    Pattern pattern4 = pattern;
                    m mVar2 = new m(new o(l11, l12, Collections.emptyList()));
                    String l13 = l(str9, M, hashMap4);
                    switch (l13.hashCode()) {
                        case -959297733:
                            if (l13.equals("SUBTITLES")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case -333210994:
                            if (l13.equals("CLOSED-CAPTIONS")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 62628790:
                            if (l13.equals("AUDIO")) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 81665115:
                            if (l13.equals("VIDEO")) {
                                c10 = 3;
                                break;
                            }
                            break;
                    }
                    c10 = 65535;
                    if (c10 != 0) {
                        if (c10 != 1) {
                            if (c10 != 2) {
                                if (c10 == 3) {
                                    int i20 = 0;
                                    while (true) {
                                        if (i20 < arrayList10.size()) {
                                            bVar3 = (d.b) arrayList10.get(i20);
                                            if (!l11.equals(bVar3.f4800c)) {
                                                i20++;
                                            }
                                        } else {
                                            bVar3 = null;
                                        }
                                    }
                                    if (bVar3 != null) {
                                        i iVar6 = bVar3.f4799b;
                                        String p10 = y.p(2, iVar6.f3970q);
                                        aVar4.h = p10;
                                        aVar4.f3988k = n.e(p10);
                                        aVar4.f3993p = iVar6.f3977y;
                                        aVar4.f3994q = iVar6.f3978z;
                                        aVar4.f3995r = iVar6.A;
                                    }
                                    if (d5 != null) {
                                        aVar4.f3986i = mVar2;
                                        arrayList3 = arrayList22;
                                        arrayList3.add(new d.a(d5, new i(aVar4), l12));
                                        iVar = iVar5;
                                        arrayList4 = arrayList24;
                                        arrayList2 = arrayList23;
                                    }
                                }
                                arrayList3 = arrayList22;
                                iVar = iVar5;
                                arrayList4 = arrayList24;
                                arrayList2 = arrayList23;
                            } else {
                                arrayList3 = arrayList22;
                                int i21 = 0;
                                while (true) {
                                    if (i21 < arrayList10.size()) {
                                        bVar2 = (d.b) arrayList10.get(i21);
                                        iVar3 = iVar5;
                                        if (!l11.equals(bVar2.f4801d)) {
                                            i21++;
                                            iVar5 = iVar3;
                                        }
                                    } else {
                                        iVar3 = iVar5;
                                        bVar2 = null;
                                    }
                                }
                                if (bVar2 != null) {
                                    String p11 = y.p(1, bVar2.f4799b.f3970q);
                                    aVar4.h = p11;
                                    str5 = n.e(p11);
                                } else {
                                    str5 = null;
                                }
                                String k19 = k(str9, f4699i, null, hashMap4);
                                if (k19 != null) {
                                    int i22 = y.f11361a;
                                    aVar4.f4000x = Integer.parseInt(k19.split("/", 2)[0]);
                                    if ("audio/eac3".equals(str5) && k19.endsWith("/JOC")) {
                                        aVar4.h = "ec+3";
                                        str5 = "audio/eac3-joc";
                                    }
                                }
                                aVar4.f3988k = str5;
                                if (d5 != null) {
                                    aVar4.f3986i = mVar2;
                                    arrayList2 = arrayList23;
                                    arrayList2.add(new d.a(d5, new i(aVar4), l12));
                                } else {
                                    arrayList2 = arrayList23;
                                    if (bVar2 != null) {
                                        iVar2 = new i(aVar4);
                                        arrayList4 = arrayList24;
                                        i18++;
                                        arrayList24 = arrayList4;
                                        arrayList23 = arrayList2;
                                        arrayList22 = arrayList3;
                                        pattern2 = pattern3;
                                        str8 = str2;
                                        pattern = pattern4;
                                        iVar5 = iVar2;
                                        str7 = str;
                                    }
                                }
                            }
                        } else {
                            iVar3 = iVar5;
                            arrayList2 = arrayList23;
                            arrayList3 = arrayList22;
                            String l14 = l(str9, S, hashMap4);
                            if (l14.startsWith("CC")) {
                                parseInt = Integer.parseInt(l14.substring(2));
                                str4 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(l14.substring(7));
                                str4 = "application/cea-708";
                            }
                            if (arrayList30 == null) {
                                arrayList30 = new ArrayList();
                            }
                            aVar4.f3988k = str4;
                            aVar4.C = parseInt;
                            arrayList30.add(new i(aVar4));
                        }
                        iVar2 = iVar3;
                        arrayList4 = arrayList24;
                        i18++;
                        arrayList24 = arrayList4;
                        arrayList23 = arrayList2;
                        arrayList22 = arrayList3;
                        pattern2 = pattern3;
                        str8 = str2;
                        pattern = pattern4;
                        iVar5 = iVar2;
                        str7 = str;
                    } else {
                        iVar = iVar5;
                        arrayList2 = arrayList23;
                        arrayList3 = arrayList22;
                        int i23 = 0;
                        while (true) {
                            if (i23 < arrayList10.size()) {
                                bVar = (d.b) arrayList10.get(i23);
                                if (!l11.equals(bVar.f4802e)) {
                                    i23++;
                                }
                            } else {
                                bVar = null;
                            }
                        }
                        if (bVar != null) {
                            String p12 = y.p(3, bVar.f4799b.f3970q);
                            aVar4.h = p12;
                            str3 = n.e(p12);
                        } else {
                            str3 = null;
                        }
                        if (str3 == null) {
                            str3 = "text/vtt";
                        }
                        aVar4.f3988k = str3;
                        aVar4.f3986i = mVar2;
                        if (d5 != null) {
                            arrayList4 = arrayList24;
                            arrayList4.add(new d.a(d5, new i(aVar4), l12));
                        } else {
                            arrayList4 = arrayList24;
                            k.f("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                        }
                    }
                    iVar2 = iVar;
                    i18++;
                    arrayList24 = arrayList4;
                    arrayList23 = arrayList2;
                    arrayList22 = arrayList3;
                    pattern2 = pattern3;
                    str8 = str2;
                    pattern = pattern4;
                    iVar5 = iVar2;
                    str7 = str;
                }
                i iVar7 = iVar5;
                ArrayList arrayList31 = arrayList24;
                ArrayList arrayList32 = arrayList23;
                ArrayList arrayList33 = arrayList22;
                if (z12) {
                    arrayList = Collections.emptyList();
                } else {
                    arrayList = arrayList30;
                }
                return new d(str, arrayList26, arrayList28, arrayList33, arrayList32, arrayList31, arrayList25, iVar7, arrayList, z13, hashMap4, arrayList27);
            }
        }
    }

    public static boolean h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double i(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            return Double.parseDouble(group);
        }
        return -9.223372036854776E18d;
    }

    public static long j(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            return Long.parseLong(group);
        }
        return -1L;
    }

    public static String k(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        if (!map.isEmpty() && str2 != null) {
            return m(str2, map);
        }
        return str2;
    }

    public static String l(String str, Pattern pattern, Map<String, String> map) {
        String k10 = k(str, pattern, null, map);
        if (k10 != null) {
            return k10;
        }
        throw ParserException.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String m(String str, Map<String, String> map) {
        Matcher matcher = f4693b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c A[Catch: all -> 0x003b, LOOP:0: B:13:0x006c->B:38:0x006c, LOOP_START, TryCatch #2 {all -> 0x003b, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x006c, B:15:0x0072, B:18:0x007d, B:57:0x0085, B:20:0x0096, B:22:0x009e, B:24:0x00a6, B:26:0x00ae, B:28:0x00b6, B:30:0x00be, B:32:0x00c6, B:34:0x00ce, B:36:0x00d7, B:41:0x00db, B:69:0x0101, B:70:0x0107, B:74:0x0030, B:76:0x0036, B:81:0x0042, B:83:0x004b, B:88:0x0054, B:90:0x005a, B:92:0x0060, B:94:0x0065), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101 A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #2 {all -> 0x003b, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x006c, B:15:0x0072, B:18:0x007d, B:57:0x0085, B:20:0x0096, B:22:0x009e, B:24:0x00a6, B:26:0x00ae, B:28:0x00b6, B:30:0x00be, B:32:0x00c6, B:34:0x00ce, B:36:0x00d7, B:41:0x00db, B:69:0x0101, B:70:0x0107, B:74:0x0030, B:76:0x0036, B:81:0x0042, B:83:0x004b, B:88:0x0054, B:90:0x005a, B:92:0x0060, B:94:0x0065), top: B:2:0x000f }] */
    @Override // androidx.media3.exoplayer.upstream.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, e2.c cVar) {
        String trim;
        Object g4;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(cVar));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int read = bufferedReader.read();
            boolean z10 = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (!z10) {
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            trim = readLine.trim();
                            if (!trim.isEmpty()) {
                                if (trim.startsWith("#EXT-X-STREAM-INF")) {
                                    arrayDeque.add(trim);
                                    g4 = g(new a(arrayDeque, bufferedReader), uri.toString());
                                    break;
                                }
                                if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            }
                        } else {
                            int i10 = y.f11361a;
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                            throw ParserException.b("Failed to parse the playlist, could not identify any tags.", null);
                        }
                    }
                    arrayDeque.add(trim);
                    g4 = f(this.f4716a, this.f4717b, new a(arrayDeque, bufferedReader), uri.toString());
                    int i11 = y.f11361a;
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                    return g4;
                }
                throw ParserException.b("Input does not start with the #EXTM3U header.", null);
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i12 = 0;
            while (true) {
                if (i12 < 7) {
                    if (read != "#EXTM3U".charAt(i12)) {
                        break;
                    }
                    read = bufferedReader.read();
                    i12++;
                } else {
                    while (read != -1 && Character.isWhitespace(read) && !y.I(read)) {
                        read = bufferedReader.read();
                    }
                    z10 = y.I(read);
                }
            }
            if (!z10) {
            }
        } catch (Throwable th2) {
            int i13 = y.f11361a;
            try {
                bufferedReader.close();
            } catch (IOException unused3) {
            }
            throw th2;
        }
    }
}
