package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.CodedOutputStream;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.g1;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.h0;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: MessageSchema.java */
/* loaded from: classes.dex */
public final class r0<T> implements d1<T> {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f3200r = new int[0];

    /* renamed from: s, reason: collision with root package name */
    public static final Unsafe f3201s = m1.o();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3202a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f3203b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3204c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3205d;

    /* renamed from: e, reason: collision with root package name */
    public final o0 f3206e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3207f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3208g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3209i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f3210j;

    /* renamed from: k, reason: collision with root package name */
    public final int f3211k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3212l;

    /* renamed from: m, reason: collision with root package name */
    public final t0 f3213m;

    /* renamed from: n, reason: collision with root package name */
    public final e0 f3214n;

    /* renamed from: o, reason: collision with root package name */
    public final i1<?, ?> f3215o;

    /* renamed from: p, reason: collision with root package name */
    public final p<?> f3216p;

    /* renamed from: q, reason: collision with root package name */
    public final j0 f3217q;

    public r0(int[] iArr, Object[] objArr, int i10, int i11, o0 o0Var, boolean z10, int[] iArr2, int i12, int i13, t0 t0Var, e0 e0Var, i1 i1Var, p pVar, j0 j0Var) {
        boolean z11;
        this.f3202a = iArr;
        this.f3203b = objArr;
        this.f3204c = i10;
        this.f3205d = i11;
        this.f3208g = o0Var instanceof w;
        this.h = z10;
        if (pVar != null && pVar.e(o0Var)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f3207f = z11;
        this.f3209i = false;
        this.f3210j = iArr2;
        this.f3211k = i12;
        this.f3212l = i13;
        this.f3213m = t0Var;
        this.f3214n = e0Var;
        this.f3215o = i1Var;
        this.f3216p = pVar;
        this.f3206e = o0Var;
        this.f3217q = j0Var;
    }

    public static Field F(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder o10 = a0.f.o("Field ", str, " for ");
            o10.append(cls.getName());
            o10.append(" not found. Known fields are ");
            o10.append(Arrays.toString(declaredFields));
            throw new RuntimeException(o10.toString());
        }
    }

    public static void L(int i10, Object obj, k kVar) {
        if (obj instanceof String) {
            kVar.f3174a.R0(i10, (String) obj);
        } else {
            kVar.b(i10, (h) obj);
        }
    }

    public static List r(long j10, Object obj) {
        return (List) m1.n(j10, obj);
    }

