package com.google.firebase.perf.network;

import a0.a;
import androidx.annotation.Keep;
import com.google.firebase.perf.util.k;
import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import sg.c;
import ug.f;
import ug.h;
import xg.d;

/* loaded from: classes2.dex */
public class FirebasePerfHttpClient {
    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpUriRequest.getURI().toString());
            c10.d(httpUriRequest.getMethod());
            Long a10 = h.a(httpUriRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            HttpResponse execute = httpClient.execute(httpUriRequest);
            c10.o(kVar.a());
            c10.e(execute.getStatusLine().getStatusCode());
            Long a11 = h.a(execute);
            if (a11 != null) {
                c10.k(a11.longValue());
            }
            String b9 = h.b(execute);
            if (b9 != null) {
                c10.h(b9);
            }
            c10.b();
            return execute;
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpUriRequest.getURI().toString());
            c10.d(httpUriRequest.getMethod());
            Long a10 = h.a(httpUriRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            HttpResponse execute = httpClient.execute(httpUriRequest, httpContext);
            c10.o(kVar.a());
            c10.e(execute.getStatusLine().getStatusCode());
            Long a11 = h.a(execute);
            if (a11 != null) {
                c10.k(a11.longValue());
            }
            String b9 = h.b(execute);
            if (b9 != null) {
                c10.h(b9);
            }
            c10.b();
            return execute;
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpUriRequest.getURI().toString());
            c10.d(httpUriRequest.getMethod());
            Long a10 = h.a(httpUriRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            return (T) httpClient.execute(httpUriRequest, new f(responseHandler, kVar, c10));
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpUriRequest.getURI().toString());
            c10.d(httpUriRequest.getMethod());
            Long a10 = h.a(httpUriRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            return (T) httpClient.execute(httpUriRequest, new f(responseHandler, kVar, c10), httpContext);
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            c10.d(httpRequest.getRequestLine().getMethod());
            Long a10 = h.a(httpRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            HttpResponse execute = httpClient.execute(httpHost, httpRequest);
            c10.o(kVar.a());
            c10.e(execute.getStatusLine().getStatusCode());
            Long a11 = h.a(execute);
            if (a11 != null) {
                c10.k(a11.longValue());
            }
            String b9 = h.b(execute);
            if (b9 != null) {
                c10.h(b9);
            }
            c10.b();
            return execute;
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            c10.d(httpRequest.getRequestLine().getMethod());
            Long a10 = h.a(httpRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            HttpResponse execute = httpClient.execute(httpHost, httpRequest, httpContext);
            c10.o(kVar.a());
            c10.e(execute.getStatusLine().getStatusCode());
            Long a11 = h.a(execute);
            if (a11 != null) {
                c10.k(a11.longValue());
            }
            String b9 = h.b(execute);
            if (b9 != null) {
                c10.h(b9);
            }
            c10.b();
            return execute;
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            c10.d(httpRequest.getRequestLine().getMethod());
            Long a10 = h.a(httpRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            return (T) httpClient.execute(httpHost, httpRequest, new f(responseHandler, kVar, c10));
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) {
        k kVar = new k();
        c c10 = c.c(d.A);
        try {
            c10.s(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            c10.d(httpRequest.getRequestLine().getMethod());
            Long a10 = h.a(httpRequest);
            if (a10 != null) {
                c10.f(a10.longValue());
            }
            kVar.c();
            c10.g(kVar.b());
            return (T) httpClient.execute(httpHost, httpRequest, new f(responseHandler, kVar, c10), httpContext);
        } catch (IOException e10) {
            a.s(kVar, c10, c10);
            throw e10;
        }
    }
}
