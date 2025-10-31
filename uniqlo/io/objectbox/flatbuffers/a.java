package io.objectbox.flatbuffers;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import up.c;

/* compiled from: FlexBuffersBuilder.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final c f17392a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f17393b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, Integer> f17394c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap<String, Integer> f17395d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17396e;

    /* renamed from: f, reason: collision with root package name */
    public final C0245a f17397f;

    /* compiled from: FlexBuffersBuilder.java */
    /* renamed from: io.objectbox.flatbuffers.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0245a implements Comparator<b> {
        public C0245a() {
        }

        @Override // java.util.Comparator
        public final int compare(b bVar, b bVar2) {
            byte b9;
            byte b10;
            int i10 = bVar.f17403e;
            int i11 = bVar2.f17403e;
            do {
                byte[] bArr = ((up.a) a.this.f17392a).f32768a;
                b9 = bArr[i10];
                b10 = bArr[i11];
                if (b9 == 0) {
                    break;
                }
                i10++;
                i11++;
            } while (b9 == b10);
            return b9 - b10;
        }
    }

    public a() {
        this(new up.a(256), 1);
    }

    public static int l(long j10) {
        if (j10 <= 255) {
            return 0;
        }
        if (j10 <= 65535) {
            return 1;
        }
        if (j10 <= ((-1) & 4294967295L)) {
            return 2;
        }
        return 3;
    }

    public final int a(int i10) {
        int i11 = 1 << i10;
        up.a aVar = (up.a) this.f17392a;
        int i12 = (i11 - 1) & ((~aVar.f32769b) + 1);
        while (true) {
            int i13 = i12 - 1;
            if (i12 != 0) {
                aVar.d((byte) 0);
                i12 = i13;
            } else {
                return i11;
            }
        }
    }

    public final b b(int i10, int i11, int i12, b bVar) {
        int i13;
        ArrayList<b> arrayList;
        int i14;
        boolean z10;
        long j10 = i12;
        int max = Math.max(0, l(j10));
        c cVar = this.f17392a;
        if (bVar != null) {
            max = Math.max(max, b.a(bVar.f17399a, bVar.f17400b, ((up.a) cVar).f32769b, 0, bVar.f17402d));
            i13 = 3;
        } else {
            i13 = 1;
        }
        int i15 = max;
        int i16 = i11;
        while (true) {
            arrayList = this.f17393b;
            if (i16 >= arrayList.size()) {
                break;
            }
            b bVar2 = arrayList.get(i16);
            i15 = Math.max(i15, b.a(bVar2.f17399a, bVar2.f17400b, ((up.a) cVar).f32769b, i16 + i13, bVar2.f17402d));
            i16++;
        }
        int a10 = a(i15);
        if (bVar != null) {
            o(a10, (int) (((up.a) cVar).f32769b - bVar.f17402d));
            o(a10, 1 << bVar.f17400b);
        }
        o(a10, j10);
        up.a aVar = (up.a) cVar;
        int i17 = aVar.f32769b;
        for (int i18 = i11; i18 < arrayList.size(); i18++) {
            m(arrayList.get(i18), a10);
        }
        for (int i19 = i11; i19 < arrayList.size(); i19++) {
            b bVar3 = arrayList.get(i19);
            int i20 = bVar3.f17399a;
            if (i20 > 3 && i20 != 26) {
                z10 = false;
            } else {
                z10 = true;
            }
            int i21 = bVar3.f17400b;
            if (z10) {
                i21 = Math.max(i21, i15);
            }
            aVar.d((byte) (i21 | (i20 << 2)));
        }
        if (bVar != null) {
            i14 = 9;
        } else {
            i14 = 10;
        }
        return new b(i10, i14, i15, i17);
    }

    public final void c(int i10, String str) {
        c cVar;
        int j10 = j(str);
        ArrayList<b> arrayList = this.f17393b;
        Collections.sort(arrayList.subList(i10, arrayList.size()), this.f17397f);
        long size = arrayList.size() - i10;
        int max = Math.max(0, l(size));
        int i11 = i10;
        while (true) {
            int size2 = arrayList.size();
            cVar = this.f17392a;
            if (i11 >= size2) {
                break;
            }
            long j11 = arrayList.get(i11).f17403e;
            i11++;
            max = Math.max(max, b.a(4, 0, ((up.a) cVar).f32769b, i11, j11));
        }
        int a10 = a(max);
        o(a10, size);
        int i12 = ((up.a) cVar).f32769b;
        for (int i13 = i10; i13 < arrayList.size(); i13++) {
            int i14 = arrayList.get(i13).f17403e;
            o(a10, (int) (((up.a) cVar).f32769b - arrayList.get(i13).f17403e));
        }
        b b9 = b(j10, i10, arrayList.size() - i10, new b(-1, FlexBuffers.e(4, 0), max, i12));
        while (arrayList.size() > i10) {
            arrayList.remove(arrayList.size() - 1);
        }
        arrayList.add(b9);
    }

    public final ByteBuffer d() {
        boolean z10;
        ArrayList<b> arrayList = this.f17393b;
        b bVar = arrayList.get(0);
        up.a aVar = (up.a) this.f17392a;
        int a10 = a(b.a(bVar.f17399a, bVar.f17400b, aVar.f32769b, 0, bVar.f17402d));
        m(arrayList.get(0), a10);
        b bVar2 = arrayList.get(0);
        int i10 = bVar2.f17399a;
        if (i10 > 3 && i10 != 26) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i11 = bVar2.f17400b;
        if (z10) {
            i11 = Math.max(i11, 0);
        }
        aVar.d((byte) (i11 | (i10 << 2)));
        aVar.d((byte) a10);
        return ByteBuffer.wrap(aVar.f32768a, 0, aVar.f32769b);
    }

    public final void e(String str, boolean z10) {
        long j10;
        ArrayList<b> arrayList = this.f17393b;
        int j11 = j(str);
        if (z10) {
            j10 = 1;
        } else {
            j10 = 0;
        }
        arrayList.add(new b(j11, 26, 0, j10));
    }

    public final void f(String str, double d5) {
        this.f17393b.add(new b(j(str), 3, d5));
    }

    public final void g(String str, float f10) {
        this.f17393b.add(new b(j(str), 2, f10));
    }

    public final void h(int i10) {
        i(i10, null);
    }

    public final void i(long j10, String str) {
        int j11 = j(str);
        ArrayList<b> arrayList = this.f17393b;
        if (-128 <= j10 && j10 <= 127) {
            arrayList.add(new b(j11, 1, 0, (int) j10));
            return;
        }
        if (-32768 <= j10 && j10 <= 32767) {
            arrayList.add(new b(j11, 1, 1, (int) j10));
        } else if (-2147483648L <= j10 && j10 <= 2147483647L) {
            arrayList.add(new b(j11, 1, 2, (int) j10));
        } else {
            arrayList.add(new b(j11, 1, 3, j10));
        }
    }

    public final int j(String str) {
        if (str == null) {
            return -1;
        }
        up.a aVar = (up.a) this.f17392a;
        int i10 = aVar.f32769b;
        int i11 = this.f17396e & 1;
        HashMap<String, Integer> hashMap = this.f17394c;
        if (i11 != 0) {
            Integer num = hashMap.get(str);
            if (num == null) {
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                aVar.e(bytes, bytes.length);
                aVar.d((byte) 0);
                hashMap.put(str, Integer.valueOf(i10));
                return i10;
            }
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        aVar.e(bytes2, bytes2.length);
        aVar.d((byte) 0);
        hashMap.put(str, Integer.valueOf(i10));
        return i10;
    }

    public final int k(String str, String str2) {
        int j10 = j(str);
        int i10 = this.f17396e & 2;
        ArrayList<b> arrayList = this.f17393b;
        if (i10 != 0) {
            HashMap<String, Integer> hashMap = this.f17395d;
            Integer num = hashMap.get(str2);
            if (num == null) {
                b n10 = n(str2.getBytes(StandardCharsets.UTF_8), j10, 5, true);
                int i11 = (int) n10.f17402d;
                hashMap.put(str2, Integer.valueOf(i11));
                arrayList.add(n10);
                return i11;
            }
            arrayList.add(new b(j10, 5, l(str2.length()), num.intValue()));
            return num.intValue();
        }
        b n11 = n(str2.getBytes(StandardCharsets.UTF_8), j10, 5, true);
        arrayList.add(n11);
        return (int) n11.f17402d;
    }

    public final void m(b bVar, int i10) {
        int i11 = bVar.f17399a;
        long j10 = bVar.f17402d;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            c cVar = this.f17392a;
            if (i11 != 3) {
                if (i11 != 26) {
                    o(i10, (int) (((up.a) cVar).f32769b - j10));
                    return;
                }
            } else {
                double d5 = bVar.f17401c;
                if (i10 == 4) {
                    up.a aVar = (up.a) cVar;
                    int i12 = aVar.f32769b;
                    aVar.f(i12 + 4);
                    int floatToRawIntBits = Float.floatToRawIntBits((float) d5);
                    byte[] bArr = aVar.f32768a;
                    int i13 = i12 + 1;
                    bArr[i12] = (byte) (floatToRawIntBits & 255);
                    int i14 = i13 + 1;
                    bArr[i13] = (byte) ((floatToRawIntBits >> 8) & 255);
                    bArr[i14] = (byte) ((floatToRawIntBits >> 16) & 255);
                    bArr[i14 + 1] = (byte) ((floatToRawIntBits >> 24) & 255);
                    aVar.f32769b += 4;
                    return;
                }
                if (i10 == 8) {
                    up.a aVar2 = (up.a) cVar;
                    int i15 = aVar2.f32769b;
                    aVar2.f(i15 + 8);
                    long doubleToRawLongBits = Double.doubleToRawLongBits(d5);
                    int i16 = (int) doubleToRawLongBits;
                    byte[] bArr2 = aVar2.f32768a;
                    int i17 = i15 + 1;
                    bArr2[i15] = (byte) (i16 & 255);
                    int i18 = i17 + 1;
                    bArr2[i17] = (byte) ((i16 >> 8) & 255);
                    int i19 = i18 + 1;
                    bArr2[i18] = (byte) ((i16 >> 16) & 255);
                    int i20 = i19 + 1;
                    bArr2[i19] = (byte) ((i16 >> 24) & 255);
                    int i21 = (int) (doubleToRawLongBits >> 32);
                    int i22 = i20 + 1;
                    bArr2[i20] = (byte) (i21 & 255);
                    int i23 = i22 + 1;
                    bArr2[i22] = (byte) ((i21 >> 8) & 255);
                    bArr2[i23] = (byte) ((i21 >> 16) & 255);
                    bArr2[i23 + 1] = (byte) ((i21 >> 24) & 255);
                    aVar2.f32769b += 8;
                    return;
                }
                return;
            }
        }
        o(i10, j10);
    }

    public final b n(byte[] bArr, int i10, int i11, boolean z10) {
        int l10 = l(bArr.length);
        o(a(l10), bArr.length);
        up.a aVar = (up.a) this.f17392a;
        int i12 = aVar.f32769b;
        aVar.e(bArr, bArr.length);
        if (z10) {
            aVar.d((byte) 0);
        }
        return new b(i10, i11, l10, i12);
    }

    public final void o(int i10, long j10) {
        c cVar = this.f17392a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 8) {
                        up.a aVar = (up.a) cVar;
                        int i11 = aVar.f32769b;
                        aVar.f(i11 + 8);
                        int i12 = (int) j10;
                        byte[] bArr = aVar.f32768a;
                        int i13 = i11 + 1;
                        bArr[i11] = (byte) (i12 & 255);
                        int i14 = i13 + 1;
                        bArr[i13] = (byte) ((i12 >> 8) & 255);
                        int i15 = i14 + 1;
                        bArr[i14] = (byte) ((i12 >> 16) & 255);
                        int i16 = i15 + 1;
                        bArr[i15] = (byte) ((i12 >> 24) & 255);
                        int i17 = (int) (j10 >> 32);
                        int i18 = i16 + 1;
                        bArr[i16] = (byte) (i17 & 255);
                        int i19 = i18 + 1;
                        bArr[i18] = (byte) ((i17 >> 8) & 255);
                        bArr[i19] = (byte) ((i17 >> 16) & 255);
                        bArr[i19 + 1] = (byte) ((i17 >> 24) & 255);
                        aVar.f32769b += 8;
                        return;
                    }
                    return;
                }
                int i20 = (int) j10;
                up.a aVar2 = (up.a) cVar;
                int i21 = aVar2.f32769b;
                aVar2.f(i21 + 4);
                byte[] bArr2 = aVar2.f32768a;
                int i22 = i21 + 1;
                bArr2[i21] = (byte) (i20 & 255);
                int i23 = i22 + 1;
                bArr2[i22] = (byte) ((i20 >> 8) & 255);
                bArr2[i23] = (byte) ((i20 >> 16) & 255);
                bArr2[i23 + 1] = (byte) ((i20 >> 24) & 255);
                aVar2.f32769b += 4;
                return;
            }
            short s10 = (short) j10;
            up.a aVar3 = (up.a) cVar;
            int i24 = aVar3.f32769b;
            aVar3.f(i24 + 2);
            byte[] bArr3 = aVar3.f32768a;
            bArr3[i24] = (byte) (s10 & 255);
            bArr3[i24 + 1] = (byte) ((s10 >> 8) & 255);
            aVar3.f32769b += 2;
            return;
        }
        ((up.a) cVar).d((byte) j10);
    }

    public a(up.a aVar, int i10) {
        this.f17393b = new ArrayList<>();
        this.f17394c = new HashMap<>();
        this.f17395d = new HashMap<>();
        this.f17397f = new C0245a();
        this.f17392a = aVar;
        this.f17396e = i10;
    }

    /* compiled from: FlexBuffersBuilder.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f17399a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17400b;

        /* renamed from: c, reason: collision with root package name */
        public final double f17401c;

        /* renamed from: d, reason: collision with root package name */
        public final long f17402d;

        /* renamed from: e, reason: collision with root package name */
        public final int f17403e;

        public b(int i10, int i11, int i12, long j10) {
            this.f17403e = i10;
            this.f17399a = i11;
            this.f17400b = i12;
            this.f17402d = j10;
            this.f17401c = Double.MIN_VALUE;
        }

        public static int a(int i10, int i11, int i12, int i13, long j10) {
            boolean z10;
            if (i10 > 3 && i10 != 26) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return i11;
            }
            for (int i14 = 1; i14 <= 32; i14 *= 2) {
                int l10 = a.l(((i13 * i14) + ((((~i12) + 1) & (i14 - 1)) + i12)) - j10);
                if ((1 << l10) == i14) {
                    return l10;
                }
            }
            return 3;
        }

        public b(int i10, int i11, double d5) {
            this.f17403e = i10;
            this.f17399a = 3;
            this.f17400b = i11;
            this.f17401c = d5;
            this.f17402d = Long.MIN_VALUE;
        }
    }
}
