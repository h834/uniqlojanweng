package a8;

import a8.i;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class l<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f420a;

    public l(i iVar) {
        this.f420a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        i.a data = (i.a) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        i iVar = this.f420a;
        iVar.f408c.i(data.f415c);
        q8.a aVar = iVar.f408c;
        aVar.a0(data.f416d);
        aVar.z(data.f413a);
        aVar.X(data.f414b);
    }
}
