package k8;

import ag.x;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.message.entity.MessageResult;
import com.fastretailing.data.message.entity.UpdateDeviceInfoBody;
import dr.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: MessageRemoteV2.kt */
/* loaded from: classes.dex */
public final class n implements l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f20648a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f20649b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f20650c;

    /* compiled from: MessageRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/messages")
        p<st.d<SPAResponseT<MessageResult>>> a(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("sinceMessageId") String str3, @t("sinceTimestamp") Integer num, @t("limit") Integer num2, @t("httpFailure") boolean z10);

        @ut.o("{region}/api/native-app/v5/{locale}/messages/devices/token")
        @NotNull
        wq.b b(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @ut.a @NotNull UpdateDeviceInfoBody updateDeviceInfoBody, @t("httpFailure") boolean z10);
    }

    public n(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f20648a = api;
        this.f20649b = apiParameter;
        this.f20650c = handler;
    }

    @Override // k8.l
    @NotNull
    public final r a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        x.l(str, "deviceHash", str2, "deviceName", str3, "deviceToken");
        w7.b bVar = this.f20649b;
        return w7.s.e(this.f20648a.b(bVar.B0(), bVar.getLocale(), new UpdateDeviceInfoBody(str, str2, str3), true), this.f20650c);
    }

    @Override // k8.l
    @NotNull
    public final ir.h b(String str, @NotNull String imageRatio, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        a aVar = this.f20648a;
        w7.b bVar = this.f20649b;
        ir.h hVar = new ir.h(w7.s.f(aVar.a(bVar.B0(), bVar.getLocale(), str, num, num2, true), this.f20650c), new o(this));
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }
}
