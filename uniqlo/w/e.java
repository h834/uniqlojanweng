package w;

/* compiled from: LongSparseArray.java */
/* loaded from: classes.dex */
public final class e<E> implements Cloneable {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f33674e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f33675a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f33676b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f33677c;

    /* renamed from: d, reason: collision with root package name */
    public int f33678d;

    public e() {
        this(10);
    }

    public final void b() {
        int i10 = this.f33678d;
        Object[] objArr = this.f33677c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f33678d = 0;
        this.f33675a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f33676b = (long[]) this.f33676b.clone();
            eVar.f33677c = (Object[]) this.f33677c.clone();
            return eVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void d() {
        int i10 = this.f33678d;
        long[] jArr = this.f33676b;
        Object[] objArr = this.f33677c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f33674e) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f33675a = false;
        this.f33678d = i11;
    }

    public final Object e(long j10, Long l10) {
        Object obj;
        int C = a7.g.C(this.f33676b, this.f33678d, j10);
        if (C >= 0 && (obj = this.f33677c[C]) != f33674e) {
            return obj;
        }
        return l10;
    }

    public final long f(int i10) {
        if (this.f33675a) {
            d();
        }
        return this.f33676b[i10];
    }

    public final void g(long j10, E e10) {
        int C = a7.g.C(this.f33676b, this.f33678d, j10);
        if (C >= 0) {
            this.f33677c[C] = e10;
            return;
        }
        int i10 = ~C;
        int i11 = this.f33678d;
        if (i10 < i11) {
            Object[] objArr = this.f33677c;
            if (objArr[i10] == f33674e) {
                this.f33676b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f33675a && i11 >= this.f33676b.length) {
            d();
            i10 = ~a7.g.C(this.f33676b, this.f33678d, j10);
        }
        int i12 = this.f33678d;
        if (i12 >= this.f33676b.length) {
            int i13 = (i12 + 1) * 8;
            int i14 = 4;
            while (true) {
                if (i14 >= 32) {
                    break;
                }
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
                i14++;
            }
            int i16 = i13 / 8;
            long[] jArr = new long[i16];
            Object[] objArr2 = new Object[i16];
            long[] jArr2 = this.f33676b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f33677c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f33676b = jArr;
            this.f33677c = objArr2;
        }
        int i17 = this.f33678d - i10;
        if (i17 != 0) {
            long[] jArr3 = this.f33676b;
            int i18 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i18, i17);
            Object[] objArr4 = this.f33677c;
            System.arraycopy(objArr4, i10, objArr4, i18, this.f33678d - i10);
        }
        this.f33676b[i10] = j10;
        this.f33677c[i10] = e10;
        this.f33678d++;
    }

    public final void i(long j10) {
        int C = a7.g.C(this.f33676b, this.f33678d, j10);
        if (C >= 0) {
            Object[] objArr = this.f33677c;
            Object obj = objArr[C];
            Object obj2 = f33674e;
            if (obj != obj2) {
                objArr[C] = obj2;
                this.f33675a = true;
            }
        }
    }

    public final int j() {
        if (this.f33675a) {
            d();
        }
        return this.f33678d;
    }

    public final E k(int i10) {
        if (this.f33675a) {
            d();
        }
        return (E) this.f33677c[i10];
    }

    public final String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f33678d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f33678d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(f(i10));
            sb2.append('=');
            E k10 = k(i10);
            if (k10 != this) {
                sb2.append(k10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public e(int i10) {
        this.f33675a = false;
        if (i10 == 0) {
            this.f33676b = a7.g.E;
            this.f33677c = a7.g.F;
            return;
        }
        int i11 = i10 * 8;
        int i12 = 4;
        while (true) {
            if (i12 >= 32) {
                break;
            }
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
            i12++;
        }
        int i14 = i11 / 8;
        this.f33676b = new long[i14];
        this.f33677c = new Object[i14];
    }
}
