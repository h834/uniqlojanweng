package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class n0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38834a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38835b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(j0 j0Var, String str) {
        super(0);
        this.f38834a = j0Var;
        this.f38835b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f38834a.D2(this.f38835b);
        return Unit.f21786a;
    }
}
