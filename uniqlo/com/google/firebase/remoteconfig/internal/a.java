package com.google.firebase.remoteconfig.internal;

import a0.f;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.b;
import com.google.firebase.remoteconfig.internal.d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConfigAutoFetch.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Set<ah.c> f10132a;

    /* renamed from: b, reason: collision with root package name */
    public final HttpURLConnection f10133b;

    /* renamed from: c, reason: collision with root package name */
    public final b f10134c;

    /* renamed from: d, reason: collision with root package name */
    public final bh.b f10135d;

    /* renamed from: e, reason: collision with root package name */
    public final ah.c f10136e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f10137f;

    /* renamed from: g, reason: collision with root package name */
    public final Random f10138g = new Random();

    /* compiled from: ConfigAutoFetch.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0126a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f10139a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f10140b;

        public RunnableC0126a(int i10, long j10) {
            this.f10139a = i10;
            this.f10140b = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final a aVar = a.this;
            int i10 = this.f10139a;
            final long j10 = this.f10140b;
            synchronized (aVar) {
                final int i11 = i10 - 1;
                final Task<b.a> d5 = aVar.f10134c.d(b.EnumC0127b.REALTIME, 3 - i11);
                final Task<bh.c> b9 = aVar.f10135d.b();
                Tasks.whenAllComplete((Task<?>[]) new Task[]{d5, b9}).continueWithTask(aVar.f10137f, new Continuation() { // from class: bh.a
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        Boolean valueOf;
                        JSONObject jSONObject;
                        com.google.firebase.remoteconfig.internal.a aVar2 = com.google.firebase.remoteconfig.internal.a.this;
                        Task task2 = d5;
                        Task task3 = b9;
                        long j11 = j10;
                        int i12 = i11;
                        aVar2.getClass();
                        if (!task2.isSuccessful()) {
                            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", task2.getException()));
                        }
                        if (!task3.isSuccessful()) {
                            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", task3.getException()));
                        }
                        b.a aVar3 = (b.a) task2.getResult();
                        c cVar = (c) task3.getResult();
                        c cVar2 = aVar3.f10152b;
                        boolean z10 = false;
                        if (cVar2 != null) {
                            if (cVar2.f6787f >= j11) {
                                z10 = true;
                            }
                            valueOf = Boolean.valueOf(z10);
                        } else {
                            if (aVar3.f10151a == 1) {
                                z10 = true;
                            }
                            valueOf = Boolean.valueOf(z10);
                        }
                        if (!valueOf.booleanValue()) {
                            Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
                            aVar2.a(i12, j11);
                            return Tasks.forResult(null);
                        }
                        if (aVar3.f10152b == null) {
                            Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
                            return Tasks.forResult(null);
                        }
                        if (cVar == null) {
                            Date date = c.h;
                            cVar = new c(new JSONObject(), c.h, new JSONArray(), new JSONObject(), 0L, new JSONArray());
                        }
                        c cVar3 = aVar3.f10152b;
                        c a10 = c.a(new JSONObject(cVar3.f6782a.toString()));
                        HashMap b10 = cVar.b();
                        HashMap b11 = cVar3.b();
                        HashSet hashSet = new HashSet();
                        JSONObject jSONObject2 = cVar.f6783b;
                        Iterator<String> keys = jSONObject2.keys();
                        while (true) {
                            boolean hasNext = keys.hasNext();
                            jSONObject = a10.f6783b;
                            if (!hasNext) {
                                break;
                            }
                            String next = keys.next();
                            JSONObject jSONObject3 = cVar3.f6783b;
                            if (!jSONObject3.has(next)) {
                                hashSet.add(next);
                            } else if (!jSONObject2.get(next).equals(jSONObject3.get(next))) {
                                hashSet.add(next);
                            } else {
                                JSONObject jSONObject4 = cVar.f6786e;
                                boolean has = jSONObject4.has(next);
                                JSONObject jSONObject5 = cVar3.f6786e;
                                if ((has && !jSONObject5.has(next)) || (!jSONObject4.has(next) && jSONObject5.has(next))) {
                                    hashSet.add(next);
                                } else if (jSONObject4.has(next) && jSONObject5.has(next) && !jSONObject4.getJSONObject(next).toString().equals(jSONObject5.getJSONObject(next).toString())) {
                                    hashSet.add(next);
                                } else if (b10.containsKey(next) != b11.containsKey(next)) {
                                    hashSet.add(next);
                                } else if (b10.containsKey(next) && b11.containsKey(next) && !((Map) b10.get(next)).equals(b11.get(next))) {
                                    hashSet.add(next);
                                } else {
                                    jSONObject.remove(next);
                                }
                            }
                        }
                        Iterator<String> keys2 = jSONObject.keys();
                        while (keys2.hasNext()) {
                            hashSet.add(keys2.next());
                        }
                        if (hashSet.isEmpty()) {
                            Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
                            return Tasks.forResult(null);
                        }
                        new ah.a(hashSet);
                        synchronized (aVar2) {
                            Iterator<ah.c> it = aVar2.f10132a.iterator();
                            while (it.hasNext()) {
                                it.next().a();
                            }
                        }
                        return Tasks.forResult(null);
                    }
                });
            }
        }
    }

    public a(HttpURLConnection httpURLConnection, b bVar, bh.b bVar2, Set set, d.b bVar3, ScheduledExecutorService scheduledExecutorService) {
        this.f10133b = httpURLConnection;
        this.f10134c = bVar;
        this.f10135d = bVar2;
        this.f10132a = set;
        this.f10136e = bVar3;
        this.f10137f = scheduledExecutorService;
    }

    public final void a(int i10, long j10) {
        if (i10 == 0) {
            FirebaseRemoteConfigException.a aVar = FirebaseRemoteConfigException.a.UNKNOWN;
            FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.");
            synchronized (this) {
                Iterator<ah.c> it = this.f10132a.iterator();
                while (it.hasNext()) {
                    it.next().b(firebaseRemoteConfigServerException);
                }
            }
            return;
        }
        this.f10137f.schedule(new RunnableC0126a(i10, j10), this.f10138g.nextInt(4), TimeUnit.SECONDS);
    }

    public final void b(InputStream inputStream) {
        JSONObject jSONObject;
        boolean isEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String str = "";
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            str = f.h(str, readLine);
            if (readLine.contains("}")) {
                int indexOf = str.indexOf(123);
                int lastIndexOf = str.lastIndexOf(125);
                if (indexOf < 0 || lastIndexOf < 0 || indexOf >= lastIndexOf) {
                    str = "";
                } else {
                    str = str.substring(indexOf, lastIndexOf + 1);
                }
                if (!str.isEmpty()) {
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (JSONException e10) {
                        Throwable cause = e10.getCause();
                        FirebaseRemoteConfigException.a aVar = FirebaseRemoteConfigException.a.UNKNOWN;
                        FirebaseRemoteConfigClientException firebaseRemoteConfigClientException = new FirebaseRemoteConfigClientException(cause);
                        synchronized (this) {
                            Iterator<ah.c> it = this.f10132a.iterator();
                            while (it.hasNext()) {
                                it.next().b(firebaseRemoteConfigClientException);
                            }
                            Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e10);
                        }
                    }
                    if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                        ah.c cVar = this.f10136e;
                        FirebaseRemoteConfigException.a aVar2 = FirebaseRemoteConfigException.a.UNKNOWN;
                        cVar.b(new FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes."));
                        break;
                    }
                    synchronized (this) {
                        isEmpty = this.f10132a.isEmpty();
                    }
                    if (isEmpty) {
                        break;
                    }
                    if (jSONObject.has("latestTemplateVersionNumber")) {
                        long j10 = this.f10134c.f10150g.f10156a.getLong("last_template_version", 0L);
                        long j11 = jSONObject.getLong("latestTemplateVersionNumber");
                        if (j11 > j10) {
                            a(3, j11);
                        }
                    }
                    str = "";
                } else {
                    continue;
                }
            }
        }
        bufferedReader.close();
        inputStream.close();
    }

    public final void c() {
        HttpURLConnection httpURLConnection = this.f10133b;
        try {
            if (httpURLConnection == null) {
                return;
            }
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                b(inputStream);
                inputStream.close();
            } catch (IOException e10) {
                Log.d("FirebaseRemoteConfig", "Stream was cancelled due to an exception. Retrying the connection...", e10);
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }
}
