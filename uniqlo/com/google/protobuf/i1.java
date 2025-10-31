package com.google.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Arrays;

/* compiled from: UnknownFieldSetLite.java */
/* loaded from: classes2.dex */
public final class i1 {

    /* renamed from: f, reason: collision with root package name */
    public static final i1 f10416f = new i1(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f10417a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f10418b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f10419c;

    /* renamed from: d, reason: collision with root package name */
    public int f10420d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10421e;

    public i1() {
        this(0, new int[8], new Object[8], true);
    }

    public final void a(int i10) {
        int[] iArr = this.f10418b;
        if (i10 > iArr.length) {
            int i11 = this.f10417a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f10418b = Arrays.copyOf(iArr, i10);
            this.f10419c = Arrays.copyOf(this.f10419c, i10);
        }
    }

    public final int b() {
        int z02;
        int i10 = this.f10420d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f10417a; i12++) {
            int i13 = this.f10418b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 != 1) {
                    if (i15 != 2) {
                        if (i15 != 3) {
                            if (i15 == 5) {
                                ((Integer) this.f10419c[i12]).intValue();
                                z02 = CodedOutputStream.i0(i14);
                            } else {
                                int i16 = InvalidProtocolBufferException.f10326c;
                                throw new IllegalStateException(new InvalidProtocolBufferException.InvalidWireTypeException());
                            }
                        } else {
                            i11 = ((i1) this.f10419c[i12]).b() + (CodedOutputStream.w0(i14) * 2) + i11;
                        }
                    } else {
                        z02 = CodedOutputStream.f0(i14, (g) this.f10419c[i12]);
                    }
                } else {
                    ((Long) this.f10419c[i12]).longValue();
                    z02 = CodedOutputStream.j0(i14);
                }
            } else {
                z02 = CodedOutputStream.z0(i14, ((Long) this.f10419c[i12]).longValue());
            }
            i11 = z02 + i11;
        }
        this.f10420d = i11;
        return i11;
    }

    public final void c(int i10, Object obj) {
        if (this.f10421e) {
            a(this.f10417a + 1);
            int[] iArr = this.f10418b;
            int i11 = this.f10417a;
            iArr[i11] = i10;
            this.f10419c[i11] = obj;
            this.f10417a = i11 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(j jVar) {
        if (this.f10417a == 0) {
            return;
        }
        jVar.getClass();
        q1 q1Var = q1.ASCENDING;
        for (int i10 = 0; i10 < this.f10417a; i10++) {
            int i11 = this.f10418b[i10];
            Object obj = this.f10419c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                jVar.e(i12, ((Integer) obj).intValue());
                            } else {
                                int i14 = InvalidProtocolBufferException.f10326c;
                                throw new RuntimeException(new InvalidProtocolBufferException.InvalidWireTypeException());
                            }
                        } else {
                            jVar.getClass();
                            q1 q1Var2 = q1.ASCENDING;
                            CodedOutputStream codedOutputStream = jVar.f10422a;
                            codedOutputStream.T0(i12, 3);
                            ((i1) obj).d(jVar);
                            codedOutputStream.T0(i12, 4);
                        }
                    } else {
                        jVar.b(i12, (g) obj);
                    }
                } else {
                    jVar.f(i12, ((Long) obj).longValue());
                }
            } else {
                jVar.j(i12, ((Long) obj).longValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        int i10 = this.f10417a;
        if (i10 == i1Var.f10417a) {
            int[] iArr = this.f10418b;
            int[] iArr2 = i1Var.f10418b;
            int i11 = 0;
            while (true) {
                if (i11 < i10) {
                    if (iArr[i11] != iArr2[i11]) {
                        z10 = false;
                        break;
                    }
                    i11++;
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                Object[] objArr = this.f10419c;
                Object[] objArr2 = i1Var.f10419c;
                int i12 = this.f10417a;
                int i13 = 0;
                while (true) {
                    if (i13 < i12) {
                        if (!objArr[i13].equals(objArr2[i13])) {
                            z11 = false;
                            break;
                        }
                        i13++;
                    } else {
                        z11 = true;
                        break;
                    }
                }
                if (z11) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f10417a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f10418b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 + i13) * 31;
        Object[] objArr = this.f10419c;
        int i16 = this.f10417a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }

    public i1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f10420d = -1;
        this.f10417a = i10;
        this.f10418b = iArr;
        this.f10419c = objArr;
        this.f10421e = z10;
    }
}
