package w8;

import com.fastretailing.data.setting.entity.DeliverySegment;
import java.util.List;
import kotlin.jvm.functions.Function0;
import ms.j;

/* compiled from: NotificationSettingDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e extends j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g<Object> f34113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<DeliverySegment> f34114b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g<Object> gVar, List<DeliverySegment> list) {
        super(0);
        this.f34113a = gVar;
        this.f34114b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f34113a.b(this.f34114b);
    }
}
