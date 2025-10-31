package j6;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import j6.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* loaded from: classes.dex */
public final class e implements a {

    /* renamed from: a, reason: collision with root package name */
    public int[] f17818a;

    /* renamed from: c, reason: collision with root package name */
    public final a.InterfaceC0256a f17820c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f17821d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f17822e;

    /* renamed from: f, reason: collision with root package name */
    public short[] f17823f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f17824g;
    public byte[] h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f17825i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f17826j;

    /* renamed from: k, reason: collision with root package name */
    public int f17827k;

    /* renamed from: l, reason: collision with root package name */
    public c f17828l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f17829m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f17830n;

    /* renamed from: o, reason: collision with root package name */
    public int f17831o;

    /* renamed from: p, reason: collision with root package name */
    public int f17832p;

    /* renamed from: q, reason: collision with root package name */
    public int f17833q;

    /* renamed from: r, reason: collision with root package name */
    public int f17834r;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f17835s;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17819b = new int[256];

    /* renamed from: t, reason: collision with root package name */
    @NonNull
    public Bitmap.Config f17836t = Bitmap.Config.ARGB_8888;

    public e(@NonNull y6.b bVar, c cVar, ByteBuffer byteBuffer, int i10) {
        byte[] bArr;
        int[] iArr;
        this.f17820c = bVar;
        this.f17828l = new c();
        synchronized (this) {
            if (i10 > 0) {
                int highestOneBit = Integer.highestOneBit(i10);
                this.f17831o = 0;
                this.f17828l = cVar;
                this.f17827k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f17821d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.f17821d.order(ByteOrder.LITTLE_ENDIAN);
                this.f17830n = false;
                Iterator it = cVar.f17808e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((b) it.next()).f17800g == 3) {
                        this.f17830n = true;
                        break;
                    }
                }
                this.f17832p = highestOneBit;
                int i11 = cVar.f17809f;
                this.f17834r = i11 / highestOneBit;
                int i12 = cVar.f17810g;
                this.f17833q = i12 / highestOneBit;
                int i13 = i11 * i12;
                o6.b bVar2 = ((y6.b) this.f17820c).f36671b;
                if (bVar2 == null) {
                    bArr = new byte[i13];
                } else {
                    bArr = (byte[]) bVar2.c(i13, byte[].class);
                }
                this.f17825i = bArr;
                a.InterfaceC0256a interfaceC0256a = this.f17820c;
                int i14 = this.f17834r * this.f17833q;
                o6.b bVar3 = ((y6.b) interfaceC0256a).f36671b;
                if (bVar3 == null) {
                    iArr = new int[i14];
                } else {
                    iArr = (int[]) bVar3.c(i14, int[].class);
                }
                this.f17826j = iArr;
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
        }
    }

    @Override // j6.a
    @NonNull
    public final ByteBuffer a() {
        return this.f17821d;
    }

    @Override // j6.a
    public final synchronized Bitmap b() {
        b bVar;
        byte[] bArr;
        if (this.f17828l.f17806c <= 0 || this.f17827k < 0) {
            if (Log.isLoggable("e", 3)) {
                Log.d("e", "Unable to decode frame, frameCount=" + this.f17828l.f17806c + ", framePointer=" + this.f17827k);
            }
            this.f17831o = 1;
        }
        int i10 = this.f17831o;
        if (i10 != 1 && i10 != 2) {
            this.f17831o = 0;
            if (this.f17822e == null) {
                o6.b bVar2 = ((y6.b) this.f17820c).f36671b;
                if (bVar2 == null) {
                    bArr = new byte[255];
                } else {
                    bArr = (byte[]) bVar2.c(255, byte[].class);
                }
                this.f17822e = bArr;
            }
            b bVar3 = (b) this.f17828l.f17808e.get(this.f17827k);
            int i11 = this.f17827k - 1;
            if (i11 >= 0) {
                bVar = (b) this.f17828l.f17808e.get(i11);
            } else {
                bVar = null;
            }
            int[] iArr = bVar3.f17803k;
            if (iArr == null) {
                iArr = this.f17828l.f17804a;
            }
            this.f17818a = iArr;
            if (iArr == null) {
                if (Log.isLoggable("e", 3)) {
                    Log.d("e", "No valid color table found for frame #" + this.f17827k);
                }
                this.f17831o = 1;
                return null;
            }
            if (bVar3.f17799f) {
                System.arraycopy(iArr, 0, this.f17819b, 0, iArr.length);
                int[] iArr2 = this.f17819b;
                this.f17818a = iArr2;
                iArr2[bVar3.h] = 0;
                if (bVar3.f17800g == 2 && this.f17827k == 0) {
                    this.f17835s = Boolean.TRUE;
                }
            }
            return j(bVar3, bVar);
        }
        if (Log.isLoggable("e", 3)) {
            Log.d("e", "Unable to decode frame, status=" + this.f17831o);
        }
        return null;
    }

    @Override // j6.a
    public final void c() {
        this.f17827k = (this.f17827k + 1) % this.f17828l.f17806c;
    }

    @Override // j6.a
    public final void clear() {
        o6.b bVar;
        o6.b bVar2;
        o6.b bVar3;
        this.f17828l = null;
        byte[] bArr = this.f17825i;
        a.InterfaceC0256a interfaceC0256a = this.f17820c;
        if (bArr != null && (bVar3 = ((y6.b) interfaceC0256a).f36671b) != null) {
            bVar3.put(bArr);
        }
        int[] iArr = this.f17826j;
        if (iArr != null && (bVar2 = ((y6.b) interfaceC0256a).f36671b) != null) {
            bVar2.put(iArr);
        }
        Bitmap bitmap = this.f17829m;
        if (bitmap != null) {
            ((y6.b) interfaceC0256a).f36670a.d(bitmap);
        }
        this.f17829m = null;
        this.f17821d = null;
        this.f17835s = null;
        byte[] bArr2 = this.f17822e;
        if (bArr2 != null && (bVar = ((y6.b) interfaceC0256a).f36671b) != null) {
            bVar.put(bArr2);
        }
    }

    @Override // j6.a
    public final int d() {
        return this.f17828l.f17806c;
    }

    @Override // j6.a
    public final int e() {
        int i10;
        c cVar = this.f17828l;
        int i11 = cVar.f17806c;
        if (i11 > 0 && (i10 = this.f17827k) >= 0) {
            if (i10 >= 0 && i10 < i11) {
                return ((b) cVar.f17808e.get(i10)).f17801i;
            }
            return -1;
        }
        return 0;
    }

    @Override // j6.a
    public final int f() {
        return this.f17827k;
    }

    @Override // j6.a
    public final int g() {
        return (this.f17826j.length * 4) + this.f17821d.limit() + this.f17825i.length;
    }

    public final Bitmap h() {
        Bitmap.Config config;
        Boolean bool = this.f17835s;
        if (bool != null && !bool.booleanValue()) {
            config = this.f17836t;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap c10 = ((y6.b) this.f17820c).f36670a.c(this.f17834r, this.f17833q, config);
        c10.setHasAlpha(true);
        return c10;
    }

    public final void i(@NonNull Bitmap.Config config) {
        if (config != Bitmap.Config.ARGB_8888 && config != Bitmap.Config.RGB_565) {
            throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
        }
        this.f17836t = config;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        if (r3.f17812j == r36.h) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap j(b bVar, b bVar2) {
        byte[] bArr;
        int[] iArr;
        byte b9;
        int i10;
        boolean z10;
        boolean booleanValue;
        int i11;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        byte b10;
        boolean z12;
        int i22;
        int i23;
        short s10;
        short s11;
        int i24;
        int i25;
        Bitmap bitmap;
        int i26;
        int i27;
        int i28;
        int[] iArr2 = this.f17826j;
        a.InterfaceC0256a interfaceC0256a = this.f17820c;
        byte b11 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f17829m;
            if (bitmap2 != null) {
                ((y6.b) interfaceC0256a).f36670a.d(bitmap2);
            }
            this.f17829m = null;
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && bVar2.f17800g == 3 && this.f17829m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && (i25 = bVar2.f17800g) > 0) {
            if (i25 == 2) {
                if (!bVar.f17799f) {
                    c cVar = this.f17828l;
                    i26 = cVar.f17813k;
                    if (bVar.f17803k != null) {
                    }
                    int i29 = bVar2.f17797d;
                    int i30 = this.f17832p;
                    int i31 = i29 / i30;
                    int i32 = bVar2.f17795b / i30;
                    int i33 = bVar2.f17796c / i30;
                    int i34 = bVar2.f17794a / i30;
                    int i35 = this.f17834r;
                    i27 = (i32 * i35) + i34;
                    i28 = (i31 * i35) + i27;
                    while (i27 < i28) {
                        int i36 = i27 + i33;
                        for (int i37 = i27; i37 < i36; i37++) {
                            iArr2[i37] = i26;
                        }
                        i27 += this.f17834r;
                    }
                }
                i26 = 0;
                int i292 = bVar2.f17797d;
                int i302 = this.f17832p;
                int i312 = i292 / i302;
                int i322 = bVar2.f17795b / i302;
                int i332 = bVar2.f17796c / i302;
                int i342 = bVar2.f17794a / i302;
                int i352 = this.f17834r;
                i27 = (i322 * i352) + i342;
                i28 = (i312 * i352) + i27;
                while (i27 < i28) {
                }
            } else if (i25 == 3 && (bitmap = this.f17829m) != null) {
                int i38 = this.f17834r;
                bitmap.getPixels(iArr2, 0, i38, 0, 0, i38, this.f17833q);
            }
        }
        this.f17821d.position(bVar.f17802j);
        int i39 = bVar.f17796c * bVar.f17797d;
        byte[] bArr2 = this.f17825i;
        if (bArr2 == null || bArr2.length < i39) {
            o6.b bVar3 = ((y6.b) interfaceC0256a).f36671b;
            if (bVar3 == null) {
                bArr = new byte[i39];
            } else {
                bArr = (byte[]) bVar3.c(i39, byte[].class);
            }
            this.f17825i = bArr;
        }
        byte[] bArr3 = this.f17825i;
        if (this.f17823f == null) {
            this.f17823f = new short[4096];
        }
        short[] sArr = this.f17823f;
        if (this.f17824g == null) {
            this.f17824g = new byte[4096];
        }
        byte[] bArr4 = this.f17824g;
        if (this.h == null) {
            this.h = new byte[4097];
        }
        byte[] bArr5 = this.h;
        int i40 = this.f17821d.get() & 255;
        int i41 = 1 << i40;
        int i42 = i41 + 1;
        int i43 = i41 + 2;
        int i44 = i40 + 1;
        int i45 = (1 << i44) - 1;
        for (int i46 = 0; i46 < i41; i46++) {
            sArr[i46] = 0;
            bArr4[i46] = (byte) i46;
        }
        byte[] bArr6 = this.f17822e;
        e eVar = this;
        int i47 = i44;
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        int i53 = 0;
        int i54 = 0;
        int i55 = 0;
        int i56 = i43;
        int i57 = i45;
        short s12 = -1;
        while (true) {
            if (i48 < i39) {
                if (i50 == 0) {
                    int i58 = this.f17821d.get() & 255;
                    if (i58 <= 0) {
                        i22 = i44;
                        i23 = i48;
                        iArr = iArr2;
                        s10 = s12;
                    } else {
                        i22 = i44;
                        ByteBuffer byteBuffer = eVar.f17821d;
                        i23 = i48;
                        s10 = s12;
                        iArr = iArr2;
                        byteBuffer.get(eVar.f17822e, 0, Math.min(i58, byteBuffer.remaining()));
                    }
                    if (i58 <= 0) {
                        eVar.f17831o = 3;
                        i10 = i49;
                        b9 = 0;
                        break;
                    }
                    i50 = i58;
                    i51 = 0;
                } else {
                    i22 = i44;
                    i23 = i48;
                    iArr = iArr2;
                    s10 = s12;
                }
                i53 += (bArr6[i51] & 255) << i52;
                i51++;
                i50--;
                int i59 = i52 + 8;
                int i60 = i56;
                int i61 = i47;
                i48 = i23;
                s12 = s10;
                byte[] bArr7 = bArr6;
                int i62 = i54;
                while (true) {
                    if (i59 >= i61) {
                        e eVar2 = eVar;
                        int i63 = i53 & i57;
                        i53 >>= i61;
                        i59 -= i61;
                        if (i63 == i41) {
                            i60 = i43;
                            i57 = i45;
                            eVar = eVar2;
                            i61 = i22;
                            s12 = -1;
                        } else {
                            if (i63 == i42) {
                                i54 = i62;
                                eVar = eVar2;
                                break;
                            }
                            if (s12 == -1) {
                                bArr3[i49] = bArr4[i63 == true ? 1 : 0];
                                i49++;
                                i48++;
                                i24 = i63 == true ? 1 : 0;
                            } else {
                                if (i63 >= i60) {
                                    bArr5[i55] = (byte) i62;
                                    i55++;
                                    s11 = s12;
                                } else {
                                    s11 = i63 == true ? 1 : 0;
                                }
                                while (s11 >= i41) {
                                    bArr5[i55] = bArr4[s11];
                                    i55++;
                                    s11 = sArr[s11];
                                }
                                int i64 = bArr4[s11] & 255;
                                byte b12 = (byte) i64;
                                bArr3[i49] = b12;
                                while (true) {
                                    i49++;
                                    i48++;
                                    if (i55 <= 0) {
                                        break;
                                    }
                                    i55--;
                                    bArr3[i49] = bArr5[i55];
                                }
                                i24 = i64;
                                if (i60 < 4096) {
                                    sArr[i60] = s12;
                                    bArr4[i60] = b12;
                                    i60++;
                                    if ((i60 & i57) == 0 && i60 < 4096) {
                                        i61++;
                                        i57 += i60;
                                    }
                                }
                            }
                            s12 = i63 == true ? 1 : 0;
                            i62 = i24;
                            i59 = i59;
                            eVar = this;
                        }
                    } else {
                        i54 = i62;
                        eVar = this;
                        break;
                    }
                }
                i47 = i61;
                i56 = i60;
                bArr6 = bArr7;
                i44 = i22;
                b11 = 0;
                i52 = i59;
                iArr2 = iArr;
            } else {
                iArr = iArr2;
                b9 = b11;
                i10 = i49;
                break;
            }
        }
        Arrays.fill(bArr3, i10, i39, b9);
        if (!bVar.f17798e && this.f17832p == 1) {
            int[] iArr3 = this.f17826j;
            int i65 = bVar.f17797d;
            int i66 = bVar.f17795b;
            int i67 = bVar.f17796c;
            int i68 = bVar.f17794a;
            if (this.f17827k == 0) {
                b10 = 1;
            } else {
                b10 = b9;
            }
            int i69 = this.f17834r;
            byte[] bArr8 = this.f17825i;
            int[] iArr4 = this.f17818a;
            int i70 = -1;
            for (int i71 = b9; i71 < i65; i71++) {
                int i72 = (i71 + i66) * i69;
                int i73 = i72 + i68;
                int i74 = i73 + i67;
                int i75 = i72 + i69;
                if (i75 < i74) {
                    i74 = i75;
                }
                int i76 = bVar.f17796c * i71;
                while (i73 < i74) {
                    int i77 = i65;
                    int i78 = bArr8[i76];
                    int i79 = i66;
                    int i80 = i78 & 255;
                    if (i80 != i70) {
                        int i81 = iArr4[i80];
                        if (i81 != 0) {
                            iArr3[i73] = i81;
                        } else {
                            i70 = i78;
                        }
                    }
                    i76++;
                    i73++;
                    i65 = i77;
                    i66 = i79;
                }
            }
            Boolean bool = this.f17835s;
            if ((bool != null && bool.booleanValue()) || (this.f17835s == null && b10 != 0 && i70 != -1)) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f17835s = Boolean.valueOf(z12);
        } else {
            int[] iArr5 = this.f17826j;
            int i82 = bVar.f17797d;
            int i83 = this.f17832p;
            int i84 = i82 / i83;
            int i85 = bVar.f17795b / i83;
            int i86 = bVar.f17796c / i83;
            int i87 = bVar.f17794a / i83;
            if (this.f17827k == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i88 = this.f17834r;
            int i89 = this.f17833q;
            byte[] bArr9 = this.f17825i;
            int[] iArr6 = this.f17818a;
            Boolean bool2 = this.f17835s;
            int i90 = 8;
            int i91 = 0;
            int i92 = 0;
            int i93 = 1;
            while (i91 < i84) {
                Boolean bool3 = bool2;
                if (bVar.f17798e) {
                    if (i92 >= i84) {
                        int i94 = i93 + 1;
                        i11 = i84;
                        if (i94 != 2) {
                            if (i94 != 3) {
                                if (i94 == 4) {
                                    i93 = i94;
                                    i92 = 1;
                                    i90 = 2;
                                }
                            } else {
                                i90 = 4;
                                i93 = i94;
                                i92 = 2;
                            }
                        } else {
                            i92 = 4;
                        }
                        i93 = i94;
                    } else {
                        i11 = i84;
                    }
                    i12 = i92 + i90;
                } else {
                    i11 = i84;
                    i12 = i92;
                    i92 = i91;
                }
                int i95 = i92 + i85;
                if (i83 == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i95 < i89) {
                    int i96 = i95 * i88;
                    int i97 = i96 + i87;
                    i13 = i12;
                    int i98 = i97 + i86;
                    int i99 = i96 + i88;
                    if (i99 < i98) {
                        i98 = i99;
                    }
                    i14 = i85;
                    int i100 = i91 * i83 * bVar.f17796c;
                    if (z11) {
                        bool2 = bool3;
                        int i101 = i97;
                        while (true) {
                            i15 = i86;
                            if (i101 >= i98) {
                                break;
                            }
                            int i102 = iArr6[bArr9[i100] & 255];
                            if (i102 != 0) {
                                iArr5[i101] = i102;
                            } else if (z10 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i100 += i83;
                            i101++;
                            i86 = i15;
                        }
                    } else {
                        i15 = i86;
                        int i103 = ((i98 - i97) * i83) + i100;
                        bool2 = bool3;
                        int i104 = i97;
                        while (i104 < i98) {
                            int i105 = i98;
                            int i106 = bVar.f17796c;
                            int i107 = i87;
                            int i108 = i88;
                            int i109 = i100;
                            int i110 = 0;
                            int i111 = 0;
                            int i112 = 0;
                            int i113 = 0;
                            int i114 = 0;
                            while (true) {
                                if (i109 < this.f17832p + i100) {
                                    byte[] bArr10 = this.f17825i;
                                    i19 = i89;
                                    if (i109 >= bArr10.length || i109 >= i103) {
                                        break;
                                    }
                                    int i115 = this.f17818a[bArr10[i109] & 255];
                                    if (i115 != 0) {
                                        i110 += (i115 >> 24) & 255;
                                        i111 += (i115 >> 16) & 255;
                                        i112 += (i115 >> 8) & 255;
                                        i113 += i115 & 255;
                                        i114++;
                                    }
                                    i109++;
                                    i89 = i19;
                                } else {
                                    i19 = i89;
                                    break;
                                }
                            }
                            int i116 = i106 + i100;
                            for (int i117 = i116; i117 < this.f17832p + i116; i117++) {
                                byte[] bArr11 = this.f17825i;
                                if (i117 >= bArr11.length || i117 >= i103) {
                                    break;
                                }
                                int i118 = this.f17818a[bArr11[i117] & 255];
                                if (i118 != 0) {
                                    i110 += (i118 >> 24) & 255;
                                    i111 += (i118 >> 16) & 255;
                                    i112 += (i118 >> 8) & 255;
                                    i113 += i118 & 255;
                                    i114++;
                                }
                            }
                            if (i114 == 0) {
                                i20 = 0;
                            } else {
                                i20 = ((i110 / i114) << 24) | ((i111 / i114) << 16) | ((i112 / i114) << 8) | (i113 / i114);
                            }
                            if (i20 != 0) {
                                iArr5[i104] = i20;
                            } else if (z10 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i100 += i83;
                            i104++;
                            i98 = i105;
                            i87 = i107;
                            i88 = i108;
                            i89 = i19;
                        }
                    }
                    i16 = i87;
                    i17 = i88;
                    i18 = i89;
                } else {
                    i13 = i12;
                    i14 = i85;
                    i15 = i86;
                    i16 = i87;
                    i17 = i88;
                    i18 = i89;
                    bool2 = bool3;
                }
                i91++;
                i84 = i11;
                i92 = i13;
                i85 = i14;
                i86 = i15;
                i87 = i16;
                i88 = i17;
                i89 = i18;
            }
            Boolean bool4 = bool2;
            if (this.f17835s == null) {
                if (bool4 == null) {
                    booleanValue = false;
                } else {
                    booleanValue = bool4.booleanValue();
                }
                this.f17835s = Boolean.valueOf(booleanValue);
            }
        }
        if (this.f17830n && ((i21 = bVar.f17800g) == 0 || i21 == 1)) {
            if (this.f17829m == null) {
                this.f17829m = h();
            }
            Bitmap bitmap3 = this.f17829m;
            int i119 = this.f17834r;
            bitmap3.setPixels(iArr, 0, i119, 0, 0, i119, this.f17833q);
        }
        Bitmap h = h();
        int i120 = this.f17834r;
        h.setPixels(iArr, 0, i120, 0, 0, i120, this.f17833q);
        return h;
    }
}
