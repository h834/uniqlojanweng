package xd;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import xd.u;

/* compiled from: RegularImmutableMap.java */
/* loaded from: classes2.dex */
public final class o0<K, V> extends u<K, V> {

    /* renamed from: i, reason: collision with root package name */
    public static final o0 f35472i = new o0(null, new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    public final transient Object f35473d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f35474e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f35475f;

    /* compiled from: RegularImmutableMap.java */
    /* loaded from: classes2.dex */
    public static class a<K, V> extends x<Map.Entry<K, V>> {

        /* renamed from: d, reason: collision with root package name */
        public final transient u<K, V> f35476d;

        /* renamed from: e, reason: collision with root package name */
        public final transient Object[] f35477e;

        /* renamed from: f, reason: collision with root package name */
        public final transient int f35478f = 0;

        /* renamed from: i, reason: collision with root package name */
        public final transient int f35479i;

        /* compiled from: RegularImmutableMap.java */
        /* renamed from: xd.o0$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0516a extends t<Map.Entry<K, V>> {
            public C0516a() {
            }

            @Override // java.util.List
            public final Object get(int i10) {
                a aVar = a.this;
                aj.t.s(i10, aVar.f35479i);
                int i11 = i10 * 2;
                int i12 = aVar.f35478f;
                Object[] objArr = aVar.f35477e;
                Object obj = objArr[i12 + i11];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i11 + (i12 ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // xd.r
            public final boolean m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return a.this.f35479i;
            }
        }

        public a(u uVar, Object[] objArr, int i10) {
            this.f35476d = uVar;
            this.f35477e = objArr;
            this.f35479i = i10;
        }

        @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || !value.equals(this.f35476d.get(key))) {
                return false;
            }
            return true;
        }

        @Override // xd.r
        public final int h(int i10, Object[] objArr) {
            return a().h(i10, objArr);
        }

        @Override // xd.r
        public final boolean m() {
            return true;
        }

        @Override // xd.x, xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: n */
        public final z0<Map.Entry<K, V>> iterator() {
            return a().listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f35479i;
        }

        @Override // xd.x
        public final t<Map.Entry<K, V>> t() {
            return new C0516a();
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* loaded from: classes2.dex */
    public static final class b<K> extends x<K> {

        /* renamed from: d, reason: collision with root package name */
        public final transient u<K, ?> f35481d;

        /* renamed from: e, reason: collision with root package name */
        public final transient t<K> f35482e;

        public b(u uVar, c cVar) {
            this.f35481d = uVar;
            this.f35482e = cVar;
        }

        @Override // xd.x, xd.r
        public final t<K> a() {
            return this.f35482e;
        }

        @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (this.f35481d.get(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // xd.r
        public final int h(int i10, Object[] objArr) {
            return this.f35482e.h(i10, objArr);
        }

        @Override // xd.r
        public final boolean m() {
            return true;
        }

        @Override // xd.x, xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: n */
        public final z0<K> iterator() {
            return this.f35482e.listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f35481d.size();
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* loaded from: classes2.dex */
    public static final class c extends t<Object> {

        /* renamed from: c, reason: collision with root package name */
        public final transient Object[] f35483c;

        /* renamed from: d, reason: collision with root package name */
        public final transient int f35484d;

        /* renamed from: e, reason: collision with root package name */
        public final transient int f35485e;

        public c(Object[] objArr, int i10, int i11) {
            this.f35483c = objArr;
            this.f35484d = i10;
            this.f35485e = i11;
        }

        @Override // java.util.List
        public final Object get(int i10) {
            aj.t.s(i10, this.f35485e);
            Object obj = this.f35483c[(i10 * 2) + this.f35484d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // xd.r
        public final boolean m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f35485e;
        }
    }

    public o0(Object obj, Object[] objArr, int i10) {
        this.f35473d = obj;
        this.f35474e = objArr;
        this.f35475f = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0185  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <K, V> o0<K, V> l(int i10, Object[] objArr, u.a<K, V> aVar) {
        short[] sArr;
        char c10;
        char c11;
        byte[] bArr;
        boolean z10;
        int i11 = i10;
        Object[] objArr2 = objArr;
        if (i11 == 0) {
            return f35472i;
        }
        int i12 = 1;
        Object obj = null;
        if (i11 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            return new o0<>(null, objArr2, 1);
        }
        aj.t.z(i11, objArr2.length >> 1);
        int p10 = x.p(i10);
        if (i11 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
        } else {
            int i13 = p10 - 1;
            char c12 = 65535;
            if (p10 <= 128) {
                bArr = new byte[p10];
                Arrays.fill(bArr, (byte) -1);
                int i14 = 0;
                int i15 = 0;
                while (i14 < i11) {
                    int i16 = (i14 * 2) + 0;
                    int i17 = (i15 * 2) + 0;
                    Object obj2 = objArr2[i16];
                    Objects.requireNonNull(obj2);
                    Object obj3 = objArr2[i16 ^ i12];
                    Objects.requireNonNull(obj3);
                    int C = ac.g.C(obj2.hashCode());
                    while (true) {
                        int i18 = C & i13;
                        int i19 = bArr[i18] & 255;
                        if (i19 == 255) {
                            bArr[i18] = (byte) i17;
                            if (i15 < i14) {
                                objArr2[i17] = obj2;
                                objArr2[i17 ^ 1] = obj3;
                            }
                            i15++;
                        } else {
                            if (obj2.equals(objArr2[i19])) {
                                int i20 = i19 ^ 1;
                                Object obj4 = objArr2[i20];
                                Objects.requireNonNull(obj4);
                                u.a.C0517a c0517a = new u.a.C0517a(obj2, obj3, obj4);
                                objArr2[i20] = obj3;
                                obj = c0517a;
                                break;
                            }
                            C = i18 + 1;
                        }
                    }
                    i14++;
                    i12 = 1;
                }
                if (i15 != i11) {
                    sArr = new Object[]{bArr, Integer.valueOf(i15), obj};
                    obj = sArr;
                }
                obj = bArr;
            } else {
                if (p10 <= 32768) {
                    sArr = new short[p10];
                    Arrays.fill(sArr, (short) -1);
                    int i21 = 0;
                    for (int i22 = 0; i22 < i11; i22++) {
                        int i23 = (i22 * 2) + 0;
                        int i24 = (i21 * 2) + 0;
                        Object obj5 = objArr2[i23];
                        Objects.requireNonNull(obj5);
                        Object obj6 = objArr2[i23 ^ 1];
                        Objects.requireNonNull(obj6);
                        int C2 = ac.g.C(obj5.hashCode());
                        while (true) {
                            int i25 = C2 & i13;
                            int i26 = sArr[i25] & 65535;
                            if (i26 == 65535) {
                                sArr[i25] = (short) i24;
                                if (i21 < i22) {
                                    objArr2[i24] = obj5;
                                    objArr2[i24 ^ 1] = obj6;
                                }
                                i21++;
                            } else {
                                if (obj5.equals(objArr2[i26])) {
                                    int i27 = i26 ^ 1;
                                    Object obj7 = objArr2[i27];
                                    Objects.requireNonNull(obj7);
                                    obj = new u.a.C0517a(obj5, obj6, obj7);
                                    objArr2[i27] = obj6;
                                    break;
                                }
                                C2 = i25 + 1;
                            }
                        }
                    }
                    if (i21 != i11) {
                        bArr = new Object[]{sArr, Integer.valueOf(i21), obj};
                        obj = bArr;
                    }
                } else {
                    sArr = new int[p10];
                    Arrays.fill((int[]) sArr, -1);
                    int i28 = 0;
                    int i29 = 0;
                    while (i28 < i11) {
                        int i30 = (i28 * 2) + 0;
                        int i31 = (i29 * 2) + 0;
                        Object obj8 = objArr2[i30];
                        Objects.requireNonNull(obj8);
                        Object obj9 = objArr2[i30 ^ 1];
                        Objects.requireNonNull(obj9);
                        int C3 = ac.g.C(obj8.hashCode());
                        while (true) {
                            int i32 = C3 & i13;
                            ?? r15 = sArr[i32];
                            if (r15 == c12) {
                                sArr[i32] = i31;
                                if (i29 < i28) {
                                    objArr2[i31] = obj8;
                                    objArr2[i31 ^ 1] = obj9;
                                }
                                i29++;
                            } else {
                                if (obj8.equals(objArr2[r15])) {
                                    int i33 = r15 ^ 1;
                                    Object obj10 = objArr2[i33];
                                    Objects.requireNonNull(obj10);
                                    obj = new u.a.C0517a(obj8, obj9, obj10);
                                    objArr2[i33] = obj9;
                                    break;
                                }
                                C3 = i32 + 1;
                                c12 = 65535;
                            }
                        }
                        i28++;
                        c12 = 65535;
                    }
                    if (i29 != i11) {
                        Integer valueOf = Integer.valueOf(i29);
                        c10 = 1;
                        c11 = 2;
                        obj = new Object[]{sArr, valueOf, obj};
                        z10 = obj instanceof Object[];
                        Object obj11 = obj;
                        if (z10) {
                            Object[] objArr3 = (Object[]) obj;
                            u.a.C0517a c0517a2 = (u.a.C0517a) objArr3[c11];
                            if (aVar != null) {
                                aVar.f35516c = c0517a2;
                                Object obj12 = objArr3[0];
                                int intValue = ((Integer) objArr3[c10]).intValue();
                                objArr2 = Arrays.copyOf(objArr2, intValue * 2);
                                obj11 = obj12;
                                i11 = intValue;
                            } else {
                                throw c0517a2.a();
                            }
                        }
                        return new o0<>(obj11, objArr2, i11);
                    }
                }
                obj = sArr;
            }
        }
        c11 = 2;
        c10 = 1;
        z10 = obj instanceof Object[];
        Object obj112 = obj;
        if (z10) {
        }
        return new o0<>(obj112, objArr2, i11);
    }

    @Override // xd.u
    public final a e() {
        return new a(this, this.f35474e, this.f35475f);
    }

    @Override // xd.u
    public final b f() {
        return new b(this, new c(this.f35474e, 0, this.f35475f));
    }

    @Override // xd.u
    public final c g() {
        return new c(this.f35474e, 1, this.f35475f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009e A[RETURN] */
    @Override // xd.u, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V get(Object obj) {
        V v4;
        if (obj != null) {
            Object[] objArr = this.f35474e;
            if (this.f35475f == 1) {
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                if (obj2.equals(obj)) {
                    v4 = (V) objArr[1];
                    Objects.requireNonNull(v4);
                }
            } else {
                Object obj3 = this.f35473d;
                if (obj3 != null) {
                    if (obj3 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj3;
                        int length = bArr.length - 1;
                        int C = ac.g.C(obj.hashCode());
                        while (true) {
                            int i10 = C & length;
                            int i11 = bArr[i10] & 255;
                            if (i11 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i11])) {
                                v4 = (V) objArr[i11 ^ 1];
                                break;
                            }
                            C = i10 + 1;
                        }
                    } else if (obj3 instanceof short[]) {
                        short[] sArr = (short[]) obj3;
                        int length2 = sArr.length - 1;
                        int C2 = ac.g.C(obj.hashCode());
                        while (true) {
                            int i12 = C2 & length2;
                            int i13 = sArr[i12] & 65535;
                            if (i13 == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[i13])) {
                                v4 = (V) objArr[i13 ^ 1];
                                break;
                            }
                            C2 = i12 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj3;
                        int length3 = iArr.length - 1;
                        int C3 = ac.g.C(obj.hashCode());
                        while (true) {
                            int i14 = C3 & length3;
                            int i15 = iArr[i14];
                            if (i15 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i15])) {
                                v4 = (V) objArr[i15 ^ 1];
                                break;
                            }
                            C3 = i14 + 1;
                        }
                    }
                }
            }
            if (v4 != null) {
                return null;
            }
            return v4;
        }
        v4 = null;
        if (v4 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f35475f;
    }

    @Override // xd.u
    public final void j() {
    }
}
