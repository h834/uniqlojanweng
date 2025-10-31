package tl;

import com.fastretailing.data.personalcheckout.entity.PersonalCheckoutBasketRequest;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f31735a;

    public f(d dVar) {
        this.f31735a = dVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        PersonalCheckoutBasketRequest it = (PersonalCheckoutBasketRequest) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f31735a.f31727j.a(it);
    }
}
