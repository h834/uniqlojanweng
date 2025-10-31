package wl;

import com.fastretailing.data.review.entity.FeedbackType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final f1<T, R> f34464a = new f1<>();

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34465a;

        static {
            int[] iArr = new int[FeedbackType.values().length];
            try {
                iArr[FeedbackType.LIKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackType.REPORT_ABUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34465a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        gm.a aVar;
        yr.l it = (yr.l) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = a.f34465a[((FeedbackType) it.f37748b).ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                aVar = gm.a.REPORT_ABUSE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            aVar = gm.a.LIKE;
        }
        return new hm.d(Integer.parseInt((String) it.f37747a), aVar, (hm.c) it.f37749c);
    }
}
