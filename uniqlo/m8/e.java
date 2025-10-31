package m8;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;

/* compiled from: PhAccountRemoteV1.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f23135a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f23136b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f23137c;

    /* compiled from: PhAccountRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.b("{brand}/{region}/accounts/user")
        wq.b a(@s("brand") @NotNull String str, @s("region") @NotNull String str2);
    }

    public e(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f23135a = api;
        this.f23136b = apiParameter;
        this.f23137c = handler;
    }
}
