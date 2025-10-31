package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.k;
import hb.b;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import sg.c;
import ug.h;
import xg.d;

/* loaded from: classes2.dex */
public class FirebasePerfUrlConnection {
    @Keep
    public static Object getContent(URL url) {
        b bVar = new b(url, 7);
        d dVar = d.A;
        k kVar = new k();
        kVar.c();
        long j10 = kVar.f10119a;
        c cVar = new c(dVar);
        try {
            URLConnection openConnection = ((URL) bVar.f15764b).openConnection();
            if (openConnection instanceof HttpsURLConnection) {
                return new ug.d((HttpsURLConnection) openConnection, kVar, cVar).getContent();
            }
            if (openConnection instanceof HttpURLConnection) {
                return new ug.c((HttpURLConnection) openConnection, kVar, cVar).getContent();
            }
            return openConnection.getContent();
        } catch (IOException e10) {
            cVar.g(j10);
            cVar.o(kVar.a());
            cVar.s(bVar.toString());
            h.c(cVar);
            throw e10;
        }
    }

    @Keep
    public static Object instrument(Object obj) {
        if (obj instanceof HttpsURLConnection) {
            return new ug.d((HttpsURLConnection) obj, new k(), new c(d.A));
        }
        if (obj instanceof HttpURLConnection) {
            return new ug.c((HttpURLConnection) obj, new k(), new c(d.A));
        }
        return obj;
    }

    @Keep
    public static InputStream openStream(URL url) {
        InputStream inputStream;
        b bVar = new b(url, 7);
        d dVar = d.A;
        k kVar = new k();
        if (!dVar.f35712c.get()) {
            return ((URL) bVar.f15764b).openConnection().getInputStream();
        }
        kVar.c();
        long j10 = kVar.f10119a;
        c cVar = new c(dVar);
        try {
            URLConnection openConnection = ((URL) bVar.f15764b).openConnection();
            if (openConnection instanceof HttpsURLConnection) {
                inputStream = new ug.d((HttpsURLConnection) openConnection, kVar, cVar).getInputStream();
            } else if (openConnection instanceof HttpURLConnection) {
                inputStream = new ug.c((HttpURLConnection) openConnection, kVar, cVar).getInputStream();
            } else {
                inputStream = openConnection.getInputStream();
            }
            return inputStream;
        } catch (IOException e10) {
            cVar.g(j10);
            cVar.o(kVar.a());
            cVar.s(bVar.toString());
            h.c(cVar);
            throw e10;
        }
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) {
        b bVar = new b(url, 7);
        d dVar = d.A;
        k kVar = new k();
        kVar.c();
        long j10 = kVar.f10119a;
        c cVar = new c(dVar);
        try {
            URLConnection openConnection = ((URL) bVar.f15764b).openConnection();
            if (openConnection instanceof HttpsURLConnection) {
                return new ug.d((HttpsURLConnection) openConnection, kVar, cVar).getContent(clsArr);
            }
            if (openConnection instanceof HttpURLConnection) {
                return new ug.c((HttpURLConnection) openConnection, kVar, cVar).getContent(clsArr);
            }
            return openConnection.getContent(clsArr);
        } catch (IOException e10) {
            cVar.g(j10);
            cVar.o(kVar.a());
            cVar.s(bVar.toString());
            h.c(cVar);
            throw e10;
        }
    }
}
