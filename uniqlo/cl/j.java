package cl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar) {
        super(0);
        this.f7509a = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        b bVar = this.f7509a;
        dr.s o10 = bVar.f7474i.Y().k(bVar.f14801b).o(bVar.f14800a);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        return o10;
    }
}
