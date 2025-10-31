package mk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: FavoriteAllMapperV2.kt */
/* loaded from: classes2.dex */
public final class b implements w7.x<nk.a, List<? extends String>> {
    @Override // w7.x
    public final nk.a a(List<? extends String> list) {
        List<? extends String> entity = list;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new nk.a(entity);
    }

    @Override // w7.x
    @NotNull
    public final List<nk.a> b(@NotNull List<? extends List<? extends String>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        return b0.f39229a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        List entity = (List) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return b0.f39229a;
    }
}
