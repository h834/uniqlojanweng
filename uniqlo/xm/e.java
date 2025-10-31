package xm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CameraPermissionDialogViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f36231p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f36232q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull b useCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f36231p = useCase;
        this.f36232q = androidx.activity.b.l("create(...)");
    }
}
