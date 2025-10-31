package fh;

import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionLifecycleClient.kt */
@es.e(c = "com.google.firebase.sessions.SessionLifecycleClient$sendLifecycleEvents$1", f = "SessionLifecycleClient.kt", l = {151}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class h0 extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f13918a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f13919b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<Message> f13920c;

    /* compiled from: Comparisons.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t7, T t10) {
            return bs.a.a(Long.valueOf(((Message) t7).getWhen()), Long.valueOf(((Message) t10).getWhen()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(g0 g0Var, List<Message> list, cs.a<? super h0> aVar) {
        super(2, aVar);
        this.f13919b = g0Var;
        this.f13920c = list;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new h0(this.f13919b, this.f13920c, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
        return ((h0) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z10;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f13918a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            gh.a aVar2 = gh.a.f14785a;
            this.f13918a = 1;
            obj = aVar2.b(this);
            if (obj == aVar) {
                return aVar;
            }
        }
        Map map = (Map) obj;
        if (map.isEmpty()) {
            Log.d("SessionLifecycleClient", "Sessions SDK did not have any dependent SDKs register as dependencies. Events will not be sent.");
        } else {
            Collection values = map.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    if (((gh.b) it.next()).b()) {
                        z10 = false;
                        break;
                    }
                }
            }
            z10 = true;
            if (z10) {
                Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
            } else {
                g0 g0Var = this.f13919b;
                List<Message> list = this.f13920c;
                for (Message message : zr.z.G(new a(), zr.z.r(zr.p.f(g0.a(g0Var, list, 2), g0.a(g0Var, list, 1))))) {
                    if (g0Var.f13906b != null) {
                        try {
                            Log.d("SessionLifecycleClient", "Sending lifecycle " + message.what + " to service");
                            Messenger messenger = g0Var.f13906b;
                            if (messenger != null) {
                                messenger.send(message);
                            }
                        } catch (RemoteException e10) {
                            Log.w("SessionLifecycleClient", "Unable to deliver message: " + message.what, e10);
                            g0Var.b(message);
                        }
                    } else {
                        g0Var.b(message);
                    }
                }
            }
        }
        return Unit.f21786a;
    }
}
