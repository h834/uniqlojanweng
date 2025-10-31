package rm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: StoreMapViewModel.kt */
/* loaded from: classes2.dex */
public final class c extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f30014p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull a useCase, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f30014p = useCase;
        Intrinsics.checkNotNullExpressionValue(tr.a.D(), "create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }
}
