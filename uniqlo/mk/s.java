package mk;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<xl.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23277a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar) {
        super(1);
        this.f23277a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(xl.b bVar) {
        xl.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        v vVar = this.f23277a;
        vVar.J.c(new Pair<>(Boolean.valueOf(vVar.f23289z), it));
        return Unit.f21786a;
    }
}
