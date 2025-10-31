package a8;

import com.fastretailing.data.devices.entity.DevicesAuthResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class u<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f435a;

    public u(i iVar) {
        this.f435a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        DevicesAuthResult data = (DevicesAuthResult) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        i iVar = this.f435a;
        iVar.f408c.i(data.getMemberId());
        String sub = data.getSub();
        if (sub == null) {
            sub = "";
        }
        iVar.f408c.a0(sub);
    }
}
