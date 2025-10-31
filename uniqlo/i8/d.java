package i8;

import a8.f;
import com.fastretailing.data.login.entity.Login;
import com.fastretailing.data.login.entity.LoginPost;
import dr.r;
import hr.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;

/* compiled from: LoginDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d<LOGIN_BUSINESS_MODEL> implements a<LOGIN_BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f16944a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<LOGIN_BUSINESS_MODEL, Login> f16945b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final f f16946c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.b<LOGIN_BUSINESS_MODEL> f16947d;

    public d(@NotNull e remote, @NotNull x<LOGIN_BUSINESS_MODEL, Login> loginMapper, @NotNull f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(loginMapper, "loginMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f16944a = remote;
        this.f16945b = loginMapper;
        this.f16946c = devicesDataManager;
        this.f16947d = androidx.activity.b.l("create(...)");
    }

    @Override // i8.a
    @NotNull
    public final r a(@NotNull String authKey, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(authKey, "authKey");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        e eVar = this.f16944a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(authKey, "authKey");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        w7.b bVar = eVar.f16949b;
        return s.a(ag.x.d(new ir.f(s.d(eVar.f16948a.a(bVar.a(), bVar.B0(), new LoginPost(authKey, basketId)), eVar.f16950c), new b(this)), "ignoreElement(...)"), this.f16946c, false, new c(this, authKey, basketId));
    }

    @Override // i8.a
    @NotNull
    public final a0 b() {
        tr.b<LOGIN_BUSINESS_MODEL> bVar = this.f16947d;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }
}
