package a8;

import com.fastretailing.data.devices.entity.Devices;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f424b;

    public o(i iVar, String str) {
        this.f423a = iVar;
        this.f424b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Devices devices = (Devices) obj;
        Intrinsics.checkNotNullParameter(devices, "devices");
        i iVar = this.f423a;
        iVar.f408c.X(this.f424b);
        String sub = devices.getResult().getSub();
        if (sub == null) {
            sub = "";
        }
        q8.a aVar = iVar.f408c;
        aVar.a0(sub);
        aVar.i(devices.getResult().getMemberId());
        iVar.f407b.W();
        return dr.f.f12276a;
    }
}
