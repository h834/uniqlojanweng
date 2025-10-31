package j8;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: MappingRemoteV1.kt */
/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f17857a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f17858b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f17859c;

    /* compiled from: MappingRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/mapping/category")
        p<st.d<j8.a>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3);
    }

    public i(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f17857a = api;
        this.f17858b = apiParameter;
        this.f17859c = handler;
    }

    @Override // j8.h
    @NotNull
    public final p<j8.a> a() {
        w7.b bVar = this.f17858b;
        return w7.s.d(this.f17857a.a(bVar.a(), bVar.B0(), bVar.getLocale()), this.f17859c);
    }
}
