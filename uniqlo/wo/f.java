package wo;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import pm.l0;

/* compiled from: ChangeSkuBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class f extends j implements Function1<tm.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f34855a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(1);
        this.f34855a = iVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r0 == true) goto L11;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(tm.b bVar) {
        boolean z10;
        String str;
        Boolean bool;
        boolean z11;
        tm.b bVar2 = bVar;
        String str2 = bVar2.f31782d;
        if (str2 != null) {
            z10 = true;
            if (str2.length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        z10 = false;
        i iVar = this.f34855a;
        if (z10) {
            sm.d dVar = iVar.f34861x0;
            if (dVar != null) {
                dVar.C.s(bVar2);
                l0 l0Var = iVar.f34862y0;
                if (l0Var != null) {
                    l0Var.K0 = false;
                    String skuCode = "";
                    String str3 = bVar2.f31782d;
                    if (str3 == null) {
                        str = "";
                    } else {
                        str = str3;
                    }
                    l0Var.y(str);
                    Bundle bundle = iVar.f3302i;
                    if (bundle != null) {
                        bool = Boolean.valueOf(bundle.getBoolean("hasStoreInventoryPurchase"));
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            l0 l0Var2 = iVar.f34862y0;
                            if (l0Var2 != null) {
                                if (str3 != null) {
                                    skuCode = str3;
                                }
                                Intrinsics.checkNotNullParameter(skuCode, "skuCode");
                                Intrinsics.checkNotNullParameter(skuCode, "<set-?>");
                                l0Var2.V = skuCode;
                                if (l0Var2.f27677w.a0()) {
                                    l0Var2.f27664p.E4(5, "key_search_recommended_stores", skuCode);
                                }
                            } else {
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("storeListProductViewModel");
                throw null;
            }
        }
        iVar.s0();
        return Unit.f21786a;
    }
}
