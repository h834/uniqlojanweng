package pm;

import android.view.View;
import ko.j;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27637a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27638b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27639c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27640d;

    public /* synthetic */ k0(Object obj, int i10, int i11, Object obj2) {
        this.f27637a = i11;
        this.f27639c = obj;
        this.f27640d = obj2;
        this.f27638b = i10;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, androidx.recyclerview.widget.RecyclerView$d0] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        String str;
        boolean z11;
        boolean z12;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i10 = this.f27637a;
        int i11 = 0;
        Object obj = this.f27640d;
        Object obj2 = this.f27639c;
        switch (i10) {
            case 0:
                l0 this$0 = (l0) obj2;
                String priceGroupSequence = (String) obj;
                int i12 = this.f27638b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(priceGroupSequence, "$priceGroupSequence");
                vt.a.f33658a.a(" useOtherStore : " + this$0.f27651a0, new Object[0]);
                com.uniqlo.ja.catalogue.screen.storelist.a aVar = this$0.f27664p;
                String z13 = this$0.z();
                String str7 = this$0.T;
                if (str7 != null) {
                    String str8 = this$0.E;
                    if (str8 != null && !kotlin.text.n.k(str8)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    String str9 = "000";
                    if (z10) {
                        str = "000";
                    } else {
                        str = this$0.E;
                    }
                    String str10 = this$0.F;
                    if (str10 != null && !kotlin.text.n.k(str10)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z11) {
                        str9 = this$0.F;
                    }
                    String str11 = this$0.G;
                    if (str11 != null && !kotlin.text.n.k(str11)) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        str2 = "PTB000";
                    } else {
                        str2 = this$0.G;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str7);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append("-");
                    sb2.append(str9);
                    String n10 = a0.a.n(sb2, "-", str2);
                    qm.g gVar = this$0.N;
                    if (gVar == null || (str6 = gVar.f28576k) == null) {
                        str3 = "";
                    } else {
                        str3 = str6;
                    }
                    String str12 = this$0.H;
                    if (str12 == null) {
                        str4 = "";
                    } else {
                        str4 = str12;
                    }
                    String str13 = this$0.B;
                    String str14 = this$0.C;
                    String str15 = this$0.D;
                    if (str15 == null || kotlin.text.n.k(str15)) {
                        i11 = 1;
                    }
                    if (i11 != 0) {
                        str5 = "-";
                    } else {
                        str5 = this$0.D;
                    }
                    String str16 = this$0.W;
                    if (str16 != null) {
                        aVar.Q3(z13, priceGroupSequence, n10, str16, str13, str14, str5, str3, str4, i12, this$0.f27651a0, this$0.I);
                        hj.j jVar = this$0.f27675v;
                        String z14 = this$0.z();
                        String str17 = this$0.W;
                        if (str17 != null) {
                            double d5 = this$0.Y;
                            double d10 = d5 * i12;
                            String str18 = this$0.S;
                            if (str18 != null) {
                                String str19 = this$0.T;
                                if (str19 != null) {
                                    hj.j.m(jVar, z14, str17, d5, d10, i12, null, true, str18, str19, 32);
                                    return;
                                } else {
                                    Intrinsics.k("l1Id");
                                    throw null;
                                }
                            }
                            Intrinsics.k("productId");
                            throw null;
                        }
                        Intrinsics.k("productName");
                        throw null;
                    }
                    Intrinsics.k("productName");
                    throw null;
                }
                Intrinsics.k("l1Id");
                throw null;
            default:
                ms.y viewHolder = (ms.y) obj2;
                ko.j this$02 = (ko.j) obj;
                j.b bVar = ko.j.f21586h1;
                Intrinsics.checkNotNullParameter(viewHolder, "$viewHolder");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                ?? G = this$02.t0().E.G(this.f27638b);
                viewHolder.f23716a = G;
                if (G != 0) {
                    View view = G.f5531a;
                    if (view != null) {
                        i11 = view.getBottom();
                    }
                    this$02.A0(i11);
                    return;
                }
                return;
        }
    }
}
