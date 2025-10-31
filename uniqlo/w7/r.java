package w7;

import com.fastretailing.data.common.SpaException;
import com.fastretailing.data.common.entity.SpaErrorResponse;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class r<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f34096a;

    public r(a aVar) {
        this.f34096a = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        SpaErrorResponse.SpaError error;
        ResponseBody responseBody;
        Throwable error2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error2, "error");
        a aVar = this.f34096a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(error2, "error");
        if (error2 instanceof HttpException) {
            HttpException httpException = (HttpException) error2;
            rt.z<?> zVar = httpException.f29671b;
            Integer num = null;
            if (zVar != null && (responseBody = zVar.f30225c) != null) {
                str = responseBody.string();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            SpaErrorResponse spaErrorResponse = (SpaErrorResponse) aVar.f34064a.d(SpaErrorResponse.class, str);
            if (spaErrorResponse != null && (error = spaErrorResponse.getError()) != null) {
                num = Integer.valueOf(error.getCode());
            }
            error2 = new SpaException(Integer.valueOf(httpException.f29670a), num, error2);
        }
        return wq.b.i(error2);
    }
}
