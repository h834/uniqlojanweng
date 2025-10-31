package xd;

import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import xd.t;

/* compiled from: ImmutableSet.java */
/* loaded from: classes2.dex */
public abstract class x<E> extends r<E> implements Set<E> {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35528c = 0;

    /* renamed from: b, reason: collision with root package name */
    @RetainedWith
    public transient t<E> f35529b;

    public static int p(int i10) {
        int max = Math.max(i10, 2);
        boolean z10 = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z10 = false;
        }
        aj.t.n("collection too large", z10);
        return 1073741824;
    }

    public static <E> x<E> q(int i10, Object... objArr) {
        if (i10 != 0) {
            boolean z10 = false;
            if (i10 != 1) {
                int p10 = p(i10);
                Object[] objArr2 = new Object[p10];
                int i11 = p10 - 1;
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < i10; i14++) {
                    Object obj = objArr[i14];
                    if (obj != null) {
                        int hashCode = obj.hashCode();
                        int C = ac.g.C(hashCode);
                        while (true) {
                            int i15 = C & i11;
                            Object obj2 = objArr2[i15];
                            if (obj2 == null) {
                                objArr[i13] = obj;
                                objArr2[i15] = obj;
                                i12 += hashCode;
                                i13++;
                                break;
                            }
                            if (obj2.equals(obj)) {
                                break;
                            }
                            C++;
                        }
                    } else {
                        throw new NullPointerException(ag.x.f("at index ", i14));
                    }
                }
                Arrays.fill(objArr, i13, i10, (Object) null);
                if (i13 == 1) {
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    return new x0(obj3);
                }
                if (p(i13) < p10 / 2) {
                    return q(i13, objArr);
                }
                int length = objArr.length;
                if (i13 < (length >> 1) + (length >> 2)) {
                    z10 = true;
                }
                if (z10) {
                    objArr = Arrays.copyOf(objArr, i13);
                }
                return new p0(objArr, i12, objArr2, i11, i13);
            }
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new x0(obj4);
        }
        return p0.f35487r;
    }

    public static <E> x<E> r(Collection<? extends E> collection) {
        if ((collection instanceof x) && !(collection instanceof SortedSet)) {
            x<E> xVar = (x) collection;
            if (!xVar.m()) {
                return xVar;
            }
        }
        Object[] array = collection.toArray();
        return q(array.length, array);
    }

    public static x v(String str, String str2, String str3) {
        return q(3, str, str2, str3);
    }

    @Override // xd.r
    public t<E> a() {
        t<E> tVar = this.f35529b;
        if (tVar == null) {
            t<E> t7 = t();
            this.f35529b = t7;
            return t7;
        }
        return tVar;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof x) && (this instanceof p0)) {
            x xVar = (x) obj;
            xVar.getClass();
            if ((xVar instanceof p0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return w0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return w0.c(this);
    }

    @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public t<E> t() {
        Object[] array = toArray();
        t.b bVar = t.f35504b;
        return t.p(array.length, array);
    }
}
