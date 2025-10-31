package gm;

import com.fastretailing.data.review.entity.ReviewAgeRange;
import com.fastretailing.data.review.entity.ReviewGender;
import com.fastretailing.data.review.entity.ReviewItemV1;
import com.fastretailing.data.review.entity.ReviewRateCount;
import com.fastretailing.data.review.entity.ReviewRating;
import com.fastretailing.data.review.entity.ReviewResultV1;
import com.fastretailing.data.review.entity.ReviewV1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;
import zr.q;

/* compiled from: ReviewMapperV1.kt */
/* loaded from: classes2.dex */
public final class c implements x<hm.b, ReviewV1> {
    @Override // w7.x
    public final hm.b a(ReviewV1 reviewV1) {
        List<ReviewItemV1> list;
        Integer num;
        ReviewRating rating;
        Integer num2;
        String str;
        ReviewV1 entity = reviewV1;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ReviewResultV1 result = entity.getResult();
        hm.i iVar = null;
        hm.h hVar = null;
        iVar = null;
        if (result != null) {
            list = result.getItems();
        } else {
            list = null;
        }
        if (list == null) {
            list = b0.f39229a;
        }
        List<ReviewItemV1> list2 = list;
        ArrayList arrayList = new ArrayList(q.i(list2));
        for (ReviewItemV1 reviewItemV1 : list2) {
            ReviewAgeRange ageRange = reviewItemV1.getAgeRange();
            if (ageRange != null) {
                num2 = Integer.valueOf(ageRange.ordinal());
            } else {
                num2 = null;
            }
            String comment = reviewItemV1.getComment();
            Integer fit = reviewItemV1.getFit();
            ReviewGender gender = reviewItemV1.getGender();
            if (gender != null) {
                str = gender.getName();
            } else {
                str = null;
            }
            arrayList.add(new hm.g(num2, comment, fit, str, reviewItemV1.getLocation(), reviewItemV1.getName(), reviewItemV1.getRate(), reviewItemV1.getTitle(), reviewItemV1.getCreateData(), null, null, reviewItemV1.getFit(), reviewItemV1.getPurchasedSize(), null, reviewItemV1.getHeightRange(), reviewItemV1.getWeightRange(), reviewItemV1.getFootSize(), null, false, false, false));
        }
        if (result != null) {
            num = result.getTotal();
        } else {
            num = null;
        }
        if (result != null && (rating = result.getRating()) != null) {
            Float average = rating.getAverage();
            Integer count = rating.getCount();
            Float fit2 = rating.getFit();
            ReviewRateCount rateCount = rating.getRateCount();
            if (rateCount != null) {
                hVar = new hm.h(rateCount.getOne(), rateCount.getTwo(), rateCount.getThree(), rateCount.getFour(), rateCount.getFive());
            }
            iVar = new hm.i(average, count, fit2, hVar);
        }
        return new hm.b(arrayList, num, iVar);
    }

    @Override // w7.x
    @NotNull
    public final List<hm.b> b(@NotNull List<? extends ReviewV1> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ReviewV1 entity = (ReviewV1) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
