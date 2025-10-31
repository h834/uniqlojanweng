package wl;

import com.fastretailing.data.collection.entity.BackInStock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackInStockRegistrationViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b0 f34400p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34401q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34402r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.o<BackInStock> f34403s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull b0 useCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f34400p = useCase;
        this.f34401q = androidx.activity.b.l("create(...)");
        this.f34402r = androidx.activity.b.l("create(...)");
        this.f34403s = new h1.o<>();
    }

    @NotNull
    public final tr.b<String> x() {
        return this.f34402r;
    }
}
