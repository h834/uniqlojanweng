package w7;

import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import com.fastretailing.data.common.entity.Error;
import com.fastretailing.data.common.entity.ErrorResponse;
import com.fastretailing.data.common.entity.SpaErrorResponse;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

/* compiled from: ApiErrorHandler.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final jh.h f34064a;

    public a(@NotNull jh.h gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f34064a = gson;
    }

    @NotNull
    public final Throwable a(@NotNull Throwable error) {
        ResponseBody responseBody;
        String str;
        int i10;
        String str2;
        Error error2;
        Error error3;
        Error error4;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof HttpException) {
            HttpException httpException = (HttpException) error;
            rt.z<?> zVar = httpException.f29671b;
            String str3 = null;
            if (zVar != null) {
                responseBody = zVar.f30225c;
            } else {
                responseBody = null;
            }
            if (responseBody != null) {
                str = responseBody.string();
            } else {
                str = null;
            }
            ErrorResponse errorResponse = (ErrorResponse) this.f34064a.d(ErrorResponse.class, str);
            if (errorResponse != null && (error4 = errorResponse.getError()) != null) {
                i10 = error4.getCode();
            } else {
                i10 = httpException.f29670a;
            }
            if (errorResponse != null && (error3 = errorResponse.getError()) != null) {
                str2 = error3.getId();
            } else {
                str2 = null;
            }
            if (errorResponse != null && (error2 = errorResponse.getError()) != null) {
                str3 = error2.getMessage();
            }
            return new ApiException(i10, str2, str3, error);
        }
        return error;
    }

    @NotNull
    public final <T> Throwable b(@NotNull st.d<T> result) {
        Throwable th2;
        String str;
        int i10;
        String str2;
        String str3;
        Error error;
        Error error2;
        Error error3;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        if (zVar != null) {
            if (!zVar.a()) {
                ResponseBody responseBody = zVar.f30225c;
                if (responseBody != null) {
                    str = responseBody.string();
                } else {
                    str = null;
                }
                ErrorResponse errorResponse = (ErrorResponse) this.f34064a.d(ErrorResponse.class, str);
                if (errorResponse != null && (error3 = errorResponse.getError()) != null) {
                    i10 = error3.getCode();
                } else {
                    i10 = zVar.f30223a.f26130d;
                }
                if (errorResponse != null && (error2 = errorResponse.getError()) != null) {
                    str2 = error2.getId();
                } else {
                    str2 = null;
                }
                if (errorResponse != null && (error = errorResponse.getError()) != null) {
                    str3 = error.getMessage();
                } else {
                    str3 = null;
                }
                th2 = new ApiException(i10, str2, str3, null);
            } else {
                th2 = new Exception();
            }
        } else {
            th2 = result.f31367b;
        }
        if (th2 == null) {
            return new Exception();
        }
        return th2;
    }

    @NotNull
    public final <T> Throwable c(@NotNull st.d<T> result) {
        String str;
        Integer num;
        SpaErrorResponse.SpaError error;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        if (zVar != null) {
            if (!zVar.a()) {
                ResponseBody responseBody = zVar.f30225c;
                if (responseBody != null) {
                    str = responseBody.string();
                } else {
                    str = null;
                }
                SpaErrorResponse spaErrorResponse = (SpaErrorResponse) this.f34064a.d(SpaErrorResponse.class, str);
                Integer valueOf = Integer.valueOf(zVar.f30223a.f26130d);
                if (spaErrorResponse != null && (error = spaErrorResponse.getError()) != null) {
                    num = Integer.valueOf(error.getCode());
                } else {
                    num = null;
                }
                return new SpaException(valueOf, num, null);
            }
            return new Exception();
        }
        Throwable th2 = result.f31367b;
        if (th2 == null) {
            return new Exception();
        }
        return th2;
    }
}
