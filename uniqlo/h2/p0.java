package h2;

import androidx.media3.exoplayer.source.i;
import com.appsflyer.internal.AFd1bSDK;
import com.appsflyer.internal.AFi1cSDK;
import com.appsflyer.internal.AFi1lSDK;
import com.google.firebase.perf.session.gauges.GaugeManager;
import hj.d;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import xd.t;
import yg.i;
import z2.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15386c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15387d;

    public /* synthetic */ p0(int i10, Object obj, Object obj2, Object obj3) {
        this.f15384a = i10;
        this.f15385b = obj;
        this.f15386c = obj2;
        this.f15387d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        double d5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i10 = this.f15384a;
        String str10 = null;
        Object obj = this.f15387d;
        Object obj2 = this.f15386c;
        Object obj3 = this.f15385b;
        switch (i10) {
            case 0:
                q0 q0Var = (q0) obj3;
                q0Var.getClass();
                q0Var.f15392c.K(((t.a) obj2).e(), (i.b) obj);
                return;
            case 1:
                l.a aVar = (l.a) obj3;
                aVar.getClass();
                int i11 = d2.y.f11361a;
                z2.l lVar = aVar.f37956b;
                lVar.getClass();
                lVar.g((androidx.media3.common.i) obj2, (g) obj);
                return;
            case 2:
                n4.l this$0 = (n4.l) obj3;
                String sql = (String) obj2;
                List inputArguments = (List) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(sql, "$sql");
                Intrinsics.checkNotNullParameter(inputArguments, "$inputArguments");
                this$0.getClass();
                throw null;
            case 3:
                AFd1bSDK.a((AFd1bSDK) obj3, (Throwable) obj2, (String) obj);
                return;
            case 4:
                ((AFi1cSDK) obj3).values((AFi1lSDK) obj2, (Runnable) obj);
                return;
            case 5:
                GaugeManager.d((GaugeManager) obj3, (String) obj2, (yg.d) obj);
                return;
            case 6:
                xg.d dVar = (xg.d) obj3;
                rg.a aVar2 = xg.d.f35709z;
                dVar.getClass();
                i.b M = yg.i.M();
                M.s();
                yg.i.J((yg.i) M.f10483b, (yg.h) obj2);
                dVar.d(M, (yg.d) obj);
                return;
            case 7:
                Pattern pattern = bh.e.f6794e;
                ((mb.b) obj3).a((String) obj2, (bh.c) obj);
                return;
            default:
                String l2Id = (String) obj3;
                String priceGroupSequence = (String) obj2;
                wl.i1 this$02 = (wl.i1) obj;
                Intrinsics.checkNotNullParameter(l2Id, "$l2Id");
                Intrinsics.checkNotNullParameter(priceGroupSequence, "$priceGroupSequence");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                vt.a.f33658a.a(a0.a.l("Product added to StoreBasket for L2ID ", l2Id, " and priceGroupSequence ", priceGroupSequence), new Object[0]);
                com.uniqlo.ja.catalogue.screen.storelist.a aVar3 = this$02.B;
                String str11 = this$02.E3;
                if (str11 == null) {
                    str = "";
                } else {
                    str = str11;
                }
                xl.m1 m1Var = this$02.M2;
                if (m1Var == null || (str9 = m1Var.h) == null) {
                    str2 = "";
                } else {
                    str2 = str9;
                }
                String str12 = this$02.N3;
                if (str12 == null) {
                    str3 = "";
                } else {
                    str3 = str12;
                }
                h1.o<Integer> oVar = this$02.f34553g3;
                Integer num = oVar.f15070b;
                if (num == null) {
                    num = 1;
                }
                xl.e0 e0Var = this$02.f34565j1.f15070b;
                if (e0Var != null) {
                    str4 = e0Var.f35857a;
                } else {
                    str4 = null;
                }
                xl.x0 x0Var = this$02.f34570k1.f15070b;
                if (x0Var != null) {
                    str10 = x0Var.f36167b;
                }
                String str13 = str10;
                xl.t0 t0Var = this$02.f34575l1.f15070b;
                if (t0Var == null || (str5 = t0Var.f36116a) == null) {
                    str5 = "-";
                }
                String str14 = str5;
                h1.o<String> oVar2 = this$02.J1;
                aVar3.Q3(l2Id, priceGroupSequence, str, oVar2.f15070b, str4, str13, str14, str2, str3, num.intValue(), this$02.O3, this$02.P3);
                xl.y0 W0 = this$02.W0();
                if (W0 != null) {
                    d5 = W0.f36205f;
                } else {
                    d5 = 0.0d;
                }
                double d10 = d5;
                Integer num2 = oVar.f15070b;
                if (num2 == null) {
                    num2 = 1;
                }
                int intValue = num2.intValue();
                hj.j jVar = this$02.I;
                String str15 = oVar2.f15070b;
                if (str15 == null) {
                    str6 = "";
                } else {
                    str6 = str15;
                }
                double d11 = intValue * d10;
                String str16 = this$02.f34557h3;
                if (str16 != null) {
                    xl.y yVar = this$02.f34605r3;
                    if (yVar != null) {
                        str7 = yVar.f36174b;
                    } else {
                        str7 = null;
                    }
                    if (str7 == null) {
                        str8 = "";
                    } else {
                        str8 = str7;
                    }
                    jVar.l(l2Id, str6, d10, d11, intValue, "product_detail", true, str16, str8);
                    hj.d dVar2 = this$02.K;
                    String str17 = this$02.f34557h3;
                    if (str17 != null) {
                        d.a.a(dVar2, "APPPRODUCT", "addtocart_op", str17, null, 8);
                        return;
                    } else {
                        Intrinsics.k("productId");
                        throw null;
                    }
                }
                Intrinsics.k("productId");
                throw null;
        }
    }
}
