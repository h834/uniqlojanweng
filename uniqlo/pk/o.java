package pk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import vt.a;
import xl.y;

/* compiled from: FavoriteSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class o extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f27579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27580b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(k kVar, String str) {
        super(0);
        this.f27579a = kVar;
        this.f27580b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        String str;
        a.C0488a c0488a = vt.a.f33658a;
        y yVar = this.f27579a.f27572w;
        if (yVar != null) {
            str = yVar.f36174b;
        } else {
            str = null;
        }
        StringBuilder o10 = a0.f.o("Product added to favorites for L1ID ", str, " and L2ID ");
        o10.append(this.f27580b);
        c0488a.a(o10.toString(), new Object[0]);
        return Unit.f21786a;
    }
}
