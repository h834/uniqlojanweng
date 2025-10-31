package pm;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventoryPurchaseViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final wl.b0 f27688p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27689q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final h1.n f27690r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull wl.b0 productUseCase) {
        super(productUseCase);
        Intrinsics.checkNotNullParameter(productUseCase, "productUseCase");
        this.f27688p = productUseCase;
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        tr.b<o1> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.f27689q = bVar;
        this.f27690r = new h1.n(false);
    }
}
