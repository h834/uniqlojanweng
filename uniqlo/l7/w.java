package l7;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class w extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22324b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(e0<Object, Object> e0Var, boolean z10) {
        super(0);
        this.f22323a = e0Var;
        this.f22324b = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        e0<Object, Object> e0Var = this.f22323a;
        ir.i iVar = new ir.i(e0Var.f22251b.a(true), new x(e0Var, this.f22324b, false));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }
}
