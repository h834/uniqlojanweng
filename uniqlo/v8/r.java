package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.store.entity.StoreList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class r<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33183a;

    public r(l<Object, Object, Object, Object> lVar) {
        this.f33183a = lVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        SPAResponseT<StoreList> it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        l<Object, Object, Object, Object> lVar = this.f33183a;
        lVar.f33140r.c(lVar.f33131i.a(it));
    }
}
