package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* compiled from: UnknownFieldSetLiteSchema.java */
/* loaded from: classes.dex */
public final class k1 extends i1<j1, j1> {
    @Override // androidx.datastore.preferences.protobuf.i1
    public final void a(j1 j1Var, int i10, int i11) {
        j1Var.b((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void b(j1 j1Var, int i10, long j10) {
        j1Var.b((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void c(int i10, Object obj, Object obj2) {
        ((j1) obj).b((i10 << 3) | 3, (j1) obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void d(j1 j1Var, int i10, h hVar) {
        j1Var.b((i10 << 3) | 2, hVar);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void e(j1 j1Var, int i10, long j10) {
        j1Var.b((i10 << 3) | 0, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final j1 f(Object obj) {
        w wVar = (w) obj;
        j1 j1Var = wVar.unknownFields;
        if (j1Var == j1.f3168f) {
            j1 j1Var2 = new j1();
            wVar.unknownFields = j1Var2;
            return j1Var2;
        }
        return j1Var;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final j1 g(Object obj) {
        return ((w) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final int h(j1 j1Var) {
        return j1Var.a();
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final int i(j1 j1Var) {
        j1 j1Var2 = j1Var;
        int i10 = j1Var2.f3172d;
        if (i10 == -1) {
            int i11 = 0;
            for (int i12 = 0; i12 < j1Var2.f3169a; i12++) {
                int i13 = j1Var2.f3170b[i12] >>> 3;
                i11 += CodedOutputStream.f0(3, (h) j1Var2.f3171c[i12]) + CodedOutputStream.x0(2, i13) + (CodedOutputStream.w0(1) * 2);
            }
            j1Var2.f3172d = i11;
            return i11;
        }
        return i10;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void j(Object obj) {
        ((w) obj).unknownFields.f3173e = false;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final j1 k(Object obj, Object obj2) {
        j1 j1Var = (j1) obj;
        j1 j1Var2 = (j1) obj2;
        if (!j1Var2.equals(j1.f3168f)) {
            int i10 = j1Var.f3169a + j1Var2.f3169a;
            int[] copyOf = Arrays.copyOf(j1Var.f3170b, i10);
            System.arraycopy(j1Var2.f3170b, 0, copyOf, j1Var.f3169a, j1Var2.f3169a);
            Object[] copyOf2 = Arrays.copyOf(j1Var.f3171c, i10);
            System.arraycopy(j1Var2.f3171c, 0, copyOf2, j1Var.f3169a, j1Var2.f3169a);
            return new j1(i10, copyOf, copyOf2, true);
        }
        return j1Var;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final j1 m() {
        return new j1();
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void n(Object obj, j1 j1Var) {
        ((w) obj).unknownFields = j1Var;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void o(Object obj, j1 j1Var) {
        ((w) obj).unknownFields = j1Var;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final j1 q(Object obj) {
        j1 j1Var = (j1) obj;
        j1Var.f3173e = false;
        return j1Var;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void r(Object obj, k kVar) {
        j1 j1Var = (j1) obj;
        j1Var.getClass();
        kVar.getClass();
        if (r1.ASCENDING == r1.DESCENDING) {
            int i10 = j1Var.f3169a;
            while (true) {
                i10--;
                if (i10 >= 0) {
                    kVar.l(j1Var.f3170b[i10] >>> 3, j1Var.f3171c[i10]);
                } else {
                    return;
                }
            }
        } else {
            for (int i11 = 0; i11 < j1Var.f3169a; i11++) {
                kVar.l(j1Var.f3170b[i11] >>> 3, j1Var.f3171c[i11]);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void s(Object obj, k kVar) {
        ((j1) obj).c(kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    public final void p() {
    }
}
