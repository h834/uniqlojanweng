package com.google.protobuf;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.f1;
import com.google.protobuf.g;
import com.google.protobuf.g0;
import com.google.protobuf.u;
import com.google.protobuf.w;
import com.google.protobuf.z;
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
/* loaded from: classes2.dex */
public final class q0<T> implements c1<T> {

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f10455q = new int[0];

    /* renamed from: r, reason: collision with root package name */
    public static final Unsafe f10456r = l1.p();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f10457a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f10458b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10459c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10460d;

    /* renamed from: e, reason: collision with root package name */
    public final n0 f10461e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10462f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f10463g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f10464i;

    /* renamed from: j, reason: collision with root package name */
    public final int f10465j;

    /* renamed from: k, reason: collision with root package name */
    public final int f10466k;

    /* renamed from: l, reason: collision with root package name */
    public final s0 f10467l;

    /* renamed from: m, reason: collision with root package name */
    public final d0 f10468m;

    /* renamed from: n, reason: collision with root package name */
    public final h1<?, ?> f10469n;

    /* renamed from: o, reason: collision with root package name */
    public final n<?> f10470o;

    /* renamed from: p, reason: collision with root package name */
    public final i0 f10471p;

    public q0(int[] iArr, Object[] objArr, int i10, int i11, n0 n0Var, int[] iArr2, int i12, int i13, s0 s0Var, d0 d0Var, h1 h1Var, n nVar, i0 i0Var) {
        boolean z10;
        this.f10457a = iArr;
        this.f10458b = objArr;
        this.f10459c = i10;
        this.f10460d = i11;
        this.f10463g = n0Var instanceof u;
        if (nVar != null && nVar.e(n0Var)) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f10462f = z10;
        this.h = false;
        this.f10464i = iArr2;
        this.f10465j = i12;
        this.f10466k = i13;
        this.f10467l = s0Var;
        this.f10468m = d0Var;
        this.f10469n = h1Var;
        this.f10470o = nVar;
        this.f10461e = n0Var;
        this.f10471p = i0Var;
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

    public static void N(int i10, Object obj, j jVar) {
        if (obj instanceof String) {
            jVar.f10422a.R0(i10, (String) obj);
        } else {
            jVar.b(i10, (g) obj);
        }
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof u) {
            return ((u) obj).B();
        }
        return true;
    }

