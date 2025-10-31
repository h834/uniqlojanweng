package k8;

import ag.x;
import com.fastretailing.data.message.entity.Message;
import com.fastretailing.data.message.entity.UpdateDeviceInfoBody;
import dr.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: MessageRemoteV1.kt */
/* loaded from: classes.dex */
public final class m implements l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f20645a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f20646b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f20647c;

    /* compiled from: MessageRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/messages")
        p<st.d<Message>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @t("sinceMessageId") String str4, @t("sinceTimestamp") Integer num, @t("limit") Integer num2, @t("imageRatio") @NotNull String str5);

        @ut.o("{brand}/{region}/messages/devices/token")
        @NotNull
        wq.b b(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @ut.a @NotNull UpdateDeviceInfoBody updateDeviceInfoBody);
    }

    public m(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f20645a = api;
        this.f20646b = apiParameter;
        this.f20647c = handler;
    }

    @Override // k8.l
    @NotNull
    public final r a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        x.l(str, "deviceHash", str2, "deviceName", str3, "deviceToken");
        w7.b bVar = this.f20646b;
        return w7.s.e(this.f20645a.b(bVar.a(), bVar.B0(), new UpdateDeviceInfoBody(str, str2, str3)), this.f20647c);
    }

    @Override // k8.l
    @NotNull
    public final ir.h b(String str, @NotNull String imageRatio, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        a aVar = this.f20645a;
        w7.b bVar = this.f20646b;
        return w7.s.d(aVar.a(bVar.a(), bVar.B0(), bVar.getLocale(), str, num, num2, imageRatio), this.f20647c);
    }
}
