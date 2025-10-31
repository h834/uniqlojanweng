package d2;

import java.util.Arrays;

/* compiled from: LongArray.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public int f11327a;

    /* renamed from: b, reason: collision with root package name */
    public Object f11328b;

    public /* synthetic */ l(int i10, String str) {
        this.f11327a = i10;
        this.f11328b = str;
    }

    public final void a(long j10) {
        int i10 = this.f11327a;
        Object obj = this.f11328b;
        if (i10 == ((long[]) obj).length) {
            this.f11328b = Arrays.copyOf((long[]) obj, i10 * 2);
        }
        long[] jArr = (long[]) this.f11328b;
        int i11 = this.f11327a;
        this.f11327a = i11 + 1;
        jArr[i11] = j10;
    }

    public final long b(int i10) {
        if (i10 >= 0 && i10 < this.f11327a) {
            return ((long[]) this.f11328b)[i10];
        }
        StringBuilder l10 = a2.p.l("Invalid index ", i10, ", size is ");
        l10.append(this.f11327a);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public final long c(b3.i iVar) {
        int i10 = 0;
        iVar.d(((q) this.f11328b).f11343a, 0, 1, false);
        int i11 = ((q) this.f11328b).f11343a[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        iVar.d(((q) this.f11328b).f11343a, 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (((q) this.f11328b).f11343a[i10] & 255) + (i14 << 8);
        }
        this.f11327a = i13 + 1 + this.f11327a;
        return i14;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(int i10) {
        this(32, 0);
        if (i10 != 1) {
        } else {
            this.f11328b = new q(8);
        }
    }

    public l(int i10, int i11) {
        if (i11 != 3) {
            this.f11328b = new long[i10];
        } else {
            this.f11328b = new byte[i10];
            this.f11327a = 0;
        }
    }
}
