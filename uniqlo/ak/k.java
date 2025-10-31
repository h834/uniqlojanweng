package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function1<zm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1172a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d dVar) {
        super(1);
        this.f1172a = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(zm.a aVar) {
        zm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f1172a.f1154w.c(Boolean.valueOf(it.J));
        return Unit.f21786a;
    }
}
