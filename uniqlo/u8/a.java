package u8;

import com.fastretailing.data.review.entity.FeedbackType;
import hr.a0;
import org.jetbrains.annotations.NotNull;
import wq.j;
import yr.l;

/* compiled from: ReviewDataManager.kt */
/* loaded from: classes.dex */
public interface a<ReviewT, ReviewCountsT> {
    @NotNull
    wq.b a(@NotNull String str, int i10, @NotNull FeedbackType feedbackType, boolean z10);

    @NotNull
    j<l<String, FeedbackType, ReviewCountsT>> b();

    @NotNull
    a0 c(@NotNull String str);

    @NotNull
    wq.b d(@NotNull String str, Integer num, Integer num2, boolean z10);
}
