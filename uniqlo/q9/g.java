package q9;

import h1.m;
import h1.o;
import h9.q;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DPayRegistrationWebViewModel.kt */
/* loaded from: classes.dex */
public final class g extends g9.b {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.b f28297p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final q f28298q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o<String> f28299r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final o<String> f28300s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final m<String, String> f28301t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f28302v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f28303w;

    public g(@NotNull h9.b docomoDataManager, @NotNull q paymentDataManager) {
        Intrinsics.checkNotNullParameter(docomoDataManager, "docomoDataManager");
        Intrinsics.checkNotNullParameter(paymentDataManager, "paymentDataManager");
        this.f28297p = docomoDataManager;
        this.f28298q = paymentDataManager;
        this.f28299r = new o<>("");
        this.f28300s = new o<>("");
        this.f28301t = new m<>();
        this.f28302v = androidx.activity.b.l("create(...)");
        this.f28303w = androidx.activity.b.l("create(...)");
    }
}
