package s8;

import com.fastretailing.data.remoteconfig.entity.RemoteConfigEntity;
import kotlin.jvm.internal.Intrinsics;
import yq.j;

/* compiled from: RemoteConfigDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c<T> f30569a;

    public b(c<T> cVar) {
        this.f30569a = cVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        RemoteConfigEntity it = (RemoteConfigEntity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f30569a.f30571b.a(it);
    }
}
