package rt;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes2.dex */
public final class p implements d<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ws.l f30108a;

    public p(ws.m mVar) {
        this.f30108a = mVar;
    }

    @Override // rt.d
    public final void a(@NotNull b<Object> call, @NotNull z<Object> response) {
        Intrinsics.e(call, "call");
        Intrinsics.e(response, "response");
        h.a aVar = yr.h.f37737b;
        this.f30108a.resumeWith(response);
    }

    @Override // rt.d
    public final void b(@NotNull b<Object> call, @NotNull Throwable t7) {
        Intrinsics.e(call, "call");
        Intrinsics.e(t7, "t");
        h.a aVar = yr.h.f37737b;
        this.f30108a.resumeWith(yr.i.a(t7));
    }
}
