package q7;

import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCache;
import hr.f0;
import org.jetbrains.annotations.NotNull;
import wq.j;

/* compiled from: BodygramMySizeAssistDataManager.kt */
/* loaded from: classes.dex */
public interface a<GarmentSupportT> {
    void W();

    @NotNull
    f0 X(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @NotNull
    j<String> Y(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4);

    void saveRecommendedSize(@NotNull BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache);
}
