package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.k;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import sg.c;
import ug.g;
import ug.h;
import xg.d;

/* loaded from: classes2.dex */
public class FirebasePerfOkHttpClient {
    public static void a(Response response, c cVar, long j10, long j11) {
        Request request = response.f26127a;
        if (request == null) {
            return;
        }
        cVar.s(request.f26109a.h().toString());
        cVar.d(request.f26110b);
        RequestBody requestBody = request.f26112d;
        if (requestBody != null) {
            long a10 = requestBody.a();
            if (a10 != -1) {
                cVar.f(a10);
            }
        }
        ResponseBody responseBody = response.f26133i;
        if (responseBody != null) {
            long contentLength = responseBody.contentLength();
            if (contentLength != -1) {
                cVar.k(contentLength);
            }
            MediaType contentType = responseBody.contentType();
            if (contentType != null) {
                cVar.h(contentType.f26050a);
            }
        }
        cVar.e(response.f26130d);
        cVar.g(j10);
        cVar.o(j11);
        cVar.b();
    }

    @Keep
    public static void enqueue(Call call, Callback callback) {
        k kVar = new k();
        call.d0(new g(callback, d.A, kVar, kVar.f10119a));
    }

    @Keep
    public static Response execute(Call call) {
        c cVar = new c(d.A);
        k kVar = new k();
        long j10 = kVar.f10119a;
        try {
            Response execute = call.execute();
            a(execute, cVar, j10, kVar.a());
            return execute;
        } catch (IOException e10) {
            Request a10 = call.a();
            if (a10 != null) {
                HttpUrl httpUrl = a10.f26109a;
                if (httpUrl != null) {
                    cVar.s(httpUrl.h().toString());
                }
                String str = a10.f26110b;
                if (str != null) {
                    cVar.d(str);
                }
            }
            cVar.g(j10);
            cVar.o(kVar.a());
            h.c(cVar);
            throw e10;
        }
    }
}
