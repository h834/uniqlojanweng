package w8;

import com.fastretailing.data.setting.entity.DeliverySegment;
import com.fastretailing.data.setting.entity.DeviceSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import w7.s;
import yq.j;

/* compiled from: NotificationSettingDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class f<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<DeliverySegment> f34115a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g<Object> f34116b;

    public f(g gVar, List list) {
        this.f34115a = list;
        this.f34116b = gVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<DeliverySegment> list = this.f34115a;
        DeviceSettings deviceSettings = new DeviceSettings(list, it);
        g<Object> gVar = this.f34116b;
        return s.a(gVar.f34117a.a(deviceSettings), gVar.f34118b, false, new e(gVar, list));
    }
}
