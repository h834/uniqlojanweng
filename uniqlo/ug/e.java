package ug;

import com.google.firebase.perf.util.k;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import yg.h;

/* compiled from: InstrURLConnectionBase.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: f, reason: collision with root package name */
    public static final rg.a f32578f = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f32579a;

    /* renamed from: b, reason: collision with root package name */
    public final sg.c f32580b;

    /* renamed from: c, reason: collision with root package name */
    public long f32581c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f32582d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final k f32583e;

    public e(HttpURLConnection httpURLConnection, k kVar, sg.c cVar) {
        this.f32579a = httpURLConnection;
        this.f32580b = cVar;
        this.f32583e = kVar;
        cVar.s(httpURLConnection.getURL().toString());
    }

    public final void a() {
        long j10 = this.f32581c;
        sg.c cVar = this.f32580b;
        k kVar = this.f32583e;
        if (j10 == -1) {
            kVar.c();
            long j11 = kVar.f10119a;
            this.f32581c = j11;
            cVar.g(j11);
        }
        try {
            this.f32579a.connect();
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final Object b() {
        k kVar = this.f32583e;
        i();
        HttpURLConnection httpURLConnection = this.f32579a;
        int responseCode = httpURLConnection.getResponseCode();
        sg.c cVar = this.f32580b;
        cVar.e(responseCode);
        try {
            Object content = httpURLConnection.getContent();
            if (content instanceof InputStream) {
                cVar.h(httpURLConnection.getContentType());
                return new a((InputStream) content, cVar, kVar);
            }
            cVar.h(httpURLConnection.getContentType());
            cVar.k(httpURLConnection.getContentLength());
            cVar.o(kVar.a());
            cVar.b();
            return content;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final Object c(Class[] clsArr) {
        k kVar = this.f32583e;
        i();
        HttpURLConnection httpURLConnection = this.f32579a;
        int responseCode = httpURLConnection.getResponseCode();
        sg.c cVar = this.f32580b;
        cVar.e(responseCode);
        try {
            Object content = httpURLConnection.getContent(clsArr);
            if (content instanceof InputStream) {
                cVar.h(httpURLConnection.getContentType());
                return new a((InputStream) content, cVar, kVar);
            }
            cVar.h(httpURLConnection.getContentType());
            cVar.k(httpURLConnection.getContentLength());
            cVar.o(kVar.a());
            cVar.b();
            return content;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final InputStream d() {
        HttpURLConnection httpURLConnection = this.f32579a;
        sg.c cVar = this.f32580b;
        i();
        try {
            cVar.e(httpURLConnection.getResponseCode());
        } catch (IOException unused) {
            f32578f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream != null) {
            return new a(errorStream, cVar, this.f32583e);
        }
        return errorStream;
    }

    public final InputStream e() {
        k kVar = this.f32583e;
        i();
        HttpURLConnection httpURLConnection = this.f32579a;
        int responseCode = httpURLConnection.getResponseCode();
        sg.c cVar = this.f32580b;
        cVar.e(responseCode);
        cVar.h(httpURLConnection.getContentType());
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (inputStream != null) {
                return new a(inputStream, cVar, kVar);
            }
            return inputStream;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final boolean equals(Object obj) {
        return this.f32579a.equals(obj);
    }

    public final OutputStream f() {
        k kVar = this.f32583e;
        sg.c cVar = this.f32580b;
        try {
            OutputStream outputStream = this.f32579a.getOutputStream();
            if (outputStream != null) {
                return new b(outputStream, cVar, kVar);
            }
            return outputStream;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final int g() {
        i();
        long j10 = this.f32582d;
        k kVar = this.f32583e;
        sg.c cVar = this.f32580b;
        if (j10 == -1) {
            long a10 = kVar.a();
            this.f32582d = a10;
            h.b bVar = cVar.f30804d;
            bVar.s();
            yg.h.N((yg.h) bVar.f10483b, a10);
        }
        try {
            int responseCode = this.f32579a.getResponseCode();
            cVar.e(responseCode);
            return responseCode;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final String h() {
        HttpURLConnection httpURLConnection = this.f32579a;
        i();
        long j10 = this.f32582d;
        k kVar = this.f32583e;
        sg.c cVar = this.f32580b;
        if (j10 == -1) {
            long a10 = kVar.a();
            this.f32582d = a10;
            h.b bVar = cVar.f30804d;
            bVar.s();
            yg.h.N((yg.h) bVar.f10483b, a10);
        }
        try {
            String responseMessage = httpURLConnection.getResponseMessage();
            cVar.e(httpURLConnection.getResponseCode());
            return responseMessage;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    public final int hashCode() {
        return this.f32579a.hashCode();
    }

    public final void i() {
        long j10 = this.f32581c;
        sg.c cVar = this.f32580b;
        if (j10 == -1) {
            k kVar = this.f32583e;
            kVar.c();
            long j11 = kVar.f10119a;
            this.f32581c = j11;
            cVar.g(j11);
        }
        HttpURLConnection httpURLConnection = this.f32579a;
        String requestMethod = httpURLConnection.getRequestMethod();
        if (requestMethod != null) {
            cVar.d(requestMethod);
        } else if (httpURLConnection.getDoOutput()) {
            cVar.d("POST");
        } else {
            cVar.d("GET");
        }
    }

    public final String toString() {
        return this.f32579a.toString();
    }
}
