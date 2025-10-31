package gm;

import com.fastretailing.data.review.entity.ReviewCountsResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: ReviewCountsMapper.kt */
/* loaded from: classes2.dex */
public final class b implements x<hm.c, ReviewCountsResult> {
    @Override // w7.x
    public final hm.c a(ReviewCountsResult reviewCountsResult) {
        ReviewCountsResult entity = reviewCountsResult;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new hm.c(entity.getHelpfulCount(), entity.getReportAbuseCount());
    }

    @Override // w7.x
    @NotNull
    public final List<hm.c> b(@NotNull List<? extends ReviewCountsResult> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ReviewCountsResult entity = (ReviewCountsResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
