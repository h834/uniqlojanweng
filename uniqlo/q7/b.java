package q7;

import com.fastretailing.data.bodygram.entity.GarmentSupportResponse;
import kotlin.jvm.internal.Intrinsics;
import yq.j;

/* compiled from: BodygramMySizeAssistDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c<Object> f28166a;

    public b(c<Object> cVar) {
        this.f28166a = cVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        GarmentSupportResponse it = (GarmentSupportResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f28166a.f28169c.a(it);
    }
}
