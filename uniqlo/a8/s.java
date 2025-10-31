package a8;

import com.fastretailing.data.devices.entity.Devices;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class s<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f430a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f431b;

    public s(i iVar, String str) {
        this.f430a = iVar;
        this.f431b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Devices device = (Devices) obj;
        Intrinsics.checkNotNullParameter(device, "device");
        this.f430a.f408c.X(this.f431b);
        return device.getResult();
    }
}
