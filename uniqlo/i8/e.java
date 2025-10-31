package i8;

import com.fastretailing.data.login.entity.Login;
import com.fastretailing.data.login.entity.LoginPost;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import wq.p;

/* compiled from: LoginRemote.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f16948a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f16949b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f16950c;

    /* compiled from: LoginRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @o("{brand}/{region}/accounts/login")
        @NotNull
        p<st.d<Login>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @ut.a @NotNull LoginPost loginPost);
    }

    public e(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f16948a = api;
        this.f16949b = apiParameter;
        this.f16950c = handler;
    }
}
