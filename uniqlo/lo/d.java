package lo;

import a0.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ms.j;
import vt.a;
import xl.b0;

/* compiled from: PLPBottomSheet.kt */
/* loaded from: classes2.dex */
public final class d extends j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f22714a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22715b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b0 b0Var, String str) {
        super(0);
        this.f22714a = b0Var;
        this.f22715b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        a.C0488a c0488a = vt.a.f33658a;
        b0 b0Var = this.f22714a;
        StringBuilder o10 = f.o("Product removed from favorites for L1ID ", b0Var.f35821j, " and color code ");
        o10.append(this.f22715b);
        c0488a.a(o10.toString(), new Object[0]);
        b0Var.f35834x.s(false);
        b0Var.h = Boolean.FALSE;
        return Unit.f21786a;
    }
}
