package di;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import di.b;
import di.d;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import l2.m;
import ri.d;
import ri.f;
import ri.g;
import ri.h;
import ri.i;
import zh.e;

/* compiled from: Decoder.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11964a;

    /* renamed from: b, reason: collision with root package name */
    public final m f11965b;

    public c(int i10) {
        this.f11964a = i10;
        if (i10 != 1) {
            this.f11965b = new m(bi.a.f6816m);
        } else {
            this.f11965b = new m(bi.a.f6815l);
        }
    }

    public final void a(byte[] bArr, int i10) {
        int i11 = this.f11964a;
        m mVar = this.f11965b;
        int i12 = 0;
        switch (i11) {
            case 0:
                int length = bArr.length;
                int[] iArr = new int[length];
                for (int i13 = 0; i13 < length; i13++) {
                    iArr[i13] = bArr[i13] & 255;
                }
                try {
                    mVar.a(iArr, bArr.length - i10);
                    while (i12 < i10) {
                        bArr[i12] = (byte) iArr[i12];
                        i12++;
                    }
                    return;
                } catch (ReedSolomonException unused) {
                    throw ChecksumException.a();
                }
            default:
                int length2 = bArr.length;
                int[] iArr2 = new int[length2];
                for (int i14 = 0; i14 < length2; i14++) {
                    iArr2[i14] = bArr[i14] & 255;
                }
                try {
                    mVar.a(iArr2, bArr.length - i10);
                    while (i12 < i10) {
                        bArr[i12] = (byte) iArr2[i12];
                        i12++;
                    }
                    return;
                } catch (ReedSolomonException unused2) {
                    throw ChecksumException.a();
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:122:0x01fe. Please report as an issue. */
    public final e b(ri.a aVar, Map map) {
        int i10;
        g forBits;
        int b9;
        int i11;
        int i12;
        ArrayList arrayList;
        int i13;
        int i14;
        zh.b bVar;
        int i15;
        i c10 = aVar.c();
        ri.e eVar = aVar.b().f29699a;
        f b10 = aVar.b();
        i c11 = aVar.c();
        ri.c cVar = ri.c.values()[b10.f29700b];
        zh.b bVar2 = aVar.f29690a;
        int i16 = bVar2.f38385b;
        cVar.unmaskBitMatrix(bVar2, i16);
        int i17 = (c11.f29704a * 4) + 17;
        zh.b bVar3 = new zh.b(i17, i17);
        int i18 = 0;
        bVar3.i(0, 0, 9, 9);
        int i19 = i17 - 8;
        bVar3.i(i19, 0, 8, 9);
        bVar3.i(0, i19, 9, 8);
        int[] iArr = c11.f29705b;
        int length = iArr.length;
        for (int i20 = 0; i20 < length; i20++) {
            int i21 = iArr[i20] - 2;
            for (int i22 = 0; i22 < length; i22++) {
                if ((i20 != 0 || (i22 != 0 && i22 != length - 1)) && (i20 != length - 1 || i22 != 0)) {
                    bVar3.i(iArr[i22] - 2, i21, 5, 5);
                }
            }
        }
        int i23 = i17 - 17;
        int i24 = 6;
        bVar3.i(6, 9, 1, i23);
        bVar3.i(9, 6, i23, 1);
        if (c11.f29704a > 6) {
            int i25 = i17 - 11;
            bVar3.i(i25, 0, 3, 6);
            bVar3.i(0, i25, 6, 3);
        }
        int i26 = c11.f29707d;
        byte[] bArr = new byte[i26];
        int i27 = i16 - 1;
        int i28 = i27;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        boolean z10 = true;
        while (true) {
            int i32 = 2;
            if (i28 <= 0) {
                break;
            }
            if (i28 == i24) {
                i28--;
            }
            int i33 = i18;
            while (i33 < i16) {
                if (z10) {
                    i14 = i27 - i33;
                } else {
                    i14 = i33;
                }
                while (i18 < i32) {
                    int i34 = i28 - i18;
                    if (!bVar3.c(i34, i14)) {
                        i30++;
                        int i35 = i31 << 1;
                        if (bVar2.c(i34, i14)) {
                            i15 = i35 | 1;
                            bVar = bVar2;
                        } else {
                            bVar = bVar2;
                            i15 = i35;
                        }
                        if (i30 == 8) {
                            bArr[i29] = (byte) i15;
                            i29++;
                            i30 = 0;
                            i31 = 0;
                        } else {
                            i31 = i15;
                        }
                    } else {
                        bVar = bVar2;
                    }
                    i18++;
                    bVar2 = bVar;
                    i32 = 2;
                }
                i33++;
                i18 = 0;
                i32 = 2;
            }
            z10 = !z10;
            i28 -= 2;
            i18 = 0;
            i24 = 6;
        }
        if (i29 == i26) {
            if (i26 == c10.f29707d) {
                i.b bVar4 = c10.f29706c[eVar.ordinal()];
                i.a[] aVarArr = bVar4.f29711b;
                int i36 = 0;
                for (i.a aVar2 : aVarArr) {
                    i36 += aVar2.f29708a;
                }
                ri.b[] bVarArr = new ri.b[i36];
                int length2 = aVarArr.length;
                int i37 = 0;
                int i38 = 0;
                while (true) {
                    i10 = bVar4.f29710a;
                    if (i37 >= length2) {
                        break;
                    }
                    i.a aVar3 = aVarArr[i37];
                    int i39 = 0;
                    while (i39 < aVar3.f29708a) {
                        int i40 = aVar3.f29709b;
                        bVarArr[i38] = new ri.b(new byte[i10 + i40], i40);
                        i39++;
                        i38++;
                        bVar4 = bVar4;
                    }
                    i37++;
                }
                int length3 = bVarArr[0].f29695b.length;
                int i41 = i36 - 1;
                while (i41 >= 0 && bVarArr[i41].f29695b.length != length3) {
                    i41--;
                }
                int i42 = i41 + 1;
                int i43 = length3 - i10;
                int i44 = 0;
                int i45 = 0;
                while (i44 < i43) {
                    int i46 = i45;
                    int i47 = 0;
                    while (i47 < i38) {
                        bVarArr[i47].f29695b[i44] = bArr[i46];
                        i47++;
                        i46++;
                    }
                    i44++;
                    i45 = i46;
                }
                int i48 = i42;
                while (i48 < i38) {
                    bVarArr[i48].f29695b[i43] = bArr[i45];
                    i48++;
                    i45++;
                }
                int length4 = bVarArr[0].f29695b.length;
                while (i43 < length4) {
                    int i49 = i45;
                    int i50 = 0;
                    while (i50 < i38) {
                        if (i50 < i42) {
                            i13 = i43;
                        } else {
                            i13 = i43 + 1;
                        }
                        bVarArr[i50].f29695b[i13] = bArr[i49];
                        i50++;
                        i49++;
                    }
                    i43++;
                    i45 = i49;
                }
                int i51 = 0;
                for (int i52 = 0; i52 < i36; i52++) {
                    i51 += bVarArr[i52].f29694a;
                }
                byte[] bArr2 = new byte[i51];
                int i53 = 0;
                int i54 = 0;
                while (i53 < i36) {
                    ri.b bVar5 = bVarArr[i53];
                    byte[] bArr3 = bVar5.f29695b;
                    int i55 = bVar5.f29694a;
                    a(bArr3, i55);
                    int i56 = i54;
                    int i57 = 0;
                    while (i57 < i55) {
                        bArr2[i56] = bArr3[i57];
                        i57++;
                        i56++;
                    }
                    i53++;
                    i54 = i56;
                }
                char[] cArr = ri.d.f29696a;
                zh.c cVar2 = new zh.c(bArr2);
                StringBuilder sb2 = new StringBuilder(50);
                ArrayList arrayList2 = new ArrayList(1);
                int i58 = -1;
                boolean z11 = false;
                int i59 = -1;
                zh.d dVar = null;
                do {
                    try {
                        if (cVar2.a() < 4) {
                            forBits = g.TERMINATOR;
                        } else {
                            forBits = g.forBits(cVar2.b(4));
                        }
                        int[] iArr2 = d.a.f29697a;
                        switch (iArr2[forBits.ordinal()]) {
                            case 5:
                                break;
                            case 6:
                            case 7:
                                z11 = true;
                                break;
                            case 8:
                                if (cVar2.a() >= 16) {
                                    i58 = cVar2.b(8);
                                    i59 = cVar2.b(8);
                                    break;
                                } else {
                                    throw FormatException.a();
                                }
                            case 9:
                                int b11 = cVar2.b(8);
                                if ((b11 & 128) == 0) {
                                    i12 = b11 & ModuleDescriptor.MODULE_VERSION;
                                } else {
                                    if ((b11 & 192) == 128) {
                                        b9 = cVar2.b(8);
                                        i11 = (b11 & 63) << 8;
                                    } else if ((b11 & 224) == 192) {
                                        b9 = cVar2.b(16);
                                        i11 = (b11 & 31) << 16;
                                    } else {
                                        throw FormatException.a();
                                    }
                                    i12 = b9 | i11;
                                }
                                dVar = zh.d.getCharacterSetECIByValue(i12);
                                if (dVar == null) {
                                    throw FormatException.a();
                                }
                                break;
                            case 10:
                                int b12 = cVar2.b(4);
                                int b13 = cVar2.b(forBits.getCharacterCountBits(c10));
                                if (b12 == 1) {
                                    ri.d.c(cVar2, sb2, b13);
                                }
                                break;
                            default:
                                int b14 = cVar2.b(forBits.getCharacterCountBits(c10));
                                int i60 = iArr2[forBits.ordinal()];
                                if (i60 != 1) {
                                    if (i60 != 2) {
                                        if (i60 != 3) {
                                            if (i60 == 4) {
                                                ri.d.d(cVar2, sb2, b14);
                                            } else {
                                                throw FormatException.a();
                                            }
                                        } else {
                                            ri.d.b(cVar2, sb2, b14, dVar, arrayList2, map);
                                        }
                                    } else {
                                        ri.d.a(cVar2, sb2, b14, z11);
                                    }
                                } else {
                                    ri.d.e(cVar2, sb2, b14);
                                }
                                break;
                        }
                    } catch (IllegalArgumentException unused) {
                        throw FormatException.a();
                    }
                } while (forBits != g.TERMINATOR);
                String sb3 = sb2.toString();
                if (arrayList2.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = arrayList2;
                }
                return new e(bArr2, sb3, arrayList, eVar.toString(), i58, i59);
            }
            throw new IllegalArgumentException();
        }
        throw FormatException.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0682, code lost:
    
        if (r3.length() <= 0) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0684, code lost:
    
        r2.append((java.lang.CharSequence) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0687, code lost:
    
        r2 = r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0692, code lost:
    
        if (r5.isEmpty() == false) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0694, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0698, code lost:
    
        return new zh.e(r0, r2, r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03b0, code lost:
    
        throw com.google.zxing.FormatException.a();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:136:0x0367. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[LOOP:13: B:100:0x0332->B:134:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e c(zh.b bVar) {
        zh.b bVar2;
        Object obj;
        int i10;
        boolean z10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        int b9;
        int b10;
        boolean z12;
        int b11;
        int i14;
        f5.c cVar = new f5.c(bVar);
        d dVar = (d) cVar.f13592c;
        int i15 = dVar.f11972g;
        byte[] bArr = new byte[i15];
        zh.b bVar3 = (zh.b) cVar.f13590a;
        int i16 = bVar3.f38385b;
        int i17 = 0;
        int i18 = 0;
        boolean z13 = false;
        int i19 = 0;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        int i20 = 4;
        while (true) {
            int i21 = bVar3.f38384a;
            if (i20 == i16 && i18 == 0 && !z13) {
                int i22 = i19 + 1;
                bVar2 = bVar3;
                int i23 = i16 - 1;
                int i24 = (cVar.a(i23, i17, i16, i21) ? 1 : 0) << 1;
                if (cVar.a(i23, 1, i16, i21)) {
                    i24 |= 1;
                }
                int i25 = i24 << 1;
                if (cVar.a(i23, 2, i16, i21)) {
                    i25 |= 1;
                }
                int i26 = i25 << 1;
                if (cVar.a(0, i21 - 2, i16, i21)) {
                    i26 |= 1;
                }
                int i27 = i26 << 1;
                int i28 = i21 - 1;
                if (cVar.a(0, i28, i16, i21)) {
                    i27 |= 1;
                }
                int i29 = i27 << 1;
                if (cVar.a(1, i28, i16, i21)) {
                    i29 |= 1;
                }
                int i30 = i29 << 1;
                if (cVar.a(2, i28, i16, i21)) {
                    i30 |= 1;
                }
                int i31 = i30 << 1;
                if (cVar.a(3, i28, i16, i21)) {
                    i31 |= 1;
                }
                bArr[i19] = (byte) i31;
                i20 -= 2;
                i18 += 2;
                i19 = i22;
                z13 = true;
            } else {
                bVar2 = bVar3;
                int i32 = i16 - 2;
                if (i20 == i32 && i18 == 0 && (i21 & 3) != 0 && !z14) {
                    int i33 = i19 + 1;
                    int i34 = (cVar.a(i16 + (-3), 0, i16, i21) ? 1 : 0) << 1;
                    if (cVar.a(i32, 0, i16, i21)) {
                        i34 |= 1;
                    }
                    int i35 = i34 << 1;
                    if (cVar.a(i16 - 1, 0, i16, i21)) {
                        i35 |= 1;
                    }
                    int i36 = i35 << 1;
                    if (cVar.a(0, i21 - 4, i16, i21)) {
                        i36 |= 1;
                    }
                    int i37 = i36 << 1;
                    if (cVar.a(0, i21 - 3, i16, i21)) {
                        i37 |= 1;
                    }
                    int i38 = i37 << 1;
                    if (cVar.a(0, i21 - 2, i16, i21)) {
                        i38 |= 1;
                    }
                    int i39 = i38 << 1;
                    int i40 = i21 - 1;
                    if (cVar.a(0, i40, i16, i21)) {
                        i39 |= 1;
                    }
                    int i41 = i39 << 1;
                    if (cVar.a(1, i40, i16, i21)) {
                        i41 |= 1;
                    }
                    bArr[i19] = (byte) i41;
                    i20 -= 2;
                    i18 += 2;
                    z10 = z13;
                    i11 = i33;
                    z14 = true;
                } else if (i20 == i16 + 4 && i18 == 2 && (i21 & 7) == 0 && !z15) {
                    int i42 = i19 + 1;
                    int i43 = i16 - 1;
                    int i44 = (cVar.a(i43, 0, i16, i21) ? 1 : 0) << 1;
                    int i45 = i21 - 1;
                    if (cVar.a(i43, i45, i16, i21)) {
                        i44 |= 1;
                    }
                    int i46 = i44 << 1;
                    int i47 = i21 - 3;
                    if (cVar.a(0, i47, i16, i21)) {
                        i46 |= 1;
                    }
                    int i48 = i46 << 1;
                    int i49 = i21 - 2;
                    z10 = z13;
                    if (cVar.a(0, i49, i16, i21)) {
                        i48 |= 1;
                    }
                    boolean z17 = z14;
                    int i50 = i48 << 1;
                    if (cVar.a(0, i45, i16, i21)) {
                        i50 |= 1;
                    }
                    int i51 = i50 << 1;
                    if (cVar.a(1, i47, i16, i21)) {
                        i51 |= 1;
                    }
                    int i52 = i51 << 1;
                    if (cVar.a(1, i49, i16, i21)) {
                        i52 |= 1;
                    }
                    int i53 = i52 << 1;
                    if (cVar.a(1, i45, i16, i21)) {
                        i53 |= 1;
                    }
                    bArr[i19] = (byte) i53;
                    i20 -= 2;
                    i18 += 2;
                    i11 = i42;
                    z14 = z17;
                    z15 = true;
                } else {
                    boolean z18 = z13;
                    boolean z19 = z14;
                    if (i20 == i32 && i18 == 0 && (i21 & 7) == 4 && !z16) {
                        i10 = i19 + 1;
                        int i54 = (cVar.a(i16 + (-3), 0, i16, i21) ? 1 : 0) << 1;
                        if (cVar.a(i32, 0, i16, i21)) {
                            i54 |= 1;
                        }
                        int i55 = i54 << 1;
                        if (cVar.a(i16 - 1, 0, i16, i21)) {
                            i55 |= 1;
                        }
                        int i56 = i55 << 1;
                        if (cVar.a(0, i21 - 2, i16, i21)) {
                            i56 |= 1;
                        }
                        int i57 = i56 << 1;
                        int i58 = i21 - 1;
                        if (cVar.a(0, i58, i16, i21)) {
                            i57 |= 1;
                        }
                        int i59 = i57 << 1;
                        if (cVar.a(1, i58, i16, i21)) {
                            i59 |= 1;
                        }
                        int i60 = i59 << 1;
                        if (cVar.a(2, i58, i16, i21)) {
                            i60 |= 1;
                        }
                        int i61 = i60 << 1;
                        if (cVar.a(3, i58, i16, i21)) {
                            i61 |= 1;
                        }
                        bArr[i19] = (byte) i61;
                        i20 -= 2;
                        i18 += 2;
                        z16 = true;
                    } else {
                        do {
                            obj = cVar.f13591b;
                            if (i20 < i16 && i18 >= 0 && !((zh.b) obj).c(i18, i20)) {
                                bArr[i19] = (byte) cVar.b(i20, i18, i16, i21);
                                i19++;
                            }
                            i20 -= 2;
                            i18 += 2;
                            if (i20 < 0) {
                                break;
                            }
                        } while (i18 < i21);
                        int i62 = i20 + 1;
                        int i63 = i18 + 3;
                        do {
                            if (i62 >= 0 && i63 < i21 && !((zh.b) obj).c(i63, i62)) {
                                bArr[i19] = (byte) cVar.b(i62, i63, i16, i21);
                                i19++;
                            }
                            i62 += 2;
                            i63 -= 2;
                            if (i62 >= i16) {
                                break;
                            }
                        } while (i63 >= 0);
                        i20 = i62 + 3;
                        i18 = i63 + 1;
                        i10 = i19;
                    }
                    i19 = i10;
                    z13 = z18;
                    z14 = z19;
                }
                i19 = i11;
                z13 = z10;
            }
            if (i20 >= i16 && i18 >= i21) {
                break;
            }
            bVar3 = bVar2;
            i17 = 0;
        }
        if (i19 == dVar.f11972g) {
            d.b bVar4 = dVar.f11971f;
            d.a[] aVarArr = bVar4.f11976b;
            int i64 = 0;
            for (d.a aVar : aVarArr) {
                i64 += aVar.f11973a;
            }
            a[] aVarArr2 = new a[i64];
            int length = aVarArr.length;
            int i65 = 0;
            int i66 = 0;
            while (true) {
                i12 = bVar4.f11975a;
                if (i65 >= length) {
                    break;
                }
                d.a aVar2 = aVarArr[i65];
                int i67 = 0;
                while (i67 < aVar2.f11973a) {
                    int i68 = aVar2.f11974b;
                    aVarArr2[i66] = new a(new byte[i12 + i68], i68);
                    i67++;
                    i66++;
                    bVar4 = bVar4;
                }
                i65++;
            }
            int length2 = aVarArr2[0].f11957b.length - i12;
            int i69 = length2 - 1;
            int i70 = 0;
            for (int i71 = 0; i71 < i69; i71++) {
                int i72 = 0;
                while (i72 < i66) {
                    aVarArr2[i72].f11957b[i71] = bArr[i70];
                    i72++;
                    i70++;
                }
            }
            if (dVar.f11966a == 24) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i73 = 8;
            if (z11) {
                i13 = 8;
            } else {
                i13 = i66;
            }
            int i74 = 0;
            while (i74 < i13) {
                aVarArr2[i74].f11957b[i69] = bArr[i70];
                i74++;
                i70++;
            }
            int length3 = aVarArr2[0].f11957b.length;
            while (length2 < length3) {
                int i75 = 0;
                while (i75 < i66) {
                    if (z11) {
                        i14 = (i75 + 8) % i66;
                    } else {
                        i14 = i75;
                    }
                    aVarArr2[i14].f11957b[(z11 && i14 > 7) ? length2 - 1 : length2] = bArr[i70];
                    i75++;
                    i70++;
                }
                length2++;
            }
            if (i70 == i15) {
                int i76 = 0;
                for (int i77 = 0; i77 < i64; i77++) {
                    i76 += aVarArr2[i77].f11956a;
                }
                byte[] bArr2 = new byte[i76];
                for (int i78 = 0; i78 < i64; i78++) {
                    a aVar3 = aVarArr2[i78];
                    byte[] bArr3 = aVar3.f11957b;
                    int i79 = aVar3.f11956a;
                    a(bArr3, i79);
                    for (int i80 = 0; i80 < i79; i80++) {
                        bArr2[(i80 * i64) + i78] = bArr3[i80];
                    }
                }
                zh.c cVar2 = new zh.c(bArr2);
                StringBuilder sb2 = new StringBuilder(100);
                StringBuilder sb3 = new StringBuilder(0);
                ArrayList arrayList = new ArrayList(1);
                b.EnumC0160b enumC0160b = b.EnumC0160b.ASCII_ENCODE;
                while (true) {
                    int i81 = 254;
                    if (enumC0160b == b.EnumC0160b.ASCII_ENCODE) {
                        boolean z20 = false;
                        while (true) {
                            int b12 = cVar2.b(i73);
                            if (b12 != 0) {
                                if (b12 <= 128) {
                                    if (z20) {
                                        b12 += 128;
                                    }
                                    sb2.append((char) (b12 - 1));
                                    enumC0160b = b.EnumC0160b.ASCII_ENCODE;
                                } else if (b12 == 129) {
                                    enumC0160b = b.EnumC0160b.PAD_ENCODE;
                                } else {
                                    if (b12 <= 229) {
                                        int i82 = b12 - 130;
                                        if (i82 < 10) {
                                            sb2.append('0');
                                        }
                                        sb2.append(i82);
                                    } else {
                                        switch (b12) {
                                            case 230:
                                                enumC0160b = b.EnumC0160b.C40_ENCODE;
                                                break;
                                            case 231:
                                                enumC0160b = b.EnumC0160b.BASE256_ENCODE;
                                                break;
                                            case 232:
                                                sb2.append((char) 29);
                                                if (cVar2.a() > 0) {
                                                    enumC0160b = b.EnumC0160b.ASCII_ENCODE;
                                                    break;
                                                }
                                            case 233:
                                            case 234:
                                            case 241:
                                                break;
                                            case 235:
                                                z20 = true;
                                                if (cVar2.a() > 0) {
                                                }
                                                break;
                                            case 236:
                                                sb2.append("[)>\u001e05\u001d");
                                                sb3.insert(0, "\u001e\u0004");
                                                if (cVar2.a() > 0) {
                                                }
                                                break;
                                            case 237:
                                                sb2.append("[)>\u001e06\u001d");
                                                sb3.insert(0, "\u001e\u0004");
                                                if (cVar2.a() > 0) {
                                                }
                                                break;
                                            case 238:
                                                enumC0160b = b.EnumC0160b.ANSIX12_ENCODE;
                                                break;
                                            case 239:
                                                enumC0160b = b.EnumC0160b.TEXT_ENCODE;
                                                break;
                                            case 240:
                                                enumC0160b = b.EnumC0160b.EDIFACT_ENCODE;
                                                break;
                                            default:
                                                if (b12 != 254 || cVar2.a() != 0) {
                                                }
                                                if (cVar2.a() > 0) {
                                                }
                                                break;
                                        }
                                    }
                                    if (cVar2.a() > 0) {
                                    }
                                }
                            } else {
                                throw FormatException.a();
                            }
                        }
                    } else {
                        int i83 = b.a.f11963a[enumC0160b.ordinal()];
                        if (i83 != 1) {
                            if (i83 != 2) {
                                if (i83 != 3) {
                                    if (i83 != 4) {
                                        if (i83 == 5) {
                                            int i84 = cVar2.f38389b + 1;
                                            int i85 = i84 + 1;
                                            int b13 = cVar2.b(i73) - (((i84 * 149) % 255) + 1);
                                            if (b13 < 0) {
                                                b13 += 256;
                                            }
                                            if (b13 == 0) {
                                                b13 = cVar2.a() / 8;
                                            } else if (b13 >= 250) {
                                                int i86 = (b13 - 249) * 250;
                                                int i87 = i85 + 1;
                                                int b14 = cVar2.b(i73) - (((i85 * 149) % 255) + 1);
                                                if (b14 < 0) {
                                                    b14 += 256;
                                                }
                                                b13 = i86 + b14;
                                                i85 = i87;
                                            }
                                            if (b13 >= 0) {
                                                byte[] bArr4 = new byte[b13];
                                                int i88 = 0;
                                                while (i88 < b13) {
                                                    if (cVar2.a() >= i73) {
                                                        int i89 = i85 + 1;
                                                        int b15 = cVar2.b(i73) - (((i85 * 149) % 255) + 1);
                                                        if (b15 < 0) {
                                                            b15 += 256;
                                                        }
                                                        bArr4[i88] = (byte) b15;
                                                        i88++;
                                                        i85 = i89;
                                                    } else {
                                                        throw FormatException.a();
                                                    }
                                                }
                                                arrayList.add(bArr4);
                                                try {
                                                    sb2.append(new String(bArr4, "ISO8859_1"));
                                                } catch (UnsupportedEncodingException e10) {
                                                    throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e10)));
                                                }
                                            } else {
                                                throw FormatException.a();
                                            }
                                        } else {
                                            throw FormatException.a();
                                        }
                                    }
                                    while (true) {
                                        if (cVar2.a() > 16) {
                                            int i90 = 0;
                                            while (true) {
                                                if (i90 < 4) {
                                                    int b16 = cVar2.b(6);
                                                    if (b16 == 31) {
                                                        int i91 = 8 - cVar2.f38390c;
                                                        if (i91 != i73) {
                                                            cVar2.b(i91);
                                                        }
                                                    } else {
                                                        if ((b16 & 32) == 0) {
                                                            b16 |= 64;
                                                        }
                                                        sb2.append((char) b16);
                                                        i90++;
                                                    }
                                                } else if (cVar2.a() <= 0) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    int i92 = 3;
                                    int[] iArr = new int[3];
                                    while (cVar2.a() != i73 && (b11 = cVar2.b(i73)) != 254) {
                                        b.a(b11, cVar2.b(i73), iArr);
                                        int i93 = 0;
                                        while (i93 < i92) {
                                            int i94 = iArr[i93];
                                            if (i94 != 0) {
                                                if (i94 != 1) {
                                                    if (i94 != 2) {
                                                        if (i94 != i92) {
                                                            if (i94 < 14) {
                                                                sb2.append((char) (i94 + 44));
                                                            } else if (i94 < 40) {
                                                                sb2.append((char) (i94 + 51));
                                                            } else {
                                                                throw FormatException.a();
                                                            }
                                                        } else {
                                                            sb2.append(' ');
                                                        }
                                                    } else {
                                                        sb2.append('>');
                                                    }
                                                } else {
                                                    sb2.append('*');
                                                }
                                            } else {
                                                sb2.append('\r');
                                            }
                                            i93++;
                                            i92 = 3;
                                        }
                                        if (cVar2.a() > 0) {
                                            i92 = 3;
                                        }
                                    }
                                }
                            } else {
                                int i95 = 3;
                                int[] iArr2 = new int[3];
                                int i96 = 0;
                                boolean z21 = false;
                                while (cVar2.a() != i73 && (b10 = cVar2.b(i73)) != i81) {
                                    b.a(b10, cVar2.b(i73), iArr2);
                                    int i97 = i96;
                                    int i98 = 0;
                                    while (i98 < i95) {
                                        int i99 = iArr2[i98];
                                        if (i97 != 0) {
                                            if (i97 != 1) {
                                                if (i97 != 2) {
                                                    if (i97 == i95) {
                                                        if (i99 < 32) {
                                                            char c10 = b.f11962e[i99];
                                                            if (z21) {
                                                                sb2.append((char) (c10 + 128));
                                                                z12 = false;
                                                            } else {
                                                                sb2.append(c10);
                                                                z12 = z21;
                                                            }
                                                        } else {
                                                            throw FormatException.a();
                                                        }
                                                    } else {
                                                        throw FormatException.a();
                                                    }
                                                } else {
                                                    if (i99 < 27) {
                                                        char c11 = b.f11961d[i99];
                                                        if (z21) {
                                                            sb2.append((char) (c11 + 128));
                                                            z12 = false;
                                                        } else {
                                                            sb2.append(c11);
                                                        }
                                                    } else if (i99 != 27) {
                                                        if (i99 == 30) {
                                                            z12 = true;
                                                        } else {
                                                            throw FormatException.a();
                                                        }
                                                    } else {
                                                        sb2.append((char) 29);
                                                    }
                                                    z12 = z21;
                                                }
                                            } else if (z21) {
                                                sb2.append((char) (i99 + 128));
                                                z12 = false;
                                            } else {
                                                sb2.append((char) i99);
                                                z12 = z21;
                                            }
                                            z21 = z12;
                                            i97 = 0;
                                        } else if (i99 < i95) {
                                            i97 = i99 + 1;
                                        } else if (i99 < 40) {
                                            char c12 = b.f11960c[i99];
                                            if (z21) {
                                                sb2.append((char) (c12 + 128));
                                                z21 = false;
                                            } else {
                                                sb2.append(c12);
                                            }
                                        } else {
                                            throw FormatException.a();
                                        }
                                        i98++;
                                        i95 = 3;
                                    }
                                    if (cVar2.a() > 0) {
                                        i96 = i97;
                                        i73 = 8;
                                        i81 = 254;
                                        i95 = 3;
                                    }
                                }
                            }
                        } else {
                            int i100 = 3;
                            int[] iArr3 = new int[3];
                            boolean z22 = false;
                            int i101 = 0;
                            while (cVar2.a() != 8 && (b9 = cVar2.b(8)) != 254) {
                                b.a(b9, cVar2.b(8), iArr3);
                                int i102 = i101;
                                int i103 = 0;
                                while (i103 < i100) {
                                    int i104 = iArr3[i103];
                                    if (i102 != 0) {
                                        if (i102 != 1) {
                                            if (i102 != 2) {
                                                if (i102 == i100) {
                                                    if (z22) {
                                                        sb2.append((char) (i104 + 224));
                                                        z22 = false;
                                                        i102 = 0;
                                                    } else {
                                                        sb2.append((char) (i104 + 96));
                                                        i102 = 0;
                                                    }
                                                } else {
                                                    throw FormatException.a();
                                                }
                                            } else {
                                                if (i104 < 27) {
                                                    char c13 = b.f11959b[i104];
                                                    if (z22) {
                                                        sb2.append((char) (c13 + 128));
                                                        z22 = false;
                                                    } else {
                                                        sb2.append(c13);
                                                    }
                                                } else if (i104 != 27) {
                                                    if (i104 == 30) {
                                                        z22 = true;
                                                    } else {
                                                        throw FormatException.a();
                                                    }
                                                } else {
                                                    sb2.append((char) 29);
                                                }
                                                i102 = 0;
                                            }
                                        } else if (z22) {
                                            sb2.append((char) (i104 + 128));
                                            z22 = false;
                                            i102 = 0;
                                        } else {
                                            sb2.append((char) i104);
                                            i102 = 0;
                                        }
                                    } else if (i104 < i100) {
                                        i102 = i104 + 1;
                                    } else if (i104 < 40) {
                                        char c14 = b.f11958a[i104];
                                        if (z22) {
                                            sb2.append((char) (c14 + 128));
                                            z22 = false;
                                        } else {
                                            sb2.append(c14);
                                        }
                                    } else {
                                        throw FormatException.a();
                                    }
                                    i103++;
                                    i100 = 3;
                                }
                                if (cVar2.a() <= 0) {
                                    enumC0160b = b.EnumC0160b.ASCII_ENCODE;
                                } else {
                                    i101 = i102;
                                    i100 = 3;
                                }
                            }
                        }
                        enumC0160b = b.EnumC0160b.ASCII_ENCODE;
                    }
                    if (enumC0160b != b.EnumC0160b.PAD_ENCODE && cVar2.a() > 0) {
                        i73 = 8;
                    }
                }
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw FormatException.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:10:0x0011, B:11:0x0022, B:13:0x0028, B:14:0x002b, B:16:0x002f, B:18:0x0039, B:20:0x003f, B:25:0x0044), top: B:9:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e d(zh.b bVar, Map map) {
        ChecksumException checksumException;
        int i10;
        zh.b bVar2;
        ri.a aVar = new ri.a(bVar);
        try {
            return b(aVar, map);
        } catch (ChecksumException e10) {
            checksumException = e10;
            e = null;
            try {
                aVar.d();
                aVar.f29691b = null;
                aVar.f29692c = null;
                aVar.f29693d = true;
                aVar.c();
                aVar.b();
                i10 = 0;
                while (true) {
                    bVar2 = aVar.f29690a;
                    if (i10 >= bVar2.f38384a) {
                        int i11 = i10 + 1;
                        for (int i12 = i11; i12 < bVar2.f38385b; i12++) {
                            if (bVar2.c(i10, i12) != bVar2.c(i12, i10)) {
                                bVar2.b(i12, i10);
                                bVar2.b(i10, i12);
                            }
                        }
                        i10 = i11;
                    } else {
                        e b9 = b(aVar, map);
                        b9.f38395e = new h();
                        return b9;
                    }
                }
            } catch (ChecksumException | FormatException unused) {
                if (e != null) {
                    throw e;
                }
                throw checksumException;
            }
        } catch (FormatException e11) {
            e = e11;
            checksumException = null;
            aVar.d();
            aVar.f29691b = null;
            aVar.f29692c = null;
            aVar.f29693d = true;
            aVar.c();
            aVar.b();
            i10 = 0;
            while (true) {
                bVar2 = aVar.f29690a;
                if (i10 >= bVar2.f38384a) {
                }
                i10 = i11;
            }
        }
    }
}
