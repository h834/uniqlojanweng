package u8;

import com.fastretailing.data.review.entity.FeedbackType;
import com.fastretailing.data.review.entity.ReviewV1;
import hr.a0;
import hr.q;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import u8.d;
import w7.s;
import w7.x;
import w7.y;
import yr.l;

/* compiled from: ReviewDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class b<T, ReviewCountsT> implements u8.a<T, ReviewCountsT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f32313a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<T, ReviewV1> f32314b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a8.f f32315c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final y<T> f32316d;

    /* compiled from: ReviewDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<T, ReviewCountsT> f32317a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32318b;

        public a(b<T, ReviewCountsT> bVar, String str) {
            this.f32317a = bVar;
            this.f32318b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ReviewV1 it = (ReviewV1) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b<T, ReviewCountsT> bVar = this.f32317a;
            bVar.f32316d.b(bVar.f32314b.a(it), this.f32318b);
        }
    }

    /* compiled from: ReviewDataManagerV1Impl.kt */
    /* renamed from: u8.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0453b extends j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<T, ReviewCountsT> f32319a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32320b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Integer f32321c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Integer f32322d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f32323e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0453b(b<T, ReviewCountsT> bVar, String str, Integer num, Integer num2, boolean z10) {
            super(0);
            this.f32319a = bVar;
            this.f32320b = str;
            this.f32321c = num;
            this.f32322d = num2;
            this.f32323e = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f32319a.d(this.f32320b, this.f32321c, this.f32322d, this.f32323e);
        }
    }

    public b(@NotNull d remote, @NotNull x<T, ReviewV1> reviewMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(reviewMapper, "reviewMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f32313a = remote;
        this.f32314b = reviewMapper;
        this.f32315c = devicesDataManager;
        this.f32316d = new y<>(0);
    }

    @Override // u8.a
    @NotNull
    public final wq.b a(@NotNull String reviewId, int i10, @NotNull FeedbackType feedbackType, boolean z10) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // u8.a
    @NotNull
    public final wq.j<l<String, FeedbackType, ReviewCountsT>> b() {
        q qVar = q.f16424a;
        Intrinsics.checkNotNullExpressionValue(qVar, "empty(...)");
        return qVar;
    }

    @Override // u8.a
    @NotNull
    public final a0 c(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        a0 a0Var = new a0(this.f32316d.a(productId));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // u8.a
    @NotNull
    public final wq.b d(@NotNull String productId, Integer num, Integer num2, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        d dVar = this.f32313a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        d.a aVar = dVar.f32341a;
        w7.b bVar = dVar.f32342b;
        return s.a(ag.x.d(new ir.f(s.d(aVar.a(bVar.a(), bVar.B0(), productId, bVar.getLocale(), num, num2), dVar.f32343c), new a(this, productId)), "ignoreElement(...)"), this.f32315c, z10, new C0453b(this, productId, num, num2, z10));
    }
}
