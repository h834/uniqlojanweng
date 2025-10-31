package ae;

import ac.g;
import aj.t;
import androidx.datastore.preferences.protobuf.m;
import com.google.android.gms.common.api.a;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Ints.java */
/* loaded from: classes2.dex */
public final class a extends m {

    /* compiled from: Ints.java */
    /* renamed from: ae.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0001a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f471a;

        /* renamed from: b, reason: collision with root package name */
        public final int f472b;

        /* renamed from: c, reason: collision with root package name */
        public final int f473c;

        public C0001a(int i10, int i11, int[] iArr) {
            this.f471a = iArr;
            this.f472b = i10;
            this.f473c = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (obj instanceof Integer) {
                int intValue = ((Integer) obj).intValue();
                int i10 = this.f472b;
                while (true) {
                    if (i10 < this.f473c) {
                        if (this.f471a[i10] == intValue) {
                            break;
                        }
                        i10++;
                    } else {
                        i10 = -1;
                        break;
                    }
                }
                if (i10 != -1) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof C0001a) {
                C0001a c0001a = (C0001a) obj;
                int i10 = this.f473c;
                int i11 = this.f472b;
                int i12 = i10 - i11;
                if (c0001a.f473c - c0001a.f472b != i12) {
                    return false;
                }
                for (int i13 = 0; i13 < i12; i13++) {
                    if (this.f471a[i11 + i13] != c0001a.f471a[c0001a.f472b + i13]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            int i11 = this.f473c;
            int i12 = this.f472b;
            t.s(i10, i11 - i12);
            return Integer.valueOf(this.f471a[i12 + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            int i10 = 1;
            for (int i11 = this.f472b; i11 < this.f473c; i11++) {
                i10 = (i10 * 31) + this.f471a[i11];
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (obj instanceof Integer) {
                int intValue = ((Integer) obj).intValue();
                int i10 = this.f472b;
                int i11 = i10;
                while (true) {
                    if (i11 < this.f473c) {
                        if (this.f471a[i11] == intValue) {
                            break;
                        }
                        i11++;
                    } else {
                        i11 = -1;
                        break;
                    }
                }
                if (i11 >= 0) {
                    return i11 - i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            int i10;
            if (obj instanceof Integer) {
                int intValue = ((Integer) obj).intValue();
                int i11 = this.f473c - 1;
                while (true) {
                    i10 = this.f472b;
                    if (i11 >= i10) {
                        if (this.f471a[i11] == intValue) {
                            break;
                        }
                        i11--;
                    } else {
                        i11 = -1;
                        break;
                    }
                }
                if (i11 >= 0) {
                    return i11 - i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i10, Object obj) {
            Integer num = (Integer) obj;
            int i11 = this.f473c;
            int i12 = this.f472b;
            t.s(i10, i11 - i12);
            int i13 = i12 + i10;
            int[] iArr = this.f471a;
            int i14 = iArr[i13];
            num.getClass();
            iArr[i13] = num.intValue();
            return Integer.valueOf(i14);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f473c - this.f472b;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<Integer> subList(int i10, int i11) {
            int i12 = this.f473c;
            int i13 = this.f472b;
            t.A(i10, i11, i12 - i13);
            if (i10 == i11) {
                return Collections.emptyList();
            }
            return new C0001a(i10 + i13, i13 + i11, this.f471a);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            int i10 = this.f473c;
            int i11 = this.f472b;
            StringBuilder sb2 = new StringBuilder((i10 - i11) * 5);
            sb2.append('[');
            int[] iArr = this.f471a;
            sb2.append(iArr[i11]);
            while (true) {
                i11++;
                if (i11 < i10) {
                    sb2.append(", ");
                    sb2.append(iArr[i11]);
                } else {
                    sb2.append(']');
                    return sb2.toString();
                }
            }
        }
    }

    public static int a(long j10) {
        boolean z10;
        int i10 = (int) j10;
        if (i10 == j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        t.m("Out of range: %s", j10, z10);
        return i10;
    }

    public static int b(int i10, int i11) {
        boolean z10;
        if (i11 <= 1073741823) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return Math.min(Math.max(i10, i11), 1073741823);
        }
        throw new IllegalArgumentException(g.u("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i11), 1073741823));
    }

    public static int c(long j10) {
        if (j10 > 2147483647L) {
            return a.e.API_PRIORITY_OTHER;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    public static int[] d(Collection<? extends Number> collection) {
        if (collection instanceof C0001a) {
            C0001a c0001a = (C0001a) collection;
            return Arrays.copyOfRange(c0001a.f471a, c0001a.f472b, c0001a.f473c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            iArr[i10] = ((Number) obj).intValue();
        }
        return iArr;
    }
}
