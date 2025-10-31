package ko;

import ko.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t.a f21716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t.a aVar) {
        super(1);
        this.f21716a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer invoke;
        int intValue;
        Integer position = num;
        Intrinsics.checkNotNullParameter(position, "position");
        t.a aVar = this.f21716a;
        if (Intrinsics.a(aVar.f21727d.f38749a0, position)) {
            zl.b bVar = aVar.f21729f;
            if (!bVar.f38526a.isEmpty() && (invoke = aVar.f21731i.invoke(bVar)) != null && bVar.f38526a.size() > (intValue = invoke.intValue())) {
                t.a.y(aVar, bVar.f38526a.get(intValue));
            }
        }
        return Unit.f21786a;
    }
}
