package ql;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import ms.j;
import ql.c;
import rl.k;
import rl.l;
import rl.m;
import rl.n;
import rl.q;
import rl.s;
import rl.t;
import rl.u;
import zr.z;

/* compiled from: OrderStatusUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d extends j implements Function1<rl.i, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f28537a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar) {
        super(1);
        this.f28537a = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(rl.i iVar) {
        List list;
        boolean z10;
        rl.h hVar;
        s sVar;
        s sVar2;
        Iterator it;
        rl.f fVar;
        boolean z11;
        List list2;
        rl.g gVar;
        List<rl.c> list3;
        rl.e eVar;
        Long l10;
        Long l11;
        rl.i iVar2;
        rl.b bVar;
        u uVar;
        Integer num;
        String str;
        boolean z12;
        String str2;
        String str3;
        String str4;
        String str5;
        Long l12;
        Long l13;
        String str6;
        q qVar;
        n nVar;
        String apiVal;
        u uVar2;
        String str7;
        String apiVal2;
        rl.b bVar2;
        String str8;
        String str9;
        String apiVal3;
        String str10;
        n nVar2;
        String apiVal4;
        rl.g gVar2;
        n nVar3;
        Boolean bool;
        String apiVal5;
        String str11;
        String str12;
        String str13;
        rl.i it2 = iVar;
        Intrinsics.checkNotNullParameter(it2, "it");
        List<rl.c> list4 = it2.f29921b;
        if (list4 != null) {
            list = z.I(list4, 5);
        } else {
            list = null;
        }
        c cVar = this.f28537a;
        ArrayList arrayList = cVar.f28530l.f28531a;
        List<rl.c> list5 = it2.f29920a;
        List<rl.c> list6 = list5;
        ArrayList arrayList2 = new ArrayList(zr.q.i(list6));
        Iterator it3 = list6.iterator();
        while (it3.hasNext()) {
            rl.c cVar2 = (rl.c) it3.next();
            String str14 = cVar2.f29903f;
            rl.h.Companion.getClass();
            String apiVal6 = cVar2.f29898a;
            Intrinsics.checkNotNullParameter(apiVal6, "apiVal");
            rl.h[] values = rl.h.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    hVar = values[i10];
                    str13 = hVar.apiVal;
                    if (Intrinsics.a(str13, apiVal6)) {
                        break;
                    }
                    i10++;
                } else {
                    hVar = null;
                    break;
                }
            }
            if (hVar == null) {
                hVar = rl.h.UNDEFINED;
            }
            s.Companion.getClass();
            String apiVal7 = cVar2.f29899b;
            Intrinsics.checkNotNullParameter(apiVal7, "apiVal");
            s[] values2 = s.values();
            int length2 = values2.length;
            int i11 = 0;
            while (true) {
                if (i11 < length2) {
                    sVar = values2[i11];
                    s[] sVarArr = values2;
                    str12 = sVar.apiVal;
                    if (Intrinsics.a(str12, apiVal7)) {
                        break;
                    }
                    i11++;
                    values2 = sVarArr;
                } else {
                    sVar = null;
                    break;
                }
            }
            if (sVar == null) {
                sVar2 = s.UNDEFINED;
            } else {
                sVar2 = sVar;
            }
            k kVar = cVar2.f29918w;
            if (kVar != null && (apiVal5 = kVar.f29928e) != null) {
                rl.f.Companion.getClass();
                Intrinsics.checkNotNullParameter(apiVal5, "apiVal");
                rl.f[] values3 = rl.f.values();
                int length3 = values3.length;
                int i12 = 0;
                while (true) {
                    if (i12 < length3) {
                        fVar = values3[i12];
                        it = it3;
                        str11 = fVar.apiVal;
                        if (Intrinsics.a(str11, apiVal5)) {
                            break;
                        }
                        i12++;
                        it3 = it;
                    } else {
                        it = it3;
                        fVar = null;
                        break;
                    }
                }
                if (fVar == null) {
                    fVar = rl.f.UNDEFINED;
                }
            } else {
                it = it3;
                fVar = null;
            }
            List<n> list7 = cVar2.u;
            if (list7 != null && (nVar3 = (n) z.w(0, list7)) != null && (bool = nVar3.f29968c) != null) {
                z11 = bool.booleanValue();
            } else {
                z11 = false;
            }
            if (list7 != null && (nVar2 = (n) z.w(0, list7)) != null && (apiVal4 = nVar2.f29966a) != null) {
                rl.g.Companion.getClass();
                Intrinsics.checkNotNullParameter(apiVal4, "apiVal");
                rl.g[] values4 = rl.g.values();
                int length4 = values4.length;
                list2 = list;
                int i13 = 0;
                while (true) {
                    if (i13 < length4) {
                        gVar2 = values4[i13];
                        rl.g[] gVarArr = values4;
                        if (Intrinsics.a(gVar2.getApiVal(), apiVal4)) {
                            break;
                        }
                        i13++;
                        values4 = gVarArr;
                    } else {
                        gVar2 = null;
                        break;
                    }
                }
                if (gVar2 == null) {
                    gVar = rl.g.UNDEFINED;
                } else {
                    gVar = gVar2;
                }
            } else {
                list2 = list;
                gVar = null;
            }
            if (kVar != null && (str9 = kVar.f29930g) != null && (apiVal3 = o0.i(str9)) != null) {
                rl.e.Companion.getClass();
                Intrinsics.checkNotNullParameter(apiVal3, "apiVal");
                rl.e[] values5 = rl.e.values();
                int length5 = values5.length;
                list3 = list5;
                int i14 = 0;
                while (true) {
                    if (i14 < length5) {
                        eVar = values5[i14];
                        rl.e[] eVarArr = values5;
                        str10 = eVar.apiVal;
                        if (Intrinsics.a(str10, apiVal3)) {
                            break;
                        }
                        i14++;
                        values5 = eVarArr;
                    } else {
                        eVar = null;
                        break;
                    }
                }
                if (eVar == null) {
                    eVar = rl.e.UNDEFINED;
                }
            } else {
                list3 = list5;
                eVar = null;
            }
            String str15 = cVar2.f29911o;
            if (kVar != null) {
                l10 = kVar.f29924a;
            } else {
                l10 = null;
            }
            if (kVar != null) {
                l11 = kVar.f29925b;
            } else {
                l11 = null;
            }
            if (kVar != null && (apiVal2 = kVar.f29926c) != null) {
                rl.b.Companion.getClass();
                Intrinsics.checkNotNullParameter(apiVal2, "apiVal");
                rl.b[] values6 = rl.b.values();
                int length6 = values6.length;
                iVar2 = it2;
                int i15 = 0;
                while (true) {
                    if (i15 < length6) {
                        bVar2 = values6[i15];
                        rl.b[] bVarArr = values6;
                        str8 = bVar2.apiVal;
                        if (Intrinsics.a(str8, apiVal2)) {
                            break;
                        }
                        i15++;
                        values6 = bVarArr;
                    } else {
                        bVar2 = null;
                        break;
                    }
                }
                if (bVar2 != null) {
                    bVar = bVar2;
                } else {
                    throw new TypeCastException();
                }
            } else {
                iVar2 = it2;
                bVar = null;
            }
            Boolean bool2 = cVar2.f29919x;
            if (kVar != null && (apiVal = kVar.h) != null) {
                u.Companion.getClass();
                Intrinsics.checkNotNullParameter(apiVal, "apiVal");
                u[] values7 = u.values();
                int length7 = values7.length;
                int i16 = 0;
                while (true) {
                    if (i16 < length7) {
                        uVar2 = values7[i16];
                        u[] uVarArr = values7;
                        str7 = uVar2.apiVal;
                        if (Intrinsics.a(str7, apiVal)) {
                            break;
                        }
                        i16++;
                        values7 = uVarArr;
                    } else {
                        uVar2 = null;
                        break;
                    }
                }
                if (uVar2 == null) {
                    uVar2 = u.UNDEFINED;
                }
                uVar = uVar2;
            } else {
                uVar = null;
            }
            Long l14 = cVar2.f29913q;
            if (l14 != null) {
                num = Integer.valueOf((int) l14.longValue());
            } else {
                num = null;
            }
            t tVar = cVar2.f29914r;
            double d5 = tVar.f30012b;
            String str16 = tVar.f30011a.f29896a;
            if (kVar != null) {
                str = kVar.f29931i;
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z12) {
                if (kVar != null) {
                    str2 = kVar.f29932j;
                    str3 = str2;
                }
                str3 = null;
            } else {
                if (kVar != null) {
                    str2 = kVar.f29931i;
                    str3 = str2;
                }
                str3 = null;
            }
            if (kVar != null) {
                str4 = kVar.f29930g;
            } else {
                str4 = null;
            }
            if (kVar != null) {
                str5 = kVar.f29932j;
            } else {
                str5 = null;
            }
            m mVar = cVar2.f29916t;
            if (list7 == null || (nVar = (n) z.w(0, list7)) == null || (l13 = nVar.f29970e) == null) {
                if (mVar != null) {
                    l13 = mVar.f29965b;
                } else {
                    l12 = null;
                    if (mVar == null && (qVar = mVar.f29964a) != null) {
                        str6 = qVar.f29978b;
                    } else {
                        str6 = null;
                    }
                    arrayList2.add(new l(str14, hVar, sVar2, fVar, z11, gVar, eVar, str15, l10, l11, bVar, bool2, uVar, num, d5, str16, str3, str4, str5, l12, str6, cVar2.f29903f, cVar2.f29915s, cVar2.f29901d, cVar2.f29905i, cVar2.f29902e));
                    it3 = it;
                    list = list2;
                    list5 = list3;
                    it2 = iVar2;
                }
            }
            l12 = l13;
            if (mVar == null) {
            }
            str6 = null;
            arrayList2.add(new l(str14, hVar, sVar2, fVar, z11, gVar, eVar, str15, l10, l11, bVar, bool2, uVar, num, d5, str16, str3, str4, str5, l12, str6, cVar2.f29903f, cVar2.f29915s, cVar2.f29901d, cVar2.f29905i, cVar2.f29902e));
            it3 = it;
            list = list2;
            list5 = list3;
            it2 = iVar2;
        }
        rl.i iVar3 = it2;
        List list8 = list;
        arrayList.addAll(arrayList2);
        c.a aVar = cVar.f28530l;
        aVar.f28533c = iVar3.f29922c;
        ArrayList arrayList3 = aVar.f28532b;
        arrayList3.addAll(list5);
        if (list8 != null ? !(list8.size() >= 5 ? rl.d.a(list8, arrayList3) : arrayList3.size() == list8.size() && rl.d.a(list8, arrayList3)) : !arrayList3.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        cVar.f28528j.c(aVar.f28531a);
        cVar.f28529k.c(Boolean.valueOf(z10));
        return Unit.f21786a;
    }
}
