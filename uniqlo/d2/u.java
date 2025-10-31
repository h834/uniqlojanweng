package d2;

import java.util.Arrays;

/* compiled from: TimedValueQueue.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public int f11352a;

    /* renamed from: b, reason: collision with root package name */
    public int f11353b;

    /* renamed from: c, reason: collision with root package name */
    public Object f11354c;

    /* renamed from: d, reason: collision with root package name */
    public Object f11355d;

    public u() {
        this.f11354c = new long[10];
        this.f11355d = new Object[10];
    }

    public final synchronized void a(long j10, Object obj) {
        if (this.f11353b > 0) {
            if (j10 <= ((long[]) this.f11354c)[((this.f11352a + r0) - 1) % ((Object[]) this.f11355d).length]) {
                b();
            }
        }
        c();
        int i10 = this.f11352a;
        int i11 = this.f11353b;
        Object obj2 = this.f11355d;
        int length = (i10 + i11) % ((Object[]) obj2).length;
        ((long[]) this.f11354c)[length] = j10;
        ((Object[]) obj2)[length] = obj;
        this.f11353b = i11 + 1;
    }

    public final synchronized void b() {
        this.f11352a = 0;
        this.f11353b = 0;
        Arrays.fill((Object[]) this.f11355d, (Object) null);
    }

    public final void c() {
        int length = ((Object[]) this.f11355d).length;
        if (this.f11353b < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArr = new Object[i10];
        int i11 = this.f11352a;
        int i12 = length - i11;
        System.arraycopy((long[]) this.f11354c, i11, jArr, 0, i12);
        System.arraycopy((Object[]) this.f11355d, this.f11352a, objArr, 0, i12);
        int i13 = this.f11352a;
        if (i13 > 0) {
            System.arraycopy((long[]) this.f11354c, 0, jArr, i12, i13);
            System.arraycopy((Object[]) this.f11355d, 0, objArr, i12, this.f11352a);
        }
        this.f11354c = jArr;
        this.f11355d = objArr;
        this.f11352a = 0;
    }

    public final void d(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            int i14 = this.f11352a;
            i10 += i14;
            i11 += 4 - ((i14 + 4) % 8);
        }
        if (i11 < 0) {
            int i15 = this.f11353b;
            i11 += i15;
            i10 += 4 - ((i15 + 4) % 8);
        }
        int i16 = 1;
        if ((((CharSequence) this.f11354c).charAt(i12) & (1 << (8 - i13))) == 0) {
            i16 = 0;
        }
        ((byte[]) this.f11355d)[(i10 * this.f11353b) + i11] = (byte) i16;
    }

    public final Object e(long j10, boolean z10) {
        Object obj = null;
        long j11 = Long.MAX_VALUE;
        while (this.f11353b > 0) {
            long j12 = j10 - ((long[]) this.f11354c)[this.f11352a];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            obj = f();
            j11 = j12;
        }
        return obj;
    }

    public final Object f() {
        boolean z10;
        if (this.f11353b > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        Object obj = this.f11355d;
        int i10 = this.f11352a;
        Object obj2 = ((Object[]) obj)[i10];
        ((Object[]) obj)[i10] = null;
        this.f11352a = (i10 + 1) % ((Object[]) obj).length;
        this.f11353b--;
        return obj2;
    }

    public final void g(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        d(i13, i14, i12, 1);
        int i15 = i11 - 1;
        d(i13, i15, i12, 2);
        int i16 = i10 - 1;
        d(i16, i14, i12, 3);
        d(i16, i15, i12, 4);
        d(i16, i11, i12, 5);
        d(i10, i14, i12, 6);
        d(i10, i15, i12, 7);
        d(i10, i11, i12, 8);
    }

    public /* synthetic */ u(String str, int i10, int i11) {
        this.f11354c = str;
        this.f11353b = i10;
        this.f11352a = i11;
        byte[] bArr = new byte[i10 * i11];
        this.f11355d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }
}
