package mk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function1<Long, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23270a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(v vVar) {
        super(1);
        this.f23270a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l10) {
        Long it = l10;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f23270a.K.s(false);
        return Unit.f21786a;
    }
}
