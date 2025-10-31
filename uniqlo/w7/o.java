package w7;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f34093a;

    public o(a aVar) {
        this.f34093a = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        T t7;
        boolean z10;
        st.d<T> result = (st.d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        if (zVar != null) {
            t7 = zVar.f30224b;
        } else {
            t7 = null;
        }
        if (result.f31367b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Intrinsics.c(zVar);
            if (zVar.a() && t7 != null) {
                Response response = zVar.f30223a;
                if (response != null) {
                    Request request = response.f26127a;
                    Response response2 = response.f26134p;
                    if (response2 != null) {
                        Log.d("onResponse", "response is from NETWORK... " + request.f26109a);
                    } else if (response.f26135q != null && response2 == null) {
                        Log.d("onResponse", "response is from CACHE... " + request.f26109a);
                    }
                }
                return wq.p.f(t7);
            }
        }
        return wq.p.e(this.f34093a.b(result));
    }
}
