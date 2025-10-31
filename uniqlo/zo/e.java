package zo;

import android.os.Bundle;
import gk.a0;
import gk.b0;
import gk.y;
import gk.z;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pm.l0;
import v8.a;
import zo.a;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<pm.q, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39187a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar) {
        super(1);
        this.f39187a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(pm.q qVar) {
        String str;
        String searchTerm;
        String storeType;
        int i10;
        String storeSize;
        boolean z10;
        String storeParking;
        String num;
        a.f entityType;
        pm.q qVar2 = qVar;
        a aVar = this.f39187a;
        l0 l0Var = aVar.A0;
        if (l0Var != null) {
            l0Var.f27660l0 = qVar2;
            Bundle bundle = aVar.f3302i;
            if (bundle != null) {
                str = bundle.getString("skuCode");
            } else {
                str = null;
            }
            if (str != null) {
                l0Var.y(str);
                Intrinsics.c(qVar2);
                String str2 = qVar2.f27707b;
                String storePrefecture = "";
                if (str2 == null || (searchTerm = kotlin.text.r.S(str2).toString()) == null) {
                    searchTerm = "";
                }
                List<z> list = qVar2.f27710e;
                if (list == null || (storeType = zr.z.z(list, ",", null, null, b.f39184a, 30)) == null) {
                    storeType = "";
                }
                b0 b0Var = qVar2.f27709d;
                if (b0Var == null) {
                    i10 = -1;
                } else {
                    i10 = a.b.f39182a[b0Var.ordinal()];
                }
                if (i10 == 1 || b0Var == null || (entityType = b0Var.toEntityType()) == null || (storeSize = Integer.valueOf(entityType.getValue()).toString()) == null) {
                    storeSize = "";
                }
                List<a0> list2 = qVar2.f27711f;
                if (list2 != null && !list2.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    storeParking = "";
                } else {
                    storeParking = String.valueOf(a0.TRUE.getRawValue());
                }
                y yVar = y.f14869d;
                y yVar2 = qVar2.f27708c;
                if (!Intrinsics.a(yVar2, yVar) && yVar2 != null && (num = Integer.valueOf(yVar2.f14871a).toString()) != null) {
                    storePrefecture = num;
                }
                hj.j jVar = aVar.f39180y0;
                if (jVar != null) {
                    Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
                    Intrinsics.checkNotNullParameter(storeType, "storeType");
                    Intrinsics.checkNotNullParameter(storeSize, "storeSize");
                    Intrinsics.checkNotNullParameter(storeParking, "storeParking");
                    Intrinsics.checkNotNullParameter(storePrefecture, "storePrefecture");
                    jVar.d(r0.d.a(new Pair("ua_event_category", "store_inventory"), new Pair("ua_event_action", "click_filter"), new Pair("search_term", searchTerm), new Pair("store_type", storeType), new Pair("store_size", storeSize), new Pair("store_parking", storeParking), new Pair("store_prefecture", storePrefecture)), "ua_event");
                    aVar.s0();
                    return Unit.f21786a;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("storeListViewModel");
        throw null;
    }
}
