package com.google.protobuf;

import java.util.Arrays;

/* compiled from: UnknownFieldSetLiteSchema.java */
/* loaded from: classes2.dex */
public final class j1 extends h1<i1, i1> {
    @Override // com.google.protobuf.h1
    public final void a(i1 i1Var, int i10, int i11) {
        i1Var.c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.protobuf.h1
    public final void b(i1 i1Var, int i10, long j10) {
        i1Var.c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.protobuf.h1
    public final void c(int i10, Object obj, Object obj2) {
        ((i1) obj).c((i10 << 3) | 3, (i1) obj2);
    }

    @Override // com.google.protobuf.h1
    public final void d(i1 i1Var, int i10, g gVar) {
        i1Var.c((i10 << 3) | 2, gVar);
    }

    @Override // com.google.protobuf.h1
    public final void e(i1 i1Var, int i10, long j10) {
        i1Var.c((i10 << 3) | 0, Long.valueOf(j10));
    }

    @Override // com.google.protobuf.h1
    public final i1 f(Object obj) {
        u uVar = (u) obj;
        i1 i1Var = uVar.unknownFields;
        if (i1Var == i1.f10416f) {
            i1 i1Var2 = new i1();
            uVar.unknownFields = i1Var2;
            return i1Var2;
        }
        return i1Var;
    }

    @Override // com.google.protobuf.h1
    public final i1 g(Object obj) {
        return ((u) obj).unknownFields;
    }

    @Override // com.google.protobuf.h1
    public final int h(i1 i1Var) {
        return i1Var.b();
    }

    @Override // com.google.protobuf.h1
    public final int i(i1 i1Var) {
        i1 i1Var2 = i1Var;
        int i10 = i1Var2.f10420d;
        if (i10 == -1) {
            int i11 = 0;
            for (int i12 = 0; i12 < i1Var2.f10417a; i12++) {
                int i13 = i1Var2.f10418b[i12] >>> 3;
                i11 += CodedOutputStream.f0(3, (g) i1Var2.f10419c[i12]) + CodedOutputStream.x0(2, i13) + (CodedOutputStream.w0(1) * 2);
            }
            i1Var2.f10420d = i11;
            return i11;
        }
        return i10;
    }

    @Override // com.google.protobuf.h1
    public final void j(Object obj) {
        i1 i1Var = ((u) obj).unknownFields;
        if (i1Var.f10421e) {
            i1Var.f10421e = false;
        }
    }

    @Override // com.google.protobuf.h1
    public final i1 k(Object obj, Object obj2) {
        i1 i1Var = (i1) obj;
        i1 i1Var2 = (i1) obj2;
        i1 i1Var3 = i1.f10416f;
        if (!i1Var3.equals(i1Var2)) {
            if (i1Var3.equals(i1Var)) {
                int i10 = i1Var.f10417a + i1Var2.f10417a;
                int[] copyOf = Arrays.copyOf(i1Var.f10418b, i10);
                System.arraycopy(i1Var2.f10418b, 0, copyOf, i1Var.f10417a, i1Var2.f10417a);
                Object[] copyOf2 = Arrays.copyOf(i1Var.f10419c, i10);
                System.arraycopy(i1Var2.f10419c, 0, copyOf2, i1Var.f10417a, i1Var2.f10417a);
                return new i1(i10, copyOf, copyOf2, true);
            }
            i1Var.getClass();
            if (!i1Var2.equals(i1Var3)) {
                if (i1Var.f10421e) {
                    int i11 = i1Var.f10417a + i1Var2.f10417a;
                    i1Var.a(i11);
                    System.arraycopy(i1Var2.f10418b, 0, i1Var.f10418b, i1Var.f10417a, i1Var2.f10417a);
                    System.arraycopy(i1Var2.f10419c, 0, i1Var.f10419c, i1Var.f10417a, i1Var2.f10417a);
                    i1Var.f10417a = i11;
                    return i1Var;
                }
                throw new UnsupportedOperationException();
            }
            return i1Var;
        }
        return i1Var;
    }

    @Override // com.google.protobuf.h1
    public final i1 m() {
        return new i1();
    }

    @Override // com.google.protobuf.h1
    public final void n(Object obj, i1 i1Var) {
        ((u) obj).unknownFields = i1Var;
    }

    @Override // com.google.protobuf.h1
    public final void o(Object obj, i1 i1Var) {
        ((u) obj).unknownFields = i1Var;
    }

    @Override // com.google.protobuf.h1
    public final i1 q(Object obj) {
        i1 i1Var = (i1) obj;
        if (i1Var.f10421e) {
            i1Var.f10421e = false;
        }
        return i1Var;
    }

    @Override // com.google.protobuf.h1
    public final void r(Object obj, j jVar) {
        i1 i1Var = (i1) obj;
        i1Var.getClass();
        jVar.getClass();
        if (q1.ASCENDING == q1.DESCENDING) {
            int i10 = i1Var.f10417a;
            while (true) {
                i10--;
                if (i10 >= 0) {
                    jVar.l(i1Var.f10418b[i10] >>> 3, i1Var.f10419c[i10]);
                } else {
                    return;
                }
            }
        } else {
            for (int i11 = 0; i11 < i1Var.f10417a; i11++) {
                jVar.l(i1Var.f10418b[i11] >>> 3, i1Var.f10419c[i11]);
            }
        }
    }

    @Override // com.google.protobuf.h1
    public final void s(Object obj, j jVar) {
        ((i1) obj).d(jVar);
    }

    @Override // com.google.protobuf.h1
    public final void p() {
    }
}
