package u8;

import a2.p;
import android.util.Log;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.review.entity.FeedBackReviewV2;
import com.fastretailing.data.review.entity.FeedbackType;
import com.fastretailing.data.review.entity.ReviewCountsResult;
import com.fastretailing.data.review.entity.ReviewResultV2;
import hr.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import u8.e;
import w7.s;
import w7.x;
import w7.y;
import yr.l;

/* compiled from: ReviewDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class c<T, ReviewCountsT> implements u8.a<T, ReviewCountsT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f32324a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<T, SPAResponseT<ReviewResultV2>> f32325b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<ReviewCountsT, ReviewCountsResult> f32326c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f32327d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y<T> f32328e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.a<l<String, FeedbackType, ReviewCountsT>> f32329f;

    /* compiled from: ReviewDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T, ReviewCountsT> f32330a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32331b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FeedbackType f32332c;

        public a(c<T, ReviewCountsT> cVar, String str, FeedbackType feedbackType) {
            this.f32330a = cVar;
            this.f32331b = str;
            this.f32332c = feedbackType;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            ReviewCountsResult reviewCountsResult = (ReviewCountsResult) it.getResult();
            if (reviewCountsResult != null) {
                c<T, ReviewCountsT> cVar = this.f32330a;
                cVar.f32329f.c(new l<>(this.f32331b, this.f32332c, cVar.f32326c.a(reviewCountsResult)));
            }
        }
    }

    /* compiled from: ReviewDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class b extends j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T, ReviewCountsT> f32333a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32334b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f32335c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FeedbackType f32336d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c<T, ReviewCountsT> cVar, String str, int i10, FeedbackType feedbackType) {
            super(0);
            this.f32333a = cVar;
            this.f32334b = str;
            this.f32335c = i10;
            this.f32336d = feedbackType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f32333a.a(this.f32334b, this.f32335c, this.f32336d, false);
        }
    }

    /* compiled from: ReviewDataManagerV2Impl.kt */
    /* renamed from: u8.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0454c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T, ReviewCountsT> f32337a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32338b;

        public C0454c(c<T, ReviewCountsT> cVar, String str) {
            this.f32337a = cVar;
            this.f32338b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT<ReviewResultV2> it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            c<T, ReviewCountsT> cVar = this.f32337a;
            cVar.f32328e.b(cVar.f32325b.a(it), this.f32338b);
        }
    }

    /* compiled from: ReviewDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T, ReviewCountsT> f32339a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32340b;

        public d(c<T, ReviewCountsT> cVar, String str) {
            this.f32339a = cVar;
            this.f32340b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            Log.w("ReviewDataManagerV2Impl", "updateReviews Error: " + it);
            c<T, ReviewCountsT> cVar = this.f32339a;
            cVar.f32328e.b(cVar.f32325b.a(new SPAResponseT<>("", new ReviewResultV2(null, null, null, null, false))), this.f32340b);
        }
    }

    public c(@NotNull e remote, @NotNull x<T, SPAResponseT<ReviewResultV2>> reviewMapper, @NotNull x<ReviewCountsT, ReviewCountsResult> reviewCountsMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(reviewMapper, "reviewMapper");
        Intrinsics.checkNotNullParameter(reviewCountsMapper, "reviewCountsMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f32324a = remote;
        this.f32325b = reviewMapper;
        this.f32326c = reviewCountsMapper;
        this.f32327d = devicesDataManager;
        this.f32328e = new y<>(0);
        tr.a<l<String, FeedbackType, ReviewCountsT>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f32329f = D;
    }

    @Override // u8.a
    @NotNull
    public final wq.b a(@NotNull String reviewId, int i10, @NotNull FeedbackType feedbackType, boolean z10) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        e eVar = this.f32324a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        FeedBackReviewV2 feedBackReviewV2 = new FeedBackReviewV2(i10, feedbackType);
        w7.b bVar = eVar.f32345b;
        return s.a(ag.x.d(new ir.f(s.f(eVar.f32344a.b(bVar.B0(), bVar.getLocale(), reviewId, feedBackReviewV2), eVar.f32346c), new a(this, reviewId, feedbackType)), "ignoreElement(...)"), this.f32327d, z10, new b(this, reviewId, i10, feedbackType));
    }

    @Override // u8.a
    @NotNull
    public final wq.j<l<String, FeedbackType, ReviewCountsT>> b() {
        tr.a<l<String, FeedbackType, ReviewCountsT>> aVar = this.f32329f;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // u8.a
    @NotNull
    public final a0 c(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        a0 a0Var = new a0(this.f32328e.a(productId));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // u8.a
    @NotNull
    public final wq.b d(@NotNull String productId, Integer num, Integer num2, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        e eVar = this.f32324a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        e.a aVar = eVar.f32344a;
        w7.b bVar = eVar.f32345b;
        dr.j jVar = new dr.j(new ir.d(new ir.f(s.f(aVar.a(bVar.B0(), productId, bVar.getLocale(), num, num2, "submission_time", "desc"), eVar.f32346c), new C0454c(this, productId)), new d(this, productId)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }
}