    public static q0 v(l0 l0Var, s0 s0Var, d0 d0Var, h1 h1Var, n nVar, i0 i0Var) {
        if (l0Var instanceof a1) {
            return w((a1) l0Var, s0Var, d0Var, h1Var, nVar, i0Var);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> q0<T> w(a1 a1Var, s0 s0Var, d0 d0Var, h1<?, ?> h1Var, n<?> nVar, i0 i0Var) {
        int i10;
        int charAt;
        int charAt2;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char charAt3;
        int i17;
        char charAt4;
        int i18;
        char charAt5;
        int i19;
        char charAt6;
        int i20;
        char charAt7;
        int i21;
        char charAt8;
        int i22;
        char charAt9;
        int i23;
        char charAt10;
        int i24;
        int i25;
        int i26;
        int[] iArr2;
        int i27;
        int i28;
        boolean z10;
        int i29;
        int objectFieldOffset;
        boolean z11;
        int i30;
        int i31;
        int i32;
        int i33;
        Field F;
        char charAt11;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        Object obj;
        Field F2;
        Object obj2;
        Field F3;
        int i40;
        char charAt12;
        int i41;
        char charAt13;
        int i42;
        char charAt14;
        int i43;
        char charAt15;
        String e10 = a1Var.e();
        int length = e10.length();
        char c10 = 55296;
        if (e10.charAt(0) >= 55296) {
            int i44 = 1;
            while (true) {
                i10 = i44 + 1;
                if (e10.charAt(i44) < 55296) {
                    break;
                }
                i44 = i10;
            }
        } else {
            i10 = 1;
        }
        int i45 = i10 + 1;
        int charAt16 = e10.charAt(i10);
        if (charAt16 >= 55296) {
            int i46 = charAt16 & 8191;
            int i47 = 13;
            while (true) {
                i43 = i45 + 1;
                charAt15 = e10.charAt(i45);
                if (charAt15 < 55296) {
                    break;
                }
                i46 |= (charAt15 & 8191) << i47;
                i47 += 13;
                i45 = i43;
            }
            charAt16 = i46 | (charAt15 << i47);
            i45 = i43;
        }
        if (charAt16 == 0) {
            i13 = 0;
            charAt = 0;
            charAt2 = 0;
            i12 = 0;
            i15 = 0;
            i14 = 0;
            iArr = f10455q;
            i11 = 0;
        } else {
            int i48 = i45 + 1;
            int charAt17 = e10.charAt(i45);
            if (charAt17 >= 55296) {
                int i49 = charAt17 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    charAt10 = e10.charAt(i48);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i49 |= (charAt10 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                charAt17 = i49 | (charAt10 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int charAt18 = e10.charAt(i48);
            if (charAt18 >= 55296) {
                int i52 = charAt18 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    charAt9 = e10.charAt(i51);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i52 |= (charAt9 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                charAt18 = i52 | (charAt9 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int charAt19 = e10.charAt(i51);
            if (charAt19 >= 55296) {
                int i55 = charAt19 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    charAt8 = e10.charAt(i54);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i55 |= (charAt8 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                charAt19 = i55 | (charAt8 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            int charAt20 = e10.charAt(i54);
            if (charAt20 >= 55296) {
                int i58 = charAt20 & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    charAt7 = e10.charAt(i57);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i58 |= (charAt7 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                charAt20 = i58 | (charAt7 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            charAt = e10.charAt(i57);
            if (charAt >= 55296) {
                int i61 = charAt & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    charAt6 = e10.charAt(i60);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i61 |= (charAt6 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                charAt = i61 | (charAt6 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            charAt2 = e10.charAt(i60);
            if (charAt2 >= 55296) {
                int i64 = charAt2 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    charAt5 = e10.charAt(i63);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i64 |= (charAt5 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                charAt2 = i64 | (charAt5 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int charAt21 = e10.charAt(i63);
            if (charAt21 >= 55296) {
                int i67 = charAt21 & 8191;
                int i68 = 13;
                while (true) {
                    i17 = i66 + 1;
                    charAt4 = e10.charAt(i66);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i67 |= (charAt4 & 8191) << i68;
                    i68 += 13;
                    i66 = i17;
                }
                charAt21 = i67 | (charAt4 << i68);
                i66 = i17;
            }
            int i69 = i66 + 1;
            int charAt22 = e10.charAt(i66);
            if (charAt22 >= 55296) {
                int i70 = charAt22 & 8191;
                int i71 = 13;
                while (true) {
                    i16 = i69 + 1;
                    charAt3 = e10.charAt(i69);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i70 |= (charAt3 & 8191) << i71;
                    i71 += 13;
                    i69 = i16;
                }
                charAt22 = i70 | (charAt3 << i71);
                i69 = i16;
            }
            int i72 = (charAt17 * 2) + charAt18;
            i11 = charAt17;
            i45 = i69;
            iArr = new int[charAt22 + charAt2 + charAt21];
            i12 = charAt19;
            i13 = i72;
            i14 = charAt22;
            i15 = charAt20;
        }
        Object[] d5 = a1Var.d();
        Class<?> cls = a1Var.b().getClass();
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[charAt * 2];
        int i73 = i14 + charAt2;
        int i74 = i14;
        int i75 = i73;
        int i76 = 0;
        int i77 = 0;
        while (i45 < length) {
            int i78 = i45 + 1;
            int charAt23 = e10.charAt(i45);
            if (charAt23 >= c10) {
                int i79 = charAt23 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i42 = i80 + 1;
                    charAt14 = e10.charAt(i80);
                    if (charAt14 < c10) {
                        break;
                    }
                    i79 |= (charAt14 & 8191) << i81;
                    i81 += 13;
                    i80 = i42;
                }
                charAt23 = i79 | (charAt14 << i81);
                i24 = i42;
            } else {
                i24 = i78;
            }
            int i82 = i24 + 1;
            int charAt24 = e10.charAt(i24);
            if (charAt24 >= c10) {
                int i83 = charAt24 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i41 = i84 + 1;
                    charAt13 = e10.charAt(i84);
                    i25 = length;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i83 |= (charAt13 & 8191) << i85;
                    i85 += 13;
                    i84 = i41;
                    length = i25;
                }
                charAt24 = i83 | (charAt13 << i85);
                i26 = i41;
            } else {
                i25 = length;
                i26 = i82;
            }
            int i86 = charAt24 & 255;
            int i87 = i14;
            if ((charAt24 & 1024) != 0) {
                iArr[i77] = i76;
                i77++;
            }
            int i88 = i15;
            Unsafe unsafe = f10456r;
            if (i86 >= 51) {
                int i89 = i26 + 1;
                int charAt25 = e10.charAt(i26);
                if (charAt25 >= 55296) {
                    int i90 = charAt25 & 8191;
                    int i91 = i89;
                    int i92 = 13;
                    while (true) {
                        i40 = i91 + 1;
                        charAt12 = e10.charAt(i91);
                        i27 = i12;
                        if (charAt12 < 55296) {
                            break;
                        }
                        i90 |= (charAt12 & 8191) << i92;
                        i92 += 13;
                        i91 = i40;
                        i12 = i27;
                    }
                    charAt25 = i90 | (charAt12 << i92);
                    i38 = i40;
                } else {
                    i27 = i12;
                    i38 = i89;
                }
                int i93 = i86 - 51;
                int i94 = i38;
                if (i93 != 9 && i93 != 17) {
                    if (i93 == 12 && (a1Var.c().equals(x0.PROTO2) || (charAt24 & 2048) != 0)) {
                        i39 = i13 + 1;
                        objArr[((i76 / 3) * 2) + 1] = d5[i13];
                    }
                    int i95 = charAt25 * 2;
                    obj = d5[i95];
                    if (!(obj instanceof Field)) {
                        F2 = (Field) obj;
                    } else {
                        F2 = F(cls, (String) obj);
                        d5[i95] = F2;
                    }
                    iArr2 = iArr3;
                    int i96 = i13;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(F2);
                    int i97 = i95 + 1;
                    obj2 = d5[i97];
                    if (!(obj2 instanceof Field)) {
                        F3 = (Field) obj2;
                    } else {
                        F3 = F(cls, (String) obj2);
                        d5[i97] = F3;
                    }
                    i30 = (int) unsafe.objectFieldOffset(F3);
                    i33 = i96;
                    i32 = 0;
                    i28 = charAt23;
                    i45 = i94;
                } else {
                    i39 = i13 + 1;
                    objArr[((i76 / 3) * 2) + 1] = d5[i13];
                }
                i13 = i39;
                int i952 = charAt25 * 2;
                obj = d5[i952];
                if (!(obj instanceof Field)) {
                }
                iArr2 = iArr3;
                int i962 = i13;
                objectFieldOffset = (int) unsafe.objectFieldOffset(F2);
                int i972 = i952 + 1;
                obj2 = d5[i972];
                if (!(obj2 instanceof Field)) {
                }
                i30 = (int) unsafe.objectFieldOffset(F3);
                i33 = i962;
                i32 = 0;
                i28 = charAt23;
                i45 = i94;
            } else {
                iArr2 = iArr3;
                i27 = i12;
                int i98 = i13 + 1;
                Field F4 = F(cls, (String) d5[i13]);
                if (i86 != 9 && i86 != 17) {
                    if (i86 != 27 && i86 != 49) {
                        if (i86 != 12 && i86 != 30 && i86 != 44) {
                            if (i86 == 50) {
                                int i99 = i74 + 1;
                                iArr[i74] = i76;
                                int i100 = (i76 / 3) * 2;
                                int i101 = i98 + 1;
                                objArr[i100] = d5[i98];
                                if ((charAt24 & 2048) != 0) {
                                    int i102 = i101 + 1;
                                    objArr[i100 + 1] = d5[i101];
                                    i28 = charAt23;
                                    i29 = i102;
                                    i74 = i99;
                                    z10 = true;
                                } else {
                                    i74 = i99;
                                    z10 = true;
                                    i28 = charAt23;
                                    i29 = i101;
                                }
                            } else {
                                i28 = charAt23;
                            }
                        } else {
                            i28 = charAt23;
                            if (a1Var.c() == x0.PROTO2 || (charAt24 & 2048) != 0) {
                                z10 = true;
                                i34 = i98 + 1;
                                objArr[((i76 / 3) * 2) + 1] = d5[i98];
                            }
                        }
                        i29 = i98;
                        z10 = true;
                    } else {
                        i28 = charAt23;
                        z10 = true;
                        i34 = i98 + 1;
                        objArr[((i76 / 3) * 2) + 1] = d5[i98];
                    }
                    i29 = i34;
                } else {
                    i28 = charAt23;
                    z10 = true;
                    objArr[((i76 / 3) * 2) + 1] = F4.getType();
                    i29 = i98;
                }
                objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                if ((charAt24 & 4096) != 0) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (z11 && i86 <= 17) {
                    int i103 = i26 + 1;
                    int charAt26 = e10.charAt(i26);
                    if (charAt26 >= 55296) {
                        int i104 = charAt26 & 8191;
                        int i105 = 13;
                        while (true) {
                            i31 = i103 + 1;
                            charAt11 = e10.charAt(i103);
                            if (charAt11 < 55296) {
                                break;
                            }
                            i104 |= (charAt11 & 8191) << i105;
                            i105 += 13;
                            i103 = i31;
                        }
                        charAt26 = i104 | (charAt11 << i105);
                    } else {
                        i31 = i103;
                    }
                    int i106 = (charAt26 / 32) + (i11 * 2);
                    Object obj3 = d5[i106];
                    if (obj3 instanceof Field) {
                        F = (Field) obj3;
                    } else {
                        F = F(cls, (String) obj3);
                        d5[i106] = F;
                    }
                    i30 = (int) unsafe.objectFieldOffset(F);
                    i32 = charAt26 % 32;
                } else {
                    i30 = 1048575;
                    i31 = i26;
                    i32 = 0;
                }
                if (i86 >= 18 && i86 <= 49) {
                    iArr[i75] = objectFieldOffset;
                    i75++;
                }
                i33 = i29;
                i45 = i31;
            }
            int i107 = i76 + 1;
            iArr2[i76] = i28;
            int i108 = i107 + 1;
            String str = e10;
            if ((charAt24 & 512) != 0) {
                i35 = 536870912;
            } else {
                i35 = 0;
            }
            Class<?> cls2 = cls;
            if ((charAt24 & 256) != 0) {
                i36 = 268435456;
            } else {
                i36 = 0;
            }
            int i109 = i35 | i36;
            if ((charAt24 & 2048) != 0) {
                i37 = Integer.MIN_VALUE;
            } else {
                i37 = 0;
            }
            iArr2[i107] = i109 | i37 | (i86 << 20) | objectFieldOffset;
            iArr2[i108] = (i32 << 20) | i30;
            i76 = i108 + 1;
            i13 = i33;
            iArr3 = iArr2;
            i14 = i87;
            e10 = str;
            cls = cls2;
            length = i25;
            i15 = i88;
            i12 = i27;
            c10 = 55296;
        }
        int i110 = i15;
        int i111 = i14;
        int[] iArr4 = iArr3;
        n0 b9 = a1Var.b();
        a1Var.c();
        return new q0<>(iArr4, objArr, i12, i110, b9, iArr, i111, i73, s0Var, d0Var, h1Var, nVar, i0Var);
    }

    public static long x(int i10) {
        return i10 & 1048575;
    }

    public static int y(long j10, Object obj) {
        return ((Integer) l1.o(j10, obj)).intValue();
    }

    public static long z(long j10, Object obj) {
        return ((Long) l1.o(j10, obj)).longValue();
    }

    public final int A(int i10) {
        if (i10 < this.f10459c || i10 > this.f10460d) {
            return -1;
        }
        int[] iArr = this.f10457a;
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

    public final <E> void B(Object obj, long j10, b1 b1Var, c1<E> c1Var, m mVar) {
        int v4;
        List c10 = this.f10468m.c(j10, obj);
        i iVar = (i) b1Var;
        int i10 = iVar.f10412b;
        if ((i10 & 7) != 3) {
            int i11 = InvalidProtocolBufferException.f10326c;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            E newInstance = c1Var.newInstance();
            iVar.b(newInstance, c1Var, mVar);
            c1Var.b(newInstance);
            c10.add(newInstance);
            h hVar = iVar.f10411a;
            if (!hVar.c() && iVar.f10414d == 0) {
                v4 = hVar.v();
            } else {
                return;
            }
        } while (v4 == i10);
        iVar.f10414d = v4;
    }

    public final <E> void C(Object obj, int i10, b1 b1Var, c1<E> c1Var, m mVar) {
        int v4;
        List c10 = this.f10468m.c(i10 & 1048575, obj);
        i iVar = (i) b1Var;
        int i11 = iVar.f10412b;
        if ((i11 & 7) != 2) {
            int i12 = InvalidProtocolBufferException.f10326c;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            E newInstance = c1Var.newInstance();
            iVar.c(newInstance, c1Var, mVar);
            c1Var.b(newInstance);
            c10.add(newInstance);
            h hVar = iVar.f10411a;
            if (!hVar.c() && iVar.f10414d == 0) {
                v4 = hVar.v();
            } else {
                return;
            }
        } while (v4 == i11);
        iVar.f10414d = v4;
    }

    public final void D(int i10, b1 b1Var, Object obj) {
        boolean z10;
        if ((536870912 & i10) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i iVar = (i) b1Var;
            iVar.w(2);
            l1.v(obj, i10 & 1048575, iVar.f10411a.u());
        } else {
            if (this.f10463g) {
                i iVar2 = (i) b1Var;
                iVar2.w(2);
                l1.v(obj, i10 & 1048575, iVar2.f10411a.t());
                return;
            }
            l1.v(obj, i10 & 1048575, ((i) b1Var).e());
        }
    }

    public final void E(int i10, b1 b1Var, Object obj) {
        boolean z10;
        if ((536870912 & i10) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        d0 d0Var = this.f10468m;
        if (z10) {
            ((i) b1Var).s(d0Var.c(i10 & 1048575, obj), true);
        } else {
            ((i) b1Var).s(d0Var.c(i10 & 1048575, obj), false);
        }
    }

    public final void G(int i10, Object obj) {
        int i11 = this.f10457a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        l1.t(obj, (1 << (i11 >>> 20)) | l1.m(j10, obj), j10);
    }

    public final void H(T t7, int i10, int i11) {
        l1.t(t7, i10, this.f10457a[i11 + 2] & 1048575);
    }

    public final void I(int i10, Object obj, n0 n0Var) {
        f10456r.putObject(obj, K(i10) & 1048575, n0Var);
        G(i10, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(Object obj, int i10, int i11, n0 n0Var) {
        f10456r.putObject(obj, K(i11) & 1048575, n0Var);
        H(obj, i10, i11);
    }

    public final int K(int i10) {
        return this.f10457a[i10 + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(Object obj, j jVar) {
        Map.Entry<?, Object> entry;
        Iterator<Map.Entry<?, Object>> it;
        int length;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        Map.Entry<?, Object> entry2;
        int i14;
        n<?> nVar;
        Iterator<Map.Entry<?, Object>> it2;
        Map.Entry<?, Object> entry3;
        int i15;
        int i16;
        boolean z10 = this.f10462f;
        n<?> nVar2 = this.f10470o;
        if (z10) {
            q<?> c10 = nVar2.c(obj);
            if (!c10.h()) {
                Iterator<Map.Entry<?, Object>> k10 = c10.k();
                entry = k10.next();
                it = k10;
                int[] iArr2 = this.f10457a;
                length = iArr2.length;
                int i17 = 0;
                int i18 = 1048575;
                i10 = 0;
                while (i10 < length) {
                    int K = K(i10);
                    int i19 = iArr2[i10];
                    int i20 = (K & 267386880) >>> 20;
                    Unsafe unsafe = f10456r;
                    if (i20 <= 17) {
                        int i21 = iArr2[i10 + 2];
                        int i22 = i17;
                        Map.Entry<?, Object> entry4 = entry;
                        int i23 = i21 & 1048575;
                        if (i23 != i18) {
                            iArr = iArr2;
                            i12 = length;
                            if (i23 == 1048575) {
                                i16 = 0;
                            } else {
                                i16 = unsafe.getInt(obj, i23);
                            }
                            i18 = i23;
                        } else {
                            iArr = iArr2;
                            i12 = length;
                            i16 = i22;
                        }
                        i11 = i16;
                        i14 = 1 << (i21 >>> 20);
                        i13 = i18;
                        entry2 = entry4;
                    } else {
                        i11 = i17;
                        iArr = iArr2;
                        i12 = length;
                        i13 = i18;
                        entry2 = entry;
                        i14 = 0;
                    }
                    while (entry2 != null) {
                        nVar2.a(entry2);
                        if (i19 >= 0) {
                            nVar2.j(entry2);
                            if (it.hasNext()) {
                                entry2 = it.next();
                            } else {
                                entry2 = null;
                            }
                        } else {
                            long j10 = K & 1048575;
                            switch (i20) {
                                case 0:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (!n(obj, i15, i13, i11, i14)) {
                                        break;
                                    } else {
                                        jVar.c(l1.k(j10, obj), i19);
                                        continue;
                                        continue;
                                    }
                                case 1:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.g(i19, l1.l(j10, obj));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 2:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.j(i19, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 3:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.r(i19, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 4:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.i(i19, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 5:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.f(i19, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 6:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.e(i19, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 7:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.a(i19, l1.g(j10, obj));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 8:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        N(i19, unsafe.getObject(obj, j10), jVar);
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 9:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.k(i19, l(i15), unsafe.getObject(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 10:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.b(i19, (g) unsafe.getObject(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 11:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.q(i19, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 12:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.d(i19, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 13:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.m(i19, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 14:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.n(i19, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 15:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.o(i19, unsafe.getInt(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 16:
                                    nVar = nVar2;
                                    it2 = it;
                                    entry3 = entry2;
                                    i15 = i10;
                                    if (n(obj, i15, i13, i11, i14)) {
                                        jVar.p(i19, unsafe.getLong(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 17:
                                    nVar = nVar2;
                                    entry3 = entry2;
                                    it2 = it;
                                    i15 = i10;
                                    if (n(obj, i10, i13, i11, i14)) {
                                        jVar.h(i19, l(i15), unsafe.getObject(obj, j10));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 18:
                                    d1.F(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 19:
                                    d1.J(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 20:
                                    d1.M(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 21:
                                    d1.U(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 22:
                                    d1.L(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 23:
                                    d1.I(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 24:
                                    d1.H(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 25:
                                    d1.D(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 26:
                                    d1.S(iArr[i10], (List) unsafe.getObject(obj, j10), jVar);
                                    break;
                                case 27:
                                    d1.N(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, l(i10));
                                    break;
                                case 28:
                                    d1.E(iArr[i10], (List) unsafe.getObject(obj, j10), jVar);
                                    break;
                                case 29:
                                    d1.T(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 30:
                                    d1.G(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 31:
                                    d1.O(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 32:
                                    d1.P(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 33:
                                    d1.Q(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 34:
                                    d1.R(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, false);
                                    break;
                                case 35:
                                    d1.F(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 36:
                                    d1.J(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 37:
                                    d1.M(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 38:
                                    d1.U(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 39:
                                    d1.L(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 40:
                                    d1.I(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 41:
                                    d1.H(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 42:
                                    d1.D(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 43:
                                    d1.T(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 44:
                                    d1.G(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 45:
                                    d1.O(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 46:
                                    d1.P(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 47:
                                    d1.Q(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 48:
                                    d1.R(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, true);
                                    break;
                                case 49:
                                    d1.K(iArr[i10], (List) unsafe.getObject(obj, j10), jVar, l(i10));
                                    break;
                                case 50:
                                    M(jVar, i19, unsafe.getObject(obj, j10), i10);
                                    break;
                                case 51:
                                    if (p(obj, i19, i10)) {
                                        jVar.c(((Double) l1.o(j10, obj)).doubleValue(), i19);
                                        break;
                                    }
                                    break;
                                case 52:
                                    if (p(obj, i19, i10)) {
                                        jVar.g(i19, ((Float) l1.o(j10, obj)).floatValue());
                                        break;
                                    }
                                    break;
                                case 53:
                                    if (p(obj, i19, i10)) {
                                        jVar.j(i19, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 54:
                                    if (p(obj, i19, i10)) {
                                        jVar.r(i19, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 55:
                                    if (p(obj, i19, i10)) {
                                        jVar.i(i19, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 56:
                                    if (p(obj, i19, i10)) {
                                        jVar.f(i19, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 57:
                                    if (p(obj, i19, i10)) {
                                        jVar.e(i19, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 58:
                                    if (p(obj, i19, i10)) {
                                        jVar.a(i19, ((Boolean) l1.o(j10, obj)).booleanValue());
                                        break;
                                    }
                                    break;
                                case 59:
                                    if (p(obj, i19, i10)) {
                                        N(i19, unsafe.getObject(obj, j10), jVar);
                                        break;
                                    }
                                    break;
                                case 60:
                                    if (p(obj, i19, i10)) {
                                        jVar.k(i19, l(i10), unsafe.getObject(obj, j10));
                                        break;
                                    }
                                    break;
                                case 61:
                                    if (p(obj, i19, i10)) {
                                        jVar.b(i19, (g) unsafe.getObject(obj, j10));
                                        break;
                                    }
                                    break;
                                case 62:
                                    if (p(obj, i19, i10)) {
                                        jVar.q(i19, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 63:
                                    if (p(obj, i19, i10)) {
                                        jVar.d(i19, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 64:
                                    if (p(obj, i19, i10)) {
                                        jVar.m(i19, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 65:
                                    if (p(obj, i19, i10)) {
                                        jVar.n(i19, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 66:
                                    if (p(obj, i19, i10)) {
                                        jVar.o(i19, y(j10, obj));
                                        break;
                                    }
                                    break;
                                case 67:
                                    if (p(obj, i19, i10)) {
                                        jVar.p(i19, z(j10, obj));
                                        break;
                                    }
                                    break;
                                case 68:
                                    if (p(obj, i19, i10)) {
                                        jVar.h(i19, l(i10), unsafe.getObject(obj, j10));
                                        break;
                                    }
                                    break;
                            }
                            nVar = nVar2;
                            it2 = it;
                            entry3 = entry2;
                            i15 = i10;
                            i10 = i15 + 3;
                            i18 = i13;
                            nVar2 = nVar;
                            i17 = i11;
                            entry = entry3;
                            iArr2 = iArr;
                            length = i12;
                            it = it2;
                        }
                    }
                    long j102 = K & 1048575;
                    switch (i20) {
                    }
                    nVar = nVar2;
                    it2 = it;
                    entry3 = entry2;
                    i15 = i10;
                    i10 = i15 + 3;
                    i18 = i13;
                    nVar2 = nVar;
                    i17 = i11;
                    entry = entry3;
                    iArr2 = iArr;
                    length = i12;
                    it = it2;
                }
                n<?> nVar3 = nVar2;
                Iterator<Map.Entry<?, Object>> it3 = it;
                while (entry != null) {
                    n<?> nVar4 = nVar3;
                    nVar4.j(entry);
                    if (it3.hasNext()) {
                        entry = it3.next();
                        nVar3 = nVar4;
                    } else {
                        nVar3 = nVar4;
                        entry = null;
                    }
                }
                h1<?, ?> h1Var = this.f10469n;
                h1Var.s(h1Var.g(obj), jVar);
            }
        }
        entry = null;
        it = null;
        int[] iArr22 = this.f10457a;
        length = iArr22.length;
        int i172 = 0;
        int i182 = 1048575;
        i10 = 0;
        while (i10 < length) {
        }
        n<?> nVar32 = nVar2;
        Iterator<Map.Entry<?, Object>> it32 = it;
        while (entry != null) {
        }
        h1<?, ?> h1Var2 = this.f10469n;
        h1Var2.s(h1Var2.g(obj), jVar);
    }

    public final void M(j jVar, int i10, Object obj, int i11) {
        if (obj != null) {
            Object obj2 = this.f10458b[(i11 / 3) * 2];
            i0 i0Var = this.f10471p;
            g0.a<?, ?> c10 = i0Var.c(obj2);
            h0 h = i0Var.h(obj);
            CodedOutputStream codedOutputStream = jVar.f10422a;
            codedOutputStream.getClass();
            for (Map.Entry entry : h.entrySet()) {
                codedOutputStream.T0(i10, 2);
                codedOutputStream.V0(g0.a(c10, entry.getKey(), entry.getValue()));
                Object key = entry.getKey();
                Object value = entry.getValue();
                q.p(codedOutputStream, c10.f10388a, 1, key);
                q.p(codedOutputStream, c10.f10390c, 2, value);
            }
        }
    }

    @Override // com.google.protobuf.c1
    public final void a(T t7, T t10) {
        if (o(t7)) {
            t10.getClass();
            int i10 = 0;
            while (true) {
                int[] iArr = this.f10457a;
                if (i10 < iArr.length) {
                    int K = K(i10);
                    long j10 = 1048575 & K;
                    int i11 = iArr[i10];
                    switch ((K & 267386880) >>> 20) {
                        case 0:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.f10433c.m(t7, j10, l1.k(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 1:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.f10433c.n(t7, j10, l1.l(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 2:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.u(t7, j10, l1.n(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 3:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.u(t7, j10, l1.n(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 4:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.t(t7, l1.m(j10, t10), j10);
                                G(i10, t7);
                                break;
                            }
                        case 5:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.u(t7, j10, l1.n(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 6:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.t(t7, l1.m(j10, t10), j10);
                                G(i10, t7);
                                break;
                            }
                        case 7:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.f10433c.k(t7, j10, l1.g(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 8:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.v(t7, j10, l1.o(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 9:
                            r(i10, t7, t10);
                            break;
                        case 10:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.v(t7, j10, l1.o(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 11:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.t(t7, l1.m(j10, t10), j10);
                                G(i10, t7);
                                break;
                            }
                        case 12:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.t(t7, l1.m(j10, t10), j10);
                                G(i10, t7);
                                break;
                            }
                        case 13:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.t(t7, l1.m(j10, t10), j10);
                                G(i10, t7);
                                break;
                            }
                        case 14:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.u(t7, j10, l1.n(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 15:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.t(t7, l1.m(j10, t10), j10);
                                G(i10, t7);
                                break;
                            }
                        case 16:
                            if (!m(i10, t10)) {
                                break;
                            } else {
                                l1.u(t7, j10, l1.n(j10, t10));
                                G(i10, t7);
                                break;
                            }
                        case 17:
                            r(i10, t7, t10);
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
                            this.f10468m.b(t7, j10, t10);
                            break;
                        case 50:
                            Class<?> cls = d1.f10343a;
                            l1.v(t7, j10, this.f10471p.a(l1.o(j10, t7), l1.o(j10, t10)));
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
                            if (!p(t10, i11, i10)) {
                                break;
                            } else {
                                l1.v(t7, j10, l1.o(j10, t10));
                                H(t7, i11, i10);
                                break;
                            }
                        case 60:
                            s(i10, t7, t10);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (!p(t10, i11, i10)) {
                                break;
                            } else {
                                l1.v(t7, j10, l1.o(j10, t10));
                                H(t7, i11, i10);
                                break;
                            }
                        case 68:
                            s(i10, t7, t10);
                            break;
                    }
                    i10 += 3;
                } else {
                    Class<?> cls2 = d1.f10343a;
                    h1<?, ?> h1Var = this.f10469n;
                    h1Var.o(t7, h1Var.k(h1Var.g(t7), h1Var.g(t10)));
                    if (this.f10462f) {
                        d1.A(this.f10470o, t7, t10);
                        return;
                    }
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException(a2.p.i("Mutating immutable message: ", t7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.c1
    public final void b(T t7) {
        if (!o(t7)) {
            return;
        }
        if (t7 instanceof u) {
            u uVar = (u) t7;
            uVar.u();
            uVar.t();
            uVar.C();
        }
        int[] iArr = this.f10457a;
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int K = K(i10);
            long j10 = 1048575 & K;
            int i11 = (K & 267386880) >>> 20;
            Unsafe unsafe = f10456r;
            if (i11 != 9) {
                if (i11 != 60 && i11 != 68) {
                    switch (i11) {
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
                            this.f10468m.a(j10, t7);
                            break;
                        case 50:
                            Object object = unsafe.getObject(t7, j10);
                            if (object != null) {
                                unsafe.putObject(t7, j10, this.f10471p.b(object));
                                break;
                            } else {
                                break;
                            }
                    }
                } else if (p(t7, iArr[i10], i10)) {
                    l(i10).b(unsafe.getObject(t7, j10));
                }
            }
            if (m(i10, t7)) {
                l(i10).b(unsafe.getObject(t7, j10));
            }
        }
        this.f10469n.j(t7);
        if (this.f10462f) {
            this.f10470o.f(t7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.google.protobuf.c1] */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.google.protobuf.c1] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.protobuf.c1] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.google.protobuf.c1] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    @Override // com.google.protobuf.c1
    public final boolean c(T t7) {
        int i10;
        int i11;
        boolean z10;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            boolean z11 = true;
            if (i14 < this.f10465j) {
                int i15 = this.f10464i[i14];
                int[] iArr = this.f10457a;
                int i16 = iArr[i15];
                int K = K(i15);
                int i17 = iArr[i15 + 2];
                int i18 = i17 & 1048575;
                int i19 = 1 << (i17 >>> 20);
                if (i18 != i12) {
                    if (i18 != 1048575) {
                        i13 = f10456r.getInt(t7, i18);
                    }
                    i11 = i13;
                    i10 = i18;
                } else {
                    i10 = i12;
                    i11 = i13;
                }
                if ((268435456 & K) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && !n(t7, i15, i10, i11, i19)) {
                    return false;
                }
                int i20 = (267386880 & K) >>> 20;
                if (i20 != 9 && i20 != 17) {
                    if (i20 != 27) {
                        if (i20 != 60 && i20 != 68) {
                            if (i20 != 49) {
                                if (i20 != 50) {
                                    continue;
                                } else {
                                    Object o10 = l1.o(K & 1048575, t7);
                                    i0 i0Var = this.f10471p;
                                    h0 h = i0Var.h(o10);
                                    if (!h.isEmpty()) {
                                        if (i0Var.c(this.f10458b[(i15 / 3) * 2]).f10390c.getJavaType() == p1.MESSAGE) {
                                            Iterator it = h.values().iterator();
                                            ?? r1 = 0;
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                Object next = it.next();
                                                r1 = r1;
                                                if (r1 == 0) {
                                                    r1 = y0.f10492c.a(next.getClass());
                                                }
                                                if (!r1.c(next)) {
                                                    z11 = false;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    if (!z11) {
                                        return false;
                                    }
                                }
                            }
                        } else if (p(t7, i16, i15) && !l(i15).c(l1.o(K & 1048575, t7))) {
                            return false;
                        }
                    }
                    List list = (List) l1.o(K & 1048575, t7);
                    if (!list.isEmpty()) {
                        ?? l10 = l(i15);
                        int i21 = 0;
                        while (true) {
                            if (i21 >= list.size()) {
                                break;
                            }
                            if (!l10.c(list.get(i21))) {
                                z11 = false;
                                break;
                            }
                            i21++;
                        }
                    }
                    if (!z11) {
                        return false;
                    }
                } else if (n(t7, i15, i10, i11, i19) && !l(i15).c(l1.o(K & 1048575, t7))) {
                    return false;
                }
                i14++;
                i12 = i10;
                i13 = i11;
            } else {
                if (this.f10462f && !this.f10470o.c(t7).i()) {
                    return false;
                }
                return true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (com.google.protobuf.d1.B(com.google.protobuf.l1.o(r7, r11), com.google.protobuf.l1.o(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (com.google.protobuf.d1.B(com.google.protobuf.l1.o(r7, r11), com.google.protobuf.l1.o(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (com.google.protobuf.l1.n(r7, r11) == com.google.protobuf.l1.n(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (com.google.protobuf.l1.m(r7, r11) == com.google.protobuf.l1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        if (com.google.protobuf.l1.n(r7, r11) == com.google.protobuf.l1.n(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
    
        if (com.google.protobuf.l1.m(r7, r11) == com.google.protobuf.l1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cd, code lost:
    
        if (com.google.protobuf.l1.m(r7, r11) == com.google.protobuf.l1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00df, code lost:
    
        if (com.google.protobuf.l1.m(r7, r11) == com.google.protobuf.l1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f5, code lost:
    
        if (com.google.protobuf.d1.B(com.google.protobuf.l1.o(r7, r11), com.google.protobuf.l1.o(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010b, code lost:
    
        if (com.google.protobuf.d1.B(com.google.protobuf.l1.o(r7, r11), com.google.protobuf.l1.o(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0121, code lost:
    
        if (com.google.protobuf.d1.B(com.google.protobuf.l1.o(r7, r11), com.google.protobuf.l1.o(r7, r12)) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0133, code lost:
    
        if (com.google.protobuf.l1.g(r7, r11) == com.google.protobuf.l1.g(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0145, code lost:
    
        if (com.google.protobuf.l1.m(r7, r11) == com.google.protobuf.l1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (com.google.protobuf.l1.n(r7, r11) == com.google.protobuf.l1.n(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016b, code lost:
    
        if (com.google.protobuf.l1.m(r7, r11) == com.google.protobuf.l1.m(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017e, code lost:
    
        if (com.google.protobuf.l1.n(r7, r11) == com.google.protobuf.l1.n(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0191, code lost:
    
        if (com.google.protobuf.l1.n(r7, r11) == com.google.protobuf.l1.n(r7, r12)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01aa, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.protobuf.l1.l(r7, r11)) == java.lang.Float.floatToIntBits(com.google.protobuf.l1.l(r7, r12))) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c5, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.protobuf.l1.k(r7, r11)) == java.lang.Double.doubleToLongBits(com.google.protobuf.l1.k(r7, r12))) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cc A[LOOP:0: B:2:0x0005->B:89:0x01cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb A[SYNTHETIC] */
    @Override // com.google.protobuf.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(T t7, T t10) {
        boolean z10;
        int[] iArr = this.f10457a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 < length) {
                int K = K(i10);
                long j10 = K & 1048575;
                switch ((K & 267386880) >>> 20) {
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
                        z11 = d1.B(l1.o(j10, t7), l1.o(j10, t10));
                        if (z11) {
                        }
                        break;
                    case 50:
                        z11 = d1.B(l1.o(j10, t7), l1.o(j10, t10));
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
                        if (l1.m(j11, t7) == l1.m(j11, t10)) {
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
                h1<?, ?> h1Var = this.f10469n;
                if (!h1Var.g(t7).equals(h1Var.g(t10))) {
                    return false;
                }
                if (!this.f10462f) {
                    return true;
                }
                n<?> nVar = this.f10470o;
                return nVar.c(t7).equals(nVar.c(t10));
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0059. Please report as an issue. */
    @Override // com.google.protobuf.c1
    public final int e(T t7) {
        int i10;
        int i11;
        int i12;
        int g0;
        int u02;
        int i13;
        int w02;
        int y02;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = this.f10457a;
            if (i17 < iArr.length) {
                int K = K(i17);
                int i19 = (267386880 & K) >>> 20;
                int i20 = iArr[i17];
                int i21 = iArr[i17 + 2];
                int i22 = i21 & i14;
                Unsafe unsafe = f10456r;
                if (i19 <= 17) {
                    if (i22 != i15) {
                        if (i22 == i14) {
                            i16 = 0;
                        } else {
                            i16 = unsafe.getInt(t7, i22);
                        }
                        i15 = i22;
                    }
                    i10 = i15;
                    i11 = i16;
                    i12 = 1 << (i21 >>> 20);
                } else {
                    i10 = i15;
                    i11 = i16;
                    i12 = 0;
                }
                long j10 = K & i14;
                if (i19 < r.DOUBLE_LIST_PACKED.id() || i19 > r.SINT64_LIST_PACKED.id()) {
                    i22 = 0;
                }
                boolean z10 = this.h;
                switch (i19) {
                    case 0:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.g0(i20);
                            i18 += g0;
                            break;
                        }
                    case 1:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.k0(i20);
                            i18 += g0;
                            break;
                        }
                    case 2:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.o0(i20, unsafe.getLong(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 3:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.z0(i20, unsafe.getLong(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 4:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.m0(i20, unsafe.getInt(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 5:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.j0(i20);
                            i18 += g0;
                            break;
                        }
                    case 6:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.i0(i20);
                            i18 += g0;
                            break;
                        }
                    case 7:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.e0(i20);
                            i18 += g0;
                            break;
                        }
                    case 8:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            Object object = unsafe.getObject(t7, j10);
                            if (object instanceof g) {
                                u02 = CodedOutputStream.f0(i20, (g) object);
                            } else {
                                u02 = CodedOutputStream.u0(i20, (String) object);
                            }
                            i18 = u02 + i18;
                            break;
                        }
                    case 9:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = d1.o(i20, l(i17), unsafe.getObject(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 10:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.f0(i20, (g) unsafe.getObject(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 11:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.x0(i20, unsafe.getInt(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 12:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.h0(i20, unsafe.getInt(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 13:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.q0(i20);
                            i18 += g0;
                            break;
                        }
                    case 14:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.r0(i20);
                            i18 += g0;
                            break;
                        }
                    case 15:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.s0(i20, unsafe.getInt(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 16:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.t0(i20, unsafe.getLong(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 17:
                        if (!n(t7, i17, i10, i11, i12)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.l0(i20, (n0) unsafe.getObject(t7, j10), l(i17));
                            i18 += g0;
                            break;
                        }
                    case 18:
                        g0 = d1.h(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 19:
                        g0 = d1.f(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 20:
                        g0 = d1.m(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 21:
                        g0 = d1.x(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 22:
                        g0 = d1.k(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 23:
                        g0 = d1.h(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 24:
                        g0 = d1.f(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 25:
                        g0 = d1.a(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 26:
                        g0 = d1.u(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 27:
                        g0 = d1.p(i20, (List) unsafe.getObject(t7, j10), l(i17));
                        i18 += g0;
                        break;
                    case 28:
                        g0 = d1.c(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 29:
                        g0 = d1.v(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 30:
                        g0 = d1.d(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 31:
                        g0 = d1.f(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 32:
                        g0 = d1.h(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 33:
                        g0 = d1.q(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 34:
                        g0 = d1.s(i20, (List) unsafe.getObject(t7, j10));
                        i18 += g0;
                        break;
                    case 35:
                        i13 = d1.i((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        i13 = d1.g((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        i13 = d1.n((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        i13 = d1.y((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        i13 = d1.l((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        i13 = d1.i((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        i13 = d1.g((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        i13 = d1.b((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        i13 = d1.w((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        i13 = d1.e((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        i13 = d1.g((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        i13 = d1.i((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        i13 = d1.r((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        i13 = d1.t((List) unsafe.getObject(t7, j10));
                        if (i13 > 0) {
                            if (z10) {
                                unsafe.putInt(t7, i22, i13);
                            }
                            w02 = CodedOutputStream.w0(i20);
                            y02 = CodedOutputStream.y0(i13);
                            i18 = y02 + w02 + i13 + i18;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        g0 = d1.j(i20, (List) unsafe.getObject(t7, j10), l(i17));
                        i18 += g0;
                        break;
                    case 50:
                        g0 = this.f10471p.f(i20, unsafe.getObject(t7, j10), this.f10458b[(i17 / 3) * 2]);
                        i18 += g0;
                        break;
                    case 51:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.g0(i20);
                            i18 += g0;
                            break;
                        }
                    case 52:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.k0(i20);
                            i18 += g0;
                            break;
                        }
                    case 53:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.o0(i20, z(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 54:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.z0(i20, z(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 55:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.m0(i20, y(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 56:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.j0(i20);
                            i18 += g0;
                            break;
                        }
                    case 57:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.i0(i20);
                            i18 += g0;
                            break;
                        }
                    case 58:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.e0(i20);
                            i18 += g0;
                            break;
                        }
                    case 59:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            Object object2 = unsafe.getObject(t7, j10);
                            if (object2 instanceof g) {
                                u02 = CodedOutputStream.f0(i20, (g) object2);
                            } else {
                                u02 = CodedOutputStream.u0(i20, (String) object2);
                            }
                            i18 = u02 + i18;
                            break;
                        }
                    case 60:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = d1.o(i20, l(i17), unsafe.getObject(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 61:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.f0(i20, (g) unsafe.getObject(t7, j10));
                            i18 += g0;
                            break;
                        }
                    case 62:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.x0(i20, y(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 63:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.h0(i20, y(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 64:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.q0(i20);
                            i18 += g0;
                            break;
                        }
                    case 65:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.r0(i20);
                            i18 += g0;
                            break;
                        }
                    case 66:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.s0(i20, y(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 67:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.t0(i20, z(j10, t7));
                            i18 += g0;
                            break;
                        }
                    case 68:
                        if (!p(t7, i20, i17)) {
                            break;
                        } else {
                            g0 = CodedOutputStream.l0(i20, (n0) unsafe.getObject(t7, j10), l(i17));
                            i18 += g0;
                            break;
                        }
                }
                i17 += 3;
                i15 = i10;
                i16 = i11;
                i14 = 1048575;
            } else {
                h1<?, ?> h1Var = this.f10469n;
                int h = h1Var.h(h1Var.g(t7)) + i18;
                if (this.f10462f) {
                    return h + this.f10470o.c(t7).g();
                }
                return h;
            }
        }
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
    @Override // com.google.protobuf.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(T t7) {
        int i10;
        int a10;
        int hashCode;
        int[] iArr = this.f10457a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int K = K(i12);
            int i13 = iArr[i12];
            long j10 = 1048575 & K;
            int i14 = 1231;
            switch ((K & 267386880) >>> 20) {
                case 0:
                    i10 = i11 * 53;
                    a10 = w.a(Double.doubleToLongBits(l1.k(j10, t7)));
                    i11 = a10 + i10;
                    break;
                case 1:
                    i10 = i11 * 53;
                    a10 = Float.floatToIntBits(l1.l(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 2:
                    i10 = i11 * 53;
                    a10 = w.a(l1.n(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 3:
                    i10 = i11 * 53;
                    a10 = w.a(l1.n(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 4:
                    i10 = i11 * 53;
                    a10 = l1.m(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 5:
                    i10 = i11 * 53;
                    a10 = w.a(l1.n(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 6:
                    i10 = i11 * 53;
                    a10 = l1.m(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean g4 = l1.g(j10, t7);
                    Charset charset = w.f10490a;
                    break;
                case 8:
                    i10 = i11 * 53;
                    a10 = ((String) l1.o(j10, t7)).hashCode();
                    i11 = a10 + i10;
                    break;
                case 9:
                    Object o10 = l1.o(j10, t7);
                    if (o10 != null) {
                        hashCode = o10.hashCode();
                        i11 = (i11 * 53) + hashCode;
                        break;
                    }
                    hashCode = 37;
                    i11 = (i11 * 53) + hashCode;
                case 10:
                    i10 = i11 * 53;
                    a10 = l1.o(j10, t7).hashCode();
                    i11 = a10 + i10;
                    break;
                case 11:
                    i10 = i11 * 53;
                    a10 = l1.m(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 12:
                    i10 = i11 * 53;
                    a10 = l1.m(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 13:
                    i10 = i11 * 53;
                    a10 = l1.m(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 14:
                    i10 = i11 * 53;
                    a10 = w.a(l1.n(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 15:
                    i10 = i11 * 53;
                    a10 = l1.m(j10, t7);
                    i11 = a10 + i10;
                    break;
                case 16:
                    i10 = i11 * 53;
                    a10 = w.a(l1.n(j10, t7));
                    i11 = a10 + i10;
                    break;
                case 17:
                    Object o11 = l1.o(j10, t7);
                    if (o11 != null) {
                        hashCode = o11.hashCode();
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
                    a10 = l1.o(j10, t7).hashCode();
                    i11 = a10 + i10;
                    break;
                case 50:
                    i10 = i11 * 53;
                    a10 = l1.o(j10, t7).hashCode();
                    i11 = a10 + i10;
                    break;
                case 51:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = w.a(Double.doubleToLongBits(((Double) l1.o(j10, t7)).doubleValue()));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = Float.floatToIntBits(((Float) l1.o(j10, t7)).floatValue());
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = w.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = w.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = w.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        boolean booleanValue = ((Boolean) l1.o(j10, t7)).booleanValue();
                        Charset charset2 = w.f10490a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = ((String) l1.o(j10, t7)).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = l1.o(j10, t7).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = l1.o(j10, t7).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = w.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = y(j10, t7);
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = w.a(z(j10, t7));
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (p(t7, i13, i12)) {
                        i10 = i11 * 53;
                        a10 = l1.o(j10, t7).hashCode();
                        i11 = a10 + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode2 = this.f10469n.g(t7).hashCode() + (i11 * 53);
        if (this.f10462f) {
            return (hashCode2 * 53) + this.f10470o.c(t7).hashCode();
        }
        return hashCode2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x027d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x029b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0371 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x038f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x039e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0413 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0446 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0459 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x046e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x047f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x04c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x04d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0507 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d A[SYNTHETIC] */
    @Override // com.google.protobuf.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Object obj, j jVar) {
        Map.Entry entry;
        Iterator it;
        int length;
        jVar.getClass();
        if (q1.ASCENDING == q1.DESCENDING) {
            h1<?, ?> h1Var = this.f10469n;
            h1Var.s(h1Var.g(obj), jVar);
            boolean z10 = this.f10462f;
            n<?> nVar = this.f10470o;
            if (z10) {
                q<?> c10 = nVar.c(obj);
                if (!c10.h()) {
                    boolean z11 = c10.f10452c;
                    f1<?, Object> f1Var = c10.f10450a;
                    if (z11) {
                        if (f1Var.f10364i == null) {
                            f1Var.f10364i = new f1.b();
                        }
                        it = new z.b(f1Var.f10364i.iterator());
                    } else {
                        if (f1Var.f10364i == null) {
                            f1Var.f10364i = new f1.b();
                        }
                        it = f1Var.f10364i.iterator();
                    }
                    entry = (Map.Entry) it.next();
                    int[] iArr = this.f10457a;
                    length = iArr.length;
                    while (true) {
                        length -= 3;
                        if (length < 0) {
                            int K = K(length);
                            int i10 = iArr[length];
                            while (entry != null) {
                                nVar.a(entry);
                                if (i10 < 0) {
                                    nVar.j(entry);
                                    if (it.hasNext()) {
                                        entry = (Map.Entry) it.next();
                                    } else {
                                        entry = null;
                                    }
                                } else {
                                    switch ((267386880 & K) >>> 20) {
                                        case 0:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.c(l1.k(K & 1048575, obj), i10);
                                                break;
                                            }
                                        case 1:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.g(i10, l1.l(K & 1048575, obj));
                                                break;
                                            }
                                        case 2:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.j(i10, l1.n(K & 1048575, obj));
                                                break;
                                            }
                                        case 3:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.r(i10, l1.n(K & 1048575, obj));
                                                break;
                                            }
                                        case 4:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.i(i10, l1.m(K & 1048575, obj));
                                                break;
                                            }
                                        case 5:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.f(i10, l1.n(K & 1048575, obj));
                                                break;
                                            }
                                        case 6:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.e(i10, l1.m(K & 1048575, obj));
                                                break;
                                            }
                                        case 7:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.a(i10, l1.g(K & 1048575, obj));
                                                break;
                                            }
                                        case 8:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                N(i10, l1.o(K & 1048575, obj), jVar);
                                                break;
                                            }
                                        case 9:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.k(i10, l(length), l1.o(K & 1048575, obj));
                                                break;
                                            }
                                        case 10:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.b(i10, (g) l1.o(K & 1048575, obj));
                                                break;
                                            }
                                        case 11:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.q(i10, l1.m(K & 1048575, obj));
                                                break;
                                            }
                                        case 12:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.d(i10, l1.m(K & 1048575, obj));
                                                break;
                                            }
                                        case 13:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.m(i10, l1.m(K & 1048575, obj));
                                                break;
                                            }
                                        case 14:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.n(i10, l1.n(K & 1048575, obj));
                                                break;
                                            }
                                        case 15:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.o(i10, l1.m(K & 1048575, obj));
                                                break;
                                            }
                                        case 16:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.p(i10, l1.n(K & 1048575, obj));
                                                break;
                                            }
                                        case 17:
                                            if (!m(length, obj)) {
                                                break;
                                            } else {
                                                jVar.h(i10, l(length), l1.o(K & 1048575, obj));
                                                break;
                                            }
                                        case 18:
                                            d1.F(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 19:
                                            d1.J(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 20:
                                            d1.M(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 21:
                                            d1.U(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 22:
                                            d1.L(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 23:
                                            d1.I(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 24:
                                            d1.H(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 25:
                                            d1.D(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 26:
                                            d1.S(iArr[length], (List) l1.o(K & 1048575, obj), jVar);
                                            break;
                                        case 27:
                                            d1.N(iArr[length], (List) l1.o(K & 1048575, obj), jVar, l(length));
                                            break;
                                        case 28:
                                            d1.E(iArr[length], (List) l1.o(K & 1048575, obj), jVar);
                                            break;
                                        case 29:
                                            d1.T(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 30:
                                            d1.G(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 31:
                                            d1.O(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 32:
                                            d1.P(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 33:
                                            d1.Q(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 34:
                                            d1.R(iArr[length], (List) l1.o(K & 1048575, obj), jVar, false);
                                            break;
                                        case 35:
                                            d1.F(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 36:
                                            d1.J(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 37:
                                            d1.M(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 38:
                                            d1.U(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 39:
                                            d1.L(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 40:
                                            d1.I(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 41:
                                            d1.H(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 42:
                                            d1.D(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 43:
                                            d1.T(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 44:
                                            d1.G(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 45:
                                            d1.O(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 46:
                                            d1.P(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 47:
                                            d1.Q(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 48:
                                            d1.R(iArr[length], (List) l1.o(K & 1048575, obj), jVar, true);
                                            break;
                                        case 49:
                                            d1.K(iArr[length], (List) l1.o(K & 1048575, obj), jVar, l(length));
                                            break;
                                        case 50:
                                            M(jVar, i10, l1.o(K & 1048575, obj), length);
                                            break;
                                        case 51:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.c(((Double) l1.o(K & 1048575, obj)).doubleValue(), i10);
                                                break;
                                            }
                                        case 52:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.g(i10, ((Float) l1.o(K & 1048575, obj)).floatValue());
                                                break;
                                            }
                                        case 53:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.j(i10, z(K & 1048575, obj));
                                                break;
                                            }
                                        case 54:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.r(i10, z(K & 1048575, obj));
                                                break;
                                            }
                                        case 55:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.i(i10, y(K & 1048575, obj));
                                                break;
                                            }
                                        case 56:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.f(i10, z(K & 1048575, obj));
                                                break;
                                            }
                                        case 57:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.e(i10, y(K & 1048575, obj));
                                                break;
                                            }
                                        case 58:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.a(i10, ((Boolean) l1.o(K & 1048575, obj)).booleanValue());
                                                break;
                                            }
                                        case 59:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                N(i10, l1.o(K & 1048575, obj), jVar);
                                                break;
                                            }
                                        case 60:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.k(i10, l(length), l1.o(K & 1048575, obj));
                                                break;
                                            }
                                        case 61:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.b(i10, (g) l1.o(K & 1048575, obj));
                                                break;
                                            }
                                        case 62:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.q(i10, y(K & 1048575, obj));
                                                break;
                                            }
                                        case 63:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.d(i10, y(K & 1048575, obj));
                                                break;
                                            }
                                        case 64:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.m(i10, y(K & 1048575, obj));
                                                break;
                                            }
                                        case 65:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.n(i10, z(K & 1048575, obj));
                                                break;
                                            }
                                        case 66:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.o(i10, y(K & 1048575, obj));
                                                break;
                                            }
                                        case 67:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.p(i10, z(K & 1048575, obj));
                                                break;
                                            }
                                        case 68:
                                            if (!p(obj, i10, length)) {
                                                break;
                                            } else {
                                                jVar.h(i10, l(length), l1.o(K & 1048575, obj));
                                                break;
                                            }
                                    }
                                }
                            }
                            switch ((267386880 & K) >>> 20) {
                            }
                        } else {
                            while (entry != null) {
                                nVar.j(entry);
                                if (it.hasNext()) {
                                    entry = (Map.Entry) it.next();
                                } else {
                                    entry = null;
                                }
                            }
                            return;
                        }
                    }
                }
            }
            entry = null;
            it = null;
            int[] iArr2 = this.f10457a;
            length = iArr2.length;
            while (true) {
                length -= 3;
                if (length < 0) {
                }
            }
        } else {
            L(obj, jVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r4 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0042, code lost:
    
        if (r4 != null) goto L14;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:48:0x009a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:68:0x07a6 A[Catch: all -> 0x07d4, TryCatch #6 {all -> 0x07d4, blocks: (B:66:0x07a1, B:68:0x07a6, B:69:0x07ab), top: B:65:0x07a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x07b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x07cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x07da A[LOOP:5: B:82:0x07d8->B:83:0x07da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x07ec  */
    @Override // com.google.protobuf.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(T t7, b1 b1Var, m mVar) {
        int[] iArr;
        int i10;
        int i11;
        Object obj;
        int i12;
        int i13;
        int i14;
        i iVar;
        q0<T> q0Var;
        Object C;
        int i15;
        Object C2;
        Object obj2;
        u.e b9;
        q0<T> q0Var2 = this;
        mVar.getClass();
        if (o(t7)) {
            h1 h1Var = q0Var2.f10469n;
            int[] iArr2 = q0Var2.f10464i;
            int i16 = q0Var2.f10466k;
            int i17 = q0Var2.f10465j;
            Object obj3 = null;
            q<?> qVar = null;
            while (true) {
                try {
                    i iVar2 = (i) b1Var;
                    int a10 = iVar2.a();
                    int A = q0Var2.A(a10);
                    if (A < 0) {
                        if (a10 == Integer.MAX_VALUE) {
                            obj2 = obj3;
                            while (i17 < i16) {
                                obj2 = j(t7, iArr2[i17], obj2, h1Var, t7);
                                i17++;
                            }
                        } else {
                            boolean z10 = q0Var2.f10462f;
                            n<?> nVar = q0Var2.f10470o;
                            if (!z10) {
                                b9 = null;
                            } else {
                                b9 = nVar.b(mVar, q0Var2.f10461e, a10);
                            }
                            if (b9 != null) {
                                if (qVar == null) {
                                    qVar = nVar.d(t7);
                                }
                                C2 = nVar.g(b9);
                                obj3 = C2;
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i10 = i16;
                                i11 = i17;
                            } else {
                                h1Var.p();
                                if (obj3 == null) {
                                    obj3 = h1Var.f(t7);
                                }
                                if (!h1Var.l(0, iVar2, obj3)) {
                                    obj2 = obj3;
                                    while (i17 < i16) {
                                        obj2 = j(t7, iArr2[i17], obj2, h1Var, t7);
                                        i17++;
                                    }
                                }
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i10 = i16;
                                i11 = i17;
                            }
                        }
                    } else {
                        int K = q0Var2.K(A);
                        int i18 = (267386880 & K) >>> 20;
                        h hVar = iVar2.f10411a;
                        d0 d0Var = q0Var2.f10468m;
                        switch (i18) {
                            case 0:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                iVar = iVar2;
                                q0Var = q0Var2;
                                long j10 = 1048575 & K;
                                try {
                                    iVar.w(1);
                                    l1.f10433c.m(t7, j10, hVar.i());
                                    q0Var.G(A, t7);
                                    i10 = i14;
                                    break;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                    i10 = i14;
                                    i13 = 0;
                                    try {
                                        h1Var.p();
                                        if (obj3 == null) {
                                        }
                                        if (h1Var.l(i13, iVar, obj3)) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj3;
                                        while (i12 < i10) {
                                        }
                                        if (obj != null) {
                                        }
                                        throw th;
                                    }
                                }
                                break;
                            case 1:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(5);
                                l1.f10433c.n(t7, 1048575 & K, hVar.m());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 2:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.u(t7, 1048575 & K, hVar.o());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 3:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.u(t7, 1048575 & K, hVar.x());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 4:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.t(t7, hVar.n(), 1048575 & K);
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 5:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(1);
                                l1.u(t7, 1048575 & K, hVar.l());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 6:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(5);
                                l1.t(t7, hVar.k(), 1048575 & K);
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 7:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.f10433c.k(t7, 1048575 & K, hVar.g());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 8:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                q0Var.D(K, iVar2, t7);
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 9:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                n0 n0Var = (n0) q0Var.t(A, t7);
                                c1<T> l10 = q0Var.l(A);
                                iVar2.w(2);
                                iVar2.c(n0Var, l10, mVar);
                                q0Var.I(A, t7, n0Var);
                                i10 = i14;
                                break;
                            case 10:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                l1.v(t7, 1048575 & K, iVar2.e());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 11:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.t(t7, hVar.w(), 1048575 & K);
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 12:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                int j11 = hVar.j();
                                w.c k10 = q0Var.k(A);
                                if (k10 != null && !k10.a(j11)) {
                                    C = d1.C(t7, a10, j11, obj3, h1Var);
                                    obj3 = C;
                                    i10 = i14;
                                    break;
                                }
                                l1.t(t7, j11, x(K));
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 13:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(5);
                                l1.t(t7, hVar.p(), 1048575 & K);
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 14:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(1);
                                l1.u(t7, 1048575 & K, hVar.q());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 15:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.t(t7, hVar.r(), 1048575 & K);
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 16:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.w(0);
                                l1.u(t7, 1048575 & K, hVar.s());
                                q0Var.G(A, t7);
                                i10 = i14;
                                break;
                            case 17:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                n0 n0Var2 = (n0) q0Var.t(A, t7);
                                c1<T> l11 = q0Var.l(A);
                                iVar2.w(3);
                                iVar2.b(n0Var2, l11, mVar);
                                q0Var.I(A, t7, n0Var2);
                                i10 = i14;
                                break;
                            case 18:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.g(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 19:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.l(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 20:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.n(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 21:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.u(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 22:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.m(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 23:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.k(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 24:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.j(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 25:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.d(d0Var.c(x(K), t7));
                                i10 = i14;
                                break;
                            case 26:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                q0Var.E(K, iVar2, t7);
                                i10 = i14;
                                break;
                            case 27:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                C(t7, K, iVar2, q0Var.l(A), mVar);
                                i10 = i14;
                                break;
                            case 28:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.f(d0Var.c(1048575 & K, t7));
                                i10 = i14;
                                break;
                            case 29:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.t(d0Var.c(x(K), t7));
                                i10 = i14;
                                break;
                            case 30:
                                i11 = i17;
                                iVar = iVar2;
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                try {
                                    List<Integer> c10 = d0Var.c(x(K), t7);
                                    iVar.h(c10);
                                    C = d1.z(t7, a10, c10, q0Var.k(A), obj3, h1Var);
                                    obj3 = C;
                                    i10 = i14;
                                    break;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                    i13 = 0;
                                    i10 = i14;
                                    h1Var.p();
                                    if (obj3 == null) {
                                    }
                                    if (h1Var.l(i13, iVar, obj3)) {
                                    }
                                }
                                break;
                            case 31:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.o(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 32:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.p(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 33:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.q(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 34:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.r(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 35:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.g(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 36:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.l(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 37:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.n(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 38:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.u(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 39:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.m(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 40:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.k(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 41:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.j(d0Var.c(1048575 & K, t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 42:
                                i11 = i17;
                                q0Var = q0Var2;
                                iVar2.d(d0Var.c(x(K), t7));
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 43:
                                i11 = i17;
                                iVar = iVar2;
                                q0Var = q0Var2;
                                i13 = 0;
                                try {
                                    iVar.t(d0Var.c(x(K), t7));
                                    iArr = iArr2;
                                    i14 = i16;
                                    i10 = i14;
                                    break;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                    iArr = iArr2;
                                    i14 = i16;
                                    i10 = i14;
                                    h1Var.p();
                                    if (obj3 == null) {
                                    }
                                    if (h1Var.l(i13, iVar, obj3)) {
                                    }
                                }
                                break;
                            case 44:
                                i11 = i17;
                                iVar = iVar2;
                                try {
                                    List<Integer> c11 = d0Var.c(x(K), t7);
                                    iVar.h(c11);
                                    q0Var = this;
                                    try {
                                        try {
                                            obj3 = d1.z(t7, a10, c11, q0Var.k(A), obj3, h1Var);
                                            iArr = iArr2;
                                            i10 = i16;
                                            break;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            iArr = iArr2;
                                            i10 = i16;
                                            obj = obj3;
                                            while (i12 < i10) {
                                            }
                                            if (obj != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        iArr = iArr2;
                                        i14 = i16;
                                        i13 = 0;
                                        i10 = i14;
                                        h1Var.p();
                                        if (obj3 == null) {
                                        }
                                        if (h1Var.l(i13, iVar, obj3)) {
                                        }
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                    q0Var = this;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                break;
                            case 45:
                                i11 = i17;
                                iVar2.o(d0Var.c(x(K), t7));
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 46:
                                i11 = i17;
                                iVar2.p(d0Var.c(x(K), t7));
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 47:
                                i11 = i17;
                                iVar2.q(d0Var.c(x(K), t7));
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i10 = i14;
                                break;
                            case 48:
                                i11 = i17;
                                iVar = iVar2;
                                i13 = 0;
                                try {
                                    iVar.r(d0Var.c(x(K), t7));
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i14 = i16;
                                    i10 = i14;
                                    break;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i14 = i16;
                                    i10 = i14;
                                    h1Var.p();
                                    if (obj3 == null) {
                                    }
                                    if (h1Var.l(i13, iVar, obj3)) {
                                    }
                                }
                                break;
                            case 49:
                                i15 = 0;
                                try {
                                    i11 = i17;
                                    iVar = iVar2;
                                    try {
                                        try {
                                            B(t7, x(K), iVar2, q0Var2.l(A), mVar);
                                            q0Var = q0Var2;
                                            iArr = iArr2;
                                            i14 = i16;
                                            i10 = i14;
                                            break;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                            q0Var = q0Var2;
                                            iArr = iArr2;
                                            i14 = i16;
                                            i13 = i15;
                                            i10 = i14;
                                            h1Var.p();
                                            if (obj3 == null) {
                                            }
                                            if (h1Var.l(i13, iVar, obj3)) {
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        iArr = iArr2;
                                        i10 = i16;
                                        obj = obj3;
                                        for (i12 = i11; i12 < i10; i12++) {
                                            obj = j(t7, iArr[i12], obj, h1Var, t7);
                                        }
                                        if (obj != null) {
                                            h1Var.n(t7, obj);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    i11 = i17;
                                }
                                break;
                            case 50:
                                i15 = 0;
                                try {
                                    q(t7, A, q0Var2.f10458b[(A / 3) * 2], mVar, iVar2);
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i14 = i16;
                                    i11 = i17;
                                    i10 = i14;
                                    break;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                    i11 = i17;
                                    iVar = iVar2;
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i14 = i16;
                                    i13 = i15;
                                    i10 = i14;
                                    h1Var.p();
                                    if (obj3 == null) {
                                    }
                                    if (h1Var.l(i13, iVar, obj3)) {
                                    }
                                }
                                break;
                            case 51:
                                long x10 = x(K);
                                iVar2.w(1);
                                l1.v(t7, x10, Double.valueOf(hVar.i()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 52:
                                long x11 = x(K);
                                iVar2.w(5);
                                l1.v(t7, x11, Float.valueOf(hVar.m()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 53:
                                long x12 = x(K);
                                i13 = 0;
                                try {
                                    iVar2.w(0);
                                    l1.v(t7, x12, Long.valueOf(hVar.o()));
                                    q0Var2.H(t7, a10, A);
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i14 = i16;
                                    i11 = i17;
                                    i10 = i14;
                                    break;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                    iArr = iArr2;
                                    i11 = i17;
                                    iVar = iVar2;
                                    q0Var = q0Var2;
                                    i10 = i16;
                                    h1Var.p();
                                    if (obj3 == null) {
                                    }
                                    if (h1Var.l(i13, iVar, obj3)) {
                                    }
                                }
                                break;
                            case 54:
                                long x13 = x(K);
                                iVar2.w(0);
                                l1.v(t7, x13, Long.valueOf(hVar.x()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 55:
                                long x14 = x(K);
                                iVar2.w(0);
                                l1.v(t7, x14, Integer.valueOf(hVar.n()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 56:
                                long x15 = x(K);
                                iVar2.w(1);
                                l1.v(t7, x15, Long.valueOf(hVar.l()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 57:
                                long x16 = x(K);
                                iVar2.w(5);
                                l1.v(t7, x16, Integer.valueOf(hVar.k()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 58:
                                long x17 = x(K);
                                iVar2.w(0);
                                l1.v(t7, x17, Boolean.valueOf(hVar.g()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 59:
                                q0Var2.D(K, iVar2, t7);
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 60:
                                n0 n0Var3 = (n0) q0Var2.u(t7, a10, A);
                                c1<T> l12 = q0Var2.l(A);
                                iVar2.w(2);
                                iVar2.c(n0Var3, l12, mVar);
                                q0Var2.J(t7, a10, A, n0Var3);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 61:
                                l1.v(t7, x(K), iVar2.e());
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 62:
                                long x18 = x(K);
                                iVar2.w(0);
                                l1.v(t7, x18, Integer.valueOf(hVar.w()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 63:
                                iVar2.w(0);
                                int j12 = hVar.j();
                                w.c k11 = q0Var2.k(A);
                                if (k11 != null && !k11.a(j12)) {
                                    C2 = d1.C(t7, a10, j12, obj3, h1Var);
                                    obj3 = C2;
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i10 = i16;
                                    i11 = i17;
                                    break;
                                }
                                l1.v(t7, x(K), Integer.valueOf(j12));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 64:
                                long x19 = x(K);
                                iVar2.w(5);
                                l1.v(t7, x19, Integer.valueOf(hVar.p()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 65:
                                long x20 = x(K);
                                iVar2.w(1);
                                l1.v(t7, x20, Long.valueOf(hVar.q()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 66:
                                long x21 = x(K);
                                iVar2.w(0);
                                l1.v(t7, x21, Integer.valueOf(hVar.r()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 67:
                                long x22 = x(K);
                                iVar2.w(0);
                                l1.v(t7, x22, Long.valueOf(hVar.s()));
                                q0Var2.H(t7, a10, A);
                                q0Var = q0Var2;
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                i10 = i14;
                                break;
                            case 68:
                                try {
                                    n0 n0Var4 = (n0) q0Var2.u(t7, a10, A);
                                    c1<T> l13 = q0Var2.l(A);
                                    iVar2.w(3);
                                    iVar2.b(n0Var4, l13, mVar);
                                    q0Var2.J(t7, a10, A, n0Var4);
                                    q0Var = q0Var2;
                                    iArr = iArr2;
                                    i10 = i16;
                                    i11 = i17;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                    i13 = 0;
                                    iArr = iArr2;
                                    i11 = i17;
                                    iVar = iVar2;
                                    q0Var = q0Var2;
                                    i10 = i16;
                                    h1Var.p();
                                    if (obj3 == null) {
                                        obj3 = h1Var.f(t7);
                                    }
                                    if (h1Var.l(i13, iVar, obj3)) {
                                        obj2 = obj3;
                                        for (int i19 = i11; i19 < i10; i19++) {
                                            obj2 = j(t7, iArr[i19], obj2, h1Var, t7);
                                        }
                                        if (obj2 == null) {
                                            return;
                                        }
                                        h1Var.n(t7, obj2);
                                        return;
                                    }
                                    i16 = i10;
                                    i17 = i11;
                                    iArr2 = iArr;
                                    q0Var2 = q0Var;
                                }
                            default:
                                iArr = iArr2;
                                i14 = i16;
                                i11 = i17;
                                iVar = iVar2;
                                q0Var = q0Var2;
                                i13 = 0;
                                if (obj3 == null) {
                                    try {
                                        try {
                                            obj3 = h1Var.f(t7);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                            i10 = i14;
                                            h1Var.p();
                                            if (obj3 == null) {
                                            }
                                            if (h1Var.l(i13, iVar, obj3)) {
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        i10 = i14;
                                        obj = obj3;
                                        while (i12 < i10) {
                                        }
                                        if (obj != null) {
                                        }
                                        throw th;
                                    }
                                }
                                if (!h1Var.l(0, iVar, obj3)) {
                                    obj2 = obj3;
                                    for (int i20 = i11; i20 < i14; i20++) {
                                        obj2 = j(t7, iArr[i20], obj2, h1Var, t7);
                                    }
                                    if (obj2 == null) {
                                        return;
                                    }
                                }
                                i10 = i14;
                                break;
                        }
                    }
                    i16 = i10;
                    i17 = i11;
                    iArr2 = iArr;
                    q0Var2 = q0Var;
                } catch (Throwable th8) {
                    th = th8;
                    iArr = iArr2;
                    i10 = i16;
                    i11 = i17;
                }
            }
            h1Var.n(t7, obj2);
            return;
        }
        throw new IllegalArgumentException(a2.p.i("Mutating immutable message: ", t7));
    }

    public final boolean i(int i10, Object obj, Object obj2) {
        if (m(i10, obj) == m(i10, obj2)) {
            return true;
        }
        return false;
    }

    public final <UT, UB> UB j(Object obj, int i10, UB ub2, h1<UT, UB> h1Var, Object obj2) {
        int i11 = this.f10457a[i10];
        Object o10 = l1.o(K(i10) & 1048575, obj);
        if (o10 == null) {
            return ub2;
        }
        w.c k10 = k(i10);
        if (k10 == null) {
            return ub2;
        }
        i0 i0Var = this.f10471p;
        h0 e10 = i0Var.e(o10);
        g0.a<?, ?> c10 = i0Var.c(this.f10458b[(i10 / 3) * 2]);
        Iterator it = e10.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!k10.a(((Integer) entry.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = (UB) h1Var.f(obj2);
                }
                int a10 = g0.a(c10, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[a10];
                Logger logger = CodedOutputStream.f10316c;
                CodedOutputStream.b bVar = new CodedOutputStream.b(bArr, 0, a10);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    q.p(bVar, c10.f10388a, 1, key);
                    q.p(bVar, c10.f10390c, 2, value);
                    if (bVar.Y0() == 0) {
                        h1Var.d(ub2, i11, new g.f(bArr));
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

    public final w.c k(int i10) {
        return (w.c) this.f10458b[((i10 / 3) * 2) + 1];
    }

    public final c1 l(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f10458b;
        c1 c1Var = (c1) objArr[i11];
        if (c1Var != null) {
            return c1Var;
        }
        c1<T> a10 = y0.f10492c.a((Class) objArr[i11 + 1]);
        objArr[i11] = a10;
        return a10;
    }

    public final boolean m(int i10, Object obj) {
        boolean equals;
        int i11 = this.f10457a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int K = K(i10);
            long j11 = K & 1048575;
            switch ((K & 267386880) >>> 20) {
                case 0:
                    if (Double.doubleToRawLongBits(l1.k(j11, obj)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(l1.l(j11, obj)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (l1.n(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (l1.n(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (l1.m(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (l1.n(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (l1.m(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return l1.g(j11, obj);
                case 8:
                    Object o10 = l1.o(j11, obj);
                    if (o10 instanceof String) {
                        equals = ((String) o10).isEmpty();
                        break;
                    } else if (o10 instanceof g) {
                        equals = g.f10379b.equals(o10);
                        break;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case 9:
                    if (l1.o(j11, obj) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    equals = g.f10379b.equals(l1.o(j11, obj));
                    break;
                case 11:
                    if (l1.m(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (l1.m(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (l1.m(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (l1.n(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (l1.m(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (l1.n(j11, obj) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (l1.o(j11, obj) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
            return !equals;
        }
        if (((1 << (i11 >>> 20)) & l1.m(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean n(T t7, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m(i10, t7);
        }
        if ((i12 & i13) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.c1
    public final T newInstance() {
        return (T) this.f10467l.a(this.f10461e);
    }

    public final boolean p(T t7, int i10, int i11) {
        if (l1.m(this.f10457a[i11 + 2] & 1048575, t7) == i10) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        r9.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <K, V> void q(Object obj, int i10, Object obj2, m mVar, b1 b1Var) {
        long K = K(i10) & 1048575;
        Object o10 = l1.o(K, obj);
        i0 i0Var = this.f10471p;
        if (o10 == null) {
            o10 = i0Var.d();
            l1.v(obj, K, o10);
        } else if (i0Var.g(o10)) {
            h0 d5 = i0Var.d();
            i0Var.a(d5, o10);
            l1.v(obj, K, d5);
            o10 = d5;
        }
        h0 e10 = i0Var.e(o10);
        g0.a<?, ?> c10 = i0Var.c(obj2);
        i iVar = (i) b1Var;
        iVar.w(2);
        h hVar = iVar.f10411a;
        int f10 = hVar.f(hVar.w());
        Object obj3 = c10.f10389b;
        V v4 = c10.f10391d;
        Object obj4 = v4;
        while (true) {
            try {
                int a10 = iVar.a();
                if (a10 == Integer.MAX_VALUE || hVar.c()) {
                    break;
                }
                if (a10 != 1) {
                    if (a10 != 2) {
                        try {
                            if (!iVar.x()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                                break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!iVar.x()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        obj4 = iVar.i(c10.f10390c, v4.getClass(), mVar);
                    }
                } else {
                    obj3 = iVar.i(c10.f10388a, null, null);
                }
            } finally {
                hVar.e(f10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(int i10, Object obj, Object obj2) {
        if (!m(i10, obj2)) {
            return;
        }
        long K = K(i10) & 1048575;
        Unsafe unsafe = f10456r;
        Object object = unsafe.getObject(obj2, K);
        if (object != null) {
            c1 l10 = l(i10);
            if (!m(i10, obj)) {
                if (!o(object)) {
                    unsafe.putObject(obj, K, object);
                } else {
                    Object newInstance = l10.newInstance();
                    l10.a(newInstance, object);
                    unsafe.putObject(obj, K, newInstance);
                }
                G(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, K);
            if (!o(object2)) {
                Object newInstance2 = l10.newInstance();
                l10.a(newInstance2, object2);
                unsafe.putObject(obj, K, newInstance2);
                object2 = newInstance2;
            }
            l10.a(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f10457a[i10] + " is present but null: " + obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(int i10, Object obj, Object obj2) {
        int[] iArr = this.f10457a;
        int i11 = iArr[i10];
        if (!p(obj2, i11, i10)) {
            return;
        }
        long K = K(i10) & 1048575;
        Unsafe unsafe = f10456r;
        Object object = unsafe.getObject(obj2, K);
        if (object != null) {
            c1 l10 = l(i10);
            if (!p(obj, i11, i10)) {
                if (!o(object)) {
                    unsafe.putObject(obj, K, object);
                } else {
                    Object newInstance = l10.newInstance();
                    l10.a(newInstance, object);
                    unsafe.putObject(obj, K, newInstance);
                }
                H(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, K);
            if (!o(object2)) {
                Object newInstance2 = l10.newInstance();
                l10.a(newInstance2, object2);
                unsafe.putObject(obj, K, newInstance2);
                object2 = newInstance2;
            }
            l10.a(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object t(int i10, Object obj) {
        c1 l10 = l(i10);
        long K = K(i10) & 1048575;
        if (!m(i10, obj)) {
            return l10.newInstance();
        }
        Object object = f10456r.getObject(obj, K);
        if (o(object)) {
            return object;
        }
        Object newInstance = l10.newInstance();
        if (object != null) {
            l10.a(newInstance, object);
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object u(T t7, int i10, int i11) {
        c1 l10 = l(i11);
        if (!p(t7, i10, i11)) {
            return l10.newInstance();
        }
        Object object = f10456r.getObject(t7, K(i11) & 1048575);
        if (o(object)) {
            return object;
        }
        Object newInstance = l10.newInstance();
        if (object != null) {
            l10.a(newInstance, object);
        }
        return newInstance;
    }
}
