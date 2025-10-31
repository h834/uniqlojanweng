package a8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.devices.entity.DevicesAuthResult;
import com.fastretailing.data.devices.entity.GetAccessTokenBody;
import com.fastretailing.data.devices.entity.UpdateLoginHashBody;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.k0;

/* compiled from: DevicesRemoteV2.kt */
/* loaded from: classes.dex */
public final class x implements v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f440a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f441b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f442c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f443d;

    /* compiled from: DevicesRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @ut.p("{region}/api/native-app/v5/{locale}/devices/auth")
        @NotNull
        wq.b a(@NotNull @ut.j Map<String, String> map, @ut.s("locale") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.a @NotNull UpdateLoginHashBody updateLoginHashBody);

        @ut.o("{region}/api/native-app/v5/{locale}/devices/auth")
        @NotNull
        wq.p<st.d<SPAResponseT<DevicesAuthResult>>> b(@NotNull @ut.j Map<String, String> map, @ut.s("locale") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.a @NotNull GetAccessTokenBody getAccessTokenBody);
    }

    public x(@NotNull a api, @NotNull w7.b apiParameter, @NotNull String clientId, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f440a = api;
        this.f441b = apiParameter;
        this.f442c = handler;
        this.f443d = k0.b(new Pair("Fr-App-Client-Id", clientId));
    }

    @Override // a8.v
    @NotNull
    public final ir.h a(@NotNull String deviceHash, @NotNull String loginHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(loginHash, "loginHash");
        w7.b bVar = this.f441b;
        ir.h hVar = new ir.h(w7.s.f(this.f440a.b(this.f443d, bVar.getLocale(), bVar.B0(), new GetAccessTokenBody(deviceHash, loginHash)), this.f442c), y.f444a);
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    @Override // a8.v
    @NotNull
    public final dr.r b(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ag.x.l(str, "deviceHash", str2, "loginHash", str3, "oldLoginHash");
        w7.b bVar = this.f441b;
        return w7.s.e(this.f440a.a(this.f443d, bVar.getLocale(), bVar.B0(), new UpdateLoginHashBody(str, str2, str3)), this.f442c);
    }
}
