package a8;

import com.fastretailing.data.devices.entity.Devices;
import com.fastretailing.data.devices.entity.GetAccessTokenBody;
import com.fastretailing.data.devices.entity.UpdateLoginHashBody;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.k0;

/* compiled from: DevicesRemoteV1.kt */
/* loaded from: classes.dex */
public final class w implements v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f436a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f437b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f438c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f439d;

    /* compiled from: DevicesRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @ut.p("{brand}/{region}/devices/auth")
        @NotNull
        wq.b a(@NotNull @ut.j Map<String, String> map, @ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.a @NotNull UpdateLoginHashBody updateLoginHashBody);

        @ut.o("{brand}/{region}/devices/auth")
        @NotNull
        wq.p<st.d<Devices>> b(@NotNull @ut.j Map<String, String> map, @ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.a @NotNull GetAccessTokenBody getAccessTokenBody);
    }

    public w(@NotNull a api, @NotNull w7.b apiParameter, @NotNull String clientId, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f436a = api;
        this.f437b = apiParameter;
        this.f438c = handler;
        this.f439d = k0.b(new Pair("Fr-App-Client-Id", clientId));
    }

    @Override // a8.v
    @NotNull
    public final ir.h a(@NotNull String deviceHash, @NotNull String loginHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(loginHash, "loginHash");
        w7.b bVar = this.f437b;
        return w7.s.d(this.f436a.b(this.f439d, bVar.a(), bVar.B0(), new GetAccessTokenBody(deviceHash, loginHash)), this.f438c);
    }

    @Override // a8.v
    @NotNull
    public final dr.r b(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ag.x.l(str, "deviceHash", str2, "loginHash", str3, "oldLoginHash");
        w7.b bVar = this.f437b;
        return w7.s.c(this.f436a.a(this.f439d, bVar.a(), bVar.B0(), new UpdateLoginHashBody(str, str2, str3)), this.f438c);
    }
}
