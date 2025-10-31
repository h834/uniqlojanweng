package w8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.setting.entity.DeviceSettings;
import ir.k;
import ir.n;
import ir.s;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: NotificationSettingDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class g<NotificationSettingsT> implements a<NotificationSettingsT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f34117a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a8.f f34118b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<NotificationSettingsT, SPAResponseT<DeviceSettings>> f34119c;

    public g(@NotNull h remote, @NotNull a8.f devicesDataManager, @NotNull x<NotificationSettingsT, SPAResponseT<DeviceSettings>> mapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f34117a = remote;
        this.f34118b = devicesDataManager;
        this.f34119c = mapper;
    }

    @Override // w8.a
    @NotNull
    public final s a(boolean z10) {
        a8.f fVar = this.f34118b;
        k b9 = fVar.b();
        b bVar = new b(this);
        b9.getClass();
        n nVar = new n(new ir.h(b9, bVar), new c(this));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return w7.s.b(nVar, fVar, z10, new d(this, z10));
    }

    @Override // w8.a
    @NotNull
    public final ir.i b(@NotNull List settingList) {
        Intrinsics.checkNotNullParameter(settingList, "settingList");
        k b9 = this.f34118b.b();
        f fVar = new f(this, settingList);
        b9.getClass();
        ir.i iVar = new ir.i(b9, fVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }
}
