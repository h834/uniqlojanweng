package gm;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.review.entity.ReviewItemV2;
import com.fastretailing.data.review.entity.ReviewRateCount;
import com.fastretailing.data.review.entity.ReviewRating;
import com.fastretailing.data.review.entity.ReviewResultV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import w7.x;
import w7.z;
import zr.b0;
import zr.q;

/* compiled from: ReviewMapperV2.kt */
/* loaded from: classes2.dex */
public final class d implements x<hm.b, SPAResponseT<ReviewResultV2>> {
    @Override // w7.x
    public final hm.b a(SPAResponseT<ReviewResultV2> sPAResponseT) {
        boolean z10;
        List<ReviewItemV2> list;
        Integer num;
        ReviewRating rating;
        z pagination;
        Long l10;
        boolean z11;
        SPAResponseT<ReviewResultV2> entity = sPAResponseT;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ReviewResultV2 result = entity.getResult();
        if (result != null) {
            z10 = result.isAuthorized();
        } else {
            z10 = false;
        }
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
        List<ReviewItemV2> list2 = list;
        ArrayList arrayList = new ArrayList(q.i(list2));
        for (ReviewItemV2 reviewItemV2 : list2) {
            String ageGroup = reviewItemV2.getAgeGroup();
            String reviewText = reviewItemV2.getReviewText();
            Integer fitRating = reviewItemV2.getFitRating();
            String gender = reviewItemV2.getGender();
            String authorLocation = reviewItemV2.getAuthorLocation();
            String authorNickname = reviewItemV2.getAuthorNickname();
            Integer rating2 = reviewItemV2.getRating();
            String title = reviewItemV2.getTitle();
            String submissionTime = reviewItemV2.getSubmissionTime();
            if (submissionTime != null) {
                l10 = m.g(submissionTime);
            } else {
                l10 = null;
            }
            int id2 = reviewItemV2.getId();
            Integer bvId = reviewItemV2.getBvId();
            Integer fitRating2 = reviewItemV2.getFitRating();
            String purchasedSize = reviewItemV2.getPurchasedSize();
            String heightRange = reviewItemV2.getHeightRange();
            String weightRange = reviewItemV2.getWeightRange();
            String footSize = reviewItemV2.getFootSize();
            Integer helpfulCount = reviewItemV2.getHelpfulCount();
            boolean z12 = true;
            if (z10) {
                z11 = reviewItemV2.getUserCanLike();
            } else {
                z11 = true;
            }
            if (z10) {
                z12 = reviewItemV2.getUserCanReport();
            }
            arrayList.add(new hm.g(null, reviewText, fitRating, gender, authorLocation, authorNickname, rating2, title, l10, Integer.valueOf(id2), bvId, fitRating2, purchasedSize, ageGroup, heightRange, weightRange, footSize, helpfulCount, z11, z12, reviewItemV2.isIncentivized()));
        }
        if (result != null && (pagination = result.getPagination()) != null) {
            num = pagination.d();
        } else {
            num = null;
        }
        if (result != null && (rating = result.getRating()) != null) {
            Float average = rating.getAverage();
            Integer count = rating.getCount();
            Float fit = rating.getFit();
            ReviewRateCount rateCount = rating.getRateCount();
            if (rateCount != null) {
                hVar = new hm.h(rateCount.getOne(), rateCount.getTwo(), rateCount.getThree(), rateCount.getFour(), rateCount.getFive());
            }
            iVar = new hm.i(average, count, fit, hVar);
        }
        return new hm.b(arrayList, num, iVar);
    }

    @Override // w7.x
    @NotNull
    public final List<hm.b> b(@NotNull List<? extends SPAResponseT<ReviewResultV2>> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
