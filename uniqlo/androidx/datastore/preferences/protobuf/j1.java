package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.util.Arrays;

/* compiled from: UnknownFieldSetLite.java */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: f, reason: collision with root package name */
    public static final j1 f3168f = new j1(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f3169a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f3170b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f3171c;

    /* renamed from: d, reason: collision with root package name */
    public int f3172d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3173e;

    public j1() {
        this(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int z02;
        int i10 = this.f3172d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f3169a; i12++) {
            int i13 = this.f3170b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 != 1) {
                    if (i15 != 2) {
                        if (i15 != 3) {
                            if (i15 == 5) {
                                ((Integer) this.f3171c[i12]).intValue();
                                z02 = CodedOutputStream.i0(i14);
                            } else {
                                int i16 = InvalidProtocolBufferException.f3077a;
                                throw new IllegalStateException(new InvalidProtocolBufferException.InvalidWireTypeException());
                            }
                        } else {
                            i11 = ((j1) this.f3171c[i12]).a() + (CodedOutputStream.w0(i14) * 2) + i11;
                        }
                    } else {
                        z02 = CodedOutputStream.f0(i14, (h) this.f3171c[i12]);
                    }
                } else {
                    ((Long) this.f3171c[i12]).longValue();
                    z02 = CodedOutputStream.j0(i14);
                }
            } else {
                z02 = CodedOutputStream.z0(i14, ((Long) this.f3171c[i12]).longValue());
            }
            i11 = z02 + i11;
        }
        this.f3172d = i11;
        return i11;
    }

    public final void b(int i10, Object obj) {
        int i11;
        if (this.f3173e) {
            int i12 = this.f3169a;
            int[] iArr = this.f3170b;
            if (i12 == iArr.length) {
                if (i12 < 4) {
                    i11 = 8;
                } else {
                    i11 = i12 >> 1;
                }
                int i13 = i12 + i11;
                this.f3170b = Arrays.copyOf(iArr, i13);
                this.f3171c = Arrays.copyOf(this.f3171c, i13);
            }
            int[] iArr2 = this.f3170b;
            int i14 = this.f3169a;
            iArr2[i14] = i10;
            this.f3171c[i14] = obj;
            this.f3169a = i14 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void c(k kVar) {
        if (this.f3169a == 0) {
            return;
        }
        kVar.getClass();
        r1 r1Var = r1.ASCENDING;
        for (int i10 = 0; i10 < this.f3169a; i10++) {
            int i11 = this.f3170b[i10];
            Object obj = this.f3171c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                kVar.e(i12, ((Integer) obj).intValue());
                            } else {
                                int i14 = InvalidProtocolBufferException.f3077a;
                                throw new RuntimeException(new InvalidProtocolBufferException.InvalidWireTypeException());
                            }
                        } else {
                            kVar.getClass();
                            r1 r1Var2 = r1.ASCENDING;
                            CodedOutputStream codedOutputStream = kVar.f3174a;
                            codedOutputStream.T0(i12, 3);
                            ((j1) obj).c(kVar);
                            codedOutputStream.T0(i12, 4);
                        }
                    } else {
                        kVar.b(i12, (h) obj);
                    }
                } else {
                    kVar.f(i12, ((Long) obj).longValue());
                }
            } else {
                kVar.j(i12, ((Long) obj).longValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        int i10 = this.f3169a;
        if (i10 == j1Var.f3169a) {
            int[] iArr = this.f3170b;
            int[] iArr2 = j1Var.f3170b;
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
                Object[] objArr = this.f3171c;
                Object[] objArr2 = j1Var.f3171c;
                int i12 = this.f3169a;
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
        int i10 = this.f3169a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f3170b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 + i13) * 31;
        Object[] objArr = this.f3171c;
        int i16 = this.f3169a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }

    public j1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f3172d = -1;
        this.f3169a = i10;
        this.f3170b = iArr;
        this.f3171c = objArr;
        this.f3173e = z10;
    }
}
