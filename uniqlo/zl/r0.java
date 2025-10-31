package zl;

import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class r0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38908b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38909c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f38910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(j0 j0Var, String str, String str2, String str3) {
        super(0);
        this.f38907a = j0Var;
        this.f38908b = str;
        this.f38909c = str2;
        this.f38910d = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        j0 j0Var = this.f38907a;
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = j0Var.f38683g;
        String str = this.f38908b;
        String str2 = this.f38909c;
        String str3 = this.f38910d;
        j0Var.F5(aVar.o0(str, str2, str3), o.c.RETRY, new r0(j0Var, str, str2, str3));
        return Unit.f21786a;
    }
}
