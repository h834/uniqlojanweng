package up;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: FlatBufferBuilder.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public ByteBuffer f32770a;

    /* renamed from: b, reason: collision with root package name */
    public int f32771b;

    /* renamed from: c, reason: collision with root package name */
    public int f32772c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f32773d;

    /* renamed from: e, reason: collision with root package name */
    public int f32774e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f32775f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f32776g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f32777i;

    /* renamed from: j, reason: collision with root package name */
    public int f32778j;

    /* renamed from: k, reason: collision with root package name */
    public int f32779k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f32780l;

    /* renamed from: m, reason: collision with root package name */
    public final a f32781m;

    /* renamed from: n, reason: collision with root package name */
    public final d f32782n;

    /* compiled from: FlatBufferBuilder.java */
    /* loaded from: classes2.dex */
    public static abstract class a {
    }

    /* compiled from: FlatBufferBuilder.java */
    /* renamed from: up.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0460b extends a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0460b f32783a = new C0460b();
    }

    public b() {
        C0460b c0460b = C0460b.f32783a;
        if (d.f32784a == null) {
            d.f32784a = new e();
        }
        e eVar = d.f32784a;
        this.f32772c = 1;
        this.f32773d = null;
        this.f32774e = 0;
        this.f32775f = false;
        this.f32776g = false;
        this.f32777i = new int[16];
        this.f32778j = 0;
        this.f32779k = 0;
        this.f32780l = false;
        this.f32781m = c0460b;
        ByteBuffer order = ByteBuffer.allocate(1024).order(ByteOrder.LITTLE_ENDIAN);
        this.f32770a = order;
        this.f32782n = eVar;
        this.f32771b = order.capacity();
    }

    public final void a(int i10, int i11) {
        if (this.f32780l || i11 != 0) {
            h(4, 0);
            ByteBuffer byteBuffer = this.f32770a;
            int i12 = this.f32771b - 4;
            this.f32771b = i12;
            byteBuffer.putInt(i12, i11);
            j(i10);
        }
    }

    public final void b(int i10, int i11) {
        if (this.f32780l || i11 != 0) {
            h(4, 0);
            int g4 = (g() - i11) + 4;
            ByteBuffer byteBuffer = this.f32770a;
            int i12 = this.f32771b - 4;
            this.f32771b = i12;
            byteBuffer.putInt(i12, g4);
            j(i10);
        }
    }

    public final void c(short s10) {
        h(2, 0);
        ByteBuffer byteBuffer = this.f32770a;
        int i10 = this.f32771b - 2;
        this.f32771b = i10;
        byteBuffer.putShort(i10, s10);
    }

    public final void d(int i10, int i11) {
        if (i11 != 0) {
            if (i11 == g()) {
                j(i10);
                return;
            }
            throw new AssertionError("FlatBuffers: struct must be serialized inline.");
        }
    }

    public final int e(CharSequence charSequence) {
        d dVar = this.f32782n;
        int b9 = dVar.b(charSequence);
        h(1, 0);
        ByteBuffer byteBuffer = this.f32770a;
        int i10 = this.f32771b - 1;
        this.f32771b = i10;
        byteBuffer.put(i10, (byte) 0);
        if (!this.f32775f) {
            this.f32779k = b9;
            int i11 = 1 * b9;
            h(4, i11);
            h(1, i11);
            this.f32775f = true;
            ByteBuffer byteBuffer2 = this.f32770a;
            int i12 = this.f32771b - b9;
            this.f32771b = i12;
            byteBuffer2.position(i12);
            dVar.a(charSequence, this.f32770a);
            if (this.f32775f) {
                this.f32775f = false;
                int i13 = this.f32779k;
                ByteBuffer byteBuffer3 = this.f32770a;
                int i14 = this.f32771b - 4;
                this.f32771b = i14;
                byteBuffer3.putInt(i14, i13);
                return g();
            }
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        throw new AssertionError("FlatBuffers: object serialization must not be nested.");
    }

    public final int f() {
        int i10;
        int i11;
        if (this.f32773d != null && this.f32775f) {
            h(4, 0);
            ByteBuffer byteBuffer = this.f32770a;
            int i12 = this.f32771b - 4;
            this.f32771b = i12;
            byteBuffer.putInt(i12, 0);
            int g4 = g();
            int i13 = this.f32774e;
            do {
                i13--;
                if (i13 < 0) {
                    break;
                }
            } while (this.f32773d[i13] == 0);
            int i14 = i13 + 1;
            while (i13 >= 0) {
                int i15 = this.f32773d[i13];
                if (i15 != 0) {
                    i11 = g4 - i15;
                } else {
                    i11 = 0;
                }
                c((short) i11);
                i13--;
            }
            c((short) (g4 - this.h));
            c((short) ((i14 + 2) * 2));
            int i16 = 0;
            loop2: while (true) {
                if (i16 < this.f32778j) {
                    int capacity = this.f32770a.capacity() - this.f32777i[i16];
                    int i17 = this.f32771b;
                    short s10 = this.f32770a.getShort(capacity);
                    if (s10 == this.f32770a.getShort(i17)) {
                        for (int i18 = 2; i18 < s10; i18 += 2) {
                            if (this.f32770a.getShort(capacity + i18) != this.f32770a.getShort(i17 + i18)) {
                                break;
                            }
                        }
                        i10 = this.f32777i[i16];
                        break loop2;
                    }
                    i16++;
                } else {
                    i10 = 0;
                    break;
                }
            }
            if (i10 != 0) {
                int capacity2 = this.f32770a.capacity() - g4;
                this.f32771b = capacity2;
                this.f32770a.putInt(capacity2, i10 - g4);
            } else {
                int i19 = this.f32778j;
                int[] iArr = this.f32777i;
                if (i19 == iArr.length) {
                    this.f32777i = Arrays.copyOf(iArr, i19 * 2);
                }
                int[] iArr2 = this.f32777i;
                int i20 = this.f32778j;
                this.f32778j = i20 + 1;
                iArr2[i20] = g();
                ByteBuffer byteBuffer2 = this.f32770a;
                byteBuffer2.putInt(byteBuffer2.capacity() - g4, g() - g4);
            }
            this.f32775f = false;
            return g4;
        }
        throw new AssertionError("FlatBuffers: endTable called without startTable");
    }

    public final int g() {
        return this.f32770a.capacity() - this.f32771b;
    }

    public final void h(int i10, int i11) {
        int i12;
        if (i10 > this.f32772c) {
            this.f32772c = i10;
        }
        int i13 = ((~((this.f32770a.capacity() - this.f32771b) + i11)) + 1) & (i10 - 1);
        while (this.f32771b < i13 + i10 + i11) {
            int capacity = this.f32770a.capacity();
            ByteBuffer byteBuffer = this.f32770a;
            int capacity2 = byteBuffer.capacity();
            if (capacity2 == 0) {
                i12 = 1024;
            } else {
                i12 = 2147483639;
                if (capacity2 != 2147483639) {
                    if (((-1073741824) & capacity2) == 0) {
                        i12 = capacity2 << 1;
                    }
                } else {
                    throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
                }
            }
            byteBuffer.position(0);
            ((C0460b) this.f32781m).getClass();
            ByteBuffer order = ByteBuffer.allocate(i12).order(ByteOrder.LITTLE_ENDIAN);
            order.position(order.clear().capacity() - capacity2);
            order.put(byteBuffer);
            this.f32770a = order;
            this.f32771b = (order.capacity() - capacity) + this.f32771b;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            ByteBuffer byteBuffer2 = this.f32770a;
            int i15 = this.f32771b - 1;
            this.f32771b = i15;
            byteBuffer2.put(i15, (byte) 0);
        }
    }

    public final byte[] i() {
        int i10 = this.f32771b;
        int capacity = this.f32770a.capacity() - this.f32771b;
        if (this.f32776g) {
            byte[] bArr = new byte[capacity];
            this.f32770a.position(i10);
            this.f32770a.get(bArr);
            return bArr;
        }
        throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
    }

    public final void j(int i10) {
        this.f32773d[i10] = g();
    }

    public final void k(int i10) {
        if (!this.f32775f) {
            int[] iArr = this.f32773d;
            if (iArr == null || iArr.length < i10) {
                this.f32773d = new int[i10];
            }
            this.f32774e = i10;
            Arrays.fill(this.f32773d, 0, i10, 0);
            this.f32775f = true;
            this.h = g();
            return;
        }
        throw new AssertionError("FlatBuffers: object serialization must not be nested.");
    }
}
