package a1;

import ag.j0;
import ag.l;
import ag.o0;
import ag.q0;
import ag.z;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import androidx.credentials.playservices.HiddenActivity;
import androidx.media3.common.m;
import androidx.media3.common.p;
import b3.e;
import b3.u;
import ca.b;
import cg.r;
import com.facebook.stetho.server.http.HttpHeaders;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.perf.config.RemoteConfigManager;
import d2.j;
import da.v;
import dp.b;
import fh.x;
import fh.y;
import fo.f3;
import fo.n2;
import hq.a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import la.p;
import lq.c;
import mp.t;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;
import re.q;
import wl.i1;
import xe.i0;
import xl.x0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements OnFailureListener, j.a, e.d, p.a, Continuation, fq.c, fq.a, fq.d, bq.g, ba.g, gp.k, f.b, EventListener.Factory, fq.b, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f123b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f122a = i10;
        this.f123b = obj;
    }

    @Override // bq.g
    public void a(c.b bVar) {
        ((r) this.f123b).f7423a.getClass();
    }

    @Override // fq.b
    public void accept(Object obj) {
        int i10 = this.f122a;
        Object obj2 = this.f123b;
        switch (i10) {
            case 0:
                rh.e eVar = (rh.e) obj;
                ag.e eVar2 = ((z) obj2).f976c;
                j0 j0Var = eVar2.f866a;
                j0Var.getClass();
                int i11 = 1;
                kq.d dVar = new kq.d(new g9.e(i11, j0Var, eVar));
                i2.c cVar = new i2.c(5, eVar2, eVar);
                a.c cVar2 = hq.a.f16138d;
                new kq.g(new kq.f(new kq.f(new kq.f(dVar, cVar2, cVar), cVar2, new a2.d(20)), new l(i11), hq.a.f16137c), new a2.k(18)).d();
                return;
            default:
                q0 q0Var = (q0) obj2;
                o0 o0Var = q0.f942d;
                q0Var.getClass();
                q0Var.f945c = mq.d.f23617a;
                return;
        }
    }

    @Override // la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        InputStream inputStream;
        int i10 = this.f122a;
        Object obj2 = this.f123b;
        switch (i10) {
            case 4:
                ca.b bVar = (ca.b) obj2;
                b.a aVar = (b.a) obj;
                bVar.getClass();
                URL url = aVar.f7318a;
                String c10 = ia.a.c("CctTransportBackend");
                if (Log.isLoggable(c10, 4)) {
                    Log.i(c10, String.format("Making request to: %s", url));
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f7318a.openConnection();
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(bVar.f7317g);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                String str = aVar.f7320c;
                if (str != null) {
                    httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
                }
                try {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                        try {
                            bVar.f7311a.b(aVar.f7319b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                            gZIPOutputStream.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            int responseCode = httpURLConnection.getResponseCode();
                            Integer valueOf = Integer.valueOf(responseCode);
                            String c11 = ia.a.c("CctTransportBackend");
                            if (Log.isLoggable(c11, 4)) {
                                Log.i(c11, String.format("Status Code: %d", valueOf));
                            }
                            ia.a.a(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_TYPE), "CctTransportBackend", "Content-Type: %s");
                            ia.a.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                            if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                                if (responseCode != 200) {
                                    return new b.C0084b(responseCode, null, 0L);
                                }
                                InputStream inputStream2 = httpURLConnection.getInputStream();
                                try {
                                    if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                                        inputStream = new GZIPInputStream(inputStream2);
                                    } else {
                                        inputStream = inputStream2;
                                    }
                                    try {
                                        b.C0084b c0084b = new b.C0084b(responseCode, null, v.a(new BufferedReader(new InputStreamReader(inputStream))).f11905a);
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        return c0084b;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else {
                                return new b.C0084b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (EncodingException e10) {
                    e = e10;
                    ia.a.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
                    return new b.C0084b(400, null, 0L);
                } catch (ConnectException e11) {
                    e = e11;
                    ia.a.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
                    return new b.C0084b(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, null, 0L);
                } catch (UnknownHostException e12) {
                    e = e12;
                    ia.a.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
                    return new b.C0084b(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, null, 0L);
                } catch (IOException e13) {
                    e = e13;
                    ia.a.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
                    return new b.C0084b(400, null, 0L);
                }
            case 5:
                p pVar = (p) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ba.c cVar = p.f22380f;
                pVar.getClass();
                sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
                sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + pVar.f22382b.a()).execute();
                return null;
            case 6:
            case 8:
            case 9:
            default:
                ((fh.k) obj2).getClass();
                y.f13984a.getClass();
                String a10 = y.f13985b.a((x) obj);
                Intrinsics.checkNotNullExpressionValue(a10, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
                Log.d("EventGDTLogger", "Session Event: " + a10);
                byte[] bytes = a10.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                return bytes;
            case 7:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof Exception) {
                    taskCompletionSource.setException((Exception) th2);
                } else {
                    taskCompletionSource.setException(new RuntimeException(th2));
                }
                return mq.d.f23617a;
            case 10:
                return (qh.c) obj2;
        }
    }

    @Override // f.b
    public void b(Object obj) {
        dp.b this$0 = (dp.b) this.f123b;
        Boolean bool = (Boolean) obj;
        int i10 = b.c.f12180c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.c(bool);
        if (bool.booleanValue()) {
            dp.b.w0(this$0);
            return;
        }
        xm.e eVar = this$0.A0;
        if (eVar != null) {
            or.a.a(or.c.g(eVar.f36231p.B4(), new xm.d(eVar)), eVar.f29715i);
            vt.a.f33658a.f("Camera permission was denied.", new Object[0]);
        } else {
            Intrinsics.k("cameraPermissionDialogViewModel");
            throw null;
        }
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener c(Call it) {
        EventListener this_asFactory = (EventListener) this.f123b;
        byte[] bArr = Util.f26162a;
        Intrinsics.checkNotNullParameter(this_asFactory, "$this_asFactory");
        Intrinsics.checkNotNullParameter(it, "it");
        return this_asFactory;
    }

    @Override // gp.k
    public void d(gp.i item, View view) {
        f3 f3Var;
        n2 this$0 = (n2) this.f123b;
        int i10 = n2.f14169g;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        if (item instanceof f3) {
            f3Var = (f3) item;
        } else {
            f3Var = null;
        }
        if (f3Var != null) {
            i1 i1Var = this$0.f14170d;
            i1Var.getClass();
            x0 item2 = f3Var.f14072d;
            Intrinsics.checkNotNullParameter(item2, "item");
            int indexOf = i1Var.f34547f1.indexOf(item2);
            if (indexOf != -1) {
                i1Var.f34570k1.s(item2);
                i1Var.f34599q1 = Integer.valueOf(indexOf);
                i1Var.f34584n1 = item2.f36169d;
                ArrayList arrayList = i1Var.f34551g1;
                arrayList.clear();
                xl.y yVar = i1Var.f34605r3;
                if (yVar != null) {
                    i1Var.X1(yVar);
                }
                i1Var.f34538d1.c(arrayList);
                i1Var.updateStatus();
                i1Var.R1();
            }
            i1Var.S1();
        }
        lj.b.b(null, view);
    }

    @Override // b3.e.d
    public long e(long j10) {
        return d2.y.i((j10 * r0.f6532e) / 1000000, 0L, ((u) this.f123b).f6536j - 1);
    }

    @Override // re.d
    public Object g(re.r rVar) {
        int i10 = this.f122a;
        Object obj = this.f123b;
        switch (i10) {
            case 0:
                return obj;
            default:
                return new of.b((Context) rVar.a(Context.class), ((fe.f) rVar.a(fe.f.class)).f(), rVar.g(q.a(of.c.class)), rVar.e(zg.g.class), (Executor) rVar.c((q) obj));
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        int i10 = this.f122a;
        Object obj2 = this.f123b;
        switch (i10) {
            case 1:
                ((p.c) obj).k((m) obj2);
                return;
            default:
                ((p.c) obj).b((androidx.media3.common.y) obj2);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        String str;
        int i10 = this.f122a;
        Object obj = this.f123b;
        switch (i10) {
            case 0:
                HiddenActivity this$0 = (HiddenActivity) obj;
                int i11 = HiddenActivity.f3059c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(e10, "e");
                if ((e10 instanceof ApiException) && b1.a.f6384a.contains(Integer.valueOf(((ApiException) e10).getStatusCode()))) {
                    str = "CREATE_INTERRUPTED";
                } else {
                    str = "CREATE_UNKNOWN";
                }
                ResultReceiver resultReceiver = this$0.f3060a;
                Intrinsics.c(resultReceiver);
                this$0.a(resultReceiver, str, "During create public key credential, fido registration failure: " + e10.getMessage());
                return;
            default:
                ((RemoteConfigManager) obj).lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(e10);
                return;
        }
    }

    @Override // fq.a
    public void run() {
        ((ag.m) this.f123b).f929j = true;
    }

    @Override // fq.d
    public boolean test(Object obj) {
        String str = (String) this.f123b;
        qh.c cVar = (qh.c) obj;
        if (str.equals("ON_FOREGROUND") && cVar.J()) {
            return true;
        }
        for (qf.h hVar : cVar.M()) {
            if (hVar.H().toString().equals(str) || hVar.G().H().equals(str)) {
                t.z(String.format("The event %s is contained in the list of triggers", str));
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z10;
        ((i0) this.f123b).getClass();
        if (task.isSuccessful()) {
            xe.y yVar = (xe.y) task.getResult();
            nd.d dVar = nd.d.f24381w;
            dVar.c("Crashlytics report successfully enqueued to DataTransport: " + yVar.c());
            File b9 = yVar.b();
            if (b9.delete()) {
                dVar.c("Deleted report file: " + b9.getPath());
            } else {
                dVar.o("Crashlytics could not delete report file: " + b9.getPath(), null);
            }
            z10 = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
