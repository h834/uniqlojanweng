package e8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class j<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object, Object> f12612a;

    public j(f<Object, Object> fVar) {
        this.f12612a = fVar;
    }

    @Override // yq.e
    public final void accept(@NotNull Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.f12612a.f12602i.c(it);
    }
}
