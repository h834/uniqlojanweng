package dm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchContentsViewModel.kt */
/* loaded from: classes2.dex */
public final class r extends ms.j implements Function1<em.j, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f12091a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar) {
        super(1);
        this.f12091a = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(em.j jVar) {
        em.j it = jVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f12091a.R = it;
        return Unit.f21786a;
    }
}
