package zl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class q0 extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38875a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38876b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(j0 j0Var, String str) {
        super(0);
        this.f38875a = j0Var;
        this.f38876b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        d8.a<em.h> aVar = this.f38875a.h;
        String str = this.f38876b;
        Intrinsics.c(str);
        return aVar.x0(str);
    }
}
