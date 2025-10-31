package hj;

import an.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.i0;
import wq.o;

/* compiled from: CertonaDataCollectionManagerImpl.kt */
/* loaded from: classes2.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final r7.c f15943a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q8.a f15944b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a0 f15945c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final o f15946d;

    public f(@NotNull r7.c certonaRemote, @NotNull q8.a accountPreferences, @NotNull a0 featureFlagsConfiguration, @NotNull kr.f subscribeOnScheduler) {
        Intrinsics.checkNotNullParameter(certonaRemote, "certonaRemote");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f15943a = certonaRemote;
        this.f15944b = accountPreferences;
        this.f15945c = featureFlagsConfiguration;
        this.f15946d = subscribeOnScheduler;
    }

    @Override // hj.d
    public final void a(@NotNull String url, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(url, "url");
        new dr.h(new i0(2, this, new r7.a(url, str, str2, str3))).l().o(this.f15946d).m();
    }

    @Override // hj.d
    public final void b(@NotNull r7.b certonaDataCollector) {
        Intrinsics.checkNotNullParameter(certonaDataCollector, "certonaDataCollector");
        new dr.h(new i0(2, this, certonaDataCollector.a())).l().o(this.f15946d).m();
    }
}
