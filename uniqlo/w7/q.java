package w7;

import android.util.Log;
import com.fastretailing.data.common.entity.SPABFFResponse;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class q<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f34095a;

    public q(a aVar) {
        this.f34095a = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        SPABFFResponse sPABFFResponse;
        boolean z10;
        Response response;
        Request request;
        st.d<T> result = (st.d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        Object obj2 = null;
        if (zVar != null) {
            sPABFFResponse = (SPABFFResponse) zVar.f30224b;
        } else {
            sPABFFResponse = null;
        }
        Throwable th2 = result.f31367b;
        if (th2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Intrinsics.c(zVar);
            if (zVar.a() && sPABFFResponse != null) {
                Response response2 = zVar.f30223a;
                if (response2 != null) {
                    Request request2 = response2.f26127a;
                    Response response3 = response2.f26134p;
                    if (response3 != null) {
                        Log.d("onResponse", "response is from NETWORK... " + request2.f26109a);
                    } else if (response2.f26135q != null && response3 == null) {
                        Log.d("onResponse", "response is from CACHE... " + request2.f26109a);
                    }
                }
                return wq.p.f(sPABFFResponse);
            }
        }
        StringBuilder sb2 = new StringBuilder("response is ERROR... ");
        if (zVar != null && (response = zVar.f30223a) != null && (request = response.f26127a) != null) {
            obj2 = request.f26109a;
        }
        if (obj2 == null) {
            obj2 = String.valueOf(th2);
        }
        sb2.append(obj2);
        Log.d("onResponse", sb2.toString());
        return wq.p.e(this.f34095a.c(result));
    }
}
