package rt;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
import yr.h;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes2.dex */
public final class m implements d<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ws.l f30105a;

    public m(ws.m mVar) {
        this.f30105a = mVar;
    }

    @Override // rt.d
    public final void a(@NotNull b<Object> call, @NotNull z<Object> response) {
        Intrinsics.e(call, "call");
        Intrinsics.e(response, "response");
        boolean a10 = response.a();
        ws.l lVar = this.f30105a;
        if (a10) {
            Object obj = response.f30224b;
            if (obj == null) {
                Request a11 = call.a();
                a11.getClass();
                Intrinsics.checkNotNullParameter(j.class, "type");
                Object cast = j.class.cast(a11.f26113e.get(j.class));
                if (cast == null) {
                    Intrinsics.j();
                }
                Intrinsics.b(cast, "call.request().tag(Invocation::class.java)!!");
                StringBuilder sb2 = new StringBuilder("Response from ");
                Method method = ((j) cast).f30101a;
                Intrinsics.b(method, "method");
                Class<?> declaringClass = method.getDeclaringClass();
                Intrinsics.b(declaringClass, "method.declaringClass");
                sb2.append(declaringClass.getName());
                sb2.append('.');
                sb2.append(method.getName());
                sb2.append(" was null but response body type was declared as non-null");
                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
                h.a aVar = yr.h.f37737b;
                lVar.resumeWith(yr.i.a(kotlinNullPointerException));
                return;
            }
            h.a aVar2 = yr.h.f37737b;
            lVar.resumeWith(obj);
            return;
        }
        HttpException httpException = new HttpException(response);
        h.a aVar3 = yr.h.f37737b;
        lVar.resumeWith(yr.i.a(httpException));
    }

    @Override // rt.d
    public final void b(@NotNull b<Object> call, @NotNull Throwable t7) {
        Intrinsics.e(call, "call");
        Intrinsics.e(t7, "t");
        h.a aVar = yr.h.f37737b;
        this.f30105a.resumeWith(yr.i.a(t7));
    }
}
