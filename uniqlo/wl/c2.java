package wl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class c2 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34392a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34393b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(i1 i1Var, String str) {
        super(0);
        this.f34392a = i1Var;
        this.f34393b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        String str;
        a.C0488a c0488a = vt.a.f33658a;
        i1 i1Var = this.f34392a;
        xl.y yVar = i1Var.f34605r3;
        if (yVar != null) {
            str = yVar.f36174b;
        } else {
            str = null;
        }
        StringBuilder o10 = a0.f.o("Product added to favorites for L1ID ", str, " and color code ");
        o10.append(this.f34393b);
        c0488a.a(o10.toString(), new Object[0]);
        String str2 = i1Var.f34557h3;
        if (str2 != null) {
            i1Var.f34591o3.c(str2);
            hj.a.b(i1Var.H, "Products", "Add_WishlistProduct", null, 0L, i1Var.D3, null, null, null, null, null, null, null, null, null, 131004);
            return Unit.f21786a;
        }
        Intrinsics.k("productId");
        throw null;
    }
}
