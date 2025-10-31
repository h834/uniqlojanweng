package rt;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
import yr.h;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes2.dex */
public final class n implements d<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ws.l f30106a;

    public n(ws.m mVar) {
        this.f30106a = mVar;
    }

    @Override // rt.d
    public final void a(@NotNull b<Object> call, @NotNull z<Object> response) {
        Intrinsics.e(call, "call");
        Intrinsics.e(response, "response");
        boolean a10 = response.a();
        ws.l lVar = this.f30106a;
        if (a10) {
            h.a aVar = yr.h.f37737b;
            lVar.resumeWith(response.f30224b);
        } else {
            HttpException httpException = new HttpException(response);
            h.a aVar2 = yr.h.f37737b;
            lVar.resumeWith(yr.i.a(httpException));
        }
    }

    @Override // rt.d
    public final void b(@NotNull b<Object> call, @NotNull Throwable t7) {
        Intrinsics.e(call, "call");
        Intrinsics.e(t7, "t");
        h.a aVar = yr.h.f37737b;
        this.f30106a.resumeWith(yr.i.a(t7));
    }
}
