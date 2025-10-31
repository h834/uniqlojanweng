package uj;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.setting.entity.DeliverySegment;
import com.fastretailing.data.setting.entity.DeviceSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;

/* compiled from: NotificationSettingsMapper.kt */
/* loaded from: classes2.dex */
public final class j implements x<vj.b, SPAResponseT<DeviceSettings>> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    @Override // w7.x
    public final vj.b a(SPAResponseT<DeviceSettings> sPAResponseT) {
        ?? r02;
        List<DeliverySegment> deliverySegments;
        SPAResponseT<DeviceSettings> entity = sPAResponseT;
        Intrinsics.checkNotNullParameter(entity, "entity");
        DeviceSettings result = entity.getResult();
        if (result != null && (deliverySegments = result.getDeliverySegments()) != null) {
            List<DeliverySegment> list = deliverySegments;
            r02 = new ArrayList(zr.q.i(list));
            for (DeliverySegment deliverySegment : list) {
                r02.add(new vj.a(deliverySegment.getDeliverySegmentId(), deliverySegment.isEnabled()));
            }
        } else {
            r02 = b0.f39229a;
        }
        return new vj.b(r02);
    }

    @Override // w7.x
    @NotNull
    public final List<vj.b> b(@NotNull List<? extends SPAResponseT<DeviceSettings>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        return b0.f39229a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return b0.f39229a;
    }
}
