package vk;

import an.i1;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.j;
import wq.o;

/* compiled from: IqUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final f8.a<wk.a> f33499g;

    @NotNull
    public final w h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull f8.a<wk.a> iqDataManager, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(iqDataManager, "iqDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f33499g = iqDataManager;
        this.h = commonPreferencesDataManager;
    }

    @Override // vk.b
    public final void C1(@NotNull String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter("app", "appType");
        xq.b m4 = this.f33499g.d(page, "app").k(this.f14801b).o(this.f14800a).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vk.b
    public final void U1() {
        f8.a<wk.a> aVar = this.f33499g;
        T d5 = aVar.a().d();
        Intrinsics.checkNotNullExpressionValue(d5, "blockingGet(...)");
        int intValue = ((Number) d5).intValue();
        if (intValue < 2) {
            aVar.b(intValue + 1);
        }
    }

    @Override // vk.b
    @NotNull
    public final j<wk.a> V3(@NotNull String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return this.f33499g.c(page);
    }

    @Override // vk.b
    @NotNull
    public final String a() {
        return this.h.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vk.b
    public final boolean a3() {
        T d5 = this.f33499g.a().d();
        Intrinsics.checkNotNullExpressionValue(d5, "blockingGet(...)");
        if (((Number) d5).intValue() < 2) {
            return true;
        }
        return false;
    }

    @Override // vk.b
    public final void h5() {
        this.f33499g.b(0);
    }

    @Override // vk.b
    @NotNull
    public final j<IqChatSetting> y() {
        return this.h.y();
    }
}
