package fo;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ProductZoomImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class w1 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f14381a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(z1 z1Var, int i10) {
        super(1);
        this.f14381a = z1Var;
        this.f14382b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        bool.booleanValue();
        z1 z1Var = this.f14381a;
        ArrayList arrayList = z1Var.f14413i;
        int i10 = this.f14382b;
        if (!((xl.l0) arrayList.get(i10)).b()) {
            z1Var.p(i10);
        }
        return Unit.f21786a;
    }
}
