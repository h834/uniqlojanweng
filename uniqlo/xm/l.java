package xm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebBrowserViewModel.kt */
/* loaded from: classes2.dex */
public final class l extends m {

    @NotNull
    public final cl.a T;

    @NotNull
    public final i U;

    @NotNull
    public final vk.b V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull cl.a useCase, @NotNull i webBrowserUseCase, @NotNull vk.b iqUseCase) {
        super(useCase, webBrowserUseCase, iqUseCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(webBrowserUseCase, "webBrowserUseCase");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        this.T = useCase;
        this.U = webBrowserUseCase;
        this.V = iqUseCase;
    }
}
