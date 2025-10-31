package ci;

import a2.p;
import com.google.android.gms.internal.measurement.zzna;
import com.google.android.gms.internal.measurement.zzng;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zznr;
import com.google.android.gms.internal.measurement.zzov;
import com.google.android.gms.internal.measurement.zzpb;
import com.google.android.gms.internal.measurement.zzph;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpt;
import com.google.android.gms.internal.measurement.zzpu;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.zxing.WriterException;
import d2.u;
import ei.f;
import ei.h;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mp.t;
import ri.e;
import ri.g;
import ri.i;
import sh.o;
import ti.c;
import yb.b0;
import yb.e0;
import yb.j0;
import yb.k0;
import yb.q3;
import yq.j;
import zh.d;

/* compiled from: DataMatrixWriter.java */
/* loaded from: classes2.dex */
public final class b implements o, ei.b, gf.b, j0, j {

    /* renamed from: a, reason: collision with root package name */
    public final int f7439a;

    public /* synthetic */ b(int i10) {
        this.f7439a = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:243:0x0594, code lost:
    
        if ((r1 >= 0 && r1 < 8) != false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0666, code lost:
    
        if (r0 != false) goto L362;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0356 A[LOOP:3: B:104:0x0354->B:105:0x0356, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0178 A[LOOP:1: B:70:0x0149->B:79:0x0178, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static zh.b b(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        int i12;
        boolean equals;
        boolean z10;
        g gVar;
        byte[] bytes;
        int length;
        zh.a aVar2;
        int i13;
        int i14;
        int i15;
        i iVar;
        int i16;
        int i17;
        int length2;
        int i18;
        int i19;
        byte[][] bArr;
        zh.a aVar3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        char c10;
        int i20;
        int i21;
        d characterSetECIByName;
        int i22;
        int i23 = i10;
        if (!str.isEmpty()) {
            if (aVar != sh.a.QR_CODE) {
                throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(aVar)));
            }
            if (i23 >= 0 && i11 >= 0) {
                e eVar = e.L;
                if (hashMap != null) {
                    sh.d dVar = sh.d.ERROR_CORRECTION;
                    if (hashMap.containsKey(dVar)) {
                        eVar = e.valueOf(hashMap.get(dVar).toString());
                    }
                    sh.d dVar2 = sh.d.MARGIN;
                    if (hashMap.containsKey(dVar2)) {
                        i12 = Integer.parseInt(hashMap.get(dVar2).toString());
                        boolean z15 = hashMap == null && hashMap.containsKey(sh.d.CHARACTER_SET);
                        String obj = !z15 ? hashMap.get(sh.d.CHARACTER_SET).toString() : "ISO-8859-1";
                        equals = "Shift_JIS".equals(obj);
                        int[] iArr = c.f31707a;
                        if (equals) {
                            try {
                                bytes = str.getBytes("Shift_JIS");
                                length = bytes.length;
                            } catch (UnsupportedEncodingException unused) {
                            }
                            if (length % 2 == 0) {
                                for (int i24 = 0; i24 < length; i24 += 2) {
                                    int i25 = bytes[i24] & 255;
                                    if ((i25 >= 129 && i25 <= 159) || (i25 >= 224 && i25 <= 235)) {
                                    }
                                }
                                z10 = true;
                                if (z10) {
                                    gVar = g.KANJI;
                                    aVar2 = new zh.a();
                                    if (gVar == g.BYTE && z15 && (characterSetECIByName = d.getCharacterSetECIByName(obj)) != null) {
                                        aVar2.c(g.ECI.getBits(), 4);
                                        aVar2.c(characterSetECIByName.getValue(), 8);
                                    }
                                    if ((hashMap == null && hashMap.containsKey(sh.d.GS1_FORMAT)) || !Boolean.parseBoolean(hashMap.get(sh.d.GS1_FORMAT).toString())) {
                                        i13 = 4;
                                    } else {
                                        i13 = 4;
                                        aVar2.c(g.FNC1_FIRST_POSITION.getBits(), 4);
                                    }
                                    aVar2.c(gVar.getBits(), i13);
                                    zh.a aVar4 = new zh.a();
                                    i14 = c.a.f31708a[gVar.ordinal()];
                                    if (i14 == 1) {
                                        int length3 = str.length();
                                        int i26 = 0;
                                        while (i26 < length3) {
                                            int charAt = str.charAt(i26) - '0';
                                            int i27 = i26 + 2;
                                            if (i27 < length3) {
                                                aVar4.c(((str.charAt(i26 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i27) - '0'), 10);
                                                i26 += 3;
                                            } else {
                                                i26++;
                                                if (i26 < length3) {
                                                    aVar4.c((charAt * 10) + (str.charAt(i26) - '0'), 7);
                                                    i26 = i27;
                                                } else {
                                                    aVar4.c(charAt, 4);
                                                }
                                            }
                                        }
                                    } else if (i14 == 2) {
                                        int length4 = str.length();
                                        int i28 = 0;
                                        while (i28 < length4) {
                                            char charAt2 = str.charAt(i28);
                                            int i29 = charAt2 < '`' ? iArr[charAt2] : -1;
                                            if (i29 == -1) {
                                                throw new WriterException();
                                            }
                                            int i30 = i28 + 1;
                                            if (i30 < length4) {
                                                char charAt3 = str.charAt(i30);
                                                int i31 = charAt3 < '`' ? iArr[charAt3] : -1;
                                                if (i31 != -1) {
                                                    aVar4.c((i29 * 45) + i31, 11);
                                                    i28 += 2;
                                                } else {
                                                    throw new WriterException();
                                                }
                                            } else {
                                                aVar4.c(i29, 6);
                                                i28 = i30;
                                            }
                                        }
                                    } else if (i14 == 3) {
                                        try {
                                            for (byte b9 : str.getBytes(obj)) {
                                                aVar4.c(b9, 8);
                                            }
                                        } catch (UnsupportedEncodingException e10) {
                                            throw new WriterException(e10);
                                        }
                                    } else if (i14 == 4) {
                                        try {
                                            byte[] bytes2 = str.getBytes("Shift_JIS");
                                            if (bytes2.length % 2 != 0) {
                                                throw new WriterException("Kanji byte size not even");
                                            }
                                            int length5 = bytes2.length - 1;
                                            for (int i32 = 0; i32 < length5; i32 += 2) {
                                                int i33 = ((bytes2[i32] & 255) << 8) | (bytes2[i32 + 1] & 255);
                                                if (i33 >= 33088 && i33 <= 40956) {
                                                    i21 = 33088;
                                                } else if (i33 < 57408 || i33 > 60351) {
                                                    i20 = -1;
                                                    if (i20 == -1) {
                                                        aVar4.c(((i20 >> 8) * 192) + (i20 & 255), 13);
                                                    } else {
                                                        throw new WriterException("Invalid byte sequence");
                                                    }
                                                } else {
                                                    i21 = 49472;
                                                }
                                                i20 = i33 - i21;
                                                if (i20 == -1) {
                                                }
                                            }
                                        } catch (UnsupportedEncodingException e11) {
                                            throw new WriterException(e11);
                                        }
                                    } else {
                                        throw new WriterException("Invalid mode: ".concat(String.valueOf(gVar)));
                                    }
                                    if (hashMap != null) {
                                        sh.d dVar3 = sh.d.QR_VERSION;
                                        if (hashMap.containsKey(dVar3)) {
                                            iVar = i.c(Integer.parseInt(hashMap.get(dVar3).toString()));
                                            int characterCountBits = gVar.getCharacterCountBits(iVar) + aVar2.f38383b + aVar4.f38383b;
                                            int i34 = iVar.f29707d;
                                            i.b bVar = iVar.f29706c[eVar.ordinal()];
                                            int i35 = 0;
                                            for (i.a aVar5 : bVar.f29711b) {
                                                i35 += aVar5.f29708a;
                                            }
                                            if (!(i34 - (i35 * bVar.f29710a) >= (characterCountBits + 7) / 8)) {
                                                throw new WriterException("Data too big for requested version");
                                            }
                                            zh.a aVar6 = new zh.a();
                                            i16 = aVar2.f38383b;
                                            aVar6.d(aVar6.f38383b + i16);
                                            for (i17 = 0; i17 < i16; i17++) {
                                                aVar6.b(aVar2.e(i17));
                                            }
                                            if (gVar != g.BYTE) {
                                                length2 = (aVar4.f38383b + 7) / 8;
                                            } else {
                                                length2 = str.length();
                                            }
                                            int characterCountBits2 = gVar.getCharacterCountBits(iVar);
                                            i18 = 1 << characterCountBits2;
                                            if (length2 >= i18) {
                                                aVar6.c(length2, characterCountBits2);
                                                int i36 = aVar4.f38383b;
                                                aVar6.d(aVar6.f38383b + i36);
                                                for (int i37 = 0; i37 < i36; i37++) {
                                                    aVar6.b(aVar4.e(i37));
                                                }
                                                i.b bVar2 = iVar.f29706c[eVar.ordinal()];
                                                int i38 = 0;
                                                for (i.a aVar7 : bVar2.f29711b) {
                                                    i38 += aVar7.f29708a;
                                                }
                                                int i39 = i38 * bVar2.f29710a;
                                                int i40 = iVar.f29707d;
                                                int i41 = i40 - i39;
                                                int i42 = i41 << 3;
                                                if (aVar6.f38383b <= i42) {
                                                    for (int i43 = 0; i43 < 4 && aVar6.f38383b < i42; i43++) {
                                                        aVar6.b(false);
                                                    }
                                                    boolean z16 = false;
                                                    int i44 = aVar6.f38383b & 7;
                                                    if (i44 > 0) {
                                                        while (i44 < 8) {
                                                            aVar6.b(z16);
                                                            i44++;
                                                            z16 = false;
                                                        }
                                                    }
                                                    int i45 = i41 - ((aVar6.f38383b + 7) / 8);
                                                    for (int i46 = 0; i46 < i45; i46++) {
                                                        aVar6.c((i46 & 1) == 0 ? 236 : 17, 8);
                                                    }
                                                    if (aVar6.f38383b == i42) {
                                                        int i47 = 0;
                                                        for (i.a aVar8 : bVar2.f29711b) {
                                                            i47 += aVar8.f29708a;
                                                        }
                                                        if ((aVar6.f38383b + 7) / 8 == i41) {
                                                            ArrayList arrayList = new ArrayList(i47);
                                                            int i48 = 0;
                                                            int i49 = 0;
                                                            int i50 = 0;
                                                            int i51 = 0;
                                                            while (i48 < i47) {
                                                                int[] iArr2 = new int[1];
                                                                int[] iArr3 = new int[1];
                                                                if (i48 < i47) {
                                                                    int i52 = i40 % i47;
                                                                    int i53 = i47 - i52;
                                                                    int i54 = i40 / i47;
                                                                    int i55 = i54 + 1;
                                                                    int i56 = i41 / i47;
                                                                    int i57 = i56 + 1;
                                                                    int i58 = i12;
                                                                    int i59 = i54 - i56;
                                                                    e eVar2 = eVar;
                                                                    int i60 = i55 - i57;
                                                                    if (i59 != i60) {
                                                                        throw new WriterException("EC bytes mismatch");
                                                                    }
                                                                    if (i47 != i53 + i52) {
                                                                        throw new WriterException("RS blocks mismatch");
                                                                    }
                                                                    if (i40 == ((i57 + i60) * i52) + ((i56 + i59) * i53)) {
                                                                        if (i48 < i53) {
                                                                            c10 = 0;
                                                                            iArr2[0] = i56;
                                                                            iArr3[0] = i59;
                                                                        } else {
                                                                            c10 = 0;
                                                                            iArr2[0] = i57;
                                                                            iArr3[0] = i60;
                                                                        }
                                                                        int i61 = iArr2[c10];
                                                                        byte[] bArr2 = new byte[i61];
                                                                        int i62 = i49 << 3;
                                                                        int i63 = 0;
                                                                        while (i63 < i61) {
                                                                            int i64 = i47;
                                                                            i iVar2 = iVar;
                                                                            int i65 = 0;
                                                                            int i66 = i40;
                                                                            int i67 = 0;
                                                                            for (int i68 = 8; i67 < i68; i68 = 8) {
                                                                                if (aVar6.e(i62)) {
                                                                                    i65 |= 1 << (7 - i67);
                                                                                }
                                                                                i62++;
                                                                                i67++;
                                                                            }
                                                                            bArr2[i63 + 0] = (byte) i65;
                                                                            i63++;
                                                                            i47 = i64;
                                                                            iVar = iVar2;
                                                                            i40 = i66;
                                                                        }
                                                                        i iVar3 = iVar;
                                                                        int i69 = i40;
                                                                        int i70 = i47;
                                                                        int i71 = iArr3[0];
                                                                        int[] iArr4 = new int[i61 + i71];
                                                                        for (int i72 = 0; i72 < i61; i72++) {
                                                                            iArr4[i72] = bArr2[i72] & 255;
                                                                        }
                                                                        new q3(bi.a.f6815l).c(iArr4, i71);
                                                                        byte[] bArr3 = new byte[i71];
                                                                        for (int i73 = 0; i73 < i71; i73++) {
                                                                            bArr3[i73] = (byte) iArr4[i61 + i73];
                                                                        }
                                                                        arrayList.add(new ti.a(bArr2, bArr3));
                                                                        i50 = Math.max(i50, i61);
                                                                        i51 = Math.max(i51, i71);
                                                                        i49 += iArr2[0];
                                                                        i48++;
                                                                        i47 = i70;
                                                                        iVar = iVar3;
                                                                        eVar = eVar2;
                                                                        i40 = i69;
                                                                        i12 = i58;
                                                                    } else {
                                                                        throw new WriterException("Total bytes mismatch");
                                                                    }
                                                                } else {
                                                                    throw new WriterException("Block ID too large");
                                                                }
                                                            }
                                                            e eVar3 = eVar;
                                                            int i74 = i12;
                                                            i iVar4 = iVar;
                                                            int i75 = i40;
                                                            if (i41 == i49) {
                                                                zh.a aVar9 = new zh.a();
                                                                for (int i76 = 0; i76 < i50; i76++) {
                                                                    Iterator it = arrayList.iterator();
                                                                    while (it.hasNext()) {
                                                                        byte[] bArr4 = ((ti.a) it.next()).f31702a;
                                                                        if (i76 < bArr4.length) {
                                                                            aVar9.c(bArr4[i76], 8);
                                                                        }
                                                                    }
                                                                }
                                                                for (int i77 = 0; i77 < i51; i77++) {
                                                                    Iterator it2 = arrayList.iterator();
                                                                    while (it2.hasNext()) {
                                                                        byte[] bArr5 = ((ti.a) it2.next()).f31703b;
                                                                        if (i77 < bArr5.length) {
                                                                            aVar9.c(bArr5[i77], 8);
                                                                        }
                                                                    }
                                                                }
                                                                if (i75 == (aVar9.f38383b + 7) / 8) {
                                                                    int i78 = (iVar4.f29704a * 4) + 17;
                                                                    ti.b bVar3 = new ti.b(i78, i78);
                                                                    if (hashMap != null) {
                                                                        sh.d dVar4 = sh.d.QR_MASK_PATTERN;
                                                                        if (hashMap.containsKey(dVar4)) {
                                                                            i19 = Integer.parseInt(hashMap.get(dVar4).toString());
                                                                        }
                                                                    }
                                                                    i19 = -1;
                                                                    int i79 = bVar3.f31706c;
                                                                    int i80 = bVar3.f31705b;
                                                                    if (i19 == -1) {
                                                                        int i81 = 8;
                                                                        int i82 = 0;
                                                                        int i83 = Integer.MAX_VALUE;
                                                                        i19 = -1;
                                                                        while (i82 < i81) {
                                                                            e eVar4 = eVar3;
                                                                            t.d(aVar9, eVar4, iVar4, i82, bVar3);
                                                                            int b10 = t.b(bVar3, false) + t.b(bVar3, true);
                                                                            int i84 = 0;
                                                                            int i85 = 0;
                                                                            while (true) {
                                                                                int i86 = i79 - 1;
                                                                                bArr = bVar3.f31704a;
                                                                                if (i84 >= i86) {
                                                                                    break;
                                                                                }
                                                                                byte[] bArr6 = bArr[i84];
                                                                                int i87 = 0;
                                                                                while (i87 < i80 - 1) {
                                                                                    byte b11 = bArr6[i87];
                                                                                    int i88 = i87 + 1;
                                                                                    int i89 = i19;
                                                                                    if (b11 == bArr6[i88]) {
                                                                                        byte[] bArr7 = bArr[i84 + 1];
                                                                                        if (b11 == bArr7[i87] && b11 == bArr7[i88]) {
                                                                                            i85++;
                                                                                        }
                                                                                    }
                                                                                    i19 = i89;
                                                                                    i87 = i88;
                                                                                }
                                                                                i84++;
                                                                            }
                                                                            int i90 = i19;
                                                                            int i91 = (i85 * 3) + b10;
                                                                            int i92 = 0;
                                                                            for (int i93 = 0; i93 < i79; i93++) {
                                                                                int i94 = 0;
                                                                                while (i94 < i80) {
                                                                                    byte[] bArr8 = bArr[i93];
                                                                                    int i95 = i94 + 6;
                                                                                    if (i95 < i80) {
                                                                                        aVar3 = aVar9;
                                                                                        byte b12 = 1;
                                                                                        if (bArr8[i94] == 1 && bArr8[i94 + 1] == 0 && bArr8[i94 + 2] == 1 && bArr8[i94 + 3] == 1 && bArr8[i94 + 4] == 1 && bArr8[i94 + 5] == 0 && bArr8[i95] == 1) {
                                                                                            int max = Math.max(i94 - 4, 0);
                                                                                            int min = Math.min(i94, bArr8.length);
                                                                                            while (true) {
                                                                                                if (max >= min) {
                                                                                                    z13 = true;
                                                                                                    break;
                                                                                                }
                                                                                                int i96 = min;
                                                                                                if (bArr8[max] == b12) {
                                                                                                    z13 = false;
                                                                                                    break;
                                                                                                }
                                                                                                max++;
                                                                                                b12 = 1;
                                                                                                min = i96;
                                                                                            }
                                                                                            if (!z13) {
                                                                                                int max2 = Math.max(i94 + 7, 0);
                                                                                                int min2 = Math.min(i94 + 11, bArr8.length);
                                                                                                while (true) {
                                                                                                    if (max2 >= min2) {
                                                                                                        z14 = true;
                                                                                                        break;
                                                                                                    }
                                                                                                    byte[] bArr9 = bArr8;
                                                                                                    if (bArr8[max2] == 1) {
                                                                                                        z14 = false;
                                                                                                        break;
                                                                                                    }
                                                                                                    max2++;
                                                                                                    bArr8 = bArr9;
                                                                                                }
                                                                                            }
                                                                                            i92++;
                                                                                        }
                                                                                    } else {
                                                                                        aVar3 = aVar9;
                                                                                    }
                                                                                    int i97 = i93 + 6;
                                                                                    if (i97 < i79) {
                                                                                        byte b13 = 1;
                                                                                        if (bArr[i93][i94] == 1 && bArr[i93 + 1][i94] == 0 && bArr[i93 + 2][i94] == 1 && bArr[i93 + 3][i94] == 1 && bArr[i93 + 4][i94] == 1 && bArr[i93 + 5][i94] == 0 && bArr[i97][i94] == 1) {
                                                                                            int max3 = Math.max(i93 - 4, 0);
                                                                                            int min3 = Math.min(i93, bArr.length);
                                                                                            while (true) {
                                                                                                if (max3 >= min3) {
                                                                                                    z11 = true;
                                                                                                    break;
                                                                                                }
                                                                                                if (bArr[max3][i94] == b13) {
                                                                                                    z11 = false;
                                                                                                    break;
                                                                                                }
                                                                                                max3++;
                                                                                                b13 = 1;
                                                                                            }
                                                                                            if (!z11) {
                                                                                                int max4 = Math.max(i93 + 7, 0);
                                                                                                int min4 = Math.min(i93 + 11, bArr.length);
                                                                                                while (true) {
                                                                                                    if (max4 >= min4) {
                                                                                                        z12 = true;
                                                                                                        break;
                                                                                                    }
                                                                                                    if (bArr[max4][i94] == 1) {
                                                                                                        z12 = false;
                                                                                                        break;
                                                                                                    }
                                                                                                    max4++;
                                                                                                }
                                                                                                if (!z12) {
                                                                                                }
                                                                                            }
                                                                                            i92++;
                                                                                        }
                                                                                    }
                                                                                    i94++;
                                                                                    aVar9 = aVar3;
                                                                                }
                                                                            }
                                                                            zh.a aVar10 = aVar9;
                                                                            int i98 = (i92 * 40) + i91;
                                                                            int i99 = 0;
                                                                            for (int i100 = 0; i100 < i79; i100++) {
                                                                                byte[] bArr10 = bArr[i100];
                                                                                for (int i101 = 0; i101 < i80; i101++) {
                                                                                    if (bArr10[i101] == 1) {
                                                                                        i99++;
                                                                                    }
                                                                                }
                                                                            }
                                                                            int i102 = i79 * i80;
                                                                            int abs = (((Math.abs((i99 << 1) - i102) * 10) / i102) * 10) + i98;
                                                                            if (abs < i83) {
                                                                                i83 = abs;
                                                                                i19 = i82;
                                                                            } else {
                                                                                i19 = i90;
                                                                            }
                                                                            i82++;
                                                                            i81 = 8;
                                                                            aVar9 = aVar10;
                                                                            eVar3 = eVar4;
                                                                        }
                                                                    }
                                                                    t.d(aVar9, eVar3, iVar4, i19, bVar3);
                                                                    int i103 = i74 << 1;
                                                                    int i104 = i80 + i103;
                                                                    int i105 = i103 + i79;
                                                                    int max5 = Math.max(i10, i104);
                                                                    int max6 = Math.max(i11, i105);
                                                                    int min5 = Math.min(max5 / i104, max6 / i105);
                                                                    int i106 = (max5 - (i80 * min5)) / 2;
                                                                    int i107 = (max6 - (i79 * min5)) / 2;
                                                                    zh.b bVar4 = new zh.b(max5, max6);
                                                                    int i108 = 0;
                                                                    while (i108 < i79) {
                                                                        int i109 = 0;
                                                                        int i110 = i106;
                                                                        while (i109 < i80) {
                                                                            if (bVar3.a(i109, i108) == 1) {
                                                                                bVar4.i(i110, i107, min5, min5);
                                                                            }
                                                                            i109++;
                                                                            i110 += min5;
                                                                        }
                                                                        i108++;
                                                                        i107 += min5;
                                                                    }
                                                                    return bVar4;
                                                                }
                                                                StringBuilder l10 = p.l("Interleaving error: ", i75, " and ");
                                                                l10.append((aVar9.f38383b + 7) / 8);
                                                                l10.append(" differ.");
                                                                throw new WriterException(l10.toString());
                                                            }
                                                            throw new WriterException("Data bytes does not match offset");
                                                        }
                                                        throw new WriterException("Number of bits and data bytes does not match");
                                                    }
                                                    throw new WriterException("Bits size does not equal capacity");
                                                }
                                                throw new WriterException("data bits cannot fit in the QR Code" + aVar6.f38383b + " > " + i42);
                                            }
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(length2);
                                            sb2.append(" is bigger than ");
                                            sb2.append(i18 - 1);
                                            throw new WriterException(sb2.toString());
                                        }
                                    }
                                    int characterCountBits3 = gVar.getCharacterCountBits(i.c(1)) + aVar2.f38383b + aVar4.f38383b;
                                    i15 = 1;
                                    while (i15 <= 40) {
                                        i c11 = i.c(i15);
                                        int i111 = c11.f29707d;
                                        i.b bVar5 = c11.f29706c[eVar.ordinal()];
                                        i.a[] aVarArr = bVar5.f29711b;
                                        int i112 = 0;
                                        int i113 = i15;
                                        int i114 = 0;
                                        for (int length6 = aVarArr.length; i114 < length6; length6 = length6) {
                                            i112 += aVarArr[i114].f29708a;
                                            i114++;
                                        }
                                        if (i111 - (i112 * bVar5.f29710a) >= (characterCountBits3 + 7) / 8) {
                                            int characterCountBits4 = gVar.getCharacterCountBits(c11) + aVar2.f38383b + aVar4.f38383b;
                                            int i115 = 40;
                                            int i116 = 1;
                                            while (i116 <= i115) {
                                                i c12 = i.c(i116);
                                                int i117 = c12.f29707d;
                                                i.b bVar6 = c12.f29706c[eVar.ordinal()];
                                                i.a[] aVarArr2 = bVar6.f29711b;
                                                int i118 = 0;
                                                int i119 = 0;
                                                for (int length7 = aVarArr2.length; i119 < length7; length7 = length7) {
                                                    i118 += aVarArr2[i119].f29708a;
                                                    i119++;
                                                }
                                                if (i117 - (i118 * bVar6.f29710a) >= (characterCountBits4 + 7) / 8) {
                                                    iVar = c12;
                                                    zh.a aVar62 = new zh.a();
                                                    i16 = aVar2.f38383b;
                                                    aVar62.d(aVar62.f38383b + i16);
                                                    while (i17 < i16) {
                                                    }
                                                    if (gVar != g.BYTE) {
                                                    }
                                                    int characterCountBits22 = gVar.getCharacterCountBits(iVar);
                                                    i18 = 1 << characterCountBits22;
                                                    if (length2 >= i18) {
                                                    }
                                                } else {
                                                    i116++;
                                                    i115 = 40;
                                                    i23 = i23;
                                                    i12 = i12;
                                                }
                                            }
                                            throw new WriterException("Data too big");
                                        }
                                        i15 = i113 + 1;
                                        i23 = i23;
                                        i12 = i12;
                                    }
                                    throw new WriterException("Data too big");
                                }
                            }
                            z10 = false;
                            if (z10) {
                            }
                        }
                        i22 = 0;
                        boolean z17 = false;
                        boolean z18 = false;
                        while (true) {
                            if (i22 >= str.length()) {
                                char charAt4 = str.charAt(i22);
                                if (charAt4 < '0' || charAt4 > '9') {
                                    if ((charAt4 < '`' ? iArr[charAt4] : -1) == -1) {
                                        gVar = g.BYTE;
                                        break;
                                    }
                                    z17 = true;
                                } else {
                                    z18 = true;
                                }
                                i22++;
                            } else if (z17) {
                                gVar = g.ALPHANUMERIC;
                            } else if (z18) {
                                gVar = g.NUMERIC;
                            } else {
                                gVar = g.BYTE;
                            }
                        }
                        aVar2 = new zh.a();
                        if (gVar == g.BYTE) {
                            aVar2.c(g.ECI.getBits(), 4);
                            aVar2.c(characterSetECIByName.getValue(), 8);
                        }
                        if (hashMap == null && hashMap.containsKey(sh.d.GS1_FORMAT)) {
                        }
                        i13 = 4;
                        aVar2.c(gVar.getBits(), i13);
                        zh.a aVar42 = new zh.a();
                        i14 = c.a.f31708a[gVar.ordinal()];
                        if (i14 == 1) {
                        }
                        if (hashMap != null) {
                        }
                        int characterCountBits32 = gVar.getCharacterCountBits(i.c(1)) + aVar2.f38383b + aVar42.f38383b;
                        i15 = 1;
                        while (i15 <= 40) {
                        }
                        throw new WriterException("Data too big");
                    }
                }
                i12 = 4;
                if (hashMap == null) {
                }
                if (!z15) {
                }
                equals = "Shift_JIS".equals(obj);
                int[] iArr5 = c.f31707a;
                if (equals) {
                }
                i22 = 0;
                boolean z172 = false;
                boolean z182 = false;
                while (true) {
                    if (i22 >= str.length()) {
                    }
                    i22++;
                }
                aVar2 = new zh.a();
                if (gVar == g.BYTE) {
                }
                if (hashMap == null && hashMap.containsKey(sh.d.GS1_FORMAT)) {
                }
                i13 = 4;
                aVar2.c(gVar.getBits(), i13);
                zh.a aVar422 = new zh.a();
                i14 = c.a.f31708a[gVar.ordinal()];
                if (i14 == 1) {
                }
                if (hashMap != null) {
                }
                int characterCountBits322 = gVar.getCharacterCountBits(i.c(1)) + aVar2.f38383b + aVar422.f38383b;
                i15 = 1;
                while (i15 <= 40) {
                }
                throw new WriterException("Data too big");
            }
            throw new IllegalArgumentException("Requested dimensions are too small: " + i23 + 'x' + i11);
        }
        throw new IllegalArgumentException("Found empty contents");
    }

    @Override // ei.b
    public void a(ei.c cVar) {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            if (!cVar.c()) {
                break;
            }
            sb2.append(cVar.b());
            int i10 = cVar.f12974f + 1;
            cVar.f12974f = i10;
            if (ac.g.v(cVar.f12969a, i10, 5) != 5) {
                cVar.f12975g = 0;
                break;
            }
        }
        int length = sb2.length() - 1;
        int a10 = cVar.a() + length + 1;
        cVar.d(a10);
        if (cVar.h.f12983b - a10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (cVar.c() || z10) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length2 = sb2.length();
        for (int i11 = 0; i11 < length2; i11++) {
            int a11 = (((cVar.a() + 1) * 149) % 255) + 1 + sb2.charAt(i11);
            if (a11 > 255) {
                a11 -= 256;
            }
            cVar.e((char) a11);
        }
    }

    @Override // yq.j
    public Object apply(Object obj) {
        int intValue = ((Number) obj).intValue();
        if (intValue == -1) {
            intValue = this.f7439a;
        }
        return Integer.valueOf(intValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0346 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0472 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0348 A[SYNTHETIC] */
    @Override // sh.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zh.b e(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        sh.c cVar;
        int i12;
        int i13;
        int i14;
        int i15;
        zh.b bVar;
        switch (this.f7439a) {
            case 0:
                if (!str.isEmpty()) {
                    if (aVar != sh.a.DATA_MATRIX) {
                        throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(aVar)));
                    }
                    if (i10 >= 0 && i11 >= 0) {
                        f fVar = f.FORCE_NONE;
                        if (hashMap != null) {
                            f fVar2 = (f) hashMap.get(sh.d.DATA_MATRIX_SHAPE);
                            if (fVar2 != null) {
                                fVar = fVar2;
                            }
                            sh.c cVar2 = (sh.c) hashMap.get(sh.d.MIN_SIZE);
                            if (cVar2 == null) {
                                cVar2 = null;
                            }
                            sh.c cVar3 = (sh.c) hashMap.get(sh.d.MAX_SIZE);
                            cVar = cVar3 != null ? cVar3 : null;
                            r6 = cVar2;
                        } else {
                            cVar = null;
                        }
                        int i16 = 1;
                        ei.b[] bVarArr = {new o1.d(28), new e0(25), new ei.g(), new h(), new rg.b(), new b(i16)};
                        ei.c cVar4 = new ei.c(str);
                        cVar4.f12970b = fVar;
                        cVar4.f12971c = r6;
                        cVar4.f12972d = cVar;
                        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
                            cVar4.e((char) 236);
                            cVar4.f12976i = 2;
                            cVar4.f12974f += 7;
                        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
                            cVar4.e((char) 237);
                            cVar4.f12976i = 2;
                            cVar4.f12974f += 7;
                        }
                        int i17 = 0;
                        while (cVar4.c()) {
                            bVarArr[i17].a(cVar4);
                            int i18 = cVar4.f12975g;
                            if (i18 >= 0) {
                                cVar4.f12975g = -1;
                                i17 = i18;
                            }
                        }
                        int a10 = cVar4.a();
                        cVar4.d(cVar4.a());
                        int i19 = cVar4.h.f12983b;
                        if (a10 < i19 && i17 != 0 && i17 != 5 && i17 != 4) {
                            cVar4.e((char) 254);
                        }
                        StringBuilder sb2 = cVar4.f12973e;
                        if (sb2.length() < i19) {
                            sb2.append((char) 129);
                        }
                        while (sb2.length() < i19) {
                            int length = (((sb2.length() + 1) * 149) % 253) + 1 + 129;
                            if (length > 254) {
                                length -= 254;
                            }
                            sb2.append((char) length);
                        }
                        String sb3 = sb2.toString();
                        ei.e f10 = ei.e.f(sb3.length(), fVar, r6, cVar);
                        int[] iArr = ei.d.f12977a;
                        int length2 = sb3.length();
                        int i20 = f10.f12983b;
                        if (length2 == i20) {
                            int i21 = f10.f12984c;
                            StringBuilder sb4 = new StringBuilder(i20 + i21);
                            sb4.append(sb3);
                            int c10 = f10.c();
                            if (c10 == 1) {
                                sb4.append(ei.d.a(i21, sb3));
                            } else {
                                sb4.setLength(sb4.capacity());
                                int[] iArr2 = new int[c10];
                                int[] iArr3 = new int[c10];
                                int i22 = 0;
                                while (i22 < c10) {
                                    int i23 = i22 + 1;
                                    iArr2[i22] = f10.a(i23);
                                    iArr3[i22] = f10.h;
                                    i22 = i23;
                                }
                                for (int i24 = 0; i24 < c10; i24++) {
                                    StringBuilder sb5 = new StringBuilder(iArr2[i24]);
                                    for (int i25 = i24; i25 < i20; i25 += c10) {
                                        sb5.append(sb3.charAt(i25));
                                    }
                                    String a11 = ei.d.a(iArr3[i24], sb5.toString());
                                    int i26 = i24;
                                    int i27 = 0;
                                    while (i26 < iArr3[i24] * c10) {
                                        sb4.setCharAt(i20 + i26, a11.charAt(i27));
                                        i26 += c10;
                                        i27++;
                                    }
                                }
                            }
                            String sb6 = sb4.toString();
                            int b9 = f10.b();
                            int i28 = f10.f12985d;
                            int e10 = f10.e();
                            int i29 = f10.f12986e;
                            u uVar = new u(sb6, b9 * i28, e10 * i29);
                            int i30 = 0;
                            int i31 = 4;
                            int i32 = 0;
                            while (true) {
                                int i33 = uVar.f11352a;
                                if (i31 == i33 && i32 == 0) {
                                    uVar.d(i33 - 1, 0, i30, i16);
                                    uVar.d(uVar.f11352a - i16, i16, i30, 2);
                                    uVar.d(uVar.f11352a - i16, 2, i30, 3);
                                    uVar.d(0, uVar.f11353b - 2, i30, 4);
                                    uVar.d(0, uVar.f11353b - i16, i30, 5);
                                    uVar.d(i16, uVar.f11353b - i16, i30, 6);
                                    uVar.d(2, uVar.f11353b - i16, i30, 7);
                                    uVar.d(3, uVar.f11353b - i16, i30, 8);
                                    i30++;
                                }
                                int i34 = uVar.f11352a;
                                if (i31 == i34 - 2 && i32 == 0 && uVar.f11353b % 4 != 0) {
                                    uVar.d(i34 - 3, 0, i30, i16);
                                    uVar.d(uVar.f11352a - 2, 0, i30, 2);
                                    uVar.d(uVar.f11352a - i16, 0, i30, 3);
                                    uVar.d(0, uVar.f11353b - 4, i30, 4);
                                    uVar.d(0, uVar.f11353b - 3, i30, 5);
                                    uVar.d(0, uVar.f11353b - 2, i30, 6);
                                    uVar.d(0, uVar.f11353b - 1, i30, 7);
                                    uVar.d(1, uVar.f11353b - 1, i30, 8);
                                    i30++;
                                }
                                int i35 = uVar.f11352a;
                                if (i31 == i35 - 2 && i32 == 0 && uVar.f11353b % 8 == 4) {
                                    uVar.d(i35 - 3, 0, i30, 1);
                                    uVar.d(uVar.f11352a - 2, 0, i30, 2);
                                    uVar.d(uVar.f11352a - 1, 0, i30, 3);
                                    uVar.d(0, uVar.f11353b - 2, i30, 4);
                                    uVar.d(0, uVar.f11353b - 1, i30, 5);
                                    uVar.d(1, uVar.f11353b - 1, i30, 6);
                                    uVar.d(2, uVar.f11353b - 1, i30, 7);
                                    uVar.d(3, uVar.f11353b - 1, i30, 8);
                                    i30++;
                                }
                                int i36 = uVar.f11352a;
                                if (i31 == i36 + 4 && i32 == 2 && uVar.f11353b % 8 == 0) {
                                    uVar.d(i36 - 1, 0, i30, 1);
                                    uVar.d(uVar.f11352a - 1, uVar.f11353b - 1, i30, 2);
                                    uVar.d(0, uVar.f11353b - 3, i30, 3);
                                    uVar.d(0, uVar.f11353b - 2, i30, 4);
                                    uVar.d(0, uVar.f11353b - 1, i30, 5);
                                    uVar.d(1, uVar.f11353b - 3, i30, 6);
                                    uVar.d(1, uVar.f11353b - 2, i30, 7);
                                    uVar.d(1, uVar.f11353b - 1, i30, 8);
                                    i30++;
                                }
                                do {
                                    if (i31 < uVar.f11352a && i32 >= 0) {
                                        if (((byte[]) uVar.f11355d)[(uVar.f11353b * i31) + i32] < 0) {
                                            uVar.g(i31, i32, i30);
                                            i30++;
                                        }
                                    }
                                    i31 -= 2;
                                    i32 += 2;
                                    if (i31 >= 0) {
                                    }
                                    i12 = i31 + 1;
                                    i13 = i32 + 3;
                                    do {
                                        if (i12 >= 0) {
                                            int i37 = uVar.f11353b;
                                            if (i13 < i37) {
                                                if (((byte[]) uVar.f11355d)[(i37 * i12) + i13] < 0) {
                                                    uVar.g(i12, i13, i30);
                                                    i30++;
                                                }
                                            }
                                        }
                                        i12 += 2;
                                        i13 -= 2;
                                        i14 = uVar.f11352a;
                                        if (i12 >= i14) {
                                        }
                                        i31 = i12 + 3;
                                        i32 = i13 + 1;
                                        if (i31 < i14 && i32 >= (i15 = uVar.f11353b)) {
                                            Object obj = uVar.f11355d;
                                            if (((byte[]) obj)[((i14 + (-1)) * i15) + (i15 + (-1))] < 0) {
                                                byte b10 = (byte) 1;
                                                ((byte[]) obj)[((i14 - 1) * i15) + (i15 - 1)] = b10;
                                                ((byte[]) obj)[((i14 - 2) * i15) + (i15 - 2)] = b10;
                                            }
                                            int b11 = f10.b() * i28;
                                            int e11 = f10.e() * i29;
                                            ti.b bVar2 = new ti.b(f10.d(), (f10.e() * i29) + (f10.e() << 1));
                                            int i38 = 0;
                                            int i39 = 0;
                                            while (i39 < e11) {
                                                int i40 = i39 % i29;
                                                if (i40 == 0) {
                                                    int i41 = 0;
                                                    for (int i42 = 0; i42 < f10.d(); i42++) {
                                                        bVar2.c(i41, i38, i42 % 2 == 0);
                                                        i41++;
                                                    }
                                                    i38++;
                                                }
                                                int i43 = 0;
                                                int i44 = 0;
                                                while (i43 < b11) {
                                                    int i45 = i43 % i28;
                                                    int i46 = b11;
                                                    if (i45 == 0) {
                                                        bVar2.c(i44, i38, true);
                                                        i44++;
                                                    }
                                                    bVar2.c(i44, i38, ((byte[]) uVar.f11355d)[(uVar.f11353b * i39) + i43] == 1);
                                                    i44++;
                                                    if (i45 == i28 - 1) {
                                                        bVar2.c(i44, i38, i39 % 2 == 0);
                                                        i44++;
                                                    }
                                                    i43++;
                                                    b11 = i46;
                                                }
                                                int i47 = b11;
                                                i38++;
                                                if (i40 == i29 - 1) {
                                                    int i48 = 0;
                                                    for (int i49 = 0; i49 < f10.d(); i49++) {
                                                        bVar2.c(i48, i38, true);
                                                        i48++;
                                                    }
                                                    i38++;
                                                }
                                                i39++;
                                                b11 = i47;
                                            }
                                            int i50 = bVar2.f31705b;
                                            int max = Math.max(i10, i50);
                                            int i51 = bVar2.f31706c;
                                            int max2 = Math.max(i11, i51);
                                            int min = Math.min(max / i50, max2 / i51);
                                            int i52 = (max - (i50 * min)) / 2;
                                            int i53 = (max2 - (i51 * min)) / 2;
                                            if (i11 >= i51 && i10 >= i50) {
                                                bVar = new zh.b(i10, i11);
                                            } else {
                                                bVar = new zh.b(i50, i51);
                                                i53 = 0;
                                                i52 = 0;
                                            }
                                            int[] iArr4 = bVar.f38387d;
                                            int length3 = iArr4.length;
                                            for (int i54 = 0; i54 < length3; i54++) {
                                                iArr4[i54] = 0;
                                            }
                                            int i55 = 0;
                                            while (i55 < i51) {
                                                int i56 = 0;
                                                int i57 = i52;
                                                while (i56 < i50) {
                                                    if (bVar2.a(i56, i55) == 1) {
                                                        bVar.i(i57, i53, min, min);
                                                    }
                                                    i56++;
                                                    i57 += min;
                                                }
                                                i55++;
                                                i53 += min;
                                            }
                                            return bVar;
                                        }
                                        i16 = 1;
                                    } while (i13 >= 0);
                                    i31 = i12 + 3;
                                    i32 = i13 + 1;
                                    if (i31 < i14) {
                                    }
                                    i16 = 1;
                                } while (i32 < uVar.f11353b);
                                i12 = i31 + 1;
                                i13 = i32 + 3;
                                do {
                                    if (i12 >= 0) {
                                    }
                                    i12 += 2;
                                    i13 -= 2;
                                    i14 = uVar.f11352a;
                                    if (i12 >= i14) {
                                    }
                                    i31 = i12 + 3;
                                    i32 = i13 + 1;
                                    if (i31 < i14) {
                                    }
                                    i16 = 1;
                                } while (i13 >= 0);
                                i31 = i12 + 3;
                                i32 = i13 + 1;
                                if (i31 < i14) {
                                }
                                i16 = 1;
                            }
                        } else {
                            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
                        }
                    } else {
                        throw new IllegalArgumentException("Requested dimensions can't be negative: " + i10 + 'x' + i11);
                    }
                } else {
                    throw new IllegalArgumentException("Found empty contents");
                }
                break;
            default:
                return b(str, aVar, i10, i11, hashMap);
        }
    }

    @Override // gf.b
    public StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i10 = this.f7439a;
        if (length <= i10) {
            return stackTraceElementArr;
        }
        int i11 = i10 / 2;
        int i12 = i10 - i11;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i10];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i12);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i11, stackTraceElementArr2, i12, i11);
        return stackTraceElementArr2;
    }

    @Override // yb.j0
    public Object zza() {
        switch (this.f7439a) {
            case 1:
                List<k0<?>> list = b0.f36778a;
                return Long.valueOf(zzng.zza());
            case 2:
                List<k0<?>> list2 = b0.f36778a;
                return Boolean.valueOf(zzpn.zze());
            case 3:
                List<k0<?>> list3 = b0.f36778a;
                return Boolean.valueOf(zzpn.zzl());
            case 4:
                return Boolean.valueOf(zzpt.zzb());
            case 5:
                List<k0<?>> list4 = b0.f36778a;
                return Boolean.valueOf(zzov.zzb());
            case 6:
                List<k0<?>> list5 = b0.f36778a;
                return Boolean.valueOf(zznr.zzc());
            case 7:
                List<k0<?>> list6 = b0.f36778a;
                return Boolean.valueOf(zzna.zza());
            case 8:
                List<k0<?>> list7 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzag());
            case 9:
                List<k0<?>> list8 = b0.f36778a;
                return zzng.zzbb();
            case 10:
                List<k0<?>> list9 = b0.f36778a;
                return Boolean.valueOf(zznm.zzc());
            case 11:
                List<k0<?>> list10 = b0.f36778a;
                return Long.valueOf(zzng.zzx());
            case 12:
                List<k0<?>> list11 = b0.f36778a;
                return Long.valueOf(zzng.zzap());
            case 13:
                List<k0<?>> list12 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzm());
            case 14:
                List<k0<?>> list13 = b0.f36778a;
                return zzph.zze();
            case 15:
                List<k0<?>> list14 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzl());
            case 16:
                List<k0<?>> list15 = b0.f36778a;
                return Long.valueOf(zzng.zzz());
            case 17:
                List<k0<?>> list16 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzq());
            case 18:
                List<k0<?>> list17 = b0.f36778a;
                return zzng.zzav();
            case 19:
                List<k0<?>> list18 = b0.f36778a;
                return Boolean.valueOf(zzpn.zzd());
            case 20:
                List<k0<?>> list19 = b0.f36778a;
                return Boolean.valueOf(zzng.zzbe());
            case 21:
                List<k0<?>> list20 = b0.f36778a;
                return Boolean.valueOf(zzpn.zzc());
            case 22:
                List<k0<?>> list21 = b0.f36778a;
                return Boolean.valueOf(zzpz.zzb());
            case 23:
                List<k0<?>> list22 = b0.f36778a;
                return Boolean.valueOf(zzpu.zze());
            case 24:
                List<k0<?>> list23 = b0.f36778a;
                return Boolean.valueOf(zzpu.zzd());
            default:
                List<k0<?>> list24 = b0.f36778a;
                return Boolean.valueOf(zzpb.zzb());
        }
    }
}
