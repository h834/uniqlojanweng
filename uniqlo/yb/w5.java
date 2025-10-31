package yb;

import android.content.Context;
import com.google.zxing.FormatException;
import java.util.Map;
import ki.m;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class w5 implements c1, od.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f37424a;

    /* renamed from: b, reason: collision with root package name */
    public Object f37425b;

    /* renamed from: c, reason: collision with root package name */
    public Object f37426c;

    public /* synthetic */ w5() {
    }

    public static int e(int i10, int i11, zh.a aVar) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (aVar.e(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    public final String a(int i10, StringBuilder sb2) {
        String str;
        String str2 = null;
        while (true) {
            ki.o b9 = b(i10, str2);
            String a10 = ki.q.a(b9.f20860b);
            if (a10 != null) {
                sb2.append(a10);
            }
            if (b9.f20862d) {
                str = String.valueOf(b9.f20861c);
            } else {
                str = null;
            }
            int i11 = b9.f14546a;
            if (i10 != i11) {
                i10 = i11;
                str2 = str;
            } else {
                return sb2.toString();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ki.o b(int i10, String str) {
        boolean z10;
        boolean z11;
        boolean e10;
        boolean z12;
        ki.l lVar;
        boolean z13;
        ki.p pVar;
        boolean z14;
        boolean z15;
        ki.o oVar;
        ki.l lVar2;
        boolean z16;
        boolean z17;
        char c10;
        ki.n nVar;
        ki.n nVar2;
        boolean z18;
        int d5;
        int d10;
        int d11;
        int i11;
        ki.o oVar2;
        boolean z19;
        char c11;
        ki.n nVar3;
        ki.n nVar4;
        boolean z20;
        int d12;
        int d13;
        ((StringBuilder) this.f37426c).setLength(0);
        if (str != null) {
            ((StringBuilder) this.f37426c).append(str);
        }
        ((ki.m) this.f37425b).f20857a = i10;
        do {
            ki.m mVar = (ki.m) this.f37425b;
            int i12 = mVar.f20857a;
            m.a aVar = mVar.f20858b;
            boolean z21 = true;
            if (aVar == m.a.ALPHA) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                while (true) {
                    int i13 = ((ki.m) this.f37425b).f20857a;
                    if (i13 + 5 <= ((zh.a) this.f37424a).f38383b && (((d12 = d(i13, 5)) >= 5 && d12 < 16) || (i13 + 6 <= ((zh.a) this.f37424a).f38383b && (d13 = d(i13, 6)) >= 16 && d13 < 63))) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (z19) {
                        int i14 = ((ki.m) this.f37425b).f20857a;
                        int d14 = d(i14, 5);
                        if (d14 == 15) {
                            nVar4 = new ki.n('$', i14 + 5);
                        } else {
                            if (d14 >= 5 && d14 < 15) {
                                nVar3 = new ki.n((char) ((d14 + 48) - 5), i14 + 5);
                            } else {
                                int d15 = d(i14, 6);
                                if (d15 >= 32 && d15 < 58) {
                                    nVar3 = new ki.n((char) (d15 + 33), i14 + 6);
                                } else {
                                    switch (d15) {
                                        case 58:
                                            c11 = '*';
                                            break;
                                        case 59:
                                            c11 = ',';
                                            break;
                                        case 60:
                                            c11 = '-';
                                            break;
                                        case 61:
                                            c11 = '.';
                                            break;
                                        case 62:
                                            c11 = '/';
                                            break;
                                        default:
                                            throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(d15)));
                                    }
                                    nVar3 = new ki.n(c11, i14 + 6);
                                }
                            }
                            nVar4 = nVar3;
                        }
                        Object obj = this.f37425b;
                        ((ki.m) obj).f20857a = nVar4.f14546a;
                        char c12 = nVar4.f20859b;
                        if (c12 == '$') {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        if (z20) {
                            lVar = new ki.l(new ki.o(((ki.m) obj).f20857a, ((StringBuilder) this.f37426c).toString()), true);
                        } else {
                            ((StringBuilder) this.f37426c).append(c12);
                        }
                    } else {
                        if (f(((ki.m) this.f37425b).f20857a)) {
                            Object obj2 = this.f37425b;
                            ((ki.m) obj2).f20857a += 3;
                            ki.m mVar2 = (ki.m) obj2;
                            mVar2.getClass();
                            mVar2.f20858b = m.a.NUMERIC;
                        } else if (g(((ki.m) this.f37425b).f20857a)) {
                            Object obj3 = this.f37425b;
                            ki.m mVar3 = (ki.m) obj3;
                            int i15 = mVar3.f20857a;
                            int i16 = i15 + 5;
                            int i17 = ((zh.a) this.f37424a).f38383b;
                            if (i16 < i17) {
                                mVar3.f20857a = i15 + 5;
                            } else {
                                mVar3.f20857a = i17;
                            }
                            ki.m mVar4 = (ki.m) obj3;
                            mVar4.getClass();
                            mVar4.f20858b = m.a.ISO_IEC_646;
                        }
                        lVar = new ki.l(null, false);
                    }
                }
                z13 = lVar.f20856b;
            } else {
                if (aVar == m.a.ISO_IEC_646) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    while (true) {
                        int i18 = ((ki.m) this.f37425b).f20857a;
                        if (i18 + 5 <= ((zh.a) this.f37424a).f38383b && (((d5 = d(i18, 5)) >= 5 && d5 < 16) || (i18 + 7 <= ((zh.a) this.f37424a).f38383b && (((d10 = d(i18, 7)) >= 64 && d10 < 116) || (i18 + 8 <= ((zh.a) this.f37424a).f38383b && (d11 = d(i18, 8)) >= 232 && d11 < 253))))) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            int i19 = ((ki.m) this.f37425b).f20857a;
                            int d16 = d(i19, 5);
                            if (d16 == 15) {
                                nVar2 = new ki.n('$', i19 + 5);
                            } else {
                                if (d16 >= 5 && d16 < 15) {
                                    nVar = new ki.n((char) ((d16 + 48) - 5), i19 + 5);
                                } else {
                                    int d17 = d(i19, 7);
                                    if (d17 >= 64 && d17 < 90) {
                                        nVar = new ki.n((char) (d17 + 1), i19 + 7);
                                    } else if (d17 >= 90 && d17 < 116) {
                                        nVar = new ki.n((char) (d17 + 7), i19 + 7);
                                    } else {
                                        switch (d(i19, 8)) {
                                            case 232:
                                                c10 = '!';
                                                break;
                                            case 233:
                                                c10 = '\"';
                                                break;
                                            case 234:
                                                c10 = '%';
                                                break;
                                            case 235:
                                                c10 = '&';
                                                break;
                                            case 236:
                                                c10 = '\'';
                                                break;
                                            case 237:
                                                c10 = '(';
                                                break;
                                            case 238:
                                                c10 = ')';
                                                break;
                                            case 239:
                                                c10 = '*';
                                                break;
                                            case 240:
                                                c10 = '+';
                                                break;
                                            case 241:
                                                c10 = ',';
                                                break;
                                            case 242:
                                                c10 = '-';
                                                break;
                                            case 243:
                                                c10 = '.';
                                                break;
                                            case 244:
                                                c10 = '/';
                                                break;
                                            case 245:
                                                c10 = ':';
                                                break;
                                            case 246:
                                                c10 = ';';
                                                break;
                                            case 247:
                                                c10 = '<';
                                                break;
                                            case 248:
                                                c10 = '=';
                                                break;
                                            case 249:
                                                c10 = '>';
                                                break;
                                            case 250:
                                                c10 = '?';
                                                break;
                                            case 251:
                                                c10 = '_';
                                                break;
                                            case 252:
                                                c10 = ' ';
                                                break;
                                            default:
                                                throw FormatException.a();
                                        }
                                        nVar = new ki.n(c10, i19 + 8);
                                    }
                                }
                                nVar2 = nVar;
                            }
                            Object obj4 = this.f37425b;
                            ((ki.m) obj4).f20857a = nVar2.f14546a;
                            char c13 = nVar2.f20859b;
                            if (c13 == '$') {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                lVar = new ki.l(new ki.o(((ki.m) obj4).f20857a, ((StringBuilder) this.f37426c).toString()), true);
                            } else {
                                ((StringBuilder) this.f37426c).append(c13);
                            }
                        } else {
                            if (f(((ki.m) this.f37425b).f20857a)) {
                                Object obj5 = this.f37425b;
                                ((ki.m) obj5).f20857a += 3;
                                ki.m mVar5 = (ki.m) obj5;
                                mVar5.getClass();
                                mVar5.f20858b = m.a.NUMERIC;
                            } else if (g(((ki.m) this.f37425b).f20857a)) {
                                Object obj6 = this.f37425b;
                                ki.m mVar6 = (ki.m) obj6;
                                int i20 = mVar6.f20857a;
                                int i21 = i20 + 5;
                                int i22 = ((zh.a) this.f37424a).f38383b;
                                if (i21 < i22) {
                                    mVar6.f20857a = i20 + 5;
                                } else {
                                    mVar6.f20857a = i22;
                                }
                                ki.m mVar7 = (ki.m) obj6;
                                mVar7.getClass();
                                mVar7.f20858b = m.a.ALPHA;
                            }
                            lVar = new ki.l(null, false);
                        }
                    }
                    z13 = lVar.f20856b;
                } else {
                    while (true) {
                        int i23 = ((ki.m) this.f37425b).f20857a;
                        int i24 = i23 + 7;
                        int i25 = ((zh.a) this.f37424a).f38383b;
                        if (i24 > i25) {
                            if (i23 + 4 > i25) {
                                e10 = false;
                                if (e10) {
                                    int i26 = ((ki.m) this.f37425b).f20857a;
                                    int i27 = i26 + 7;
                                    if (i27 > ((zh.a) this.f37424a).f38383b) {
                                        int d18 = d(i26, 4);
                                        if (d18 == 0) {
                                            pVar = new ki.p(((zh.a) this.f37424a).f38383b, 10, 10);
                                        } else {
                                            pVar = new ki.p(((zh.a) this.f37424a).f38383b, d18 - 1, 10);
                                        }
                                    } else {
                                        int d19 = d(i26, 7) - 8;
                                        pVar = new ki.p(i27, d19 / 11, d19 % 11);
                                    }
                                    Object obj7 = this.f37425b;
                                    ((ki.m) obj7).f20857a = pVar.f14546a;
                                    int i28 = pVar.f20863b;
                                    if (i28 == 10) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    int i29 = pVar.f20864c;
                                    if (z14) {
                                        if (i29 == 10) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        if (z15) {
                                            oVar = new ki.o(((ki.m) obj7).f20857a, ((StringBuilder) this.f37426c).toString());
                                        } else {
                                            oVar = new ki.o(((ki.m) obj7).f20857a, ((StringBuilder) this.f37426c).toString(), i29);
                                        }
                                        lVar2 = new ki.l(oVar, true);
                                    } else {
                                        ((StringBuilder) this.f37426c).append(i28);
                                        if (i29 == 10) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        if (z16) {
                                            lVar2 = new ki.l(new ki.o(((ki.m) this.f37425b).f20857a, ((StringBuilder) this.f37426c).toString()), true);
                                        } else {
                                            ((StringBuilder) this.f37426c).append(i29);
                                        }
                                    }
                                } else {
                                    int i30 = ((ki.m) this.f37425b).f20857a;
                                    if (i30 + 1 <= ((zh.a) this.f37424a).f38383b) {
                                        for (int i31 = 0; i31 < 4; i31++) {
                                            int i32 = i31 + i30;
                                            zh.a aVar2 = (zh.a) this.f37424a;
                                            if (i32 < aVar2.f38383b) {
                                                if (!aVar2.e(i32)) {
                                                }
                                            } else {
                                                z12 = true;
                                                if (z12) {
                                                    ki.m mVar8 = (ki.m) this.f37425b;
                                                    mVar8.getClass();
                                                    mVar8.f20858b = m.a.ALPHA;
                                                    ((ki.m) this.f37425b).f20857a += 4;
                                                }
                                                lVar = new ki.l(null, false);
                                            }
                                        }
                                        z12 = true;
                                        if (z12) {
                                        }
                                        lVar = new ki.l(null, false);
                                    }
                                    z12 = false;
                                    if (z12) {
                                    }
                                    lVar = new ki.l(null, false);
                                }
                            }
                            e10 = true;
                            if (e10) {
                            }
                        } else {
                            int i33 = i23;
                            while (true) {
                                int i34 = i23 + 3;
                                if (i33 < i34) {
                                    if (!((zh.a) this.f37424a).e(i33)) {
                                        i33++;
                                    }
                                } else {
                                    e10 = ((zh.a) this.f37424a).e(i34);
                                }
                            }
                            if (e10) {
                            }
                        }
                    }
                    lVar = lVar2;
                    z13 = lVar.f20856b;
                }
            }
            i11 = ((ki.m) this.f37425b).f20857a;
            if (i12 == i11) {
                z21 = false;
            }
            if (z21 || z13) {
            }
            oVar2 = lVar.f20855a;
            if (oVar2 == null && oVar2.f20862d) {
                return new ki.o(i11, ((StringBuilder) this.f37426c).toString(), oVar2.f20861c);
            }
            return new ki.o(i11, ((StringBuilder) this.f37426c).toString());
        } while (!z13);
        oVar2 = lVar.f20855a;
        if (oVar2 == null) {
        }
        return new ki.o(i11, ((StringBuilder) this.f37426c).toString());
    }

    @Override // yb.c1
    public final void c(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((s5) this.f37426c).l((String) this.f37424a, i10, th2, bArr, (x5) this.f37425b);
    }

    public final int d(int i10, int i11) {
        return e(i10, i11, (zh.a) this.f37424a);
    }

    public final boolean f(int i10) {
        int i11 = i10 + 3;
        if (i11 > ((zh.a) this.f37424a).f38383b) {
            return false;
        }
        while (i10 < i11) {
            if (((zh.a) this.f37424a).e(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public final boolean g(int i10) {
        if (i10 + 1 > ((zh.a) this.f37424a).f38383b) {
            return false;
        }
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = i11 + i10;
            Object obj = this.f37424a;
            if (i12 < ((zh.a) obj).f38383b) {
                if (i11 == 2) {
                    if (!((zh.a) obj).e(i10 + 2)) {
                        return false;
                    }
                } else if (((zh.a) obj).e(i12)) {
                    return false;
                }
            } else {
                return true;
            }
        }
        return true;
    }

    @Override // od.c
    public final Object zza() {
        Object zza = ((od.c) this.f37424a).zza();
        nd.e eVar = (nd.e) ((od.c) this.f37425b).zza();
        Context context = ((nd.h) ((od.c) this.f37426c)).f24387a.f11746a;
        if (context != null) {
            return new nd.g((nd.m) zza, eVar, context);
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public /* synthetic */ w5(od.c cVar, od.c cVar2, nd.h hVar) {
        this.f37424a = cVar;
        this.f37425b = cVar2;
        this.f37426c = hVar;
    }

    public /* synthetic */ w5(s5 s5Var, String str, x5 x5Var) {
        this.f37424a = str;
        this.f37425b = x5Var;
        this.f37426c = s5Var;
    }

    public /* synthetic */ w5(zh.a aVar) {
        this.f37425b = new ki.m();
        this.f37426c = new StringBuilder();
        this.f37424a = aVar;
    }
}
