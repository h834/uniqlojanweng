package gm;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.q;

/* compiled from: ReviewViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function1<hm.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f14927a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f14927a = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(hm.b bVar) {
        Float f10;
        Integer num;
        String str;
        String str2;
        String str3;
        int i10;
        String str4;
        int i11;
        long j10;
        int i12;
        int i13;
        int i14;
        String str5;
        String str6;
        String str7;
        String str8;
        int i15;
        hm.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        l lVar = this.f14927a;
        tr.a<List<hm.g>> aVar = lVar.f14933v;
        List<hm.g> list = it.f15992a;
        ArrayList arrayList = new ArrayList(q.i(list));
        for (hm.g gVar : list) {
            String str9 = gVar.f16008f;
            if (str9 == null) {
                str = "";
            } else {
                str = str9;
            }
            String str10 = gVar.f16007e;
            if (str10 == null) {
                str2 = "";
            } else {
                str2 = str10;
            }
            Integer num2 = gVar.f16003a;
            String str11 = gVar.f16015v;
            String str12 = gVar.f16004b;
            if (str12 == null) {
                str3 = "";
            } else {
                str3 = str12;
            }
            Integer num3 = gVar.f16009i;
            if (num3 != null) {
                i10 = num3.intValue();
            } else {
                i10 = 0;
            }
            String str13 = gVar.f16010p;
            if (str13 == null) {
                str4 = "";
            } else {
                str4 = str13;
            }
            Integer num4 = gVar.f16005c;
            if (num4 != null) {
                i11 = num4.intValue();
            } else {
                i11 = 0;
            }
            String str14 = gVar.f16006d;
            Long l10 = gVar.f16011q;
            if (l10 != null) {
                j10 = l10.longValue();
            } else {
                j10 = 0;
            }
            Integer num5 = gVar.f16012r;
            if (num5 != null) {
                i12 = num5.intValue();
            } else {
                i12 = 0;
            }
            Integer num6 = gVar.f16013s;
            if (num6 != null) {
                i13 = num6.intValue();
            } else {
                i13 = 0;
            }
            Integer num7 = gVar.f16014t;
            if (num7 != null) {
                i14 = num7.intValue();
            } else {
                i14 = 0;
            }
            String str15 = gVar.u;
            if (str15 == null) {
                str5 = "";
            } else {
                str5 = str15;
            }
            String str16 = gVar.f16016w;
            if (str16 == null) {
                str6 = "";
            } else {
                str6 = str16;
            }
            String str17 = gVar.f16017x;
            if (str17 == null) {
                str7 = "";
            } else {
                str7 = str17;
            }
            String str18 = gVar.f16018y;
            if (str18 == null) {
                str8 = "";
            } else {
                str8 = str18;
            }
            Integer num8 = gVar.f16019z;
            if (num8 != null) {
                i15 = num8.intValue();
            } else {
                i15 = 0;
            }
            arrayList.add(new hm.g(num2, str3, Integer.valueOf(i11), str14, str2, str, Integer.valueOf(i10), str4, Long.valueOf(j10), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), str5, str11, str6, str7, str8, Integer.valueOf(i15), gVar.A, gVar.B, gVar.C));
        }
        aVar.c(arrayList);
        Float f11 = null;
        hm.i iVar = it.f15994c;
        if (iVar != null) {
            f10 = iVar.f16025a;
        } else {
            f10 = null;
        }
        if (iVar != null) {
            num = iVar.f16026b;
        } else {
            num = null;
        }
        if (iVar != null) {
            f11 = iVar.f16027c;
        }
        lVar.f14934w.s(new hm.j(f10, num, f11));
        return Unit.f21786a;
    }
}
