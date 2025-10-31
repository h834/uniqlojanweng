package p7;

import com.fastretailing.data.basket.entity.BasketResultV2;
import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasketDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class f<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<T> f27187a;

    public f(e<T> eVar) {
        this.f27187a = eVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BasketResultV2 basketResultV2 = (BasketResultV2) it.getResult();
        if (basketResultV2 != null) {
            str = basketResultV2.getBasketId();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        e.a(this.f27187a, it, str);
    }
}
