package lo;

import a0.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ms.j;
import vt.a;
import xl.b0;

/* compiled from: PLPBottomSheet.kt */
/* loaded from: classes2.dex */
public final class e extends j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f22716a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22717b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b0 b0Var, String str) {
        super(0);
        this.f22716a = b0Var;
        this.f22717b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        a.C0488a c0488a = vt.a.f33658a;
        b0 b0Var = this.f22716a;
        StringBuilder o10 = f.o("Product added to favorites for L1ID ", b0Var.f35821j, " and color code ");
        o10.append(this.f22717b);
        c0488a.a(o10.toString(), new Object[0]);
        b0Var.f35834x.s(true);
        b0Var.h = Boolean.TRUE;
        return Unit.f21786a;
    }
}
