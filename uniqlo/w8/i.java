package w8;

import com.fastretailing.data.setting.entity.DeviceSettings;
import dr.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w8.h;

/* compiled from: NotificationSettingRemoteImpl.kt */
/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h.a f34120a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f34121b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f34122c;

    public i(@NotNull h.a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f34120a = api;
        this.f34121b = apiParameter;
        this.f34122c = handler;
    }

    @Override // w8.h
    @NotNull
    public final r a(@NotNull DeviceSettings deviceSettings) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        w7.b bVar = this.f34121b;
        return s.e(this.f34120a.b(bVar.B0(), bVar.getLocale(), true, deviceSettings), this.f34122c);
    }

    @Override // w8.h
    @NotNull
    public final ir.h b(@NotNull String deviceHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        w7.b bVar = this.f34121b;
        return s.f(this.f34120a.a(bVar.B0(), bVar.getLocale(), true, deviceHash), this.f34122c);
    }
}
