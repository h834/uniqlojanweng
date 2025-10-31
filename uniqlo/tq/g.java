package tq;

/* compiled from: OpenHashSet.java */
/* loaded from: classes2.dex */
public final class g<T> {

    /* renamed from: a, reason: collision with root package name */
    public int f31917a;

    /* renamed from: b, reason: collision with root package name */
    public int f31918b;

    /* renamed from: c, reason: collision with root package name */
    public int f31919c;

    /* renamed from: d, reason: collision with root package name */
    public T[] f31920d;

    public g() {
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
        this.f31917a = numberOfLeadingZeros - 1;
        this.f31919c = (int) (numberOfLeadingZeros * 0.75f);
        this.f31920d = (T[]) new Object[numberOfLeadingZeros];
    }

    public final void a(Object obj) {
        T t7;
        Object obj2;
        Object[] objArr = this.f31920d;
        int i10 = this.f31917a;
        int hashCode = obj.hashCode() * (-1640531527);
        int i11 = (hashCode ^ (hashCode >>> 16)) & i10;
        Object obj3 = objArr[i11];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return;
            }
            do {
                i11 = (i11 + 1) & i10;
                obj2 = objArr[i11];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return;
        }
        objArr[i11] = obj;
        int i12 = this.f31918b + 1;
        this.f31918b = i12;
        if (i12 >= this.f31919c) {
            T[] tArr = this.f31920d;
            int length = tArr.length;
            int i13 = length << 1;
            int i14 = i13 - 1;
            T[] tArr2 = (T[]) new Object[i13];
            while (true) {
                int i15 = i12 - 1;
                if (i12 == 0) {
                    this.f31917a = i14;
                    this.f31919c = (int) (i13 * 0.75f);
                    this.f31920d = tArr2;
                    return;
                }
                do {
                    length--;
                    t7 = tArr[length];
                } while (t7 == null);
                int hashCode2 = t7.hashCode() * (-1640531527);
                int i16 = (hashCode2 ^ (hashCode2 >>> 16)) & i14;
                if (tArr2[i16] == null) {
                    tArr2[i16] = tArr[length];
                    i12 = i15;
                }
                do {
                    i16 = (i16 + 1) & i14;
                } while (tArr2[i16] != null);
                tArr2[i16] = tArr[length];
                i12 = i15;
            }
        }
    }

    public final void b(int i10, int i11, Object[] objArr) {
        int i12;
        Object obj;
        this.f31918b--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                obj = objArr[i12];
                if (obj == null) {
                    objArr[i10] = null;
                    return;
                }
                int hashCode = obj.hashCode() * (-1640531527);
                int i14 = (hashCode ^ (hashCode >>> 16)) & i11;
                if (i10 <= i12) {
                    if (i10 < i14 && i14 <= i12) {
                        i13 = i12 + 1;
                    }
                } else {
                    if (i10 >= i14 && i14 > i12) {
                        break;
                    }
                    i13 = i12 + 1;
                }
            }
            objArr[i10] = obj;
            i10 = i12;
        }
    }
}
