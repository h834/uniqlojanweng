package qk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: ForceUpdateViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends j implements Function1<zm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f28514a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(1);
        this.f28514a = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(zm.a aVar) {
        zm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        h hVar = this.f28514a;
        hVar.f28524x.s(it.f39052c);
        hVar.f28525y = it.f39051b;
        return Unit.f21786a;
    }
}
