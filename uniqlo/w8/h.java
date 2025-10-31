package w8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.setting.entity.DeviceSettings;
import dr.r;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ut.n;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: NotificationSettingRemote.kt */
/* loaded from: classes.dex */
public interface h {

    /* compiled from: NotificationSettingRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/notifications/mine/device-settings")
        p<st.d<SPAResponseT<DeviceSettings>>> a(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("httpFailure") boolean z10, @t("deviceHash") @NotNull String str3);

        @NotNull
        @n("{region}/api/native-app/v5/{locale}/notifications/mine/device-settings")
        wq.b b(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("httpFailure") boolean z10, @ut.a @NotNull DeviceSettings deviceSettings);
    }

    @NotNull
    r a(@NotNull DeviceSettings deviceSettings);

    @NotNull
    ir.h b(@NotNull String str);
}
