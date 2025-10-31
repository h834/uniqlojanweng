package sl;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PermissionViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f31151p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f31152q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f31153r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull b useCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f31151p = useCase;
        this.f31152q = androidx.activity.b.l("create(...)");
        this.f31153r = androidx.activity.b.l("create(...)");
    }
}
