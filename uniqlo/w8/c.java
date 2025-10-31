package w8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.setting.entity.DeviceSettings;
import kotlin.jvm.internal.Intrinsics;
import yq.j;

/* compiled from: NotificationSettingDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g<Object> f34110a;

    public c(g<Object> gVar) {
        this.f34110a = gVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        SPAResponseT<DeviceSettings> it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f34110a.f34119c.a(it);
    }
}