    public static r0 v(m0 m0Var, t0 t0Var, e0 e0Var, i1 i1Var, p pVar, j0 j0Var) {
        if (m0Var instanceof b1) {
            return w((b1) m0Var, t0Var, e0Var, i1Var, pVar, j0Var);
        }
        y0 y0Var = y0.PROTO2;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> r0<T> w(b1 b1Var, t0 t0Var, e0 e0Var, i1<?, ?> i1Var, p<?> pVar, j0 j0Var) {
        int i10;
        int charAt;
        int charAt2;
        int i11;
        int charAt3;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        char charAt4;
        int i16;
        char charAt5;
        int i17;
        char charAt6;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        char charAt9;
        int i21;
        char charAt10;
        int i22;
        char charAt11;
        int i23;
        int i24;
        int i25;
        int i26;
        int[] iArr2;
        int i27;
        int i28;
        int i29;
        int i30;
        int objectFieldOffset;
        int i31;
        int i32;
        int i33;
        Field F;
        char charAt12;
        int i34;
        int i35;
        Object obj;
        Field F2;
        Object obj2;
        Field F3;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        char charAt17;
        int i40 = 0;
        boolean z10 = b1Var.c() == y0.PROTO3;
        String e10 = b1Var.e();
        int length = e10.length();
        int charAt18 = e10.charAt(0);
        if (charAt18 >= 55296) {
            int i41 = charAt18 & 8191;
            int i42 = 1;
            int i43 = 13;
            while (true) {
                i10 = i42 + 1;
                charAt17 = e10.charAt(i42);
                if (charAt17 < 55296) {
                    break;
                }
                i41 |= (charAt17 & 8191) << i43;
                i43 += 13;
                i42 = i10;
            }
            charAt18 = i41 | (charAt17 << i43);
        } else {
            i10 = 1;
        }
        int i44 = i10 + 1;
        int charAt19 = e10.charAt(i10);
        if (charAt19 >= 55296) {
            int i45 = charAt19 & 8191;
            int i46 = 13;
            while (true) {
                i39 = i44 + 1;
                charAt16 = e10.charAt(i44);
                if (charAt16 < 55296) {
                    break;
                }
                i45 |= (charAt16 & 8191) << i46;
                i46 += 13;
                i44 = i39;
            }
            charAt19 = i45 | (charAt16 << i46);
            i44 = i39;
        }
        if (charAt19 == 0) {
            charAt = 0;
            charAt2 = 0;
            i12 = 0;
            charAt3 = 0;
            i11 = i44;
            iArr = f3200r;
            i14 = 0;
            i13 = 0;
        } else {
            int i47 = i44 + 1;
            int charAt20 = e10.charAt(i44);
            if (charAt20 >= 55296) {
                int i48 = charAt20 & 8191;
                int i49 = 13;
                while (true) {
                    i22 = i47 + 1;
                    charAt11 = e10.charAt(i47);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i48 |= (charAt11 & 8191) << i49;
                    i49 += 13;
                    i47 = i22;
                }
                charAt20 = i48 | (charAt11 << i49);
                i47 = i22;
            }
            int i50 = i47 + 1;
            int charAt21 = e10.charAt(i47);
            if (charAt21 >= 55296) {
                int i51 = charAt21 & 8191;
                int i52 = 13;
                while (true) {
                    i21 = i50 + 1;
                    charAt10 = e10.charAt(i50);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i51 |= (charAt10 & 8191) << i52;
                    i52 += 13;
                    i50 = i21;
                }
                charAt21 = i51 | (charAt10 << i52);
                i50 = i21;
            }
            int i53 = i50 + 1;
            int charAt22 = e10.charAt(i50);
            if (charAt22 >= 55296) {
                int i54 = charAt22 & 8191;
                int i55 = 13;
                while (true) {
                    i20 = i53 + 1;
                    charAt9 = e10.charAt(i53);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i54 |= (charAt9 & 8191) << i55;
                    i55 += 13;
                    i53 = i20;
                }
                charAt22 = i54 | (charAt9 << i55);
                i53 = i20;
            }
            int i56 = i53 + 1;
            int charAt23 = e10.charAt(i53);
            if (charAt23 >= 55296) {
                int i57 = charAt23 & 8191;
                int i58 = 13;
                while (true) {
                    i19 = i56 + 1;
                    charAt8 = e10.charAt(i56);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i57 |= (charAt8 & 8191) << i58;
                    i58 += 13;
                    i56 = i19;
                }
                charAt23 = i57 | (charAt8 << i58);
                i56 = i19;
            }
            int i59 = i56 + 1;
            charAt = e10.charAt(i56);
            if (charAt >= 55296) {
                int i60 = charAt & 8191;
                int i61 = 13;
                while (true) {
                    i18 = i59 + 1;
                    charAt7 = e10.charAt(i59);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i60 |= (charAt7 & 8191) << i61;
                    i61 += 13;
                    i59 = i18;
                }
                charAt = i60 | (charAt7 << i61);
                i59 = i18;
            }
            int i62 = i59 + 1;
            charAt2 = e10.charAt(i59);
            if (charAt2 >= 55296) {
                int i63 = charAt2 & 8191;
                int i64 = 13;
                while (true) {
                    i17 = i62 + 1;
                    charAt6 = e10.charAt(i62);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i63 |= (charAt6 & 8191) << i64;
                    i64 += 13;
                    i62 = i17;
                }
                charAt2 = i63 | (charAt6 << i64);
                i62 = i17;
            }
            int i65 = i62 + 1;
            int charAt24 = e10.charAt(i62);
            if (charAt24 >= 55296) {
                int i66 = charAt24 & 8191;
                int i67 = 13;
                while (true) {
                    i16 = i65 + 1;
                    charAt5 = e10.charAt(i65);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i66 |= (charAt5 & 8191) << i67;
                    i67 += 13;
                    i65 = i16;
                }
                charAt24 = i66 | (charAt5 << i67);
                i65 = i16;
            }
            i11 = i65 + 1;
            charAt3 = e10.charAt(i65);
            if (charAt3 >= 55296) {
                int i68 = charAt3 & 8191;
                int i69 = i11;
                int i70 = 13;
                while (true) {
                    i15 = i69 + 1;
                    charAt4 = e10.charAt(i69);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i68 |= (charAt4 & 8191) << i70;
                    i70 += 13;
                    i69 = i15;
                }
                charAt3 = i68 | (charAt4 << i70);
                i11 = i15;
            }
            int[] iArr3 = new int[charAt3 + charAt2 + charAt24];
            i12 = (charAt20 * 2) + charAt21;
            i13 = charAt23;
            iArr = iArr3;
            i40 = charAt20;
            i14 = charAt22;
        }
        Object[] d5 = b1Var.d();
        Class<?> cls = b1Var.b().getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr = new Object[charAt * 2];
        int i71 = charAt2 + charAt3;
        int i72 = i71;
        int i73 = charAt3;
        int i74 = i11;
        int i75 = 0;
        int i76 = 0;
        while (i74 < length) {
            int i77 = i74 + 1;
            int charAt25 = e10.charAt(i74);
            int i78 = length;
            if (charAt25 >= 55296) {
                int i79 = charAt25 & 8191;
                int i80 = i77;
                int i81 = 13;
                while (true) {
                    i38 = i80 + 1;
                    charAt15 = e10.charAt(i80);
                    i23 = i71;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i79 |= (charAt15 & 8191) << i81;
                    i81 += 13;
                    i80 = i38;
                    i71 = i23;
                }
                charAt25 = i79 | (charAt15 << i81);
                i24 = i38;
            } else {
                i23 = i71;
                i24 = i77;
            }
            int i82 = i24 + 1;
            int charAt26 = e10.charAt(i24);
            if (charAt26 >= 55296) {
                int i83 = charAt26 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i37 = i84 + 1;
                    charAt14 = e10.charAt(i84);
                    i25 = charAt3;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i83 |= (charAt14 & 8191) << i85;
                    i85 += 13;
                    i84 = i37;
                    charAt3 = i25;
                }
                charAt26 = i83 | (charAt14 << i85);
                i26 = i37;
            } else {
                i25 = charAt3;
                i26 = i82;
            }
            int i86 = charAt26 & 255;
            boolean z11 = z10;
            if ((charAt26 & 1024) != 0) {
                iArr[i76] = i75;
                i76++;
            }
            int i87 = i13;
            Unsafe unsafe = f3201s;
            if (i86 >= 51) {
                int i88 = i26 + 1;
                int charAt27 = e10.charAt(i26);
                char c10 = 55296;
                if (charAt27 >= 55296) {
                    int i89 = 13;
                    int i90 = charAt27 & 8191;
                    int i91 = i88;
                    while (true) {
                        i36 = i91 + 1;
                        charAt13 = e10.charAt(i91);
                        if (charAt13 < c10) {
                            break;
                        }
                        i90 |= (charAt13 & 8191) << i89;
                        i89 += 13;
                        i91 = i36;
                        c10 = 55296;
                    }
                    charAt27 = i90 | (charAt13 << i89);
                    i34 = i36;
                } else {
                    i34 = i88;
                }
                int i92 = i34;
                int i93 = i86 - 51;
                i28 = i14;
                if (i93 == 9 || i93 == 17) {
                    i35 = i12 + 1;
                    objArr[((i75 / 3) * 2) + 1] = d5[i12];
                } else {
                    if (i93 == 12 && (charAt18 & 1) == 1) {
                        i35 = i12 + 1;
                        objArr[((i75 / 3) * 2) + 1] = d5[i12];
                    }
                    int i94 = charAt27 * 2;
                    obj = d5[i94];
                    if (!(obj instanceof Field)) {
                        F2 = (Field) obj;
                    } else {
                        F2 = F(cls, (String) obj);
                        d5[i94] = F2;
                    }
                    iArr2 = iArr4;
                    i27 = i40;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(F2);
                    int i95 = i94 + 1;
                    obj2 = d5[i95];
                    if (!(obj2 instanceof Field)) {
                        F3 = (Field) obj2;
                    } else {
                        F3 = F(cls, (String) obj2);
                        d5[i95] = F3;
                    }
                    i32 = (int) unsafe.objectFieldOffset(F3);
                    i30 = i12;
                    i31 = i92;
                    i33 = 0;
                }
                i12 = i35;
                int i942 = charAt27 * 2;
                obj = d5[i942];
                if (!(obj instanceof Field)) {
                }
                iArr2 = iArr4;
                i27 = i40;
                objectFieldOffset = (int) unsafe.objectFieldOffset(F2);
                int i952 = i942 + 1;
                obj2 = d5[i952];
                if (!(obj2 instanceof Field)) {
                }
                i32 = (int) unsafe.objectFieldOffset(F3);
                i30 = i12;
                i31 = i92;
                i33 = 0;
            } else {
                iArr2 = iArr4;
                i27 = i40;
                i28 = i14;
                int i96 = i12 + 1;
                Field F4 = F(cls, (String) d5[i12]);
                if (i86 == 9 || i86 == 17) {
                    i29 = 1;
                    objArr[((i75 / 3) * 2) + 1] = F4.getType();
                } else {
                    if (i86 == 27 || i86 == 49) {
                        i29 = 1;
                        i30 = i96 + 1;
                        objArr[((i75 / 3) * 2) + 1] = d5[i96];
                    } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                        i29 = 1;
                        if ((charAt18 & 1) == 1) {
                            i30 = i96 + 1;
                            objArr[((i75 / 3) * 2) + 1] = d5[i96];
                        }
                    } else {
                        if (i86 == 50) {
                            int i97 = i73 + 1;
                            iArr[i73] = i75;
                            int i98 = (i75 / 3) * 2;
                            int i99 = i96 + 1;
                            objArr[i98] = d5[i96];
                            if ((charAt26 & 2048) != 0) {
                                i96 = i99 + 1;
                                objArr[i98 + 1] = d5[i99];
                                i73 = i97;
                            } else {
                                i73 = i97;
                                i96 = i99;
                            }
                        }
                        i29 = 1;
                    }
                    objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                    if ((charAt18 & 1) == i29 || i86 > 17) {
                        i31 = i26;
                        i32 = 0;
                        i33 = 0;
                    } else {
                        int i100 = i26 + 1;
                        int charAt28 = e10.charAt(i26);
                        if (charAt28 >= 55296) {
                            int i101 = charAt28 & 8191;
                            int i102 = 13;
                            while (true) {
                                i31 = i100 + 1;
                                charAt12 = e10.charAt(i100);
                                if (charAt12 < 55296) {
                                    break;
                                }
                                i101 |= (charAt12 & 8191) << i102;
                                i102 += 13;
                                i100 = i31;
                            }
                            charAt28 = i101 | (charAt12 << i102);
                        } else {
                            i31 = i100;
                        }
                        int i103 = (charAt28 / 32) + (i27 * 2);
                        Object obj3 = d5[i103];
                        if (obj3 instanceof Field) {
                            F = (Field) obj3;
                        } else {
                            F = F(cls, (String) obj3);
                            d5[i103] = F;
                        }
                        i32 = (int) unsafe.objectFieldOffset(F);
                        i33 = charAt28 % 32;
                    }
                    if (i86 >= 18 && i86 <= 49) {
                        iArr[i72] = objectFieldOffset;
                        i72++;
                    }
                }
                i30 = i96;
                objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                if ((charAt18 & 1) == i29) {
                }
                i31 = i26;
                i32 = 0;
                i33 = 0;
                if (i86 >= 18) {
                    iArr[i72] = objectFieldOffset;
                    i72++;
                }
            }
            int i104 = i75 + 1;
            iArr2[i75] = charAt25;
            int i105 = i104 + 1;
            iArr2[i104] = ((charAt26 & 256) != 0 ? 268435456 : 0) | ((charAt26 & 512) != 0 ? 536870912 : 0) | (i86 << 20) | objectFieldOffset;
            i75 = i105 + 1;
            iArr2[i105] = (i33 << 20) | i32;
            i40 = i27;
            i12 = i30;
            z10 = z11;
            length = i78;
            i71 = i23;
            charAt3 = i25;
            i74 = i31;
            i13 = i87;
            i14 = i28;
            iArr4 = iArr2;
        }
        return new r0<>(iArr4, objArr, i14, i13, b1Var.b(), z10, iArr, charAt3, i71, t0Var, e0Var, i1Var, pVar, j0Var);
    }

    public static long x(int i10) {
        return i10 & 1048575;
    }

    public static int y(long j10, Object obj) {
        return ((Integer) m1.n(j10, obj)).intValue();
    }

    public static long z(long j10, Object obj) {
        return ((Long) m1.n(j10, obj)).longValue();
    }

    public final int A(int i10) {
        if (i10 < this.f3204c || i10 > this.f3205d) {
            return -1;
        }
        int[] iArr = this.f3202a;
        int length = (iArr.length / 3) - 1;
        int i11 = 0;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    public final <E> void B(Object obj, long j10, c1 c1Var, d1<E> d1Var, o oVar) {
        c1Var.E(this.f3214n.c(j10, obj), d1Var, oVar);
    }

    public final <E> void C(Object obj, int i10, c1 c1Var, d1<E> d1Var, o oVar) {
        c1Var.J(this.f3214n.c(i10 & 1048575, obj), d1Var, oVar);
    }

    public final void D(Object obj, int i10, c1 c1Var) {
        boolean z10;
        if ((536870912 & i10) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1.u(obj, i10 & 1048575, c1Var.L());
        } else if (this.f3208g) {
            m1.u(obj, i10 & 1048575, c1Var.x());
        } else {
            m1.u(obj, i10 & 1048575, c1Var.B());
        }
    }

    public final void E(Object obj, int i10, c1 c1Var) {
        boolean z10;
        if ((536870912 & i10) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        e0 e0Var = this.f3214n;
        if (z10) {
            c1Var.A(e0Var.c(i10 & 1048575, obj));
        } else {
            c1Var.z(e0Var.c(i10 & 1048575, obj));
        }
    }

    public final void G(int i10, Object obj) {
        if (this.h) {
            return;
        }
        int i11 = this.f3202a[i10 + 2];
        long j10 = i11 & 1048575;
        m1.s(obj, m1.l(j10, obj) | (1 << (i11 >>> 20)), j10);
    }

    public final void H(T t7, int i10, int i11) {
        m1.s(t7, i10, this.f3202a[i11 + 2] & 1048575);
    }

    public final int I(int i10) {
        return this.f3202a[i10 + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(Object obj, k kVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, Object> entry;
        int length;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        boolean z10 = this.f3207f;
        p<?> pVar = this.f3216p;
        if (z10) {
            s<?> c10 = pVar.c(obj);
            if (!c10.h()) {
                it = c10.k();
                entry = it.next();
                int[] iArr2 = this.f3202a;
                int i13 = -1;
                i10 = 0;
                int i14 = 0;
                for (length = iArr2.length; i10 < length; length = i11) {
                    int I = I(i10);
                    int i15 = iArr2[i10];
                    int i16 = (267386880 & I) >>> 20;
                    boolean z11 = this.h;
                    Unsafe unsafe = f3201s;
                    if (!z11 && i16 <= 17) {
                        int i17 = iArr2[i10 + 2];
                        Map.Entry<?, Object> entry2 = entry;
                        int i18 = i17 & 1048575;
                        iArr = iArr2;
                        i11 = length;
                        if (i18 != i13) {
                            i14 = unsafe.getInt(obj, i18);
                            i13 = i18;
                        }
                        i12 = 1 << (i17 >>> 20);
                        entry = entry2;
                    } else {
                        iArr = iArr2;
                        i11 = length;
                        entry = entry;
                        i12 = 0;
                    }
                    while (entry != null) {
                        pVar.a(entry);
                        if (i15 >= 0) {
                            pVar.j(entry);
                            if (it.hasNext()) {
                                entry = it.next();
                            } else {
                                entry = null;
                            }
                        } else {
                            long j10 = I & 1048575;
                            switch (i16) {
                                case 0:
                                    if ((i12 & i14) == 0) {
                                        break;
                                    } else {
                                        kVar.c(m1.j(j10, obj), i15);
                                        continue;
                                        continue;
                                    }
                                case 1:
                                    if ((i12 & i14) != 0) {
                                        kVar.g(i15, m1.k(j10, obj));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 2:
                                    if ((i12 & i14) != 0) {
                                        kVar.j(i15, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 3:
                                    if ((i12 & i14) != 0) {
                                        kVar.r(i15, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 4:
                                    if ((i12 & i14) != 0) {
                                        kVar.i(i15, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 5:
                                    if ((i12 & i14) != 0) {
                                        kVar.f(i15, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 6:
                                    if ((i12 & i14) != 0) {
                                        kVar.e(i15, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 7:
                                    if ((i12 & i14) != 0) {
                                        kVar.a(i15, m1.f(j10, obj));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 8:
                                    if ((i12 & i14) != 0) {
                                        L(i15, unsafe.getObject(obj, j10), kVar);
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 9:
                                    if ((i12 & i14) != 0) {
                                        kVar.k(i15, m(i10), unsafe.getObject(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 10:
                                    if ((i12 & i14) != 0) {
                                        kVar.b(i15, (h) unsafe.getObject(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 11:
                                    if ((i12 & i14) != 0) {
                                        kVar.q(i15, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 12:
                                    if ((i12 & i14) != 0) {
                                        kVar.d(i15, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 13:
                                    if ((i12 & i14) != 0) {
                                        kVar.m(i15, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 14:
                                    if ((i12 & i14) != 0) {
                                        kVar.n(i15, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 15:
                                    if ((i12 & i14) != 0) {
                                        kVar.o(i15, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 16:
                                    if ((i12 & i14) != 0) {
                                        kVar.p(i15, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 17:
                                    if ((i12 & i14) != 0) {
                                        kVar.h(i15, m(i10), unsafe.getObject(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 18:
                                    e1.G(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 19:
                                    e1.K(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 20:
                                    e1.N(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 21:
                                    e1.V(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 22:
                                    e1.M(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 23:
                                    e1.J(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 24:
                                    e1.I(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 25:
                                    e1.E(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 26:
                                    e1.T(iArr[i10], (List) unsafe.getObject(obj, j10), kVar);
                                    break;
                                case 27:
                                    e1.O(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, m(i10));
                                    break;
                                case 28:
                                    e1.F(iArr[i10], (List) unsafe.getObject(obj, j10), kVar);
                                    break;
                                case 29:
                                    e1.U(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 30:
                                    e1.H(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 31:
                                    e1.P(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 32:
                                    e1.Q(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 33:
                                    e1.R(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 34:
                                    e1.S(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, false);
                                    continue;
                                    continue;
                                case 35:
                                    e1.G(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 36:
                                    e1.K(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 37:
                                    e1.N(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 38:
                                    e1.V(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 39:
                                    e1.M(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 40:
                                    e1.J(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 41:
                                    e1.I(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 42:
                                    e1.E(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 43:
                                    e1.U(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 44:
                                    e1.H(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 45:
                                    e1.P(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 46:
                                    e1.Q(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 47:
                                    e1.R(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 48:
                                    e1.S(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, true);
                                    break;
                                case 49:
                                    e1.L(iArr[i10], (List) unsafe.getObject(obj, j10), kVar, m(i10));
                                    break;
                                case 50:
                                    K(kVar, i15, unsafe.getObject(obj, j10), i10);
                                    break;
                                case 51:
                                    if (q(obj, i15, i10)) {
                                        kVar.c(((Double) m1.n(j10, obj)).doubleValue(), i15);
                                        break;
                                    }
                                    break;
                                case 52:
                                    if (q(obj, i15, i10)) {
                                        kVar.g(i15, ((Float) m1.n(j10, obj)).floatValue());
                                        break;
                                    }
                                    break;
                                case 53:
                                    if (q(obj, i15, i10)) {
                                        kVar.j(i15, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 54:
                                    if (q(obj, i15, i10)) {
                                        kVar.r(i15, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 55:
                                    if (q(obj, i15, i10)) {
                                        kVar.i(i15, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 56:
                                    if (q(obj, i15, i10)) {
                                        kVar.f(i15, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 57:
                                    if (q(obj, i15, i10)) {
                                        kVar.e(i15, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 58:
                                    if (q(obj, i15, i10)) {
                                        kVar.a(i15, ((Boolean) m1.n(j10, obj)).booleanValue());
                                        break;
                                    }
                                    break;
                                case 59:
                                    if (q(obj, i15, i10)) {
                                        L(i15, unsafe.getObject(obj, j10), kVar);
                                        break;
                                    }
                                    break;
                                case 60:
                                    if (q(obj, i15, i10)) {
                                        kVar.k(i15, m(i10), unsafe.getObject(obj, j10));
                                        break;
                                    }
                                    break;
                                case 61:
                                    if (q(obj, i15, i10)) {
                                        kVar.b(i15, (h) unsafe.getObject(obj, j10));
                                        break;
                                    }
                                    break;
                                case 62:
                                    if (q(obj, i15, i10)) {
                                        kVar.q(i15, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 63:
                                    if (q(obj, i15, i10)) {
                                        kVar.d(i15, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 64:
                                    if (q(obj, i15, i10)) {
                                        kVar.m(i15, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 65:
                                    if (q(obj, i15, i10)) {
                                        kVar.n(i15, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 66:
                                    if (q(obj, i15, i10)) {
                                        kVar.o(i15, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 67:
                                    if (q(obj, i15, i10)) {
                                        kVar.p(i15, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 68:
                                    if (q(obj, i15, i10)) {
                                        kVar.h(i15, m(i10), unsafe.getObject(obj, j10));
                                        break;
                                    }
                                    break;
                            }
                            i10 += 3;
                            iArr2 = iArr;
                        }
                    }
                    long j102 = I & 1048575;
                    switch (i16) {
                    }
                    i10 += 3;
                    iArr2 = iArr;
                }
                while (entry != null) {
                    pVar.j(entry);
                    if (it.hasNext()) {
                        entry = it.next();
                    } else {
                        entry = null;
                    }
                }
                i1<?, ?> i1Var = this.f3215o;
                i1Var.s(i1Var.g(obj), kVar);
            }
        }
        it = null;
        entry = null;
        int[] iArr22 = this.f3202a;
        int i132 = -1;
        i10 = 0;
        int i142 = 0;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        i1<?, ?> i1Var2 = this.f3215o;
        i1Var2.s(i1Var2.g(obj), kVar);
    }

    public final void K(k kVar, int i10, Object obj, int i11) {
        if (obj != null) {
            Object l10 = l(i11);
            j0 j0Var = this.f3217q;
            h0.a<?, ?> c10 = j0Var.c(l10);
            i0 h = j0Var.h(obj);
            CodedOutputStream codedOutputStream = kVar.f3174a;
            codedOutputStream.getClass();
            for (Map.Entry entry : h.entrySet()) {
                codedOutputStream.T0(i10, 2);
                codedOutputStream.V0(h0.a(c10, entry.getKey(), entry.getValue()));
                h0.b(codedOutputStream, c10, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final void a(T t7, T t10) {
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f3202a;
            if (i10 < iArr.length) {
                int I = I(i10);
                long j10 = 1048575 & I;
                int i11 = iArr[i10];
                switch ((I & 267386880) >>> 20) {
                    case 0:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.f3185d.m(t7, j10, m1.j(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 1:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.f3185d.n(t7, j10, m1.k(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 2:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.t(t7, j10, m1.m(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 3:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.t(t7, j10, m1.m(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 4:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.s(t7, m1.l(j10, t10), j10);
                            G(i10, t7);
                            break;
                        }
                    case 5:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.t(t7, j10, m1.m(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 6:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.s(t7, m1.l(j10, t10), j10);
                            G(i10, t7);
                            break;
                        }
                    case 7:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.f3185d.k(t7, j10, m1.f(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 8:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.u(t7, j10, m1.n(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 9:
                        t(i10, t7, t10);
                        break;
                    case 10:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.u(t7, j10, m1.n(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 11:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.s(t7, m1.l(j10, t10), j10);
                            G(i10, t7);
                            break;
                        }
                    case 12:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.s(t7, m1.l(j10, t10), j10);
                            G(i10, t7);
                            break;
                        }
                    case 13:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.s(t7, m1.l(j10, t10), j10);
                            G(i10, t7);
                            break;
                        }
                    case 14:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.t(t7, j10, m1.m(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 15:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.s(t7, m1.l(j10, t10), j10);
                            G(i10, t7);
                            break;
                        }
                    case 16:
                        if (!p(i10, t10)) {
                            break;
                        } else {
                            m1.t(t7, j10, m1.m(j10, t10));
                            G(i10, t7);
                            break;
                        }
                    case 17:
                        t(i10, t7, t10);
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.f3214n.b(t7, j10, t10);
                        break;
                    case 50:
                        Class<?> cls = e1.f3098a;
                        m1.u(t7, j10, this.f3217q.a(m1.n(j10, t7), m1.n(j10, t10)));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (!q(t10, i11, i10)) {
                            break;
                        } else {
                            m1.u(t7, j10, m1.n(j10, t10));
                            H(t7, i11, i10);
                            break;
                        }
                    case 60:
                        u(i10, t7, t10);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (!q(t10, i11, i10)) {
                            break;
                        } else {
                            m1.u(t7, j10, m1.n(j10, t10));
                            H(t7, i11, i10);
                            break;
                        }
                    case 68:
                        u(i10, t7, t10);
                        break;
                }
                i10 += 3;
            } else {
                if (!this.h) {
                    Class<?> cls2 = e1.f3098a;
                    i1<?, ?> i1Var = this.f3215o;
                    i1Var.o(t7, i1Var.k(i1Var.g(t7), i1Var.g(t10)));
                    if (this.f3207f) {
                        e1.B(this.f3216p, t7, t10);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final void b(T t7) {
        int[] iArr;
        int i10;
        int i11 = this.f3211k;
        while (true) {
            iArr = this.f3210j;
            i10 = this.f3212l;
            if (i11 >= i10) {
                break;
            }
            long I = I(iArr[i11]) & 1048575;
            Object n10 = m1.n(I, t7);
            if (n10 != null) {
                m1.u(t7, I, this.f3217q.b(n10));
            }
            i11++;
        }
        int length = iArr.length;
        while (i10 < length) {
            this.f3214n.a(iArr[i10], t7);
            i10++;
        }
        this.f3215o.j(t7);
        if (this.f3207f) {
            this.f3216p.f(t7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.datastore.preferences.protobuf.d1] */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.datastore.preferences.protobuf.d1] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.datastore.preferences.protobuf.d1] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [androidx.datastore.preferences.protobuf.d1] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    @Override // androidx.datastore.preferences.protobuf.d1
    public final boolean c(T t7) {
        int i10;
        boolean z10;
        boolean z11;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            boolean z12 = true;
            if (i12 < this.f3211k) {
                int i14 = this.f3210j[i12];
                int[] iArr = this.f3202a;
                int i15 = iArr[i14];
                int I = I(i14);
                boolean z13 = this.h;
                if (!z13) {
                    int i16 = iArr[i14 + 2];
                    int i17 = i16 & 1048575;
                    i10 = 1 << (i16 >>> 20);
                    if (i17 != i11) {
                        i13 = f3201s.getInt(t7, i17);
                        i11 = i17;
                    }
                } else {
                    i10 = 0;
                }
                if ((268435456 & I) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (z13) {
                        z11 = p(i14, t7);
                    } else if ((i13 & i10) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        return false;
                    }
                }
                int i18 = (267386880 & I) >>> 20;
                if (i18 != 9 && i18 != 17) {
                    if (i18 != 27) {
                        if (i18 != 60 && i18 != 68) {
                            if (i18 != 49) {
                                if (i18 != 50) {
                                    continue;
                                } else {
                                    Object n10 = m1.n(I & 1048575, t7);
                                    j0 j0Var = this.f3217q;
                                    i0 h = j0Var.h(n10);
                                    if (!h.isEmpty() && j0Var.c(l(i14)).f3142c.getJavaType() == q1.MESSAGE) {
                                        Iterator it = h.values().iterator();
                                        ?? r62 = 0;
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Object next = it.next();
                                            r62 = r62;
                                            if (r62 == 0) {
                                                r62 = z0.f3243c.a(next.getClass());
                                            }
                                            if (!r62.c(next)) {
                                                z12 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        return false;
                                    }
                                }
                            }
                        } else if (q(t7, i15, i14) && !m(i14).c(m1.n(I & 1048575, t7))) {
                            return false;
                        }
                    }
                    List list = (List) m1.n(I & 1048575, t7);
                    if (!list.isEmpty()) {
                        ?? m4 = m(i14);
                        int i19 = 0;
                        while (true) {
                            if (i19 >= list.size()) {
                                break;
                            }
                            if (!m4.c(list.get(i19))) {
                                z12 = false;
                                break;
                            }
                            i19++;
                        }
                    }
                    if (!z12) {
                        return false;
                    }
                } else {
                    if (z13) {
                        z12 = p(i14, t7);
                    } else if ((i10 & i13) == 0) {
                        z12 = false;
                    }
                    if (z12 && !m(i14).c(m1.n(I & 1048575, t7))) {
                        return false;
                    }
                }
                i12++;
            } else {
                if (this.f3207f && !this.f3216p.c(t7).i()) {
                    return false;
                }
                return true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (androidx.datastore.preferences.protobuf.e1.C(androidx.datastore.preferences.protobuf.m1.n(r7, r11), androidx.datastore.preferences.protobuf.m1.n(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (androidx.datastore.preferences.protobuf.e1.C(androidx.datastore.preferences.protobuf.m1.n(r7, r11), androidx.datastore.preferences.protobuf.m1.n(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.m(r7, r11) == androidx.datastore.preferences.protobuf.m1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.l(r7, r11) == androidx.datastore.preferences.protobuf.m1.l(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.m(r7, r11) == androidx.datastore.preferences.protobuf.m1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.l(r7, r11) == androidx.datastore.preferences.protobuf.m1.l(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cd, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.l(r7, r11) == androidx.datastore.preferences.protobuf.m1.l(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00df, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.l(r7, r11) == androidx.datastore.preferences.protobuf.m1.l(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f5, code lost:
    
        if (androidx.datastore.preferences.protobuf.e1.C(androidx.datastore.preferences.protobuf.m1.n(r7, r11), androidx.datastore.preferences.protobuf.m1.n(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010b, code lost:
    
        if (androidx.datastore.preferences.protobuf.e1.C(androidx.datastore.preferences.protobuf.m1.n(r7, r11), androidx.datastore.preferences.protobuf.m1.n(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0121, code lost:
    
        if (androidx.datastore.preferences.protobuf.e1.C(androidx.datastore.preferences.protobuf.m1.n(r7, r11), androidx.datastore.preferences.protobuf.m1.n(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0133, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.f(r7, r11) == androidx.datastore.preferences.protobuf.m1.f(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0145, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.l(r7, r11) == androidx.datastore.preferences.protobuf.m1.l(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.m(r7, r11) == androidx.datastore.preferences.protobuf.m1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016b, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.l(r7, r11) == androidx.datastore.preferences.protobuf.m1.l(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017e, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.m(r7, r11) == androidx.datastore.preferences.protobuf.m1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0191, code lost:
    
        if (androidx.datastore.preferences.protobuf.m1.m(r7, r11) == androidx.datastore.preferences.protobuf.m1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01aa, code lost:
    
        if (java.lang.Float.floatToIntBits(androidx.datastore.preferences.protobuf.m1.k(r7, r11)) == java.lang.Float.floatToIntBits(androidx.datastore.preferences.protobuf.m1.k(r7, r12))) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c5, code lost:
    
        if (java.lang.Double.doubleToLongBits(androidx.datastore.preferences.protobuf.m1.j(r7, r11)) == java.lang.Double.doubleToLongBits(androidx.datastore.preferences.protobuf.m1.j(r7, r12))) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cc A[LOOP:0: B:2:0x0005->B:89:0x01cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(T t7, T t10) {
        boolean z10;
        int[] iArr = this.f3202a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 < length) {
                int I = I(i10);
                long j10 = I & 1048575;
                switch ((I & 267386880) >>> 20) {
                    case 0:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                            return false;
                        }
                        i10 += 3;
                    case 1:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 2:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 3:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 4:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 5:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 6:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 7:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 8:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 9:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 10:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 11:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 12:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 13:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 14:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 15:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 16:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 17:
                        if (i(i10, t7, t10)) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        z11 = e1.C(m1.n(j10, t7), m1.n(j10, t10));
                        if (z11) {
                        }
                        break;
                    case 50:
                        z11 = e1.C(m1.n(j10, t7), m1.n(j10, t10));
                        if (z11) {
                        }
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j11 = iArr[i10 + 2] & 1048575;
                        if (m1.l(j11, t7) == m1.l(j11, t10)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            break;
                        }
                        z11 = false;
                        if (z11) {
                        }
                        break;
                    default:
                        if (z11) {
                        }
                        break;
                }
            } else {
                i1<?, ?> i1Var = this.f3215o;
                if (!i1Var.g(t7).equals(i1Var.g(t10))) {
                    return false;
                }
                if (!this.f3207f) {
                    return true;
                }
                p<?> pVar = this.f3216p;
                return pVar.c(t7).equals(pVar.c(t10));
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final int e(T t7) {
        if (this.h) {
            return o(t7);
        }
        return n(t7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f2, code lost:
    
        if (r4 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
    
        if (r4 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f5, code lost:
    
        r8 = 1237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01f6, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(T t7) {
        int i10;
        int a10;
        int hashCode;
        int[] iArr = this.f3202a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int I = I(i12);
            int i13 = iArr[i12];
            long j10 = 1048575 & I;
            int i14 = 1231;
            switch ((I & 267386880) >>> 20) {
                case 0:
                    i10 = i11 * 53;
                    a10 = y.a(Double.doubleToLongBits(m1.j(j10, t7)));
                    i11 = a10 + i10;
                    break;
                case 1:
                    i10 = i11 * 53;
                    a10 = Float.floatToIntBits(m1.k(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 2:
                    i10 = i11 * 53;
                    a10 = y.a(m1.m(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 3:
                    i10 = i11 * 53;
                    a10 = y.a(m1.m(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 4:
                    i10 = i11 * 53;
                    a10 = m1.l(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 5:
                    i10 = i11 * 53;
                    a10 = y.a(m1.m(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 6:
                    i10 = i11 * 53;
                    a10 = m1.l(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean f10 = m1.f(j10, t7);
                    Charset charset = y.f3241a;
                    break;
                case 8:
                    i10 = i11 * 53;
                    a10 = ((String) m1.n(j10, t7)).hashCode();
                    i11 = a10 + i10;
                    break;
                case 9:
                    Object n10 = m1.n(j10, t7);
                    if (n10 != null) {
                        hashCode = n10.hashCode();
                        i11 = (i11 * 53) + hashCode;
                        break;
                    }
                    hashCode = 37;
                    i11 = (i11 * 53) + hashCode;
                case 10:
                    i10 = i11 * 53;
                    a10 = m1.n(j10, t7).hashCode();
                    i11 = a10 + i10;
                    break;
                case 11:
                    i10 = i11 * 53;
                    a10 = m1.l(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 12:
                    i10 = i11 * 53;
                    a10 = m1.l(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 13:
                    i10 = i11 * 53;
                    a10 = m1.l(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 14:
                    i10 = i11 * 53;
                    a10 = y.a(m1.m(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 15:
                    i10 = i11 * 53;
                    a10 = m1.l(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 16:
                    i10 = i11 * 53;
                    a10 = y.a(m1.m(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 17:
                    Object n11 = m1.n(j10, t7);
                    if (n11 != null) {
                        hashCode = n11.hashCode();
                        i11 = (i11 * 53) + hashCode;
                        break;
                    }
                    hashCode = 37;
                    i11 = (i11 * 53) + hashCode;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    a10 = m1.n(j10, t7).hashCode();
                    i11 = a10 + i10;
                    break;
                case 50:
                    i10 = i11 * 53;
                    a10 = m1.n(j10, t7).hashCode();
                    i11 = a10 + i10;
                    break;
                case 51:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y.a(Double.doubleToLongBits(((Double) m1.n(j10, t7)).doubleValue()));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = Float.floatToIntBits(((Float) m1.n(j10, t7)).floatValue());
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        boolean booleanValue = ((Boolean) m1.n(j10, t7)).booleanValue();
                        Charset charset2 = y.f3241a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = ((String) m1.n(j10, t7)).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = m1.n(j10, t7).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = m1.n(j10, t7).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (q(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = m1.n(j10, t7).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode2 = this.f3215o.g(t7).hashCode() + (i11 * 53);
        if (this.f3207f) {
            return (hashCode2 * 53) + this.f3216p.c(t7).hashCode();
        }
        return hashCode2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x0081. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:23:0x05df A[LOOP:1: B:22:0x05dd->B:23:0x05df, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x05b8 A[Catch: all -> 0x05d8, TryCatch #3 {all -> 0x05d8, blocks: (B:17:0x0046, B:33:0x005c, B:58:0x059f, B:69:0x05b3, B:71:0x05b8, B:72:0x05bd), top: B:16:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x05c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x05d4 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(T t7, c1 c1Var, o oVar) {
        Object obj;
        Object obj2;
        Object obj3;
        w.e b9;
        o oVar2 = oVar;
        oVar.getClass();
        i1 i1Var = this.f3215o;
        int[] iArr = this.f3210j;
        int i10 = this.f3212l;
        int i11 = this.f3211k;
        Object obj4 = null;
        s<?> sVar = null;
        while (true) {
            try {
                int y10 = c1Var.y();
                int A = A(y10);
                if (A < 0) {
                    if (y10 == Integer.MAX_VALUE) {
                        while (i11 < i10) {
                            obj4 = j(t7, iArr[i11], obj4, i1Var);
                            i11++;
                        }
                        if (obj4 == null) {
                            return;
                        }
                    } else {
                        boolean z10 = this.f3207f;
                        p<?> pVar = this.f3216p;
                        if (!z10) {
                            b9 = null;
                        } else {
                            b9 = pVar.b(oVar2, this.f3206e, y10);
                        }
                        if (b9 != null) {
                            if (sVar == null) {
                                try {
                                    sVar = pVar.d(t7);
                                } catch (Throwable th2) {
                                    th = th2;
                                    while (i11 < i10) {
                                        obj4 = j(t7, iArr[i11], obj4, i1Var);
                                        i11++;
                                    }
                                    if (obj4 != null) {
                                        i1Var.n(t7, obj4);
                                    }
                                    throw th;
                                }
                            }
                            obj4 = pVar.g(b9);
                        } else {
                            i1Var.p();
                            if (obj4 == null) {
                                obj4 = i1Var.f(t7);
                            }
                            if (!i1Var.l(obj4, c1Var)) {
                                while (i11 < i10) {
                                    obj4 = j(t7, iArr[i11], obj4, i1Var);
                                    i11++;
                                }
                                if (obj4 == null) {
                                    return;
                                }
                            }
                        }
                        oVar2 = oVar;
                    }
                } else {
                    int I = I(A);
                    int i12 = (267386880 & I) >>> 20;
                    e0 e0Var = this.f3214n;
                    switch (i12) {
                        case 0:
                            obj2 = obj4;
                            m1.f3185d.m(t7, I & 1048575, c1Var.readDouble());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 1:
                            obj2 = obj4;
                            m1.f3185d.n(t7, I & 1048575, c1Var.readFloat());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 2:
                            obj2 = obj4;
                            m1.t(t7, I & 1048575, c1Var.K());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 3:
                            obj2 = obj4;
                            m1.t(t7, I & 1048575, c1Var.d());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 4:
                            obj2 = obj4;
                            m1.s(t7, c1Var.D(), I & 1048575);
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 5:
                            obj2 = obj4;
                            m1.t(t7, I & 1048575, c1Var.e());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 6:
                            obj2 = obj4;
                            m1.s(t7, c1Var.i(), I & 1048575);
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 7:
                            obj2 = obj4;
                            m1.f3185d.k(t7, I & 1048575, c1Var.j());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 8:
                            obj2 = obj4;
                            D(t7, I, c1Var);
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 9:
                            obj2 = obj4;
                            if (p(A, t7)) {
                                m1.u(t7, x(I), y.b(m1.n(x(I), t7), c1Var.b(m(A), oVar2)));
                            } else {
                                m1.u(t7, x(I), c1Var.b(m(A), oVar2));
                                G(A, t7);
                            }
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 10:
                            obj2 = obj4;
                            m1.u(t7, I & 1048575, c1Var.B());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 11:
                            obj2 = obj4;
                            m1.s(t7, c1Var.m(), I & 1048575);
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 12:
                            obj2 = obj4;
                            int s10 = c1Var.s();
                            y.b k10 = k(A);
                            if (k10 != null && !k10.a()) {
                                obj4 = e1.D(y10, s10, obj2, i1Var);
                                oVar2 = oVar;
                            }
                            m1.s(t7, s10, x(I));
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                            break;
                        case 13:
                            obj2 = obj4;
                            m1.s(t7, c1Var.G(), I & 1048575);
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 14:
                            obj2 = obj4;
                            m1.t(t7, I & 1048575, c1Var.k());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 15:
                            obj2 = obj4;
                            m1.s(t7, c1Var.u(), I & 1048575);
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 16:
                            obj2 = obj4;
                            m1.t(t7, I & 1048575, c1Var.v());
                            G(A, t7);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 17:
                            obj2 = obj4;
                            if (p(A, t7)) {
                                m1.u(t7, x(I), y.b(m1.n(x(I), t7), c1Var.N(m(A), oVar2)));
                            } else {
                                m1.u(t7, x(I), c1Var.N(m(A), oVar2));
                                G(A, t7);
                            }
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 18:
                            obj2 = obj4;
                            c1Var.I(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 19:
                            obj2 = obj4;
                            c1Var.C(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 20:
                            obj2 = obj4;
                            c1Var.n(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 21:
                            obj2 = obj4;
                            c1Var.l(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 22:
                            obj2 = obj4;
                            c1Var.p(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 23:
                            obj2 = obj4;
                            c1Var.M(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 24:
                            obj2 = obj4;
                            c1Var.t(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 25:
                            obj2 = obj4;
                            c1Var.w(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 26:
                            obj2 = obj4;
                            E(t7, I, c1Var);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 27:
                            obj2 = obj4;
                            C(t7, I, c1Var, m(A), oVar);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 28:
                            obj2 = obj4;
                            c1Var.H(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 29:
                            obj2 = obj4;
                            c1Var.h(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 30:
                            List c10 = e0Var.c(I & 1048575, t7);
                            c1Var.q(c10);
                            obj4 = e1.z(y10, c10, k(A), obj4, i1Var);
                            oVar2 = oVar;
                        case 31:
                            obj2 = obj4;
                            c1Var.f(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 32:
                            obj2 = obj4;
                            c1Var.o(e0Var.c(I & 1048575, t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 33:
                            obj2 = obj4;
                            c1Var.c(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 34:
                            obj2 = obj4;
                            c1Var.g(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 35:
                            obj2 = obj4;
                            c1Var.I(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 36:
                            obj2 = obj4;
                            c1Var.C(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 37:
                            obj2 = obj4;
                            c1Var.n(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 38:
                            obj2 = obj4;
                            c1Var.l(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 39:
                            obj2 = obj4;
                            c1Var.p(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 40:
                            obj2 = obj4;
                            c1Var.M(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 41:
                            obj2 = obj4;
                            c1Var.t(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 42:
                            obj2 = obj4;
                            c1Var.w(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 43:
                            obj2 = obj4;
                            c1Var.h(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 44:
                            List c11 = e0Var.c(x(I), t7);
                            c1Var.q(c11);
                            obj4 = e1.z(y10, c11, k(A), obj4, i1Var);
                            oVar2 = oVar;
                        case 45:
                            obj2 = obj4;
                            c1Var.f(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 46:
                            obj2 = obj4;
                            c1Var.o(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 47:
                            obj2 = obj4;
                            c1Var.c(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 48:
                            obj2 = obj4;
                            c1Var.g(e0Var.c(x(I), t7));
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 49:
                            obj2 = obj4;
                            B(t7, x(I), c1Var, m(A), oVar);
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 50:
                            obj3 = obj4;
                            s(t7, A, l(A), oVar, c1Var);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 51:
                            obj3 = obj4;
                            m1.u(t7, x(I), Double.valueOf(c1Var.readDouble()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 52:
                            obj3 = obj4;
                            m1.u(t7, x(I), Float.valueOf(c1Var.readFloat()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 53:
                            obj3 = obj4;
                            m1.u(t7, x(I), Long.valueOf(c1Var.K()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 54:
                            obj3 = obj4;
                            m1.u(t7, x(I), Long.valueOf(c1Var.d()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 55:
                            obj3 = obj4;
                            m1.u(t7, x(I), Integer.valueOf(c1Var.D()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 56:
                            obj3 = obj4;
                            m1.u(t7, x(I), Long.valueOf(c1Var.e()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 57:
                            obj3 = obj4;
                            m1.u(t7, x(I), Integer.valueOf(c1Var.i()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 58:
                            obj3 = obj4;
                            m1.u(t7, x(I), Boolean.valueOf(c1Var.j()));
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 59:
                            obj3 = obj4;
                            D(t7, I, c1Var);
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 60:
                            if (q(t7, y10, A)) {
                                obj3 = obj4;
                                try {
                                    m1.u(t7, x(I), y.b(m1.n(x(I), t7), c1Var.b(m(A), oVar2)));
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                    obj = obj3;
                                    obj4 = obj;
                                    i1Var.p();
                                    if (obj4 == null) {
                                    }
                                    if (i1Var.l(obj4, c1Var)) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj3;
                                    obj4 = obj;
                                    while (i11 < i10) {
                                    }
                                    if (obj4 != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                obj3 = obj4;
                                m1.u(t7, x(I), c1Var.b(m(A), oVar2));
                                G(A, t7);
                            }
                            H(t7, y10, A);
                            obj2 = obj3;
                            obj4 = obj2;
                            oVar2 = oVar;
                            break;
                        case 61:
                            m1.u(t7, x(I), c1Var.B());
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 62:
                            m1.u(t7, x(I), Integer.valueOf(c1Var.m()));
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 63:
                            int s11 = c1Var.s();
                            y.b k11 = k(A);
                            if (k11 != null && !k11.a()) {
                                obj4 = e1.D(y10, s11, obj4, i1Var);
                                oVar2 = oVar;
                            }
                            m1.u(t7, x(I), Integer.valueOf(s11));
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                            break;
                        case 64:
                            m1.u(t7, x(I), Integer.valueOf(c1Var.G()));
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 65:
                            m1.u(t7, x(I), Long.valueOf(c1Var.k()));
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 66:
                            m1.u(t7, x(I), Integer.valueOf(c1Var.u()));
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 67:
                            m1.u(t7, x(I), Long.valueOf(c1Var.v()));
                            H(t7, y10, A);
                            obj2 = obj4;
                            obj4 = obj2;
                            oVar2 = oVar;
                        case 68:
                            try {
                                m1.u(t7, x(I), c1Var.N(m(A), oVar2));
                                H(t7, y10, A);
                                obj2 = obj4;
                                obj4 = obj2;
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                obj = obj4;
                                obj4 = obj;
                                i1Var.p();
                                if (obj4 == null) {
                                    obj4 = i1Var.f(t7);
                                }
                                if (i1Var.l(obj4, c1Var)) {
                                    while (i11 < i10) {
                                        obj4 = j(t7, iArr[i11], obj4, i1Var);
                                        i11++;
                                    }
                                    if (obj4 == null) {
                                        return;
                                    }
                                    i1Var.n(t7, obj4);
                                }
                                oVar2 = oVar;
                            }
                            oVar2 = oVar;
                        default:
                            obj = obj4;
                            if (obj == null) {
                                try {
                                    obj4 = i1Var.m();
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                    obj4 = obj;
                                    i1Var.p();
                                    if (obj4 == null) {
                                    }
                                    if (i1Var.l(obj4, c1Var)) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj4 = obj;
                                    while (i11 < i10) {
                                    }
                                    if (obj4 != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                obj4 = obj;
                            }
                            try {
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                i1Var.p();
                                if (obj4 == null) {
                                }
                                if (i1Var.l(obj4, c1Var)) {
                                }
                            }
                            if (!i1Var.l(obj4, c1Var)) {
                                while (i11 < i10) {
                                    obj4 = j(t7, iArr[i11], obj4, i1Var);
                                    i11++;
                                }
                                if (obj4 == null) {
                                    return;
                                }
                            } else {
                                oVar2 = oVar;
                            }
                            break;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj4;
            }
        }
        i1Var.n(t7, obj4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:323:0x05ac. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0548 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0a0a  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0af5  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0b09  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0b1d  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0b31  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0b4b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0180  */
    @Override // androidx.datastore.preferences.protobuf.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Object obj, k kVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, Object> entry;
        int length;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        char c10;
        char c11;
        char c12;
        Map.Entry entry2;
        Iterator it2;
        int length2;
        kVar.getClass();
        r1 r1Var = r1.ASCENDING;
        r1 r1Var2 = r1.DESCENDING;
        int[] iArr = this.f3202a;
        p<?> pVar = this.f3216p;
        boolean z10 = this.f3207f;
        i1<?, ?> i1Var = this.f3215o;
        int i15 = 267386880;
        int i16 = 1048575;
        if (r1Var == r1Var2) {
            i1Var.s(i1Var.g(obj), kVar);
            if (z10) {
                s<?> c13 = pVar.c(obj);
                if (!c13.h()) {
                    boolean z11 = c13.f3221c;
                    g1<?, Object> g1Var = c13.f3219a;
                    if (z11) {
                        if (g1Var.f3118i == null) {
                            g1Var.f3118i = new g1.b();
                        }
                        it2 = new a0.b(g1Var.f3118i.iterator());
                    } else {
                        if (g1Var.f3118i == null) {
                            g1Var.f3118i = new g1.b();
                        }
                        it2 = g1Var.f3118i.iterator();
                    }
                    entry2 = (Map.Entry) it2.next();
                    length2 = iArr.length - 3;
                    while (length2 >= 0) {
                        int I = I(length2);
                        int i17 = iArr[length2];
                        while (entry2 != null) {
                            pVar.a(entry2);
                            if (i17 < 0) {
                                pVar.j(entry2);
                                if (it2.hasNext()) {
                                    entry2 = (Map.Entry) it2.next();
                                } else {
                                    entry2 = null;
                                }
                            } else {
                                switch ((I & i15) >>> 20) {
                                    case 0:
                                        int i18 = i16;
                                        if (p(length2, obj)) {
                                            kVar.c(m1.j(I & i18, obj), i17);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1:
                                        int i19 = i16;
                                        if (p(length2, obj)) {
                                            kVar.g(i17, m1.k(I & i19, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 2:
                                        int i20 = i16;
                                        if (p(length2, obj)) {
                                            kVar.j(i17, m1.m(I & i20, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3:
                                        int i21 = i16;
                                        if (p(length2, obj)) {
                                            kVar.r(i17, m1.m(I & i21, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 4:
                                        int i22 = i16;
                                        if (p(length2, obj)) {
                                            kVar.i(i17, m1.l(I & i22, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 5:
                                        int i23 = i16;
                                        if (p(length2, obj)) {
                                            kVar.f(i17, m1.m(I & i23, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 6:
                                        int i24 = i16;
                                        if (p(length2, obj)) {
                                            kVar.e(i17, m1.l(I & i24, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 7:
                                        int i25 = i16;
                                        if (p(length2, obj)) {
                                            kVar.a(i17, m1.f(I & i25, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 8:
                                        int i26 = i16;
                                        if (p(length2, obj)) {
                                            L(i17, m1.n(I & i26, obj), kVar);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 9:
                                        int i27 = i16;
                                        if (p(length2, obj)) {
                                            kVar.k(i17, m(length2), m1.n(I & i27, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 10:
                                        int i28 = i16;
                                        if (p(length2, obj)) {
                                            kVar.b(i17, (h) m1.n(I & i28, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 11:
                                        int i29 = i16;
                                        if (p(length2, obj)) {
                                            kVar.q(i17, m1.l(I & i29, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 12:
                                        int i30 = i16;
                                        if (p(length2, obj)) {
                                            kVar.d(i17, m1.l(I & i30, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 13:
                                        int i31 = i16;
                                        if (p(length2, obj)) {
                                            kVar.m(i17, m1.l(I & i31, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 14:
                                        int i32 = i16;
                                        if (p(length2, obj)) {
                                            kVar.n(i17, m1.m(I & i32, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 15:
                                        int i33 = i16;
                                        if (p(length2, obj)) {
                                            kVar.o(i17, m1.l(I & i33, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 16:
                                        int i34 = i16;
                                        if (p(length2, obj)) {
                                            kVar.p(i17, m1.m(I & i34, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 17:
                                        int i35 = i16;
                                        if (p(length2, obj)) {
                                            kVar.h(i17, m(length2), m1.n(I & i35, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 18:
                                        e1.G(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 19:
                                        e1.K(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 20:
                                        e1.N(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 21:
                                        e1.V(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 22:
                                        e1.M(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 23:
                                        e1.J(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 24:
                                        e1.I(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 25:
                                        e1.E(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 26:
                                        e1.T(iArr[length2], (List) m1.n(I & i16, obj), kVar);
                                        break;
                                    case 27:
                                        e1.O(iArr[length2], (List) m1.n(I & i16, obj), kVar, m(length2));
                                        break;
                                    case 28:
                                        e1.F(iArr[length2], (List) m1.n(I & i16, obj), kVar);
                                        break;
                                    case 29:
                                        e1.U(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 30:
                                        e1.H(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 31:
                                        e1.P(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 32:
                                        e1.Q(iArr[length2], (List) m1.n(I & 1048575, obj), kVar, false);
                                        break;
                                    case 33:
                                        e1.R(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 34:
                                        e1.S(iArr[length2], (List) m1.n(I & i16, obj), kVar, false);
                                        break;
                                    case 35:
                                        e1.G(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 36:
                                        e1.K(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 37:
                                        e1.N(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 38:
                                        e1.V(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 39:
                                        e1.M(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 40:
                                        e1.J(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 41:
                                        e1.I(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 42:
                                        e1.E(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 43:
                                        e1.U(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 44:
                                        e1.H(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 45:
                                        e1.P(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 46:
                                        e1.Q(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 47:
                                        e1.R(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 48:
                                        e1.S(iArr[length2], (List) m1.n(I & i16, obj), kVar, true);
                                        break;
                                    case 49:
                                        e1.L(iArr[length2], (List) m1.n(I & i16, obj), kVar, m(length2));
                                        break;
                                    case 50:
                                        K(kVar, i17, m1.n(I & i16, obj), length2);
                                        break;
                                    case 51:
                                        if (q(obj, i17, length2)) {
                                            kVar.c(((Double) m1.n(I & i16, obj)).doubleValue(), i17);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 52:
                                        if (q(obj, i17, length2)) {
                                            kVar.g(i17, ((Float) m1.n(I & i16, obj)).floatValue());
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 53:
                                        if (q(obj, i17, length2)) {
                                            kVar.j(i17, z(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 54:
                                        if (q(obj, i17, length2)) {
                                            kVar.r(i17, z(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 55:
                                        if (q(obj, i17, length2)) {
                                            kVar.i(i17, y(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 56:
                                        if (q(obj, i17, length2)) {
                                            kVar.f(i17, z(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 57:
                                        if (q(obj, i17, length2)) {
                                            kVar.e(i17, y(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 58:
                                        if (q(obj, i17, length2)) {
                                            kVar.a(i17, ((Boolean) m1.n(I & i16, obj)).booleanValue());
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 59:
                                        if (q(obj, i17, length2)) {
                                            L(i17, m1.n(I & i16, obj), kVar);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 60:
                                        if (q(obj, i17, length2)) {
                                            kVar.k(i17, m(length2), m1.n(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 61:
                                        if (q(obj, i17, length2)) {
                                            kVar.b(i17, (h) m1.n(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 62:
                                        if (q(obj, i17, length2)) {
                                            kVar.q(i17, y(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 63:
                                        if (q(obj, i17, length2)) {
                                            kVar.d(i17, y(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 64:
                                        if (q(obj, i17, length2)) {
                                            kVar.m(i17, y(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 65:
                                        if (q(obj, i17, length2)) {
                                            kVar.n(i17, z(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 66:
                                        if (q(obj, i17, length2)) {
                                            kVar.o(i17, y(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 67:
                                        if (q(obj, i17, length2)) {
                                            kVar.p(i17, z(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 68:
                                        if (q(obj, i17, length2)) {
                                            kVar.h(i17, m(length2), m1.n(I & i16, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                                length2 -= 3;
                                i15 = 267386880;
                                i16 = 1048575;
                            }
                        }
                        switch ((I & i15) >>> 20) {
                        }
                        length2 -= 3;
                        i15 = 267386880;
                        i16 = 1048575;
                    }
                    while (entry2 != null) {
                        pVar.j(entry2);
                        if (it2.hasNext()) {
                            entry2 = (Map.Entry) it2.next();
                        } else {
                            entry2 = null;
                        }
                    }
                    return;
                }
            }
            entry2 = null;
            it2 = null;
            length2 = iArr.length - 3;
            while (length2 >= 0) {
            }
            while (entry2 != null) {
            }
            return;
        }
        if (this.h) {
            if (z10) {
                s<?> c14 = pVar.c(obj);
                if (!c14.h()) {
                    it = c14.k();
                    entry = it.next();
                    length = iArr.length;
                    for (i10 = 0; i10 < length; i10 = i11 + 3) {
                        int I2 = I(i10);
                        int i36 = iArr[i10];
                        while (entry != null) {
                            pVar.a(entry);
                            if (i36 >= 0) {
                                pVar.j(entry);
                                if (it.hasNext()) {
                                    entry = it.next();
                                } else {
                                    entry = null;
                                }
                            } else {
                                switch ((I2 & 267386880) >>> 20) {
                                    case 0:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.c(m1.j(I2 & 1048575, obj), i36);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.g(i36, m1.k(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 2:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.j(i36, m1.m(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.r(i36, m1.m(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 4:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.i(i36, m1.l(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 5:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.f(i36, m1.m(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 6:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.e(i36, m1.l(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 7:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.a(i36, m1.f(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 8:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            L(i36, m1.n(I2 & 1048575, obj), kVar);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 9:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.k(i36, m(i11), m1.n(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 10:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.b(i36, (h) m1.n(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 11:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.q(i36, m1.l(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 12:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.d(i36, m1.l(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 13:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.m(i36, m1.l(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 14:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.n(i36, m1.m(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 15:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.o(i36, m1.l(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 16:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.p(i36, m1.m(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 17:
                                        i11 = i10;
                                        if (p(i11, obj)) {
                                            kVar.h(i36, m(i11), m1.n(I2 & 1048575, obj));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 18:
                                        i12 = i10;
                                        e1.G(iArr[i12], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i12;
                                        break;
                                    case 19:
                                        i12 = i10;
                                        e1.K(iArr[i12], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i12;
                                        break;
                                    case 20:
                                        i12 = i10;
                                        e1.N(iArr[i12], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i12;
                                        break;
                                    case 21:
                                        i12 = i10;
                                        e1.V(iArr[i12], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i12;
                                        break;
                                    case 22:
                                        i12 = i10;
                                        e1.M(iArr[i12], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i12;
                                        break;
                                    case 23:
                                        i12 = i10;
                                        e1.J(iArr[i12], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i12;
                                        break;
                                    case 24:
                                        int i37 = i10;
                                        e1.I(iArr[i37], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i37;
                                        break;
                                    case 25:
                                        i13 = i10;
                                        e1.E(iArr[i13], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i13;
                                        break;
                                    case 26:
                                        i13 = i10;
                                        e1.T(iArr[i13], (List) m1.n(I2 & 1048575, obj), kVar);
                                        i11 = i13;
                                        break;
                                    case 27:
                                        int i38 = i10;
                                        i13 = i38;
                                        e1.O(iArr[i38], (List) m1.n(I2 & 1048575, obj), kVar, m(i13));
                                        i11 = i13;
                                        break;
                                    case 28:
                                        int i39 = i10;
                                        e1.F(iArr[i39], (List) m1.n(I2 & 1048575, obj), kVar);
                                        i13 = i39;
                                        i11 = i13;
                                        break;
                                    case 29:
                                        i14 = i10;
                                        e1.U(iArr[i14], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i14;
                                        break;
                                    case 30:
                                        i14 = i10;
                                        e1.H(iArr[i14], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i14;
                                        break;
                                    case 31:
                                        i14 = i10;
                                        e1.P(iArr[i14], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i14;
                                        break;
                                    case 32:
                                        i14 = i10;
                                        e1.Q(iArr[i14], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i14;
                                        break;
                                    case 33:
                                        c10 = 65535;
                                        i14 = i10;
                                        e1.R(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i11 = i14;
                                        break;
                                    case 34:
                                        c10 = 65535;
                                        e1.S(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, false);
                                        i14 = i10;
                                        i11 = i14;
                                        break;
                                    case 35:
                                        c11 = 65535;
                                        e1.G(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 36:
                                        c11 = 65535;
                                        e1.K(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 37:
                                        c11 = 65535;
                                        e1.N(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 38:
                                        c11 = 65535;
                                        e1.V(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 39:
                                        c11 = 65535;
                                        e1.M(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 40:
                                        c11 = 65535;
                                        e1.J(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 41:
                                        c11 = 65535;
                                        e1.I(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 42:
                                        c11 = 65535;
                                        e1.E(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 43:
                                        c11 = 65535;
                                        e1.U(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 44:
                                        c11 = 65535;
                                        e1.H(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 45:
                                        c11 = 65535;
                                        e1.P(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 46:
                                        c11 = 65535;
                                        e1.Q(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 47:
                                        c11 = 65535;
                                        e1.R(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i13 = i10;
                                        i11 = i13;
                                        break;
                                    case 48:
                                        c12 = 65535;
                                        e1.S(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, true);
                                        i11 = i10;
                                        break;
                                    case 49:
                                        c12 = 65535;
                                        e1.L(iArr[i10], (List) m1.n(I2 & 1048575, obj), kVar, m(i10));
                                        i11 = i10;
                                        break;
                                    case 50:
                                        c12 = 65535;
                                        K(kVar, i36, m1.n(I2 & 1048575, obj), i10);
                                        i11 = i10;
                                        break;
                                    case 51:
                                        if (q(obj, i36, i10)) {
                                            c12 = 65535;
                                            kVar.c(((Double) m1.n(I2 & 1048575, obj)).doubleValue(), i36);
                                            i11 = i10;
                                            break;
                                        }
                                        c12 = 65535;
                                        i11 = i10;
                                    case 52:
                                        if (q(obj, i36, i10)) {
                                            kVar.g(i36, ((Float) m1.n(I2 & 1048575, obj)).floatValue());
                                        }
                                        i11 = i10;
                                        break;
                                    case 53:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.j(i36, z(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 54:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.r(i36, z(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 55:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.i(i36, y(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 56:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.f(i36, z(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 57:
                                        if (q(obj, i36, i10)) {
                                            c12 = 65535;
                                            kVar.e(i36, y(I2 & 1048575, obj));
                                            i11 = i10;
                                            break;
                                        }
                                        c12 = 65535;
                                        i11 = i10;
                                    case 58:
                                        if (q(obj, i36, i10)) {
                                            kVar.a(i36, ((Boolean) m1.n(I2 & 1048575, obj)).booleanValue());
                                        }
                                        i11 = i10;
                                        break;
                                    case 59:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            L(i36, m1.n(I2 & 1048575, obj), kVar);
                                        }
                                        i11 = i10;
                                        break;
                                    case 60:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.k(i36, m(i10), m1.n(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 61:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.b(i36, (h) m1.n(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 62:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.q(i36, y(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 63:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.d(i36, y(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 64:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.m(i36, y(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 65:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.n(i36, z(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 66:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.o(i36, y(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 67:
                                        c12 = 65535;
                                        if (q(obj, i36, i10)) {
                                            kVar.p(i36, z(I2 & 1048575, obj));
                                        }
                                        i11 = i10;
                                        break;
                                    case 68:
                                        if (q(obj, i36, i10)) {
                                            c12 = 65535;
                                            kVar.h(i36, m(i10), m1.n(I2 & 1048575, obj));
                                            i11 = i10;
                                            break;
                                        }
                                        c12 = 65535;
                                        i11 = i10;
                                    default:
                                        i11 = i10;
                                        break;
                                }
                            }
                        }
                        switch ((I2 & 267386880) >>> 20) {
                        }
                    }
                    while (entry != null) {
                        pVar.j(entry);
                        if (it.hasNext()) {
                            entry = it.next();
                        } else {
                            entry = null;
                        }
                    }
                    i1Var.s(i1Var.g(obj), kVar);
                    return;
                }
            }
            it = null;
            entry = null;
            length = iArr.length;
            while (i10 < length) {
            }
            while (entry != null) {
            }
            i1Var.s(i1Var.g(obj), kVar);
            return;
        }
        J(obj, kVar);
    }

    public final boolean i(int i10, Object obj, Object obj2) {
        if (p(i10, obj) == p(i10, obj2)) {
            return true;
        }
        return false;
    }

    public final <UT, UB> UB j(Object obj, int i10, UB ub2, i1<UT, UB> i1Var) {
        int i11 = this.f3202a[i10];
        Object n10 = m1.n(I(i10) & 1048575, obj);
        if (n10 == null) {
            return ub2;
        }
        y.b k10 = k(i10);
        if (k10 == null) {
            return ub2;
        }
        j0 j0Var = this.f3217q;
        i0 e10 = j0Var.e(n10);
        h0.a<?, ?> c10 = j0Var.c(l(i10));
        Iterator it = e10.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((Integer) entry.getValue()).intValue();
            if (!k10.a()) {
                if (ub2 == null) {
                    ub2 = (UB) i1Var.m();
                }
                int a10 = h0.a(c10, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[a10];
                Logger logger = CodedOutputStream.f3067c;
                CodedOutputStream.b bVar = new CodedOutputStream.b(bArr, a10);
                try {
                    h0.b(bVar, c10, entry.getKey(), entry.getValue());
                    if (bVar.f3074f - bVar.f3075i == 0) {
                        i1Var.d(ub2, i11, new h.e(bArr));
                        it.remove();
                    } else {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return ub2;
    }

    public final y.b k(int i10) {
        return (y.b) this.f3203b[((i10 / 3) * 2) + 1];
    }

    public final Object l(int i10) {
        return this.f3203b[(i10 / 3) * 2];
    }

    public final d1 m(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f3203b;
        d1 d1Var = (d1) objArr[i11];
        if (d1Var != null) {
            return d1Var;
        }
        d1<T> a10 = z0.f3243c.a((Class) objArr[i11 + 1]);
        objArr[i11] = a10;
        return a10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x005c. Please report as an issue. */
    public final int n(T t7) {
        int i10;
        int i11;
        int i12;
        int g0;
        int u02;
        int i13;
        int w02;
        int y02;
        int i14 = -1;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int[] iArr = this.f3202a;
            if (i15 < iArr.length) {
                int I = I(i15);
                int i18 = iArr[i15];
                int i19 = (267386880 & I) >>> 20;
                boolean z10 = this.f3209i;
                Unsafe unsafe = f3201s;
                if (i19 <= 17) {
                    i11 = iArr[i15 + 2];
                    int i20 = i11 & 1048575;
                    i12 = 1 << (i11 >>> 20);
                    i10 = i15;
                    if (i20 != i14) {
                        i17 = unsafe.getInt(t7, i20);
                        i14 = i20;
                    }
                } else {
                    i10 = i15;
                    if (z10 && i19 >= t.DOUBLE_LIST_PACKED.id() && i19 <= t.SINT64_LIST_PACKED.id()) {
                        i11 = iArr[i10 + 2] & 1048575;
                    } else {
                        i11 = 0;
                    }
                    i12 = 0;
                }
                long j10 = I & 1048575;
                int i21 = i10;
                switch (i19) {
                    case 0:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.g0(i18);
                            i16 += g0;
                            break;
                        }
                    case 1:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.k0(i18);
                            i16 += g0;
                            break;
                        }
                    case 2:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.o0(i18, unsafe.getLong(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 3:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.z0(i18, unsafe.getLong(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 4:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.m0(i18, unsafe.getInt(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 5:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.j0(i18);
                            i16 += g0;
                            break;
                        }
                    case 6:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.i0(i18);
                            i16 += g0;
                            break;
                        }
                    case 7:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.e0(i18);
                            i16 += g0;
                            break;
                        }
                    case 8:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            Object object = unsafe.getObject(t7, j10);
                            if (object instanceof h) {
                                u02 = CodedOutputStream.f0(i18, (h) object);
                            } else {
                                u02 = CodedOutputStream.u0(i18, (String) object);
                            }
                            i16 = u02 + i16;
                            break;
                        }
                    case 9:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = e1.o(i18, m(i21), unsafe.getObject(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 10:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.f0(i18, (h) unsafe.getObject(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 11:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.x0(i18, unsafe.getInt(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 12:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.h0(i18, unsafe.getInt(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 13:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.q0(i18);
                            i16 += g0;
                            break;
                        }
                    case 14:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.r0(i18);
                            i16 += g0;
                            break;
                        }
                    case 15:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.s0(i18, unsafe.getInt(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 16:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.t0(i18, unsafe.getLong(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 17:
                        if ((i17 & i12) == 0) {
                            break;
                        } else {
                            g0 = CodedOutputStream.l0(i18, (o0) unsafe.getObject(t7, j10), m(i21));
                            i16 += g0;
                            break;
                        }
                    case 18:
                        g0 = e1.h(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 19:
                        g0 = e1.f(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 20:
                        g0 = e1.m(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 21:
                        g0 = e1.x(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 22:
                        g0 = e1.k(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 23:
                        g0 = e1.h(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 24:
                        g0 = e1.f(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 25:
                        g0 = e1.a(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 26:
                        g0 = e1.u(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 27:
                        g0 = e1.p(i18, (List) unsafe.getObject(t7, j10), m(i21));
                        i16 += g0;
                        break;
                    case 28:
                        g0 = e1.c(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 29:
                        g0 = e1.v(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 30:
                        g0 = e1.d(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 31:
                        g0 = e1.f(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 32:
                        g0 = e1.h(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 33:
                        g0 = e1.q(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 34:
                        g0 = e1.s(i18, (List) unsafe.getObject(t7, j10));
                        i16 += g0;
                        break;
                    case 35:
                        i13 = e1.i((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        i13 = e1.g((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        i13 = e1.n((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        i13 = e1.y((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        i13 = e1.l((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        i13 = e1.i((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        i13 = e1.g((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        i13 = e1.b((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        i13 = e1.w((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        i13 = e1.e((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        i13 = e1.g((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        i13 = e1.i((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        i13 = e1.r((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        i13 = e1.t((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i11, i13);
                            }
                            w02 = CodedOutputStream.w0(i18);
                            y02 = CodedOutputStream.y0(i13);
                            i16 = y02 + w02 + i13 + i16;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        g0 = e1.j(i18, (List) unsafe.getObject(t7, j10), m(i21));
                        i16 += g0;
                        break;
                    case 50:
                        g0 = this.f3217q.f(i18, unsafe.getObject(t7, j10), l(i21));
                        i16 += g0;
                        break;
                    case 51:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.g0(i18);
                            i16 += g0;
                            break;
                        }
                    case 52:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.k0(i18);
                            i16 += g0;
                            break;
                        }
                    case 53:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.o0(i18, z(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 54:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.z0(i18, z(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 55:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.m0(i18, y(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 56:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.j0(i18);
                            i16 += g0;
                            break;
                        }
                    case 57:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.i0(i18);
                            i16 += g0;
                            break;
                        }
                    case 58:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.e0(i18);
                            i16 += g0;
                            break;
                        }
                    case 59:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            Object object2 = unsafe.getObject(t7, j10);
                            if (object2 instanceof h) {
                                u02 = CodedOutputStream.f0(i18, (h) object2);
                            } else {
                                u02 = CodedOutputStream.u0(i18, (String) object2);
                            }
                            i16 = u02 + i16;
                            break;
                        }
                    case 60:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = e1.o(i18, m(i21), unsafe.getObject(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 61:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.f0(i18, (h) unsafe.getObject(t7, j10));
                            i16 += g0;
                            break;
                        }
                    case 62:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.x0(i18, y(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 63:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.h0(i18, y(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 64:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.q0(i18);
                            i16 += g0;
                            break;
                        }
                    case 65:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.r0(i18);
                            i16 += g0;
                            break;
                        }
                    case 66:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.s0(i18, y(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 67:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.t0(i18, z(j10, t7));
                            i16 += g0;
                            break;
                        }
                    case 68:
                        if (!q(t7, i18, i21)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.l0(i18, (o0) unsafe.getObject(t7, j10), m(i21));
                            i16 += g0;
                            break;
                        }
                }
                i15 = i21 + 3;
            } else {
                i1<?, ?> i1Var = this.f3215o;
                int h = i1Var.h(i1Var.g(t7)) + i16;
                if (this.f3207f) {
                    return h + this.f3216p.c(t7).g();
                }
                return h;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final T newInstance() {
        return (T) this.f3213m.a(this.f3206e);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    public final int o(T t7) {
        int i10;
        int g0;
        int u02;
        int i11;
        int w02;
        int y02;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f3202a;
            if (i12 < iArr.length) {
                int I = I(i12);
                int i14 = (267386880 & I) >>> 20;
                int i15 = iArr[i12];
                long j10 = I & 1048575;
                if (i14 >= t.DOUBLE_LIST_PACKED.id() && i14 <= t.SINT64_LIST_PACKED.id()) {
                    i10 = iArr[i12 + 2] & 1048575;
                } else {
                    i10 = 0;
                }
                boolean z10 = this.f3209i;
                Unsafe unsafe = f3201s;
                switch (i14) {
                    case 0:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.g0(i15);
                            i13 += g0;
                            break;
                        }
                    case 1:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.k0(i15);
                            i13 += g0;
                            break;
                        }
                    case 2:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.o0(i15, m1.m(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 3:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.z0(i15, m1.m(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 4:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.m0(i15, m1.l(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 5:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.j0(i15);
                            i13 += g0;
                            break;
                        }
                    case 6:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.i0(i15);
                            i13 += g0;
                            break;
                        }
                    case 7:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.e0(i15);
                            i13 += g0;
                            break;
                        }
                    case 8:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            Object n10 = m1.n(j10, t7);
                            if (n10 instanceof h) {
                                u02 = CodedOutputStream.f0(i15, (h) n10);
                            } else {
                                u02 = CodedOutputStream.u0(i15, (String) n10);
                            }
                            i13 += u02;
                            break;
                        }
                    case 9:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = e1.o(i15, m(i12), m1.n(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 10:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.f0(i15, (h) m1.n(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 11:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.x0(i15, m1.l(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 12:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.h0(i15, m1.l(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 13:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.q0(i15);
                            i13 += g0;
                            break;
                        }
                    case 14:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.r0(i15);
                            i13 += g0;
                            break;
                        }
                    case 15:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.s0(i15, m1.l(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 16:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.t0(i15, m1.m(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 17:
                        if (!p(i12, t7)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.l0(i15, (o0) m1.n(j10, t7), m(i12));
                            i13 += g0;
                            break;
                        }
                    case 18:
                        g0 = e1.h(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 19:
                        g0 = e1.f(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 20:
                        g0 = e1.m(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 21:
                        g0 = e1.x(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 22:
                        g0 = e1.k(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 23:
                        g0 = e1.h(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 24:
                        g0 = e1.f(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 25:
                        g0 = e1.a(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 26:
                        g0 = e1.u(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 27:
                        g0 = e1.p(i15, r(j10, t7), m(i12));
                        i13 += g0;
                        break;
                    case 28:
                        g0 = e1.c(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 29:
                        g0 = e1.v(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 30:
                        g0 = e1.d(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 31:
                        g0 = e1.f(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 32:
                        g0 = e1.h(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 33:
                        g0 = e1.q(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 34:
                        g0 = e1.s(i15, r(j10, t7));
                        i13 += g0;
                        break;
                    case 35:
                        i11 = e1.i((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        i11 = e1.g((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        i11 = e1.n((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        i11 = e1.y((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        i11 = e1.l((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        i11 = e1.i((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        i11 = e1.g((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        i11 = e1.b((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        i11 = e1.w((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        i11 = e1.e((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        i11 = e1.g((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        i11 = e1.i((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        i11 = e1.r((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        i11 = e1.t((List) unsafe.getObject(t7, j10));
                        if (i11 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i10, i11);
                            }
                            w02 = CodedOutputStream.w0(i15);
                            y02 = CodedOutputStream.y0(i11);
                            i13 += y02 + w02 + i11;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        g0 = e1.j(i15, r(j10, t7), m(i12));
                        i13 += g0;
                        break;
                    case 50:
                        g0 = this.f3217q.f(i15, m1.n(j10, t7), l(i12));
                        i13 += g0;
                        break;
                    case 51:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.g0(i15);
                            i13 += g0;
                            break;
                        }
                    case 52:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.k0(i15);
                            i13 += g0;
                            break;
                        }
                    case 53:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.o0(i15, z(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 54:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.z0(i15, z(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 55:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.m0(i15, y(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 56:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.j0(i15);
                            i13 += g0;
                            break;
                        }
                    case 57:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.i0(i15);
                            i13 += g0;
                            break;
                        }
                    case 58:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.e0(i15);
                            i13 += g0;
                            break;
                        }
                    case 59:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            Object n11 = m1.n(j10, t7);
                            if (n11 instanceof h) {
                                u02 = CodedOutputStream.f0(i15, (h) n11);
                            } else {
                                u02 = CodedOutputStream.u0(i15, (String) n11);
                            }
                            i13 += u02;
                            break;
                        }
                    case 60:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = e1.o(i15, m(i12), m1.n(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 61:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.f0(i15, (h) m1.n(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 62:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.x0(i15, y(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 63:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.h0(i15, y(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 64:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.q0(i15);
                            i13 += g0;
                            break;
                        }
                    case 65:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.r0(i15);
                            i13 += g0;
                            break;
                        }
                    case 66:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.s0(i15, y(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 67:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.t0(i15, z(j10, t7));
                            i13 += g0;
                            break;
                        }
                    case 68:
                        if (!q(t7, i15, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.l0(i15, (o0) m1.n(j10, t7), m(i12));
                            i13 += g0;
                            break;
                        }
                }
                i12 += 3;
            } else {
                i1<?, ?> i1Var = this.f3215o;
                return i1Var.h(i1Var.g(t7)) + i13;
            }
        }
    }

    public final boolean p(int i10, Object obj) {
        boolean equals;
        if (this.h) {
            int I = I(i10);
            long j10 = I & 1048575;
            switch ((I & 267386880) >>> 20) {
                case 0:
                    if (m1.j(j10, obj) == 0.0d) {
                        return false;
                    }
                    return true;
                case 1:
                    if (m1.k(j10, obj) == 0.0f) {
                        return false;
                    }
                    return true;
                case 2:
                    if (m1.m(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (m1.m(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (m1.l(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (m1.m(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (m1.l(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return m1.f(j10, obj);
                case 8:
                    Object n10 = m1.n(j10, obj);
                    if (n10 instanceof String) {
                        equals = ((String) n10).isEmpty();
                        break;
                    } else if (n10 instanceof h) {
                        equals = h.f3133b.equals(n10);
                        break;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case 9:
                    if (m1.n(j10, obj) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    equals = h.f3133b.equals(m1.n(j10, obj));
                    break;
                case 11:
                    if (m1.l(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (m1.l(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (m1.l(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (m1.m(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (m1.l(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (m1.m(j10, obj) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (m1.n(j10, obj) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
            return !equals;
        }
        if ((m1.l(r7 & 1048575, obj) & (1 << (this.f3202a[i10 + 2] >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    public final boolean q(T t7, int i10, int i11) {
        if (m1.l(this.f3202a[i11 + 2] & 1048575, t7) == i10) {
            return true;
        }
        return false;
    }

    public final <K, V> void s(Object obj, int i10, Object obj2, o oVar, c1 c1Var) {
        long I = I(i10) & 1048575;
        Object n10 = m1.n(I, obj);
        j0 j0Var = this.f3217q;
        if (n10 == null) {
            n10 = j0Var.d();
            m1.u(obj, I, n10);
        } else if (j0Var.g(n10)) {
            i0 d5 = j0Var.d();
            j0Var.a(d5, n10);
            m1.u(obj, I, d5);
            n10 = d5;
        }
        c1Var.r(j0Var.e(n10), j0Var.c(obj2), oVar);
    }

    public final void t(int i10, Object obj, Object obj2) {
        long I = I(i10) & 1048575;
        if (!p(i10, obj2)) {
            return;
        }
        Object n10 = m1.n(I, obj);
        Object n11 = m1.n(I, obj2);
        if (n10 != null && n11 != null) {
            m1.u(obj, I, y.b(n10, n11));
            G(i10, obj);
        } else if (n11 != null) {
            m1.u(obj, I, n11);
            G(i10, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(int i10, Object obj, Object obj2) {
        int I = I(i10);
        int i11 = this.f3202a[i10];
        long j10 = I & 1048575;
        if (!q(obj2, i11, i10)) {
            return;
        }
        Object n10 = m1.n(j10, obj);
        Object n11 = m1.n(j10, obj2);
        if (n10 != null && n11 != null) {
            m1.u(obj, j10, y.b(n10, n11));
            H(obj, i11, i10);
        } else if (n11 != null) {
            m1.u(obj, j10, n11);
            H(obj, i11, i10);
        }
    }
}
