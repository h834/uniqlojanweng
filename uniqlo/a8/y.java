package a8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.devices.entity.Devices;
import com.fastretailing.data.devices.entity.DevicesAuthResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesRemoteV2.kt */
/* loaded from: classes.dex */
public final class y<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final y<T, R> f444a = new y<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String status = it.getStatus();
        Object result = it.getResult();
        Intrinsics.c(result);
        return wq.p.f(new Devices(status, (DevicesAuthResult) result));
    }
}
