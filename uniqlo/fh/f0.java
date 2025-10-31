package fh;

import android.util.Log;
import gh.b;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionLifecycleClient.kt */
@es.e(c = "com.google.firebase.sessions.SessionLifecycleClient$ClientUpdateHandler$handleSessionUpdate$1", f = "SessionLifecycleClient.kt", l = {74}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class f0 extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f13899a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13900b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, cs.a<? super f0> aVar) {
        super(2, aVar);
        this.f13900b = str;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new f0(this.f13900b, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
        return ((f0) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f13899a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            gh.a aVar2 = gh.a.f14785a;
            this.f13899a = 1;
            obj = aVar2.b(this);
            if (obj == aVar) {
                return aVar;
            }
        }
        for (gh.b bVar : ((Map) obj).values()) {
            String str = this.f13900b;
            bVar.a(new b.C0199b(str));
            Log.d("SessionLifecycleClient", "Notified " + bVar.c() + " of new session " + str);
        }
        return Unit.f21786a;
    }
}
